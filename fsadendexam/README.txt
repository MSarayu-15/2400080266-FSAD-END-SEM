FSAD END EXAM - SupplierOrder Spring Boot Application

1) Create database:
   CREATE DATABASE fsadendexam;

2) Update application.properties with your MySQL username and password.

3) Run Application:
   Right click on FsadEndExamApplication.java -> Run As -> Spring Boot App

POST API:
   http://localhost:8080/supplierorders/add

GET API:
   http://localhost:8080/supplierorders/all

POST JSON Example:
{
  "supplierOrderId": 101,
  "name": "ABC Suppliers",
  "orderDate": "2026-05-02",
  "status": "Pending",
  "amount": 5000,
  "supplierEmail": "abc@gmail.com",
  "supplierPhone": "9876543210"
}
