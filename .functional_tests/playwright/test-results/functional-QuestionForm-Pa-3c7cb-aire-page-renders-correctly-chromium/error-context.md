# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> QuestionForm Page >> /forms/:formid/questions displays heading Questionnaire page renders correctly
- Location: functional.spec.ts:38:7

# Error details

```
Error: page.goto: net::ERR_CONNECTION_REFUSED at http://localhost:60520/forms/:formid/questions
Call log:
  - navigating to "http://localhost:60520/forms/:formid/questions", waiting until "load"

```

# Test source

```ts
  1  | import { test, expect } from '@playwright/test';
  2  | 
  3  | const baseUrl = process.env.BASE_URL || 'http://localhost:60520';
  4  | 
  5  | test('Navigate to / and verify page content renders correctly', async ({ page }) => {
  6  |   const response = await page.goto(`${baseUrl}/`);  
  7  |   expect(response).not.toBeNull();  
  8  |   expect(response!.status()).toBeLessThan(500);  
  9  |   await page.waitForLoadState('networkidle');
  10 | });
  11 | test.describe('AdminPanel Page', () => {
  12 |   test.beforeEach(async ({ page }) => {
  13 |     await page.goto(`${baseUrl}/admin`);
  14 |     await page.waitForLoadState('networkidle');
  15 |   });
  16 | 
  17 |   test('/admin displays heading Admin Dashboard page renders correctly', async ({ page }) => {
  18 | await expect(page.locator('text=Admin Dashboard')).toBeVisible();
  19 | await expect(page.locator('text=Welcome, {username}!')).toBeVisible();
  20 |   });
  21 | 
  22 |   test('form submission works correctly', async ({ page }) => {
  23 | await page.locator('button:has-text("Home"), input[type=submit], button').click();
  24 | await expect(page.locator('text=500')).toBeHidden();
  25 | await expect(page.locator('text=Exception')).toBeHidden();
  26 | await expect(page.locator('table')).toBeVisible();
  27 | await expect(page.locator('text=ID')).toBeVisible();
  28 | await expect(page.locator('text=Username')).toBeVisible();
  29 | await expect(page.locator('text=Roles')).toBeVisible();
  30 |   });
  31 | });
  32 | test.describe('QuestionForm Page', () => {
  33 |   test.beforeEach(async ({ page }) => {
> 34 |     await page.goto(`${baseUrl}/forms/:formid/questions`);
     |                ^ Error: page.goto: net::ERR_CONNECTION_REFUSED at http://localhost:60520/forms/:formid/questions
  35 |     await page.waitForLoadState('networkidle');
  36 |   });
  37 | 
  38 |   test('/forms/:formid/questions displays heading Questionnaire page renders correctly', async ({ page }) => {
  39 | await expect(page.locator('text=Questionnaire')).toBeVisible();
  40 | await expect(page.locator('text=Your Profile')).toBeVisible();
  41 |   });
  42 | 
  43 |   test('form submission works correctly', async ({ page }) => {
  44 | await page.locator('button:has-text("OK"), input[type=submit], button').click();
  45 | await expect(page.locator('text=500')).toBeHidden();
  46 | await expect(page.locator('text=Exception')).toBeHidden();
  47 |   });
  48 | });
  49 | test.describe('Home Page', () => {
  50 |   test.beforeEach(async ({ page }) => {
  51 |     await page.goto(`${baseUrl}/home`);
  52 |     await page.waitForLoadState('networkidle');
  53 |   });
  54 | 
  55 |   test('/home displays heading Welcome, {username}! page renders correctly', async ({ page }) => {
  56 | await expect(page.locator('text=Welcome, {username}!')).toBeVisible();
  57 | await expect(page.locator('text=Available Questionnaires')).toBeVisible();
  58 |   });
  59 | 
  60 |   test('form submission works correctly', async ({ page }) => {
  61 | await page.locator('button:has-text("Logout"), input[type=submit], button').click();
  62 | await expect(page.locator('text=500')).toBeHidden();
  63 | await expect(page.locator('text=Exception')).toBeHidden();
  64 |   });
  65 | });
  66 | test('Navigate to /login and verify page content renders correctly', async ({ page }) => {
  67 |   const response = await page.goto(`${baseUrl}/login`);  
  68 |   expect(response).not.toBeNull();  
  69 |   expect(response!.status()).toBeLessThan(500);  
  70 |   await page.waitForLoadState('networkidle');
  71 | });
  72 | test('Navigate to /register and verify page content renders correctly', async ({ page }) => {
  73 |   const response = await page.goto(`${baseUrl}/register`);  
  74 |   expect(response).not.toBeNull();  
  75 |   expect(response!.status()).toBeLessThan(500);  
  76 |   await page.waitForLoadState('networkidle');
  77 | });
  78 | 
```