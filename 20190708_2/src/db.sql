

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for j
-- ----------------------------
DROP TABLE IF EXISTS `j`;
CREATE TABLE `j` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `jname` varchar(255) DEFAULT NULL,
  `jpassword` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of j
-- ----------------------------
BEGIN;
INSERT INTO `j` VALUES (1, '123', '123');
COMMIT;

-- ----------------------------
-- Table structure for s
-- ----------------------------
DROP TABLE IF EXISTS `s`;
CREATE TABLE `s` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `gender` varchar(255) DEFAULT NULL,
  `birthday` varchar(255) DEFAULT NULL,
  `cellphone` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `product` varchar(255) DEFAULT NULL,
  `type1` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of s
-- ----------------------------
BEGIN;
INSERT INTO `s` VALUES (3, '12311111', '男', '123 ', '123', '123', '狮子头', '青铜会员');
INSERT INTO `s` VALUES (4, '123', '男', '123', '123', '123', '狮子头', '青铜会员');
INSERT INTO `s` VALUES (6, '1111', '男', '111', '11', '111', '狮子头', '黄金会员');
INSERT INTO `s` VALUES (8, '123', '男', '123', '123', '123', '狮子头', '钻石会员');
INSERT INTO `s` VALUES (9, '2222123123123', '女', '2222 ', '2222', '2222', '官帽', '钻石会员');
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
