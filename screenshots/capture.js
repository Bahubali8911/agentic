const { chromium } = require('/opt/node22/lib/node_modules/playwright');
const path = require('path');

(async () => {
  const browser = await chromium.launch();
  const context = await browser.newContext({ deviceScaleFactor: 2 });
  const page = await context.newPage();

  const htmlPath = 'file://' + path.resolve(__dirname, 'mockup.html');
  await page.goto(htmlPath, { waitUntil: 'networkidle' });
  await page.waitForTimeout(1000);

  const dir = __dirname;

  // Full overview screenshot
  await page.setViewportSize({ width: 820, height: 1400 });
  await page.waitForTimeout(500);
  await page.screenshot({ path: path.join(dir, 'overview.png'), fullPage: true });
  console.log('✅ overview.png');

  // Individual phone screenshots — clip each phone element
  const phones = await page.$$('.phone');
  const labels = ['home', 'numbers', 'letters', 'math', 'celebration'];

  for (let i = 0; i < phones.length; i++) {
    await phones[i].scrollIntoViewIfNeeded();
    await phones[i].screenshot({
      path: path.join(dir, `screen-${labels[i] || i}.png`),
    });
    console.log(`✅ screen-${labels[i] || i}.png`);
  }

  await browser.close();
  console.log('\nAll screenshots saved to /home/user/agentic/screenshots/');
})();
