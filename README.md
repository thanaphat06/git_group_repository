# FizzBuzz Team Project

โปรเจกต์ของ Lab 3.3 – Working with Collaborators รายวิชา CP353004 Software Engineering ภาคเรียน 2/2569

## เกี่ยวกับโปรเจกต์
พัฒนาโปรแกรม FizzBuzz ด้วยภาษา Java ตามกระบวนการ Test-Driven Development (TDD) และใช้ JUnit ทำ Unit Testing
โปรแกรมแสดงตัวเลขจำนวนเต็ม 1–100 ตามเงื่อนไขต่อไปนี้

- ตัวเลขที่เป็นผลคูณของ 3 แสดงเป็น **Fizz**
- ตัวเลขที่เป็นผลคูณของ 5 แสดงเป็น **Buzz**
- ตัวเลขที่เป็นผลคูณของทั้ง 3 และ 5 แสดงเป็น **FizzBuzz**

## สมาชิกในทีม
| ชื่อ - นามสกุล | รหัสนักศึกษา | หน้าที่ | Branch |
|---|---|---|---|
| นายธนพัฒน์ พิมจำปา | 673380404-0 | หัวหน้าทีม, Fizz | Thanaphat_4040 |
| นางสาวภัทราพร ศรีชนะ | 673380419-7 | Buzz | Phattharaphon_4197 |
| นายกิตติพัฒน์ สีราช | 673380393-9 | FizzBuzz และโปรแกรมหลัก | Kittiphat_3939 |

## โครงสร้าง Repository
```
├── README.md
├── AboutMyTeam/   ข้อมูลสมาชิกและขั้นตอนการทำงานร่วมกันของทีม (TeamWorkflow.md)
└── Project/       Source code และ Unit test (JUnit)
```

## ขั้นตอนการทำงาน
1. สมาชิกแต่ละคนทำงานบน branch ของตัวเองเท่านั้น
2. เขียน test ก่อนเขียนโค้ด (Red → Green → Refactor)
3. รัน test ให้ผ่านทั้งหมดก่อน merge เข้า main
4. Merge เข้า main ตามลำดับ Fizz → Buzz → FizzBuzz
