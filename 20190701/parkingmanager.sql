/*
Navicat MySQL Data Transfer

Source Server         : LHB
Source Server Version : 50717
Source Host           : localhost:3306
Source Database       : parkingmanager

Target Server Type    : MYSQL
Target Server Version : 50717
File Encoding         : 65001

Date: 2019-05-30 19:14:31
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for park
-- ----------------------------
DROP TABLE IF EXISTS `park`;
CREATE TABLE `park` (
  `carport` varchar(255) DEFAULT NULL,
  `car_num` varchar(255) NOT NULL DEFAULT '无',
  `status` varchar(255) NOT NULL DEFAULT '空闲',
  `date` varchar(255) NOT NULL DEFAULT '无'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ----------------------------
-- Records of park
-- ----------------------------
INSERT INTO `park` VALUES ('A01', '闽C88888', '已停车',"2019-07-02 03:31:48");
INSERT INTO `park` VALUES ('A02', '无', '空闲','无');
INSERT INTO `park` VALUES ('A03', '无', '空闲','无');
INSERT INTO `park` VALUES ('A04', '无', '空闲','无');
INSERT INTO `park` VALUES ('B01', '无', '空闲','无');
INSERT INTO `park` VALUES ('B02', '无', '空闲','无');
INSERT INTO `park` VALUES ('B03', '无', '空闲','无');
INSERT INTO `park` VALUES ('B04', '无', '空闲','无');
INSERT INTO `park` VALUES ('C04', '无', '空闲','无');
INSERT INTO `park` VALUES ('C02', '无', '空闲','无');
INSERT INTO `park` VALUES ('C01', '无', '空闲','无');
INSERT INTO `park` VALUES ('C03', '闽D55555', '已停车',"2019-07-02 03:31:48");

-- ----------------------------
-- Table structure for username
-- ----------------------------
DROP TABLE IF EXISTS `username`;
CREATE TABLE `username` (
  `id` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `pwd` varchar(255) DEFAULT NULL,
  `rname` varchar(255) DEFAULT NULL,
  `tel` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ----------------------------
-- Records of username
-- ----------------------------
INSERT INTO `username` VALUES ('1559190180316', '1', '1', '1', '1');
INSERT INTO `username` VALUES ('1559214748586', '2', '2', '2', '2');
