-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: myerasmusjourneydb1.mysql.database.azure.com    Database: myerasmusjourney
-- ------------------------------------------------------
-- Server version	8.4.11-azure

--
-- Table structure for table `city`
--
CREATE TABLE `city` (
  `id` bigint NOT NULL,
  `country` varchar(255) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK2lrrotyi39r6umqp6d6scyjw3` (`name`,`country`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `city_seq`
--
CREATE TABLE `city_seq` (
  `my_row_id` bigint unsigned NOT NULL AUTO_INCREMENT /*!80023 INVISIBLE */,
  `next_val` bigint DEFAULT NULL,
  PRIMARY KEY (`my_row_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `user_image`
--
CREATE TABLE `user_image` (
  `id` bigint NOT NULL,
  `content_type` varchar(255) DEFAULT NULL,
  `multimedia_file` mediumblob NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `user_image_seq`
--
CREATE TABLE `user_image_seq` (
  `my_row_id` bigint unsigned NOT NULL AUTO_INCREMENT /*!80023 INVISIBLE */,
  `next_val` bigint DEFAULT NULL,
  PRIMARY KEY (`my_row_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `user_info`
--
CREATE TABLE `user_info` (
  `id` bigint NOT NULL,
  `display_name` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `encoded_password` varchar(255) DEFAULT NULL,
  `full_name` varchar(255) DEFAULT NULL,
  `roles` json DEFAULT NULL,
  `study_location` varchar(255) DEFAULT NULL,
  `profile_image_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKgnu0k8vv6ptioedbxbfsnan9g` (`email`),
  UNIQUE KEY `UKq45h4x1kx7w909obu8y9xlw7m` (`profile_image_id`),
  CONSTRAINT `FK5bvfylfu676dmuqh6wubtft2r` FOREIGN KEY (`profile_image_id`) REFERENCES `user_image` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `user_info_seq`
--
CREATE TABLE `user_info_seq` (
  `my_row_id` bigint unsigned NOT NULL AUTO_INCREMENT /*!80023 INVISIBLE */,
  `next_val` bigint DEFAULT NULL,
  PRIMARY KEY (`my_row_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `experience`
--
CREATE TABLE `experience` (
  `id` bigint NOT NULL,
  `date` date DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `rating` float DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  `author_id` bigint DEFAULT NULL,
  `city_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK6d1hxx3625nepox3n0ds6xv6a` (`author_id`),
  KEY `FKrvygv41uag86xlyasl6pp7tce` (`city_id`),
  CONSTRAINT `FK6d1hxx3625nepox3n0ds6xv6a` FOREIGN KEY (`author_id`) REFERENCES `user_info` (`id`),
  CONSTRAINT `FKrvygv41uag86xlyasl6pp7tce` FOREIGN KEY (`city_id`) REFERENCES `city` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `experience_seq`
--
CREATE TABLE `experience_seq` (
  `my_row_id` bigint unsigned NOT NULL AUTO_INCREMENT /*!80023 INVISIBLE */,
  `next_val` bigint DEFAULT NULL,
  PRIMARY KEY (`my_row_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `experience_categories`
--
CREATE TABLE `experience_categories` (
  `my_row_id` bigint unsigned NOT NULL AUTO_INCREMENT /*!80023 INVISIBLE */,
  `experience_id` bigint NOT NULL,
  `categories` enum('Accommodation','Culture','Documentation','Gastronomy','Personal_Experience','Social_Events','Studies','Transportation') DEFAULT NULL,
  PRIMARY KEY (`my_row_id`),
  UNIQUE KEY `UKfso2elwjyytaktp3hhbbvbhnc` (`experience_id`,`categories`),
  CONSTRAINT `FKthgkwqt9mgvap7ae0yol619tc` FOREIGN KEY (`experience_id`) REFERENCES `experience` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=139 DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `experience_multimedia`
--
CREATE TABLE `experience_multimedia` (
  `id` bigint NOT NULL,
  `content_type` varchar(255) DEFAULT NULL,
  `multimedia_file` mediumblob NOT NULL,
  `experience_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKejay2l5qi4cnqg13lp0ikqj4s` (`experience_id`),
  CONSTRAINT `FKejay2l5qi4cnqg13lp0ikqj4s` FOREIGN KEY (`experience_id`) REFERENCES `experience` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `experience_multimedia_seq`
--
CREATE TABLE `experience_multimedia_seq` (
  `my_row_id` bigint unsigned NOT NULL AUTO_INCREMENT /*!80023 INVISIBLE */,
  `next_val` bigint DEFAULT NULL,
  PRIMARY KEY (`my_row_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `comment`
--
CREATE TABLE `comment` (
  `id` bigint NOT NULL,
  `date` date NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `author_id` bigint DEFAULT NULL,
  `experience_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKeag7jliq6cedubwt1yg7u2eu` (`author_id`),
  KEY `FKe0b0d3fl5uit5oc8rclydn0np` (`experience_id`),
  CONSTRAINT `FKe0b0d3fl5uit5oc8rclydn0np` FOREIGN KEY (`experience_id`) REFERENCES `experience` (`id`),
  CONSTRAINT `FKeag7jliq6cedubwt1yg7u2eu` FOREIGN KEY (`author_id`) REFERENCES `user_info` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

--
-- Table structure for table `comment_seq`
--
CREATE TABLE `comment_seq` (
  `my_row_id` bigint unsigned NOT NULL AUTO_INCREMENT /*!80023 INVISIBLE */,
  `next_val` bigint DEFAULT NULL,
  PRIMARY KEY (`my_row_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

--
-- Dumping routines for database 'myerasmusjourney'
--

-- Dump completed on 2026-12-14 20:07:24