# โปรเจกต์พัฒนาโปรแกรม FizzBuzz ด้วยภาษา Java และ JUnit ตามกระบวนการ TDD

**รายวิชา:** Software Engineering (Lab 3.3 — Section 04, Task 3.3)

## รายละเอียดโปรเจกต์
โปรแกรมแปลงตัวเลข `1–100` ตามเงื่อนไข FizzBuzz พัฒนาด้วยกระบวนการ **Test-Driven Development (TDD)** และการทำงานร่วมกันเป็นทีมผ่าน **Git & GitHub**:
* หารด้วย `3` และ `5` ลงตัว แสดงผล `"FizzBuzz"`
* หารด้วย `3` ลงตัว แสดงผล `"Fizz"`
* หารด้วย `5` ลงตัว แสดงผล `"Buzz"`
* กรณีอื่นๆ แสดงค่าตัวเลขนั้นตามปกติ

## เครื่องมือที่ใช้ (Tech Stack)
* **ภาษาโปรแกรม:** Java 17
* **Testing Framework:** JUnit 5 (Jupiter)
* **Build Tool:** Apache Maven
* **Version Control:** Git & GitHub

## โครงสร้างไฟล์ใน Repository
* `AboutMyTeam/TeamWorkflow.md` — รายละเอียดสมาชิกและขั้นตอนการทำงานร่วมกันของทีม
* `About_Author.md` — ข้อมูลแนะนำตัวสมาชิกทั้งหมดในทีม
* `Project/pom.xml` — ไฟล์ตั้งค่า Maven และไลบรารี JUnit 5
* `Project/src/main/java/FizzBuzz.java` — ซอร์สโค้ดหลักและเมธอด `main` (แสดงผล 1–100)
* `Project/src/test/java/` — ชุดการทดสอบยูนิต (`FizzTest`, `BuzzTest`, `FizzBuzzTest`, `NormalNumberTest`)

## วิธีการรันทดสอบและโปรแกรมหลัก
```bash
cd Project
mvn test                              # รันชุดการทดสอบ JUnit 5 ทั้งหมด (8 Test Cases)
mvn compile exec:java -Dexec.mainClass="FizzBuzz"  # รันโปรแกรมหลักแสดงผล 1-100
```
## สมาชิกผู้พัฒนา
* **นายพัชรพล กองแก้ว (673380415-5) — พัฒนาเงื่อนไข Fizz, Buzz และ Unit Test**

* **นายกฤษฎา นามมนต์เทียน (673380388-2) — พัฒนาเงื่อนไข FizzBuzz, Normal Number และ Unit Test**

* **นายศุภกิตติ์ ฟันเฟือย (673380427-8) — ตั้งค่าโครงสร้าง Maven, พัฒนา Main Program, Integration และทดสอบผลลัพธ์ 1–100**
