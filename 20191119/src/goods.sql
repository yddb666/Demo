

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for goods
-- ----------------------------
DROP TABLE IF EXISTS `goods`;
CREATE TABLE `goods` (
  `id` varchar(255) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `price` float DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of goods
-- ----------------------------
BEGIN;
INSERT INTO `goods` VALUES ('1', '2111', '线下', 1.011);
INSERT INTO `goods` VALUES ('2', '1', '线下', 1);
INSERT INTO `goods` VALUES ('25c1cc99-b3fe-45ab-ba75-08c645d4ffcc', '123123123', '线下', 123123);
INSERT INTO `goods` VALUES ('896c29e1-890c-45bb-b7ba-dab9fa48ca8f', '444', '线下', 555);
INSERT INTO `goods` VALUES ('9143b080-66a2-4569-84a2-c97f74912fd2', '2222', '线上', 123);
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
