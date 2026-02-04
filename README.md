# Kotlin Task API

Kotlin + Spring Boot によるタスク管理 REST API

## 技術スタック

- Kotlin 2.1
- Spring Boot 3.4
- Spring Data JPA
- H2 Database (インメモリ)
- Flyway (DBマイグレーション)
- ULID (ID生成)

## アーキテクチャ

```
Controller → Service → Repository → Entity/DB
                ↕
              Model
                ↕
         Request / Response
```

| レイヤー | 責務 |
|---|---|
| Controller | ルーティング、リクエスト/レスポンスのマッピング |
| Service | ビジネスロジック、トランザクション管理 |
| Repository | データアクセス (Spring Data JPA) |
| Entity | JPA エンティティ、DB マッピング |
| Model | ドメインモデル (ビジネスロジック層で使用) |
| Request / Response | DTO (外部I/F) |

## セットアップ

```bash
./gradlew bootRun
```

ポート: `8080`

## API エンドポイント

| Method | Path | 説明 |
|---|---|---|
| GET | /tasks | 全タスク取得 |
| GET | /tasks/{id} | タスク取得 |
| POST | /tasks | タスク作成 |
| PUT | /tasks/{id} | タスク更新 |
| DELETE | /tasks/{id} | タスク削除 |

### curl コマンド

**全タスク取得**

```bash
curl http://localhost:8080/tasks
```

**タスク取得**

```bash
curl http://localhost:8080/tasks/{id}
```

**タスク作成**

```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "タスク名", "description": "説明"}'
```

**タスク更新**

```bash
curl -X PUT http://localhost:8080/tasks/{id} \
  -H "Content-Type: application/json" \
  -d '{"title": "更新後", "description": "更新", "status": "IN_PROGRESS"}'
```

**タスク削除**

```bash
curl -X DELETE http://localhost:8080/tasks/{id}
```

### ステータス

| 値 | 説明 |
|---|---|
| PENDING | 未着手 |
| IN_PROGRESS | 進行中 |
| COMPLETED | 完了 |
