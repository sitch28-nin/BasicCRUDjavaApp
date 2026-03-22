🚀 SpringBoot JPA Basic Application 
[ภาษาไทย](#thai) | [English](#english) | [中文](#chinese)

---

<a name="thai"></a>
## 🇹🇭 ภาษาไทย
โปรเจกต์นี้เป็นแอปพลิเคชันพื้นฐานที่สร้างด้วย **Spring Boot** และ **JPA (Hibernate)** เพื่อจัดการข้อมูลสินค้า (Product) ในฐานข้อมูล MySQL โดยเน้นการเรียนรู้วงจรการทำงานของ CRUD

### ✨ สิ่งที่ได้เรียนรู้:
* **Create:** การบันทึก Object ลงฐานข้อมูลด้วย `persist()`
* **Read:** การดึงข้อมูลด้วย ID และการใช้ JPQL เพื่อดึงข้อมูลทั้งหมดเป็น `List`
* **Update:** การใช้ `merge()` เพื่อแก้ไขข้อมูลเดิม
* **Delete:** การค้นหาและลบข้อมูลด้วย `remove()`
* **Concepts:** เข้าใจเรื่อง Dependency Injection, Interfaces และ No-Args Constructor ใน JPA

---

<a name="english"></a>
## 🇺🇸 English
This is a starter **Spring boot** application using **JPA(Hibernate)** to perform CRUD on a "Product" entity with MySQL database.
### 🧠 Key Takeaways:
* **Persistance** Managed data using 'EntityManager' for all CRUD operation .
* **JPQL** Wrote custom queries to fetch multiple records into a java 'list'.
* **Mapping** Implemented Object-Reatiional mapping (ORM) with entity annotations.
* **Troubleshooting** Learned the importance of NO-args Constructors and Transectional management.

---

<a name="chinese"></a>
## 🇨🇳 中文 (Chinese)
这是一个่基于 Springboot 和 JPA （Hibernate）构建的基础 CRUD 应用程序。
该项目实现了对 MySQL 数据库中“产品实体的增删改查功能。
### 📚 学习重点：
* **数据持久化** 使用EntityManager的Persist，find，merge和remove方法。
* **JPQL查询** 学习如何编写查询语句并将结果存储在Java list 中。
* **实体配置** 理解 @Entity 映射以及为什么JPA需要无惨构造函数。
* **依赖注入** 实践SpringBoot的核心概念，如 @Repository 和接口实现。 

---

## 🛠 Tech Stack
* **Language:** Java 17+
* **Framework:** Spring boot 4
* **Database:** MySQL (pHpMyAdmin)
* **ORM:** Hibernate (JPA) 




