// k6 run -e BASE_URL=http://localhost:8080 load-test/contacts.js
// Target: 1M req/min ~= 16,700 req/s. Mix: 90% reads, 10% writes.
import http from 'k6/http';
import { check } from 'k6';

export const options = {
  scenarios: {
    mixed: {
      executor: 'constant-arrival-rate',
      rate: 16700, timeUnit: '1s', duration: '2m',
      preAllocatedVUs: 2000, maxVUs: 10000,
    },
  },
  thresholds: { http_req_failed: ['rate<0.01'], http_req_duration: ['p(95)<100'] },
};

const BASE = __ENV.BASE_URL || 'http://localhost:8080';
const H = { headers: { 'Content-Type': 'application/json' } };

export function setup() {
  const ids = [];
  for (let i = 0; i < 1000; i++) {
    const r = http.post(`${BASE}/api/v1/contacts`, JSON.stringify({
      firstName: 'Seed', lastName: `User${i}`, email: `seed${i}-${Date.now()}@example.com`, phoneNumber: '+353123456789',
    }), H);
    if (r.status === 201) ids.push(r.json('id'));
  }
  return { ids };
}

export default function (data) {
  if (Math.random() < 0.9) {
    const id = data.ids[Math.floor(Math.random() * data.ids.length)];
    check(http.get(`${BASE}/api/v1/contacts/${id}`), { 'get 200': (r) => r.status === 200 });
  } else {
    const n = `${__VU}-${__ITER}-${Date.now()}`;
    check(http.post(`${BASE}/api/v1/contacts`, JSON.stringify({
      firstName: 'Load', lastName: 'Test', email: `load-${n}@example.com`, phoneNumber: '+353123456789',
    }), H), { 'post 201': (r) => r.status === 201 });
  }
}
