/*
Navicat MySQL Data Transfer

Source Server         : local
Source Server Version : 50744
Source Host           : localhost:3306
Source Database       : test

Target Server Type    : MYSQL
Target Server Version : 50744
File Encoding         : 65001

Date: 2025-06-18 21:01:25
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for `stu`
-- ----------------------------
DROP TABLE IF EXISTS `stu`;
CREATE TABLE `stu` (
  `stuId` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '学生ID',
  `stuName` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `stuSex` char(1) COLLATE utf8mb4_unicode_ci DEFAULT '男' COMMENT '性别',
  `stuAge` int(11) DEFAULT NULL COMMENT '年龄',
  `stuJg` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '籍贯',
  `stuDept` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '所在系',
  PRIMARY KEY (`stuId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ----------------------------
-- Records of stu
-- ----------------------------
INSERT INTO `stu` VALUES ('1', '唐僧', '男', '20', '北京', '文科');
INSERT INTO `stu` VALUES ('2', '孙悟空', '男', '20', '北京', '理科');
INSERT INTO `stu` VALUES ('3', '猪八戒', '男', '20', '北京', '理科');
INSERT INTO `stu` VALUES ('4', '沙和尚', '男', '20', '北京', '理科');
