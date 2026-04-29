# README
## Vue + Spring Boot + SQL Server を用いたWebアプリケーション（CRUD実装）

### アーキテクチャ図
![](/out/pumls/architecture/architecture.png "")

本システムは、Vue（Vuetify）によるフロントエンドと、
Spring Bootによるバックエンドで構成される。

フロントエンドからAxiosを用いてHTTPリクエストを送信し、
バックエンドはリクエストを受けてビジネスロジックを処理する。

認証にはJWTを使用し、HTTP Cookieを通じてトークンを管理する。
バックエンドはトークンを検証し、認証済みユーザーのみにAPIを提供する。

データはSQL Serverで管理され、Repository層を通じてアクセスされる。


### システム概要
Vue（Vuetify）で構築したフロントエンドから、Axiosを用いてHTTPリクエストを送信する。Spring Bootで実装したバックエンドAPIがリクエストを受け取り、SQL Serverに対してCRUD処理を実行し、その結果をJSON形式でフロントエンドへ返却する構成となっている。

### システム構成(全体)
フロントエンド・サーバー・制御スレッドの関係を示す

![](/out/pumls/diagram/diagram.png "")

### システム構成(フロントエンド)
フロントエンドの詳細を示す
![](/out/pumls/frontendDetail/frontendDetail.png "")

### システム構成(バックエンド)
バックエンドの詳細を示す
![](/out/pumls/backendDetail/backendDetail.png "")

### サーバーの役割

バックエンドはSpring Bootで構築しており、責務ごとに層を分離した構成としている。
Controller層はHTTPリクエストの受付およびレスポンスの返却を担当し、Service層はビジネスロジックを実装する。Repository層はデータベースとのやり取りを担当する。
また、エンティティクラスを用いてデータベースのテーブルとオブジェクトのマッピングを行っている。

### 使用技術

#### Frontend
- Vue.js
- Vuetify
- Axios

#### Backend
- SpringFrameWork

### ディレクトリ構成
```
frontend/
├── src/
│   ├── common/     # 共通
│   ├── components/ # UIコンポーネント
│   ├── views/      # ページ単位
│   ├── router/     # ルーティング
│   └── service/    # API通信
backend/
├── src/main/java/
│   ├── controller/   # APIエンドポイント
│   ├── service/      # ビジネスロジック
│   ├── repository/   # DBアクセス
│   └── entity/       # DBエンティティ
docker/
└── docker-compose.yml
```

- frontend: Vue（Vuetify）によるフロントエンド
- backend: Spring BootによるAPIサーバー
- docker: SQL Serverのコンテナ定義

## 認証の仕組み
ログインに成功した場合、JWTを発行し、HTTP Cookieとしてブラウザに保存する。
以降のリクエストでは、ブラウザが自動的にCookieを送信するため、サーバー側でjwtを検証することでユーザーを認証する。
jwtの検証に成功した場合のみ、車両データの取得などの処理を認可する。
こちらのプロジェクトは学習目的であるため、トークンの有効期限は30秒に設定している。
また、認可が必要なものはデータ取得のみとしている。

## API仕様
こちらのプロジェクトは学習目的であるため、認可が必要なものはデータ取得のみとしている。
curlで結果を取得するために、ログインでcookie.txtにjwtを保存し、データ取得時に
cookie.txtからjwtを使用する。

### 認証系

### ログイン
curl -v -c cookie.txt -X POST "http://localhost:8080/UserLogin" \
  -H "Content-Type: application/json" \
  -d '{"name":"AAAAE","password":"d;dskjfhasdkjl"}'
- 200: 成功
```
{
  "data": "ログインしました",
  "status": 200
}
```
- 401: 認証なし
```
{
  "data": "認証情報が正しくありません",
  "status": 401
}
```

---

### ログアウト
curl -X POST "http://localhost:8080/UserLogout"
- 200: 成功
```
{
  "data": "ログアウトしました",
  "status": 200
}
```
---

### ユーザー系
### 取得
curl -b cookie.txt "http://localhost:8080/users/id"
- 200: 成功
```
[{"id":1,"name":"AAAAA","password":"d;dskjfhasdkjl","auth":0},{"id":2,"name":"BBBBB","password":"e;dskjfhasdkjl","auth":0},{"id":3,"name":"CCCCC","password":"f;dskjfhasdkjl","auth":0},{"id":4,"name":"DDDDD","password":"g;dskjfhasdkjl","auth":0},{"id":2452,"name":"AAAAB","password":null,"auth":0},{"id":2502,"name":"AAAAC","password":"d;dskjfhasdkjl","auth":0},{"id":2552,"name":"AAAAD","password":"d;dskjfhasdkjl","auth":0},{"id":2602,"name":"AAAAE","password":"$2a$10$W1WFhqeETOAP13QeVKfzf.DyEUhLdsZqEEOBQ7EdJ8Rh5S280Avqq","auth":0},{"id":2603,"name":"AAAA","password":"$2a$10$mbEgQyPz3cNVtSYYKK33.OWUYNGt/mtu9hRw98z5GAJ9ssILFLO9i","auth":0}]
```

- 401: 認証なし
```
{
  "data": "Unauthorized",
  "status": 401
}
```

---

### 登録
curl cookie.txt -X POST "http://localhost:8080/users/postUserData" \
  -H "Content-Type: application/json" \
  -d '{"name":"A","password":"d;dskjfhasdkjl"}' 
- 200: 成功
```
{
  "data": "登録に成功しました",
  "status": 200
}
```
- 409: 競合
```
{
  "data": "ユーザー名は使用されています",
  "status": 409
}
```

- 400: Bad Request
```
{
  "message" : "バリデーションエラー",
  "status": 400
}
```

---
### 削除
curl -X DELETE "http://localhost:8080/users/deleteData" \
  -H "Content-Type: application/json" \
  -d '{"id": 123}'

- 200: 成功
```
{
  "data": "削除に成功しました",
  "status": 200
}
```

- 404: NOT_FOUND
```
{
  "data": "ユーザーはすでに存在しません",
  "status": 404
}
```

---
### 更新
curl cookie.txt -X POST "http://localhost:8080/users/updateUserData" \
  -H "Content-Type: application/json" \
  -d '{"id": "1", "name":"CDF"}';  

- 200: 成功
```
{
  "data": "更新に成功しました",
  "status": 200
}
```

- 409: 競合
```
{
  "data": "ユーザー名は使用されています",
  "status": 409
}
```

### 車両系

### 取得
curl -b cookie.txt "http://localhost:8080/vehicle/getVheicleData"

- 200: 成功
```
[{"vehicle_id":1,"vehicle_name":"アイシス","maker_name":"トヨタ","update_date":"2026-04-24T13:10:45.4166667"},{"vehicle_id":2,"vehicle_name":"アクア","maker_name":"トヨタ","update_date":"2026-04-24T13:10:45.4233333"},{"vehicle_id":3,"vehicle_name":"アルト","maker_name":"スズキ","update_date":"2026-04-24T13:10:45.4233333"},{"vehicle_id":4,"vehicle_name":"ミラリース","maker_name":"ダイハツ","update_date":"2026-04-24T13:10:45.4233333"}]
```
- 401: 認証なし
```
{
  "data": "Unauthorized",
  "status": 401
}
```
---
### 更新
curl cookie.txt -X POST "http://localhost:8080/vehicle/updateVehicleData" \
  -H "Content-Type: application/json" \
  -d '{"vehicle_id": "2", "vehicle_name":"アクアAA", "maker_name":"トヨタAA"}';  

- 200: 成功
```
{
  "data": "更新に成功しました",
  "status": 200
}
```

- 409: 競合
```
{
  "data": "更新済みです",
  "status": 409
}
```
---
### 削除
curl -X DELETE "http://localhost:8080/vehicle/deleteVehicleData" \
  -H "Content-Type: application/json" \
  -d '{"id": 2}'

- 200: 成功
```
{
  "data": "削除に成功しました",
  "status": 200
}
```

- 404: NOT_FOUND
```
{
  "data": "ユーザーはすでに存在しません",
  "status": 404
}
```
---
# セットアップ

## DB
### 前提条件
* Docker がインストールされていること
* Docker Compose が使えること

### 起動方法
.ymlファイルが存在するディレクトリで
docker compose up

## バックエンド
### 前提条件
* Apache Maven がインストールされていること

### 起動方法
mvn spring-boot:run

## フロントエンド
npm install
npm run dev

### 今後の改善

- フロント状態管理（Pinia導入）
- テスト追加（JUnit / Vitest）
- API仕様書（OpenAPI）

### まとめ
このプロジェクトは、

TypescriptによるVue.jsとJavaによるSpringBootを

を組み合わせた学習用システムです。