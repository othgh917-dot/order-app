import { test, expect } from '@playwright/test';

// Replace this value with your own university/student number before submission.
const STUDENT_ID = 'REPLACE_WITH_YOUR_STUDENT_ID';

test('[202310777] creates a valid order and returns its details', async ({ request }) => {
  const response = await request.post('/api/orders', {
    data: { customerId: 'C-201', quantity: 2, unitPrice: 30 }
  });

  expect(response.status()).toBe(201);

  const body = await response.json();
  expect(body.id).toBeTruthy();
  expect(body.status).toBe('PAID');
  expect(body.total).toBe(60);
});

test('returns the correct total when subtotal is above 100', async ({ request }) => {
  const response = await request.post('/api/orders', {
    data: { customerId: 'C-202', quantity: 2, unitPrice: 60 }
  });

  expect(response.status()).toBe(201);
  const body = await response.json();
  expect(body.total).toBeCloseTo(108, 5);
});

test('rejects an empty customer id with 400', async ({ request }) => {
  const response = await request.post('/api/orders', {
    data: { customerId: '', quantity: 1, unitPrice: 10 }
  });

  expect(response.status()).toBe(400);
});

test('rejects a quantity of zero with 400', async ({ request }) => {
  const response = await request.post('/api/orders', {
    data: { customerId: 'C-203', quantity: 0, unitPrice: 10 }
  });

  expect(response.status()).toBe(400);
});

test('a created order can be retrieved by id', async ({ request }) => {
  const createResponse = await request.post('/api/orders', {
    data: { customerId: 'C-204', quantity: 3, unitPrice: 20 }
  });

  expect(createResponse.status()).toBe(201);
  const created = await createResponse.json();

  const readResponse = await request.get('/api/orders/' + created.id);
  expect(readResponse.status()).toBe(200);

  const readBody = await readResponse.json();
  expect(readBody.id).toBe(created.id);
  expect(readBody.customerId).toBe('C-204');
  expect(readBody.total).toBe(60);
  expect(readBody.status).toBe('PAID');
});

test('returns 404 for an unknown order id', async ({ request }) => {
  const response = await request.get('/api/orders/unknown-order-id');
  expect(response.status()).toBe(404);
});
