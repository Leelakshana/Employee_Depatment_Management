-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: siwms_db
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `audit_logs`
--

DROP TABLE IF EXISTS `audit_logs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `audit_logs` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `action_name` varchar(100) NOT NULL,
  `company_id` bigint DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` varchar(500) DEFAULT NULL,
  `module_name` varchar(100) NOT NULL,
  `user_email` varchar(150) DEFAULT NULL,
  `user_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `audit_logs`
--

LOCK TABLES `audit_logs` WRITE;
/*!40000 ALTER TABLE `audit_logs` DISABLE KEYS */;
INSERT INTO `audit_logs` VALUES (1,'CREATED',1,'2026-12-05 11:07:01.392936','Created user: audit.test@siwms.com','USER','admin@siwms.com',1),(2,'UPDATED',1,'2026-12-05 11:13:45.703884','Updated user: audit.test@siwms.com','USER','admin@siwms.com',1),(3,'DEACTIVATED',1,'2026-12-05 11:15:15.434354','Changed user status to INACTIVE for audit.test@siwms.com','USER','admin@siwms.com',1),(4,'ACTIVATED',1,'2026-12-05 11:16:34.992898','Changed user status to ACTIVE for audit.test@siwms.com','USER','admin@siwms.com',1),(5,'ACCOUNT_UNLOCKED',1,'2026-12-05 11:18:55.020465','Unlocked user account: audit.test@siwms.com','USER','admin@siwms.com',1),(6,'CREATED',1,'2026-12-05 11:23:11.739298','Created role: AUDIT_TEST_ROLE (ID: 5)','ROLE','admin@siwms.com',1),(7,'UPDATED',1,'2026-12-05 11:24:38.807364','Updated role: AUDIT_TEST_ROLE_UPDATED (ID: 5)','ROLE','admin@siwms.com',1),(8,'DEACTIVATED',1,'2026-12-05 11:25:30.103863','Changed role status to INACTIVE for AUDIT_TEST_ROLE_UPDATED (ID: 5)','ROLE','admin@siwms.com',1),(9,'ACTIVATED',1,'2026-12-05 11:26:33.262703','Changed role status to ACTIVE for AUDIT_TEST_ROLE_UPDATED (ID: 5)','ROLE','admin@siwms.com',1),(10,'ASSIGNED',1,'2026-12-05 11:30:10.555024','Assigned 3 permissions to role: VIEWER_TEST (Role ID: 2)','ROLE_PERMISSION','admin@siwms.com',1),(11,'CREATED',NULL,'2026-12-05 11:31:56.496827','Created permission: AUDIT_TEST/CREATE (ID: 11)','PERMISSION','harshavardhanjaladhanki@gmail.com',5),(12,'LOGIN_SUCCESS',1,'2026-12-05 11:43:02.869775','User logged in successfully','AUTHENTICATION','admin@siwms.com',1),(13,'LOGIN_SUCCESS',1,'2026-12-05 11:48:41.859652','User logged in successfully','AUTHENTICATION','admin@siwms.com',1);
/*!40000 ALTER TABLE `audit_logs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `companies`
--

DROP TABLE IF EXISTS `companies`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `companies` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `company_code` varchar(50) NOT NULL,
  `company_name` varchar(150) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `status` varchar(20) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK6yrvsg7p3v2e969nfmvbo9440` (`company_code`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `companies`
--

LOCK TABLES `companies` WRITE;
/*!40000 ALTER TABLE `companies` DISABLE KEYS */;
INSERT INTO `companies` VALUES (1,'COMP001','iLogitek Business Solutions','2026-12-04 10:59:46.977624','ACTIVE','2026-12-04 10:59:46.977624'),(2,'H','123','2026-12-04 12:31:42.485362','ACTIVE','2026-12-04 12:31:42.485362');
/*!40000 ALTER TABLE `companies` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `password_reset_otps`
--

DROP TABLE IF EXISTS `password_reset_otps`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `password_reset_otps` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) NOT NULL,
  `expires_at` datetime(6) NOT NULL,
  `otp_hash` varchar(255) NOT NULL,
  `used` bit(1) NOT NULL,
  `verified_at` datetime(6) DEFAULT NULL,
  `user_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK9c75odu4o05pvbvhn2n9ia0tj` (`user_id`),
  CONSTRAINT `FK9c75odu4o05pvbvhn2n9ia0tj` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `password_reset_otps`
--

LOCK TABLES `password_reset_otps` WRITE;
/*!40000 ALTER TABLE `password_reset_otps` DISABLE KEYS */;
INSERT INTO `password_reset_otps` VALUES (1,'2026-12-04 14:56:06.640412','2026-12-04 15:01:06.639422','$2a$10$.l7l3YFZVNLbHDqhlHh88OAeI1YQUEyRxlPHuf.hKRP8VoCqCdBcq',_binary '','2026-12-04 14:56:59.913208',3);
/*!40000 ALTER TABLE `password_reset_otps` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `permissions`
--

DROP TABLE IF EXISTS `permissions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `permissions` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `action_name` varchar(50) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `module_name` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK5bj1j8x85yhu2up4798vkgjw5` (`module_name`,`action_name`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `permissions`
--

LOCK TABLES `permissions` WRITE;
/*!40000 ALTER TABLE `permissions` DISABLE KEYS */;
INSERT INTO `permissions` VALUES (1,'CREATE','Create new products','PRODUCT'),(2,'CREATE','Create a new company','COMPANY'),(3,'READ','View company details','COMPANY'),(4,'UPDATE','Update company details','COMPANY'),(5,'CREATE','Create new users','USER'),(6,'READ','View user details and user lists','USER'),(7,'UPDATE','Update, activate, deactivate and unlock users','USER'),(8,'CREATE','Create company roles','ROLE'),(9,'READ','View company roles','ROLE'),(10,'UPDATE','Update company roles','ROLE'),(11,'CREATE','Permission created for audit logging verification','AUDIT_TEST');
/*!40000 ALTER TABLE `permissions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `role_permissions`
--

DROP TABLE IF EXISTS `role_permissions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `role_permissions` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `permission_id` bigint NOT NULL,
  `role_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKt43p6aampim70fxxnkid1mibj` (`role_id`,`permission_id`),
  KEY `FKegdk29eiy7mdtefy5c7eirr6e` (`permission_id`),
  CONSTRAINT `FKegdk29eiy7mdtefy5c7eirr6e` FOREIGN KEY (`permission_id`) REFERENCES `permissions` (`id`),
  CONSTRAINT `FKn5fotdgk8d1xvo8nav9uv3muc` FOREIGN KEY (`role_id`) REFERENCES `roles` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `role_permissions`
--

LOCK TABLES `role_permissions` WRITE;
/*!40000 ALTER TABLE `role_permissions` DISABLE KEYS */;
INSERT INTO `role_permissions` VALUES (21,1,1),(22,2,1),(23,3,1),(24,4,1),(25,5,1),(26,6,1),(27,7,1),(28,8,1),(29,9,1),(30,10,1),(31,1,2),(32,5,2),(33,6,2);
/*!40000 ALTER TABLE `role_permissions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `roles`
--

DROP TABLE IF EXISTS `roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `roles` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `active` bit(1) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `role_name` varchar(100) NOT NULL,
  `company_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKcws3108ier5wt4b0df1l5ytcm` (`company_id`),
  CONSTRAINT `FKcws3108ier5wt4b0df1l5ytcm` FOREIGN KEY (`company_id`) REFERENCES `companies` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `roles`
--

LOCK TABLES `roles` WRITE;
/*!40000 ALTER TABLE `roles` DISABLE KEYS */;
INSERT INTO `roles` VALUES (1,_binary '','2026-12-04 11:01:58.296802','Company administrator jave full access','ADMIN',1),(2,_binary '','2026-12-04 13:12:50.991906','Test role without company permissions','VIEWER_TEST',1),(3,_binary '','2026-12-04 15:46:43.000000','Platform administrator with access to manage all companies and system settings','SUPER_ADMIN',NULL),(4,_binary '','2026-12-05 10:42:07.895674','Inventory manager test role','INVENTORY_MANAGER',1),(5,_binary '','2026-12-05 11:23:11.725054','Updated role for audit logging verification','AUDIT_TEST_ROLE_UPDATED',1);
/*!40000 ALTER TABLE `roles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_warehouse_access`
--

DROP TABLE IF EXISTS `user_warehouse_access`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_warehouse_access` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `assigned_at` datetime(6) NOT NULL,
  `warehouse_id` bigint NOT NULL,
  `user_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKj7lbmkgk8qsm0huiq74aoslju` (`user_id`,`warehouse_id`),
  CONSTRAINT `FKrqnfum0ybevv2039sc7j68fqb` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_warehouse_access`
--

LOCK TABLES `user_warehouse_access` WRITE;
/*!40000 ALTER TABLE `user_warehouse_access` DISABLE KEYS */;
INSERT INTO `user_warehouse_access` VALUES (1,'2026-12-04 17:29:14.203187',1,7),(5,'2026-12-05 11:13:45.684246',1,8);
/*!40000 ALTER TABLE `user_warehouse_access` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `account_locked` bit(1) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `email` varchar(150) DEFAULT NULL,
  `failed_login_attempts` int NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `last_login_at` datetime(6) DEFAULT NULL,
  `locked_until` datetime(6) DEFAULT NULL,
  `mobile` varchar(20) DEFAULT NULL,
  `password` varchar(255) NOT NULL,
  `status` varchar(20) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `company_id` bigint DEFAULT NULL,
  `role_id` bigint NOT NULL,
  `password_change_required` bit(1) NOT NULL,
  `token_version` bigint NOT NULL,
  `last_activity_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKm43qpi904hmej9n83l34kjtyx` (`company_id`,`email`),
  UNIQUE KEY `UKl2ik2dcxwta9javis4yoacko2` (`company_id`,`mobile`),
  KEY `FKp56c1712k691lhsyewcssf40f` (`role_id`),
  CONSTRAINT `FKin8gn4o1hpiwe6qe4ey7ykwq7` FOREIGN KEY (`company_id`) REFERENCES `companies` (`id`),
  CONSTRAINT `FKp56c1712k691lhsyewcssf40f` FOREIGN KEY (`role_id`) REFERENCES `roles` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,_binary '\0','2026-12-04 11:19:11.433525','admin@siwms.com',0,'Company Admin','2026-12-05 11:48:41.810106',NULL,'7896541230','$2a$10$xmDMZ7lPyQhT0ANqPjOEEOXhXjinZddrf/1esY9ottcX168Ap9Zm2','ACTIVE','2026-12-05 11:50:24.652621',1,1,_binary '\0',0,'2026-12-05 11:50:24.649695'),(2,_binary '\0','2026-12-04 13:13:57.157403','viewer.test@ilogitek.com',0,'Viewer Test User','2026-12-04 17:07:34.873136',NULL,'3210459687','$2a$10$/CDmqHerlf425HIQTCPoo.fFd5nhlwYaR/G7TY/Ce1XR0qPBb7Wrq','ACTIVE','2026-12-04 17:07:34.876257',1,2,_binary '\0',0,NULL),(3,_binary '\0','2026-12-04 14:54:06.321504','lakshmiharsha19@gmail.com',0,'Lakshmi Harsha','2026-12-04 17:16:01.259564',NULL,'7896325410','$2a$10$28kdDzTIzsl1IH4PuVtumemQy6g8cMSFhWMgBrjiE6c/oaqU8MFY.','ACTIVE','2026-12-04 17:17:32.768752',1,2,_binary '\0',1,'2026-12-04 17:17:32.759858'),(4,_binary '\0','2026-12-04 16:00:29.237792','tenanttest001@example.com',0,'Tenant Test User',NULL,NULL,'9000000001','$2a$10$nOcok5SlTJa7MA21P1Vhe.UIJHjOLuuMNEI7GRS8vtXAVRb2odk1a','ACTIVE','2026-12-04 16:00:29.237792',1,2,_binary '',0,NULL),(5,_binary '\0','2026-12-04 16:05:49.576021','harshavardhanjaladhanki@gmail.com',0,'System Super Admin','2026-12-05 11:38:57.005678',NULL,'9000000000','$2a$10$KANDu.S7RUzZOmluTccqPedLUMfeFy/cM0SNueCHFwiPJSbOSFogK','ACTIVE','2026-12-05 11:39:40.926802',NULL,3,_binary '\0',1,'2026-12-05 11:39:40.923738'),(6,_binary '\0','2026-12-04 16:36:29.553516','superadminuser001@example.com',0,'Super Admin Created User',NULL,NULL,'9000000003','$2a$10$.qGjghUNC1BZH9rcdTrjr.qTCbs6OZEOjGK.UqpCUG/C4KJ2emwHm','ACTIVE','2026-12-04 16:36:29.553516',1,2,_binary '',0,NULL),(7,_binary '\0','2026-12-04 17:29:14.153428','warehouse.test@siwms.com',0,'Warehouse Test User',NULL,NULL,'9876543210','$2a$10$vCPRs9RyW4syrrbD100Vs.bIw58raww4ImafsMd861kHPkzfQFh6u','ACTIVE','2026-12-04 17:29:14.153428',1,2,_binary '',0,NULL),(8,_binary '\0','2026-12-05 11:07:01.355046','audit.test@siwms.com',0,'Audit Test User Updated','2026-12-05 11:17:43.084094',NULL,'9876543211','$2a$10$//ykTjqqWZ1ZK0DdVFMYAuGn1eY0Toeasf/o2EtuqC0i8lPfY/wgG','ACTIVE','2026-12-05 11:18:55.032340',1,2,_binary '',0,'2026-12-05 11:17:43.084094');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'siwms_db'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-05 12:12:51
