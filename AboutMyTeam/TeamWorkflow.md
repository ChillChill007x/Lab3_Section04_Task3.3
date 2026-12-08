# Team Workflow - โปรเจกต์ FizzBuzz (TDD with JUnit)

## สมาชิกในทีมและหน้าที่รับผิดชอบ

| ลำดับ | ชื่อ - นามสกุล | รหัสนักศึกษา | Branch ส่วนตัว | หน้าที่รับผิดชอบ |
| :---: | :--- | :---: | :---: | :--- |
| 1 | นายพัชรพล กองแก้ว | 673380415-5 | `Patcharaphon_4155` | พัฒนาส่วนเงื่อนไข **Fizz** และ **Buzz** พร้อมเขียน JUnit Test |
| 2 | นายกฤษฎา นามมนต์เทียน | 673380388-2 | `Kritsada_3882` | พัฒนาส่วนเงื่อนไข **FizzBuzz** และ **Normal Number** พร้อมเขียน JUnit Test |
| 3 | นายศุภกิตติ์ ฟันเฟือย | 673380427-8 | `Suphakit_4278` | พัฒนา **Main Program**, ทำการ **Integration** และทดสอบผลลัพธ์ 1–100 |

---

## ขั้นตอนการทำงานร่วมกันของทีม (Git Workflow)

1. **เตรียมโครงสร้างโปรเจกต์:** สร้าง Team Repository บน GitHub เพิ่มสมาชิกทุกคนเป็น Collaborators และจัดเตรียมโครงสร้างไฟล์เริ่มต้น (`README.md`, `AboutMyTeam/TeamWorkflow.md` และโฟลเดอร์ `Project`)
2. **แยก Branch การทำงาน:** สมาชิกแต่ละคน Clone Repository ลงเครื่องตนเอง และสร้าง Branch ส่วนตัวโดยใช้รูปแบบ `<ชื่อจริง><รหัสนักศึกษา 4 ตัวท้าย>` เพื่อพัฒนาโค้ดแยกกันโดยไม่กระทบ `main` branch
3. **พัฒนาตามกระบวนการ TDD:**
   * สมาชิกคนที่ 1 และ 2 เขียน Unit Test ด้วย JUnit ให้ครอบคลุมเงื่อนไขที่รับผิดชอบก่อน (Red) จากนั้นจึงเขียนโค้ดใน `Project/` ให้ทดสอบผ่าน (Green) และปรับปรุงโค้ด (Refactor)
   * สมาชิกคนที่ 3 พัฒนาส่วน `main` สำหรับวนลูปแสดงผลตัวเลข 1–100 และเตรียมไฟล์ `About_Author.md`
4. **การรวมโค้ด (Merge & Integration):**
   * เมื่อสมาชิกแต่ละคนทดสอบโค้ดบน Branch ของตนเองจนมั่นใจแล้ว จะทำการ Push ขึ้น Remote Repository และ Merge เข้าสู่ `main` branch
   * หากเกิด Merge Conflict ระหว่างการรวมโค้ด สมาชิกในทีมจะร่วมกันตรวจสอบและแก้ไขให้ถูกต้องก่อน Commit
   * สมาชิกคนที่ 3 ทำการรวมโค้ดทั้งหมดในโฟลเดอร์ `Project` และรันทดสอบผลลัพธ์ 1–100 รวมถึง JUnit Test ทั้งหมดอีกครั้งเป็นขั้นตอนสุดท้าย
```[cite: 17, 18]
## เครื่องมือและเทคโนโลยีที่ใช้ (Tech Stack)
* **ภาษาโปรแกรม:** Java (JDK 17)
* **Testing Framework:** JUnit 5 (Jupiter)
* **Build & Dependency Management:** Apache Maven
* **Version Control & Collaboration:** Git & GitHub
* **IDE:** Visual Studio Code
