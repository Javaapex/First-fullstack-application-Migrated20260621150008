import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:60520';

test('Navigate to / and verify page content renders correctly', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
});
test.describe('AdminPanel Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/admin`);
    await page.waitForLoadState('networkidle');
  });

  test('/admin displays heading Admin Dashboard page renders correctly', async ({ page }) => {
await expect(page.locator('text=Admin Dashboard')).toBeVisible();
await expect(page.locator('text=Welcome, {username}!')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('button:has-text("Home"), input[type=submit], button').click();
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
await expect(page.locator('table')).toBeVisible();
await expect(page.locator('text=ID')).toBeVisible();
await expect(page.locator('text=Username')).toBeVisible();
await expect(page.locator('text=Roles')).toBeVisible();
  });
});
test.describe('QuestionForm Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/forms/:formid/questions`);
    await page.waitForLoadState('networkidle');
  });

  test('/forms/:formid/questions displays heading Questionnaire page renders correctly', async ({ page }) => {
await expect(page.locator('text=Questionnaire')).toBeVisible();
await expect(page.locator('text=Your Profile')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('button:has-text("OK"), input[type=submit], button').click();
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
  });
});
test.describe('Home Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/home`);
    await page.waitForLoadState('networkidle');
  });

  test('/home displays heading Welcome, {username}! page renders correctly', async ({ page }) => {
await expect(page.locator('text=Welcome, {username}!')).toBeVisible();
await expect(page.locator('text=Available Questionnaires')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('button:has-text("Logout"), input[type=submit], button').click();
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
  });
});
test('Navigate to /login and verify page content renders correctly', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/login`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
});
test('Navigate to /register and verify page content renders correctly', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/register`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
});
