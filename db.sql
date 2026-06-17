/*
SQLyog Community v13.0.1 (64 bit)
MySQL - 5.5.20-log : Database - advanced_inteligent_tourist_guid
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`advanced_inteligent_tourist_guid` /*!40100 DEFAULT CHARACTER SET latin1 */;

USE `advanced_inteligent_tourist_guid`;

/*Table structure for table `booking` */

DROP TABLE IF EXISTS `booking`;

CREATE TABLE `booking` (
  `b_id` int(11) NOT NULL AUTO_INCREMENT,
  `u_id` int(11) DEFAULT NULL,
  `r_id` int(11) DEFAULT NULL,
  `status` varchar(50) DEFAULT NULL,
  `booking_date` varchar(50) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  `no.days` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`b_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=latin1;

/*Data for the table `booking` */

insert  into `booking`(`b_id`,`u_id`,`r_id`,`status`,`booking_date`,`date`,`no.days`) values 
(1,3,2,'pending','16-01-2023','17-01-2023','2'),
(2,3,3,'pending','18-01-2023','20-01-2023','3'),
(3,11,2,'pending','2023-01-19','5-11-2003','5'),
(4,11,2,'pending','2023-01-19','5/11/24','5'),
(5,11,2,'pending','2023-01-19','5/11/24','5'),
(6,11,2,'pending','2023-01-19','5/11/24','5');

/*Table structure for table `complaint` */

DROP TABLE IF EXISTS `complaint`;

CREATE TABLE `complaint` (
  `com_id` int(11) NOT NULL AUTO_INCREMENT,
  `ul_id` int(11) DEFAULT NULL,
  `complaint` varchar(50) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  `reply` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`com_id`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=latin1;

/*Data for the table `complaint` */

insert  into `complaint`(`com_id`,`ul_id`,`complaint`,`date`,`reply`) values 
(1,2,'asdfg','20-10-2022','ok'),
(2,4,'ufkhg','2023-01-14','pending'),
(3,4,'gide','2023-01-14','pending'),
(4,4,'asdfghjkl;','2023-01-15','pending'),
(5,9,'2023-01-18','ghhu','pending'),
(6,9,'2023-01-18','ghhu','pending'),
(7,9,'als di hd','2023-01-18','pending'),
(8,9,'ghy','2023-01-18','pending'),
(9,9,'ghy','2023-01-18','pending'),
(10,9,'g','2023-01-18','pending'),
(11,11,'8bbogu','2023-01-19','pending'),
(12,11,'8bbogu','2023-01-19','pending'),
(13,11,'so so so do do do to','2023-01-19','sended');

/*Table structure for table `fecilities` */

DROP TABLE IF EXISTS `fecilities`;

CREATE TABLE `fecilities` (
  `f_id` int(11) NOT NULL AUTO_INCREMENT,
  `hosl_id` int(11) DEFAULT NULL,
  `fecility` varchar(50) DEFAULT NULL,
  `details` varchar(50) DEFAULT NULL,
  `image` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`f_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=latin1;

/*Data for the table `fecilities` */

insert  into `fecilities`(`f_id`,`hosl_id`,`fecility`,`details`,`image`) values 
(5,4,'asdfghj','tyd','Screenshot_28.png'),
(6,4,'ac room','vsdfghjkl','Screenshot_55.png');

/*Table structure for table `feedback` */

DROP TABLE IF EXISTS `feedback`;

CREATE TABLE `feedback` (
  `f_id` int(11) NOT NULL AUTO_INCREMENT,
  `ul_id` int(11) DEFAULT NULL,
  `h_id` int(11) DEFAULT NULL,
  `feedback` varchar(50) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=latin1;

/*Data for the table `feedback` */

insert  into `feedback`(`f_id`,`ul_id`,`h_id`,`feedback`,`date`) values 
(1,3,4,'good','12-10-2022'),
(2,9,2,'fdbhd','2023-01-18'),
(3,9,2,'fdbhd','2023-01-18'),
(4,9,2,'vjgucyc','2023-01-18'),
(5,9,2,'uxhjx','2023-01-18'),
(6,9,2,'bhdj','2023-01-18');

/*Table structure for table `food_and_travel` */

DROP TABLE IF EXISTS `food_and_travel`;

CREATE TABLE `food_and_travel` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `hosl_id` int(11) DEFAULT NULL,
  `food_typ` varchar(50) DEFAULT NULL,
  `no.vehicles` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

/*Data for the table `food_and_travel` */

/*Table structure for table `hospatalty` */

DROP TABLE IF EXISTS `hospatalty`;

CREATE TABLE `hospatalty` (
  `hid` int(11) NOT NULL AUTO_INCREMENT,
  `hl_id` int(11) DEFAULT NULL,
  `name` varchar(50) DEFAULT NULL,
  `place` varchar(50) DEFAULT NULL,
  `post` varchar(50) DEFAULT NULL,
  `pin` int(11) DEFAULT NULL,
  `contact` bigint(20) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `latitude` varchar(50) DEFAULT NULL,
  `longitude` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`hid`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;

/*Data for the table `hospatalty` */

insert  into `hospatalty`(`hid`,`hl_id`,`name`,`place`,`post`,`pin`,`contact`,`email`,`latitude`,`longitude`) values 
(1,2,'naijil','naijil','naijil',123,11111111111,'11111@gmail.com',NULL,NULL),
(2,4,'hos','hos1','hos2',123465,1426785470,'11111@gmail.com',NULL,NULL),
(3,5,'qqqq','qqqq','wwwww',123456,7025033753,'11111@gmail.com',NULL,NULL);

/*Table structure for table `location` */

DROP TABLE IF EXISTS `location`;

CREATE TABLE `location` (
  `location_id` int(11) NOT NULL AUTO_INCREMENT,
  `u_id` int(11) DEFAULT NULL,
  `latitude` varchar(500) DEFAULT NULL,
  `longitude` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`location_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

/*Data for the table `location` */

insert  into `location`(`location_id`,`u_id`,`latitude`,`longitude`) values 
(1,11,'11.257558333333334','75.78440833333335');

/*Table structure for table `login` */

DROP TABLE IF EXISTS `login`;

CREATE TABLE `login` (
  `login_id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) DEFAULT NULL,
  `password` varchar(50) DEFAULT NULL,
  `type` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`login_id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=latin1;

/*Data for the table `login` */

insert  into `login`(`login_id`,`username`,`password`,`type`) values 
(1,'admin','admin','admin'),
(2,'naijil','naijil','hospitality'),
(3,'u','u','user'),
(4,'hospitalty','hos','hospitality'),
(5,'h','h','hospitality'),
(11,'user','123','user');

/*Table structure for table `place` */

DROP TABLE IF EXISTS `place`;

CREATE TABLE `place` (
  `place_id` int(11) NOT NULL AUTO_INCREMENT,
  `ul_id` int(11) DEFAULT NULL,
  `name` varchar(50) DEFAULT NULL,
  `details` varchar(50) DEFAULT NULL,
  `latitude` varchar(50) DEFAULT NULL,
  `longitude` varchar(50) DEFAULT NULL,
  `image` varchar(400) DEFAULT NULL,
  PRIMARY KEY (`place_id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=latin1;

/*Data for the table `place` */

insert  into `place`(`place_id`,`ul_id`,`name`,`details`,`latitude`,`longitude`,`image`) values 
(3,3,'kannur','zxcv','15.23','24.25','Screenshot_73.png'),
(4,1,'bhrahmagiri','hills','11.12','24.33','19.png'),
(5,11,'','','','','storage_emulated_0_AppClone_Pictures_Instagram_IMG_20220129_192458_112.jpg'),
(6,11,'ydudy','telegram','jfjjdu','gg','storage_emulated_0_DCIM_Camera_IMG_20230119_120217.jpg'),
(7,11,'wo','uff','tell','tell','storage_emulated_0_DCIM_Camera_IMG_20230119_160138.jpg');

/*Table structure for table `ratinfg` */

DROP TABLE IF EXISTS `ratinfg`;

CREATE TABLE `ratinfg` (
  `r_id` int(11) NOT NULL AUTO_INCREMENT,
  `ul_id` int(11) DEFAULT NULL,
  `rating` varchar(50) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  `review` varchar(100) DEFAULT NULL,
  `p_id` int(11) DEFAULT NULL,
  `type` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`r_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=latin1;

/*Data for the table `ratinfg` */

insert  into `ratinfg`(`r_id`,`ul_id`,`rating`,`date`,`review`,`p_id`,`type`) values 
(1,9,'2.5','2023-01-18','cgh',3,'place'),
(2,9,'2.0','2023-01-18','ghh',4,'hospitality'),
(3,9,'3.5','2023-01-19','all',6,'hospitality'),
(4,9,'4.5','2023-01-19','',3,'place'),
(5,11,'5.0','2023-01-19','nice place',3,'place');

/*Table structure for table `room` */

DROP TABLE IF EXISTS `room`;

CREATE TABLE `room` (
  `room_id` int(11) NOT NULL AUTO_INCREMENT,
  `hos_id` int(11) DEFAULT NULL,
  `room_typ` varchar(50) DEFAULT NULL,
  `rate` varchar(50) DEFAULT NULL,
  `image` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`room_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `room` */

insert  into `room`(`room_id`,`hos_id`,`room_typ`,`rate`,`image`) values 
(2,4,'normal','5000','Screenshot_32.png');

/*Table structure for table `user` */

DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
  `us_id` int(11) NOT NULL AUTO_INCREMENT,
  `ul_id` int(11) DEFAULT NULL,
  `fname` varchar(50) DEFAULT NULL,
  `name` varchar(65) DEFAULT NULL,
  `place` varchar(50) DEFAULT NULL,
  `post` varchar(50) DEFAULT NULL,
  `pin` varchar(50) DEFAULT NULL,
  `contact` bigint(20) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`us_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `user` */

insert  into `user`(`us_id`,`ul_id`,`fname`,`name`,`place`,`post`,`pin`,`contact`,`email`) values 
(1,3,'qq','ee','kozhikode','kozhikode','632541',9874563210,'aa@gmail.com'),
(2,11,'hjfkfjfjg','hjjfkfkkgg','hjkfkkfkf','hjfjkffk','653476',8236478647,'flahjejd@gmail.com');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
