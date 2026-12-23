Feature: Todoの登録

  Scenario: Todoを登録して一覧で確認する
    Given Todo一覧を開く
      When "テスト"を登録する
      Then Todo一覧に登録したTodoが表示される
