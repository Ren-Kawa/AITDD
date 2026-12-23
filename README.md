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

## E2Eテストの実行

まず別のターミナルでWebアプリを起動します。

```powershell
.\mvnw.cmd spring-boot:run
```

アプリを起動したまま、もう一方のターミナルでGherkinシナリオを実行します。

```powershell
npm test
```

接続先を変更する場合は、`BASE_URL`環境変数を指定できます。既定値は `http://127.0.0.1:8080` です。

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