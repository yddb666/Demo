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

 Date: 15/02/2020 20:58:22
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of admin
-- ----------------------------
BEGIN;
INSERT INTO `admin` VALUES (1, 'admin', 'admin');
INSERT INTO `admin` VALUES (2, 'root', 'root');
COMMIT;

-- ----------------------------
-- Table structure for company
-- ----------------------------
DROP TABLE IF EXISTS `company`;
CREATE TABLE `company` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  `company_scale` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `field` varchar(255) DEFAULT NULL,
  `progression_stage` varchar(255) DEFAULT NULL,
  `company_address` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of company
-- ----------------------------
BEGIN;
INSERT INTO `company` VALUES (12, '阿里巴巴', '100人', '1@qq.com', '1', '电商', '天使轮', '杭州xxx');
INSERT INTO `company` VALUES (13, '腾讯', '200人', '2@qq.com', '1', '社交', 'A轮', '深圳xxx');
INSERT INTO `company` VALUES (14, '京东', '300人', '3@qq.com', '1', '电商', '上市', '深圳xxx');
INSERT INTO `company` VALUES (15, '小米', '400人', '4@qq.com', '1', '手机', '创业初期', '北京xxx');
INSERT INTO `company` VALUES (16, '苹果', '500人', '5@qq.com', '1', '手机', 'B轮', '美国xxx');
COMMIT;

-- ----------------------------
-- Table structure for delivery
-- ----------------------------
DROP TABLE IF EXISTS `delivery`;
CREATE TABLE `delivery` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `u_id` int(11) NOT NULL,
  `c_id` int(11) NOT NULL,
  `r_id` int(11) NOT NULL,
  `v_id` int(11) NOT NULL,
  `j_id` int(11) NOT NULL,
  `status` int(11) NOT NULL DEFAULT '0',
  `date` datetime NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for file
-- ----------------------------
DROP TABLE IF EXISTS `file`;
CREATE TABLE `file` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  `url` varchar(255) DEFAULT NULL,
  `type` int(11) DEFAULT NULL,
  `u_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=63 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for information
-- ----------------------------
DROP TABLE IF EXISTS `information`;
CREATE TABLE `information` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(255) DEFAULT NULL,
  `content` varchar(255) DEFAULT NULL,
  `date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of information
-- ----------------------------
BEGIN;
INSERT INTO `information` VALUES (19, '资讯1', '资讯内容', '2020-02-13 20:35:58');
INSERT INTO `information` VALUES (20, '资讯0', '资讯0-资讯内容', '2020-02-11 20:35:58');
INSERT INTO `information` VALUES (21, '资讯2', '资讯2-资讯内容', '2020-02-12 20:35:58');
INSERT INTO `information` VALUES (22, '资讯3', '资讯3-资讯内容', '2020-02-13 20:35:58');
INSERT INTO `information` VALUES (23, '资讯4', '资讯4-资讯内容', '2020-02-14 20:35:58');
INSERT INTO `information` VALUES (24, '资讯5', '资讯5-资讯内容', '2020-02-15 20:35:58');
INSERT INTO `information` VALUES (25, '资讯6', '资讯6-资讯内容', '2020-02-16 20:35:58');
INSERT INTO `information` VALUES (26, '资讯7', '资讯7-资讯内容', '2020-02-17 20:35:58');
INSERT INTO `information` VALUES (27, '资讯8', '资讯8-资讯内容', '2020-02-18 20:35:58');
INSERT INTO `information` VALUES (28, '资讯9', '资讯9-资讯内容', '2020-02-19 20:35:58');
INSERT INTO `information` VALUES (29, '资讯10', '资讯10-资讯内容', '2020-02-20 20:35:58');
INSERT INTO `information` VALUES (30, '资讯11', '资讯11-资讯内容', '2020-02-23 20:35:58');
INSERT INTO `information` VALUES (31, '资讯12', '资讯12-资讯内容', '2020-02-23 20:35:58');
COMMIT;

-- ----------------------------
-- Table structure for job
-- ----------------------------
DROP TABLE IF EXISTS `job`;
CREATE TABLE `job` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  `dept` varchar(255) DEFAULT NULL,
  `job_nature` varchar(255) DEFAULT NULL,
  `salary_min` int(255) DEFAULT NULL,
  `salary_max` int(255) DEFAULT NULL,
  `work_address` varchar(255) DEFAULT NULL,
  `work_year` varchar(255) DEFAULT NULL,
  `education` varchar(255) DEFAULT NULL,
  `position_description` varchar(255) DEFAULT NULL,
  `position_address` varchar(255) DEFAULT NULL,
  `company_id` int(11) DEFAULT NULL,
  `create_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=52 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of job
-- ----------------------------
BEGIN;
INSERT INTO `job` VALUES (37, '全职总裁', '总裁办', '全职', 3, 4, '杭州', '10年以上', '博士', '比兼职总裁有能力就行', '杭州xxxx', 12, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (38, '兼职总裁', '总裁办', '兼职', 2, 3, '杭州', '3-5年', '本科', '比实习总裁有能力就行', '杭州xxxx', 12, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (39, '实习总裁', '总裁办', '实习', 1, 2, '杭州', '应届毕业生', '不限', '比清洁工有能力就行', '杭州xxxx', 12, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (40, '厕所清洁工', '清洁部门', '全职', 1, 2, '杭州', '10年以上', '博士', '博士洗厕所', '杭州xxxx', 12, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (41, '前台', '接待部门', '全职', 2, 3, '杭州', '3-5年', '本科', '漂亮就行', '杭州xxxx', 12, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (42, '全职总裁', '总裁办', '全职', 3, 4, '深圳', '10年以上', '博士', '比兼职总裁有能力就行', '深圳xxx', 13, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (43, '兼职总裁', '总裁办', '兼职', 2, 3, '深圳', '3-5年', '本科', '比实习总裁有能力就行', '深圳xxx', 13, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (44, '实习总裁', '总裁办', '实习', 1, 2, '深圳', '应届毕业生', '不限', '比清洁工有能力就行', '深圳xxx', 13, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (45, '厕所清洁工', '清洁部门', '全职', 1, 2, '深圳', '10年以上', '博士', '博士洗厕所', '深圳xxx', 13, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (46, '前台', '接待部门', '全职', 2, 3, '深圳', '3-5年', '本科', '漂亮就行', '深圳xxx', 13, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (47, '全职总裁', '总裁办', '全职', 3, 4, '北京', '10年以上', '博士', '比兼职总裁有能力就行', '北京xxxx', 15, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (48, '兼职总裁', '总裁办', '兼职', 2, 3, '北京', '3-5年', '本科', '比实习总裁有能力就行', '北京xxxx', 15, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (49, '实习总裁', '总裁办', '实习', 1, 2, '北京', '应届毕业生', '不限', '比清洁工有能力就行', '北京xxxx', 15, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (50, '厕所清洁工', '清洁部门', '全职', 1, 2, '北京', '10年以上', '博士', '博士洗厕所', '北京xxxx', 15, '2020-02-15 20:44:26');
INSERT INTO `job` VALUES (51, '前台', '接待部门', '全职', 2, 3, '北京', '3-5年', '本科', '漂亮就行', '北京xxxx', 15, '2020-02-15 20:44:26');
COMMIT;

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `email` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `birthday` varchar(255) DEFAULT NULL,
  `sex` varchar(255) DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of user
-- ----------------------------
BEGIN;
INSERT INTO `user` VALUES (6, '1@qq.com', '1', '马云', '1999-01-01', '男', '13538384380');
INSERT INTO `user` VALUES (7, '2@qq.com', '2', '马化腾', '1999-01-02', '男', '13538384381');
INSERT INTO `user` VALUES (8, '3@qq.com', '3', '刘强东', '1999-01-03', '男', '13538384382');
INSERT INTO `user` VALUES (9, '4@qq.com', '4', '雷军', '1999-01-04', '男', '13538384383');
INSERT INTO `user` VALUES (10, '5@qq.com', '5', '余承东', '1999-01-05', '男', '13538384384');
INSERT INTO `user` VALUES (11, '5@qq.com', '6', '董明珠', '1999-01-06', '女', '13538384385');
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
