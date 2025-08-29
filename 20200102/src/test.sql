/*
 Navicat Premium Data Transfer

 Source Server         : loaclhost
 Source Server Type    : MySQL
 Source Server Version : 50646
 Source Host           : localhost:3306
 Source Schema         : test

 Target Server Type    : MySQL
 Target Server Version : 50646
 File Encoding         : 65001

 Date: 04/01/2020 20:10:26
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for a_u
-- ----------------------------
DROP TABLE IF EXISTS `a_u`;
CREATE TABLE `a_u` (
  `aid` int(11) NOT NULL,
  `uid` int(11) NOT NULL,
  PRIMARY KEY (`aid`,`uid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of a_u
-- ----------------------------
BEGIN;
INSERT INTO `a_u` VALUES (3, 4);
INSERT INTO `a_u` VALUES (4, 4);
INSERT INTO `a_u` VALUES (5, 4);
INSERT INTO `a_u` VALUES (6, 4);
INSERT INTO `a_u` VALUES (7, 4);
INSERT INTO `a_u` VALUES (8, 4);
INSERT INTO `a_u` VALUES (9, 4);
INSERT INTO `a_u` VALUES (23, 3);
COMMIT;

-- ----------------------------
-- Table structure for activity
-- ----------------------------
DROP TABLE IF EXISTS `activity`;
CREATE TABLE `activity` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(255) DEFAULT NULL,
  `content` varchar(255) DEFAULT NULL,
  `date` varchar(255) DEFAULT NULL,
  `num` int(11) DEFAULT NULL,
  `total` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of activity
-- ----------------------------
BEGIN;
INSERT INTO `activity` VALUES (4, '联谊', '一切为了妹子', '2019-02-03', 1, 1);
INSERT INTO `activity` VALUES (5, '联谊', '一切为了妹子', '2019-02-04', 1, 1);
INSERT INTO `activity` VALUES (6, '联谊', '一切为了妹子', '2019-02-05', 1, 10);
INSERT INTO `activity` VALUES (7, '联谊', '一切为了妹子', '2019-02-06', 1, 10);
INSERT INTO `activity` VALUES (8, '联谊', '一切为了妹子', '2019-02-07', 2, 10);
INSERT INTO `activity` VALUES (9, '联谊', '一切为了妹子', '2019-02-08', 2, 10);
INSERT INTO `activity` VALUES (10, '联谊', '一切为了妹子', '2019-02-09', 1, 10);
INSERT INTO `activity` VALUES (11, '联谊', '一切为了妹子', '2019-02-10', 1, 10);
INSERT INTO `activity` VALUES (12, '联谊', '一切为了妹子', '2019-02-11', 1, 10);
INSERT INTO `activity` VALUES (13, '联谊', '一切为了妹子', '2019-02-12', 1, 10);
INSERT INTO `activity` VALUES (14, '联谊', '一切为了妹子', '2019-02-13', 1, 10);
INSERT INTO `activity` VALUES (15, '联谊', '一切为了妹子', '2019-02-14', 1, 10);
INSERT INTO `activity` VALUES (16, '联谊', '一切为了妹子', '2019-02-15', 1, 10);
INSERT INTO `activity` VALUES (17, '联谊', '一切为了妹子', '2019-02-16', 1, 10);
INSERT INTO `activity` VALUES (18, '联谊', '一切为了妹子', '2019-02-17', 1, 10);
INSERT INTO `activity` VALUES (19, '联谊', '一切为了妹子', '2019-02-18', 1, 10);
INSERT INTO `activity` VALUES (20, '联谊', '一切为了妹子', '2019-02-19', 1, 10);
INSERT INTO `activity` VALUES (21, '1', '1', '2020-01-02', 10, 1);
INSERT INTO `activity` VALUES (22, '1', '1', '2020-01-01', 0, 1);
COMMIT;

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL,
  `admin` int(1) DEFAULT '0',
  `sex` int(1) DEFAULT NULL,
  `phone` varchar(11) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `birthday` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of user
-- ----------------------------
BEGIN;
INSERT INTO `user` VALUES (1, '123', '1', '社团部门主管', 1, 1, '1231', '1123123@qq.com', '1985-10-10');
INSERT INTO `user` VALUES (3, '2', '2', '社团部门主管', 0, 0, '1', '123@qq.com', '2020-01-15');
INSERT INTO `user` VALUES (4, '1', '1', '社团管理员', 0, 1, '1', '1', '2020-01-02');
INSERT INTO `user` VALUES (5, '11111', '11111', '新用户', 0, 1, '11111', '11111', '2020-01-02');
INSERT INTO `user` VALUES (6, '123123123', '123123123', '新用户', 0, 1, '123123123', '12312312@qq.com', '2020-01-15');
INSERT INTO `user` VALUES (7, '123123', '23123', '新用户', 0, 1, '123123', '123123123', '2020-01-11');
INSERT INTO `user` VALUES (8, '11111111', '11111111', '新用户', 0, 1, '13511111111', '111@qq.com', '2020-01-21');
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
