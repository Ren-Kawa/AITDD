const { Given, When, Then } = require('@cucumber/cucumber');

Given('Todo一覧を開く', async function () {
  const baseUrl = process.env.BASE_URL ?? 'http://127.0.0.1:8080';
  await this.page.goto(baseUrl);
  await this.page.waitForTimeout(5000);
});

When('{string}を登録する', async function (title) {
  this.todoTitle = `${title} ${Date.now()}`;
  await this.page.getByRole('textbox', { name: 'Todo' }).fill(this.todoTitle);
  await this.page.getByRole('button', { name: '追加' }).click();
  await this.page.waitForTimeout(5000);
});

Then('Todo一覧に登録したTodoが表示される', async function () {
  const todoList = this.page.getByRole('list', { name: 'Todo一覧' });
  await todoList.getByText(this.todoTitle, { exact: true }).waitFor({ state: 'visible' });
});
