/*
SQLyog Professional v12.09 (64 bit)
MySQL - 5.6.47 : Database - test
*********************************************************************
*/


/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`test` /*!40100 DEFAULT CHARACTER SET utf8 */;

USE `test`;

/*Table structure for table `admin` */

DROP TABLE IF EXISTS `admin`;

CREATE TABLE `admin` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `root` int(1) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

/*Data for the table `admin` */

insert  into `admin`(`id`,`name`,`password`,`root`) values (1,'admin','123',1);

/*Table structure for table `advertising` */

DROP TABLE IF EXISTS `advertising`;

CREATE TABLE `advertising` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `information` int(11) NOT NULL,
  `image` varchar(200) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;

/*Data for the table `advertising` */

insert  into `advertising`(`id`,`information`,`image`) values (1,2,'http://localhost:8080/file/wallhaven-r2758m.png'),(3,2,'http://localhost:8080/file/wallhaven-r2758m.png'),(4,2,'http://localhost:8080/file/wallhaven-r2758m.png');

/*Table structure for table `comment` */

DROP TABLE IF EXISTS `comment`;

CREATE TABLE `comment` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `comment` varchar(200) DEFAULT NULL,
  `information` int(11) DEFAULT NULL,
  `create_date` varchar(200) DEFAULT NULL,
  `create_user` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

/*Data for the table `comment` */

insert  into `comment`(`id`,`comment`,`information`,`create_date`,`create_user`) values (2,'123123',2,'2020-03-23 21:21:02','yddb');

/*Table structure for table `favorite` */

DROP TABLE IF EXISTS `favorite`;

CREATE TABLE `favorite` (
  `uid` int(11) NOT NULL,
  `iid` int(11) NOT NULL,
  PRIMARY KEY (`uid`,`iid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `favorite` */

insert  into `favorite`(`uid`,`iid`) values (3,1);

/*Table structure for table `information` */

DROP TABLE IF EXISTS `information`;

CREATE TABLE `information` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(20) NOT NULL,
  `content` varchar(9999) NOT NULL,
  `type` varchar(20) NOT NULL,
  `create_user` varchar(20) NOT NULL,
  `create_date` varchar(20) NOT NULL,
  `update_user` varchar(20) NOT NULL,
  `update_date` varchar(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

/*Data for the table `information` */

insert  into `information`(`id`,`title`,`content`,`type`,`create_user`,`create_date`,`update_user`,`update_date`) values (1,'123','<p><img src=\"http://localhost:8080/file/wallhaven-r2758m.png\" style=\"max-width:100%;\"></p>','2','admin','2020-03-18 02:38:14','admin','2020-03-18 22:58:07'),(2,'123123123','123123','2','admin','2020-03-19 10:25:41','admin','2020-03-19 10:25:41'),(3,'12311111111111111111','1111111111111111<p>11111111111111</p>','2','admin','2020-03-19 10:27:00','admin','2020-03-19 10:27:16');

/*Table structure for table `type` */

DROP TABLE IF EXISTS `type`;

CREATE TABLE `type` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

/*Data for the table `type` */

insert  into `type`(`id`,`name`) values (2,'1231231');

/*Table structure for table `user` */

DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(20) NOT NULL,
  `password` varchar(20) NOT NULL,
  `phone` varchar(11) NOT NULL,
  `sex` varchar(1) NOT NULL,
  `birthday` varchar(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8;

/*Data for the table `user` */

insert  into `user`(`id`,`name`,`password`,`phone`,`sex`,`birthday`) values (3,'yddb','yddb','1','女','2020-03-05');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
