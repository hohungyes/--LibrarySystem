# Library Management System

## 專案介紹

使用 Java 與物件導向程式設計建立的圖書館管理系統，支援實體書及電子書的借閱、歸還、搜尋、借閱紀錄及罰款計算。

## Class 架構

| Class / Interface | 功能 |
|---|---|
| User | 使用者抽象類別 |
| Reader | 讀者管理 |
| Employee | 員工管理 |
| Book | 書籍抽象類別 |
| PhysicalBook | 實體書管理 |
| PhysicalCopy | 實體書副本 |
| EBook | 電子書管理 |
| EBookLicense | 電子書授權 |
| Borrowable | 借閱介面 |
| Loan | 借閱紀錄 |
| FineCalculator | 罰款計算 |
| BorrowService | 借閱與歸還邏輯 |
| Library | 系統管理入口 |

## 主要 API

| Method | 功能 |
|---|---|
| addUser(user) | 新增使用者 |
| addBook(book) | 新增書籍 |
| getUsers() | 取得使用者清單 |
| getBooks() | 取得書籍清單 |
| findUser(userId) | 尋找使用者 |
| findBook(isbn) | 尋找書籍 |
| searchBooks(keyword) | 搜尋書籍 |
| borrowBook(reader, item) | 借閱書籍 |
| returnBook(reader, item) | 歸還書籍 |
| getLoans() | 取得所有借閱紀錄 |
| getReaderLoans(reader) | 取得個人借閱紀錄 |
| calculateFine(loan) | 計算罰款 |

## 目前借閱規則

- 每位讀者最多借閱 5 本。
- 實體書借閱期限為 21 天。
- 電子書借閱期限為 14 天。
- 每逾期一天罰款 5 元。

## 測試結果

- 基礎整合測試：通過
- 邊界測試：25/25 PASS
- Failed：0

## 組員開發說明

- App.java：提供 Class 呼叫及操作範例。
- Test.java：提供自動化測試。
- Main.java：由負責主程式的組員自行建立。
- 建議統一透過 Library 物件操作系統。
- 目前僅使用 Java 標準函式庫，無須安裝額外套件。

## 尚未實作

- 資料永久儲存
- 重複 ID 檢查
- 完整員工權限驗證
- 電子書到期自動歸還
- 借閱者及書籍登錄驗證

## 開發進度

Class 基礎架構已完成並通過目前的測試，可進行主程式開發與後續系統整合。