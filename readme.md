# Coffee Menu Service - REST API

โปรเจกต์นี้เป็นการสร้าง REST API เบื้องต้นสำหรับจัดการรายการเมนูกาแฟของ "ร้านกาแฟ" 
พัฒนาด้วย Spring Boot โดยเน้นหลักการออกแบบและพัฒนาซอฟต์แวร์แบบแยกชั้น (Layered Design) ประกอบด้วย Controller, Service และ Model ข้อมูลทั้งหมดจะถูกเก็บไว้ในหน่วยความจำ (In-memory List)

## เทคโนโลยีที่ใช้
* **Java:** 17+
* **Framework:** Spring Boot 3.x (Spring Web)
* **Build Tool:** Maven
* **ทดสอบด้วย:** Thunder Client(VsCode Extension)

## วิธีการรันโปรแกรม (How to run)

1. เปิด Terminal หรือ Command Prompt แล้วเข้าไปที่โฟลเดอร์ของโปรเจกต์
2. รันคำสั่งต่อไปนี้เพื่อเปิดเซิร์ฟเวอร์:
   ```bash
   mvn spring-boot:run

## จัดทำโดย
นาย วัชรพล ดวงกองเงิน
รหัสนักศึกษา : 673380290-9
Section : 2