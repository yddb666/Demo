/*
 Navicat Premium Data Transfer

 Source Server         : 9991
 Source Server Type    : MySQL
 Source Server Version : 50643
 Source Host           : 193.112.50.114:9991
 Source Schema         : demo

 Target Server Type    : MySQL
 Target Server Version : 50643
 File Encoding         : 65001

 Date: 06/07/2019 22:41:23
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for goods
-- ----------------------------
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
  `stId` int(225) NOT NULL AUTO_INCREMENT,
  `stName` varchar(255) DEFAULT NULL,
  `stSex` varchar(255) DEFAULT NULL,
  `stAge` varchar(255) DEFAULT NULL,
  `stTel` varchar(255) DEFAULT NULL,
  `stState` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`stId`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of goods
-- ----------------------------
BEGIN;
INSERT INTO `student` VALUES (1, '张三', '女', '18', '10086', '离校');
INSERT INTO `student` VALUES (3, '李四', '男', '13', '123', '离校');
INSERT INTO `student` VALUES (4, '王五', '女', '12', '1223', '在校');
INSERT INTO `student` VALUES (5, '宝强', '男', '13', '1213', '离校');
COMMIT;

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4;

-- ----------------------------
-- Records of user
-- ----------------------------
BEGIN;
INSERT INTO `user` VALUES (1, 'admin', 'admin');
INSERT INTO `user` VALUES (2, 'root', 'root');
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
