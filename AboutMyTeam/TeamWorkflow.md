# Team Workflow

## สมาชิกในทีม
| ชื่อ - นามสกุล | รหัสนักศึกษา | หน้าที่ | Branch |
|---|---|---|---|
| นายธนพัฒน์ พิมจำปา | 673380404-0 | หัวหน้าทีม, เขียนส่วน Fizz | Thanaphat_4040 |
| นางสาวภัทราพร ศรีชนะ | 673380419-7 | เขียนส่วน Buzz | Phattharaphon_4197 |
| นายกิตติพัฒน์ สีราช | 673380393-9 | เขียนส่วน FizzBuzz และโปรแกรมหลัก | Kittiphat_3939 |

## การแบ่งไฟล์ที่รับผิดชอบ
สมาชิกแต่ละคนแก้เฉพาะไฟล์ของตัวเอง เพื่อลดการเกิด conflict

| ไฟล์ | ผู้รับผิดชอบ |
|---|---|
| README.md, AboutMyTeam/TeamWorkflow.md | ธนพัฒน์ |
| Project/Fizz.java, Project/FizzTest.java | ธนพัฒน์ |
| Project/Buzz.java, Project/BuzzTest.java | ภัทราพร |
| Project/FizzBuzz.java, Project/FizzBuzzTest.java | กิตติพัฒน์ |
| AboutMyTeam/<ชื่อ branch>/About_Author.md | แต่ละคนแก้เฉพาะไฟล์ของตัวเอง |
ฮ
## ขั้นตอนการทำงานร่วมกัน

### 1. เตรียม Repository
- หัวหน้าทีมสร้าง repository ของทีมบน GitHub และเพิ่มสมาชิกเป็น Collaborators
- หัวหน้าทีมเพิ่ม README.md, โฟลเดอร์ AboutMyTeam และ Project, และไฟล์ TeamWorkflow.md แล้ว push ขึ้น main

### 2. สร้าง Branch ของตัวเอง
- สมาชิกทุกคน clone repository มาที่เครื่องตัวเอง
- สร้าง branch โดยใช้ชื่อจริงตามด้วยรหัสนักศึกษา 4 ตัวท้าย แล้ว push branch ขึ้น GitHub

```bash
git clone <URL ของ repository ทีม>
git checkout -b <ชื่อ branch ของตัวเอง>
git push -u origin <ชื่อ branch ของตัวเอง>
```

### 3. พัฒนาแบบ Test-Driven Development (TDD)
ทุกคนทำงานบน branch ของตัวเองเท่านั้น และทำตามรอบ TDD โดย commit แยกในแต่ละขั้น

1. **Red** – เขียน unit test ด้วย JUnit ก่อน และรันให้เห็นว่า test ไม่ผ่าน
2. **Green** – เขียนโค้ดให้น้อยที่สุดที่ทำให้ test ผ่าน
3. **Refactor** – ปรับปรุงโค้ดให้อ่านง่ายขึ้น โดย test ต้องยังผ่านทั้งหมด

source code และ test ทั้งหมดเก็บไว้ในโฟลเดอร์ `Project/`

### 4. Merge งานเข้า Main
- ก่อน merge ให้ดึงงานล่าสุดจาก main มารวมกับ branch ของตัวเอง แล้วรัน test ให้ผ่านทั้งหมด

```bash
git pull origin main
git push origin <ชื่อ branch ของตัวเอง>
```

- Merge เข้า main ผ่าน Pull Request บน GitHub ทีละคน ตามลำดับต่อไปนี้
  1. ธนพัฒน์ – Fizz
  2. ภัทราพร – Buzz
  3. กิตติพัฒน์ – FizzBuzz (หลังจาก Fizz และ Buzz merge แล้ว เพื่อนำทั้งสองส่วนมาใช้ในโปรแกรมหลัก)
- เมื่อ merge เสร็จ ให้แจ้งในกลุ่ม เพื่อให้คนถัดไปเริ่ม merge ได้

### 5. การจัดการ Conflict
- เมื่อเกิด conflict ให้ผู้ที่เกี่ยวข้องตกลงและแก้ไขร่วมกันในทีม
- ลบเครื่องหมาย `<<<<<<<`, `=======`, `>>>>>>>` ออกให้หมด แล้ว commit และรัน test อีกครั้งก่อน push

### 6. ตรวจสอบงานขั้นสุดท้าย
- สมาชิกทุกคน pull main ล่าสุดมาที่เครื่อง และรันโปรแกรมเพื่อตรวจว่าผลลัพธ์ตรงตามโจทย์
- ตรวจว่า test ทุกตัวผ่าน และงานทั้งหมดอยู่บน GitHub ครบถ้วน

## กติกาของทีม
- ห้าม push เข้า main โดยตรง ให้ merge ผ่าน Pull Request เท่านั้น
- ก่อนเริ่มงานทุกครั้งให้ `git pull` และตรวจด้วย `git branch` ว่าอยู่บน branch ของตัวเอง
- เขียนข้อความ commit ให้สื่อความหมายว่าทำอะไร
- มีปัญหาหรือติดตรงไหน ให้แจ้งในกลุ่มทันที
