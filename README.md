## 本リポジトリについて
自身の学習したい分野に応じて機能を追加。

## Todoアプリの起動

JDK 25以上を使用します。JDK 27でも実行できます。Maven Wrapperは`JAVA_HOME`のJDKを使うため、`JAVA_HOME`がJDK 25以上を指していることを確認してください。

```powershell
.\mvnw.cmd spring-boot:run
```

起動後、ブラウザーで http://localhost:8080 を開きます。Maven WrapperがMavenを自動で用意するため、Mavenの個別インストールは不要です。初回起動時は依存ライブラリのダウンロードにネットワーク接続が必要です。

テストは次のコマンドで実行できます。

```powershell
.\mvnw.cmd test
```

## Javaコードの構成

Javaのパッケージ名は小文字にし、役割ごとに配置しています。

```text
src/main/java/todoapp/
├── TodoApplication.java
├── controller/
│   └── TodoController.java
└── service/
    └── TodoService.java
```