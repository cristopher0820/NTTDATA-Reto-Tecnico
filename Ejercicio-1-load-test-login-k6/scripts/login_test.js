import http from 'k6/http';
import { check, sleep } from 'k6';
import { SharedArray } from 'k6/data';

const users = new SharedArray("users", function () {
    const f = open('../data/users.csv');
    return f
        .split('\n')
        .slice(1)
        .filter(row => row.trim() !== '')
        .map(row => {
            const cols = row.split(',');
            return { username: cols[0], password: cols[1] };
        });
});

export const options = {
    scenarios: {
        load_test: {
            executor: 'constant-arrival-rate',
            rate: 20,             
            timeUnit: '1s',
            duration: '60s',
            preAllocatedVUs: 50,
            maxVUs: 100,
        },
    },

    thresholds: {
        http_req_duration: ['p(95)<1500'], 
        http_req_failed: ['rate<0.03'],  
    },
};

export default function () {
    const user = users[Math.floor(Math.random() * users.length)];

    const payload = JSON.stringify({
        username: user.username,
        password: user.password
    });

    const params = {
        headers: {
            'Content-Type': 'application/json',
        },
    };

    const res = http.post('https://fakestoreapi.com/auth/login', payload, params);

    check(res, {
        'status is 200': (r) => r.status === 200,
        'token exists': (r) => r.json('token') !== undefined,
    });

    sleep(0.1);
}
