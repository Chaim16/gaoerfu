-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: gaoerfuet37o3mz
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `gaoerfuet37o3mz`
--

/*!40000 DROP DATABASE IF EXISTS `gaoerfuet37o3mz`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `gaoerfuet37o3mz` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `gaoerfuet37o3mz`;

--
-- Table structure for table `cansaimingdan`
--

DROP TABLE IF EXISTS `cansaimingdan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `cansaimingdan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `baomingbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报名编号',
  `saishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事名称',
  `saishifengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事封面',
  `saishishijian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事时间',
  `saishididian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事地点',
  `baomingshijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报名时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `fabushijian` datetime DEFAULT NULL COMMENT '发布时间',
  `cansaimingdan` longtext COLLATE utf8mb4_unicode_ci COMMENT '参赛名单',
  `cansaibeizhu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '参赛备注',
  `zhuyishixiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '注意事项',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='参赛名单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cansaimingdan`
--

LOCK TABLES `cansaimingdan` WRITE;
/*!40000 ALTER TABLE `cansaimingdan` DISABLE KEYS */;
INSERT INTO `cansaimingdan` VALUES (1,'2026-04-06 10:16:33','报名编号1','中老年高尔夫友谊赛','upload/cansaimingdan_中老年高尔夫友谊赛1.jpg,upload/cansaimingdan_中老年高尔夫友谊赛2.jpg,upload/cansaimingdan_中老年高尔夫友谊赛3.jpg','2026年4月8-9日','养生谷高尔夫球场','报名时间1','17','周凯','13678901234','会员等级1','2026-04-06 18:16:33','','参赛备注1','挥杆平面保持稳定，避免捞球'),(2,'2026-04-06 10:16:33','报名编号2','迷你高尔夫趣味赛','upload/cansaimingdan_迷你高尔夫趣味赛1.jpg,upload/cansaimingdan_迷你高尔夫趣味赛2.jpg,upload/cansaimingdan_迷你高尔夫趣味赛3.jpg','2026年3月26-27日','城市休闲高尔夫广场','报名时间2','18','吴芳','15178901234','会员等级2','2026-04-06 18:16:33','','参赛备注2','避免过度发力挥杆，防止杆面闭合导致右曲'),(3,'2026-04-06 10:16:33','报名编号3','新人高尔夫挑战赛','upload/cansaimingdan_新人高尔夫挑战赛1.jpg,upload/cansaimingdan_新人高尔夫挑战赛2.jpg,upload/cansaimingdan_新人高尔夫挑战赛3.jpg','2026年8月12-13日','入门级高尔夫球场','报名时间3','13','王浩','13023456789','会员等级3','2026-04-06 18:16:33','','参赛备注3','保持头部稳定，直线推送'),(4,'2026-04-06 10:16:33','报名编号4','高尔夫企业团体赛','upload/cansaimingdan_高尔夫企业团体赛1.jpg,upload/cansaimingdan_高尔夫企业团体赛2.jpg,upload/cansaimingdan_高尔夫企业团体赛3.jpg','2026年6月15-16日','商务高尔夫俱乐部','报名时间4','15','赵阳','15267890123','会员等级4','2026-04-06 18:16:33','','参赛备注4','保持干燥，汗湿及时更换防滑'),(5,'2026-04-06 10:16:33','报名编号5','女子高尔夫公开赛','upload/cansaimingdan_女子高尔夫公开赛1.jpg,upload/cansaimingdan_女子高尔夫公开赛2.jpg,upload/cansaimingdan_女子高尔夫公开赛3.jpg','2026年10月22-24日','滨海高尔夫度假村','报名时间5','14','陈曦','13890123456','会员等级5','2026-04-06 18:16:33','','参赛备注5','打开杆面，利用反弹角切球'),(6,'2026-04-06 10:16:33','报名编号6','青少年高尔夫锦标赛','upload/cansaimingdan_青少年高尔夫锦标赛1.jpg,upload/cansaimingdan_青少年高尔夫锦标赛2.jpg,upload/cansaimingdan_青少年高尔夫锦标赛3.jpg','2026年7月25-27日','青少年高尔夫训练基地','报名时间6','16','刘敏','15212345678','会员等级6','2026-04-06 18:16:33','','参赛备注6','避免高温暴晒，防止变形'),(7,'2026-04-06 10:16:33','报名编号7','城际高尔夫对抗赛','upload/cansaimingdan_城际高尔夫对抗赛1.jpg,upload/cansaimingdan_城际高尔夫对抗赛2.jpg,upload/cansaimingdan_城际高尔夫对抗赛3.jpg','2026年11月18-20日','跨城市高尔夫球场（主客场）','报名时间7','12','李娜','15187654321','会员等级7','2026-04-06 18:16:33','','参赛备注7','重心下沉，保持杆面方正'),(8,'2026-04-06 10:16:33','报名编号8','城市高尔夫联谊赛','upload/cansaimingdan_城市高尔夫联谊赛1.jpg,upload/cansaimingdan_城市高尔夫联谊赛2.jpg,upload/cansaimingdan_城市高尔夫联谊赛3.jpg','2026年9月10-11日','城郊森林高尔夫球场','报名时间8','11','张强','13812345678','会员等级8','2026-04-06 18:16:33','','参赛备注8','避免超重托运，贵重物品随身');
/*!40000 ALTER TABLE `cansaimingdan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `changdifenlei`
--

DROP TABLE IF EXISTS `changdifenlei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `changdifenlei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `changdifenlei` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '场地分类',
  PRIMARY KEY (`id`),
  UNIQUE KEY `changdifenlei` (`changdifenlei`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='场地分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `changdifenlei`
--

LOCK TABLES `changdifenlei` WRITE;
/*!40000 ALTER TABLE `changdifenlei` DISABLE KEYS */;
INSERT INTO `changdifenlei` VALUES (1,'2026-04-06 10:16:33','火山岩地貌型'),(2,'2026-04-06 10:16:33','山地森林型'),(3,'2026-04-06 10:16:33','滨海沙地型'),(4,'2026-04-06 10:16:33','平原公园型'),(5,'2026-04-06 10:16:33','湖泊湿地型'),(6,'2026-04-06 10:16:33','都市园林型'),(7,'2026-04-06 10:16:33','国际锦标赛级'),(8,'2026-04-06 10:16:33','湖滨山地型');
/*!40000 ALTER TABLE `changdifenlei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `changdiquxiao`
--

DROP TABLE IF EXISTS `changdiquxiao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `changdiquxiao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuyuebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `changdibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地编号',
  `changdimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地名称',
  `changdifenlei` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地分类',
  `changditupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '场地图片',
  `changdimianji` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地面积',
  `changdijiage` double DEFAULT NULL COMMENT '场地价格',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `kaishishijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '开始时间',
  `jieshushijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '结束时间',
  `yuyueshizhang` double DEFAULT NULL COMMENT '预约时长',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `yuyueshijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `quxiaoshijian` datetime DEFAULT NULL COMMENT '取消时间',
  `quxiaoyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '取消原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='场地取消';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `changdiquxiao`
--

LOCK TABLES `changdiquxiao` WRITE;
/*!40000 ALTER TABLE `changdiquxiao` DISABLE KEYS */;
INSERT INTO `changdiquxiao` VALUES (1,'2026-04-06 10:16:33','预约编号1','场地编号1','湖火山岩高尔夫','火山岩地貌型','upload/changdiquxiao_湖火山岩高尔夫1.jpg,upload/changdiquxiao_湖火山岩高尔夫2.jpg,upload/changdiquxiao_湖火山岩高尔夫3.jpg','1600亩',89,38,'开始时间1','结束时间1',1,89,'预约时间1','17','周凯','13678901234','会员等级1','2026-04-06 18:16:33','取消原因1','是',''),(2,'2026-04-06 10:16:33','预约编号2','场地编号2','国际高尔夫俱乐部','山地森林型','upload/changdiquxiao_国际高尔夫俱乐部1.jpg,upload/changdiquxiao_国际高尔夫俱乐部2.jpg,upload/changdiquxiao_国际高尔夫俱乐部3.jpg','1200亩',88,36,'开始时间2','结束时间2',2,88,'预约时间2','18','吴芳','15178901234','会员等级2','2026-04-06 18:16:33','取消原因2','是',''),(3,'2026-04-06 10:16:33','预约编号3','场地编号3','金湾高尔夫','滨海沙地型','upload/changdiquxiao_金湾高尔夫1.jpg,upload/changdiquxiao_金湾高尔夫2.jpg,upload/changdiquxiao_金湾高尔夫3.jpg','1000亩',156,45,'开始时间3','结束时间3',3,156,'预约时间3','13','王浩','13023456789','会员等级3','2026-04-06 18:16:33','取消原因3','是',''),(4,'2026-04-06 10:16:33','预约编号4','场地编号4','鸿华国际高尔夫','平原公园型','upload/changdiquxiao_鸿华国际高尔夫1.jpg,upload/changdiquxiao_鸿华国际高尔夫2.jpg,upload/changdiquxiao_鸿华国际高尔夫3.jpg','1100亩',92,66,'开始时间4','结束时间4',4,92,'预约时间4','15','赵阳','15267890123','会员等级4','2026-04-06 18:16:33','取消原因4','是',''),(5,'2026-04-06 10:16:33','预约编号5','场地编号5','美兰湖高尔夫','湖泊湿地型','upload/changdiquxiao_美兰湖高尔夫1.jpg,upload/changdiquxiao_美兰湖高尔夫2.jpg,upload/changdiquxiao_美兰湖高尔夫3.jpg','1300亩',127,68,'开始时间5','结束时间5',5,127,'预约时间5','14','陈曦','13890123456','会员等级5','2026-04-06 18:16:33','取消原因5','是',''),(6,'2026-04-06 10:16:33','预约编号6','场地编号6','金鸡湖高尔夫','都市园林型','upload/changdiquxiao_金鸡湖高尔夫1.jpg,upload/changdiquxiao_金鸡湖高尔夫2.jpg,upload/changdiquxiao_金鸡湖高尔夫3.jpg','850亩',178,95,'开始时间6','结束时间6',6,178,'预约时间6','16','刘敏','15212345678','会员等级6','2026-04-06 18:16:33','取消原因6','是',''),(7,'2026-04-06 10:16:33','预约编号7','场地编号7','圣山湖高尔夫球场','国际锦标赛级','upload/changdiquxiao_圣山湖高尔夫球场1.jpg,upload/changdiquxiao_圣山湖高尔夫球场2.jpg,upload/changdiquxiao_圣山湖高尔夫球场3.jpg','1800亩',111,24,'开始时间7','结束时间7',7,111,'预约时间7','12','李娜','15187654321','会员等级7','2026-04-06 18:16:33','取消原因7','是',''),(8,'2026-04-06 10:16:33','预约编号8','场地编号8','湖畔高尔夫','湖滨山地型','upload/changdiquxiao_湖畔高尔夫1.jpg,upload/changdiquxiao_湖畔高尔夫2.jpg,upload/changdiquxiao_湖畔高尔夫3.jpg','2000亩',115,37,'开始时间8','结束时间8',8,115,'预约时间8','11','张强','13812345678','会员等级8','2026-04-06 18:16:33','取消原因8','是','');
/*!40000 ALTER TABLE `changdiquxiao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `changdituikuan`
--

DROP TABLE IF EXISTS `changdituikuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `changdituikuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuyuebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `changdibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地编号',
  `changdimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地名称',
  `changdifenlei` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地分类',
  `changditupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '场地图片',
  `changdimianji` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地面积',
  `changdijiage` double DEFAULT NULL COMMENT '场地价格',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `kaishishijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '开始时间',
  `jieshushijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '结束时间',
  `yuyueshizhang` double DEFAULT NULL COMMENT '预约时长',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `yuyueshijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `tuikuanshijian` datetime DEFAULT NULL COMMENT '退款时间',
  `tuikuanyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '退款原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='场地退款';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `changdituikuan`
--

LOCK TABLES `changdituikuan` WRITE;
/*!40000 ALTER TABLE `changdituikuan` DISABLE KEYS */;
INSERT INTO `changdituikuan` VALUES (1,'2026-04-06 10:16:33','预约编号1','场地编号1','湖火山岩高尔夫','火山岩地貌型','upload/changdituikuan_湖火山岩高尔夫1.jpg,upload/changdituikuan_湖火山岩高尔夫2.jpg,upload/changdituikuan_湖火山岩高尔夫3.jpg','1600亩',89,38,'开始时间1','结束时间1',1,89,'预约时间1','17','周凯','13678901234','会员等级1','2026-04-06 18:16:33','退款原因1','是',''),(2,'2026-04-06 10:16:33','预约编号2','场地编号2','国际高尔夫俱乐部','山地森林型','upload/changdituikuan_国际高尔夫俱乐部1.jpg,upload/changdituikuan_国际高尔夫俱乐部2.jpg,upload/changdituikuan_国际高尔夫俱乐部3.jpg','1200亩',88,36,'开始时间2','结束时间2',2,88,'预约时间2','18','吴芳','15178901234','会员等级2','2026-04-06 18:16:33','退款原因2','是',''),(3,'2026-04-06 10:16:33','预约编号3','场地编号3','金湾高尔夫','滨海沙地型','upload/changdituikuan_金湾高尔夫1.jpg,upload/changdituikuan_金湾高尔夫2.jpg,upload/changdituikuan_金湾高尔夫3.jpg','1000亩',156,45,'开始时间3','结束时间3',3,156,'预约时间3','13','王浩','13023456789','会员等级3','2026-04-06 18:16:33','退款原因3','是',''),(4,'2026-04-06 10:16:33','预约编号4','场地编号4','鸿华国际高尔夫','平原公园型','upload/changdituikuan_鸿华国际高尔夫1.jpg,upload/changdituikuan_鸿华国际高尔夫2.jpg,upload/changdituikuan_鸿华国际高尔夫3.jpg','1100亩',92,66,'开始时间4','结束时间4',4,92,'预约时间4','15','赵阳','15267890123','会员等级4','2026-04-06 18:16:33','退款原因4','是',''),(5,'2026-04-06 10:16:33','预约编号5','场地编号5','美兰湖高尔夫','湖泊湿地型','upload/changdituikuan_美兰湖高尔夫1.jpg,upload/changdituikuan_美兰湖高尔夫2.jpg,upload/changdituikuan_美兰湖高尔夫3.jpg','1300亩',127,68,'开始时间5','结束时间5',5,127,'预约时间5','14','陈曦','13890123456','会员等级5','2026-04-06 18:16:33','退款原因5','是',''),(6,'2026-04-06 10:16:33','预约编号6','场地编号6','金鸡湖高尔夫','都市园林型','upload/changdituikuan_金鸡湖高尔夫1.jpg,upload/changdituikuan_金鸡湖高尔夫2.jpg,upload/changdituikuan_金鸡湖高尔夫3.jpg','850亩',178,95,'开始时间6','结束时间6',6,178,'预约时间6','16','刘敏','15212345678','会员等级6','2026-04-06 18:16:33','退款原因6','是',''),(7,'2026-04-06 10:16:33','预约编号7','场地编号7','圣山湖高尔夫球场','国际锦标赛级','upload/changdituikuan_圣山湖高尔夫球场1.jpg,upload/changdituikuan_圣山湖高尔夫球场2.jpg,upload/changdituikuan_圣山湖高尔夫球场3.jpg','1800亩',111,24,'开始时间7','结束时间7',7,111,'预约时间7','12','李娜','15187654321','会员等级7','2026-04-06 18:16:33','退款原因7','是',''),(8,'2026-04-06 10:16:33','预约编号8','场地编号8','湖畔高尔夫','湖滨山地型','upload/changdituikuan_湖畔高尔夫1.jpg,upload/changdituikuan_湖畔高尔夫2.jpg,upload/changdituikuan_湖畔高尔夫3.jpg','2000亩',115,37,'开始时间8','结束时间8',8,115,'预约时间8','11','张强','13812345678','会员等级8','2026-04-06 18:16:33','退款原因8','是','');
/*!40000 ALTER TABLE `changdituikuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `changdixinxi`
--

DROP TABLE IF EXISTS `changdixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `changdixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `changdibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地编号',
  `changdimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地名称',
  `changdifenlei` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地分类',
  `changditupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '场地图片',
  `changdimianji` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地面积',
  `changdijiage` double DEFAULT NULL COMMENT '场地价格',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `changdishipin` longtext COLLATE utf8mb4_unicode_ci COMMENT '场地视频',
  `changdizhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地状态',
  `changdixiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '场地详情',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `totalscore` double DEFAULT '0' COMMENT '评分',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  UNIQUE KEY `changdibianhao` (`changdibianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='场地信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `changdixinxi`
--

LOCK TABLES `changdixinxi` WRITE;
/*!40000 ALTER TABLE `changdixinxi` DISABLE KEYS */;
INSERT INTO `changdixinxi` VALUES (1,'2026-04-06 10:16:33','1111111111','湖火山岩高尔夫','火山岩地貌型','upload/changdixinxi_湖火山岩高尔夫1.jpg,upload/changdixinxi_湖火山岩高尔夫2.jpg,upload/changdixinxi_湖火山岩高尔夫3.jpg','1600亩',89,38,'','占用','以火山岩地貌为特色，球道粗犷野性，风格独特，挑战极强',0,0,1),(2,'2026-04-06 10:16:33','2222222222','国际高尔夫俱乐部','山地森林型','upload/changdixinxi_国际高尔夫俱乐部1.jpg,upload/changdixinxi_国际高尔夫俱乐部2.jpg,upload/changdixinxi_国际高尔夫俱乐部3.jpg','1200亩',88,36,'','占用','依山而建，球道起伏多变，难度适中，适合中高水平球友，周边生态环境优越',0,0,2),(3,'2026-04-06 10:16:33','3333333333','金湾高尔夫','滨海沙地型','upload/changdixinxi_金湾高尔夫1.jpg,upload/changdixinxi_金湾高尔夫2.jpg,upload/changdixinxi_金湾高尔夫3.jpg','1000亩',156,45,'','占用','临海而建，海风影响较大，球道开阔，兼具休闲性与竞技性',0,0,3),(4,'2026-04-06 10:16:33','4444444444','鸿华国际高尔夫','平原公园型','upload/changdixinxi_鸿华国际高尔夫1.jpg,upload/changdixinxi_鸿华国际高尔夫2.jpg,upload/changdixinxi_鸿华国际高尔夫3.jpg','1100亩',92,66,'','占用','地处京城近郊，地势平坦，草坪优质，适合日常练习与家庭休闲',0,0,4),(5,'2026-04-06 10:16:33','5555555555','美兰湖高尔夫','湖泊湿地型','upload/changdixinxi_美兰湖高尔夫1.jpg,upload/changdixinxi_美兰湖高尔夫2.jpg,upload/changdixinxi_美兰湖高尔夫3.jpg','1300亩',127,68,'','占用','以大面积湖泊与湿地为特色，球道临水而建，风景优美，难度适中',0,0,5),(6,'2026-04-06 10:16:33','6666666666','金鸡湖高尔夫','都市园林型','upload/changdixinxi_金鸡湖高尔夫1.jpg,upload/changdixinxi_金鸡湖高尔夫2.jpg,upload/changdixinxi_金鸡湖高尔夫3.jpg','850亩',178,95,'','占用','融合江南园林景观，球道精致小巧，环境优雅，适合休闲轻运动',0,0,6),(7,'2026-04-06 10:16:33','7777777777','圣山湖高尔夫球场','国际锦标赛级','upload/changdixinxi_圣山湖高尔夫球场1.jpg,upload/changdixinxi_圣山湖高尔夫球场2.jpg,upload/changdixinxi_圣山湖高尔夫球场3.jpg','1800亩',111,24,'','占用','18洞国际标准球场，配备高端会所、练习场、酒店及餐饮配套，承办过多项国际职业赛事',0,0,7),(8,'2026-04-06 10:16:33','8888888888','湖畔高尔夫','湖滨山地型','upload/changdixinxi_湖畔高尔夫1.jpg,upload/changdixinxi_湖畔高尔夫2.jpg,upload/changdixinxi_湖畔高尔夫3.jpg','2000亩',115,37,'','占用','坐拥湖景与山景，气候宜人，视野开阔，被誉为亚洲十佳高尔夫球场',0,0,8);
/*!40000 ALTER TABLE `changdixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `changdiyuyue`
--

DROP TABLE IF EXISTS `changdiyuyue`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `changdiyuyue` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuyuebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `changdibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地编号',
  `changdimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地名称',
  `changdifenlei` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地分类',
  `changditupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '场地图片',
  `changdimianji` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '场地面积',
  `changdijiage` double DEFAULT NULL COMMENT '场地价格',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `kaishishijian` datetime DEFAULT NULL COMMENT '开始时间',
  `jieshushijian` datetime DEFAULT NULL COMMENT '结束时间',
  `yuyueshizhang` double DEFAULT NULL COMMENT '预约时长',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `yuyueshijian` datetime DEFAULT NULL COMMENT '预约时间',
  `yuyuebeizhu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约备注',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `ispay` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yuyuebianhao` (`yuyuebianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='场地预约';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `changdiyuyue`
--

LOCK TABLES `changdiyuyue` WRITE;
/*!40000 ALTER TABLE `changdiyuyue` DISABLE KEYS */;
INSERT INTO `changdiyuyue` VALUES (1,'2026-04-06 10:16:33','1111111111','场地编号1','湖火山岩高尔夫','火山岩地貌型','upload/changdiyuyue_湖火山岩高尔夫1.jpg,upload/changdiyuyue_湖火山岩高尔夫2.jpg,upload/changdiyuyue_湖火山岩高尔夫3.jpg','1600亩',89,38,'2026-04-06 18:16:33','2026-04-06 18:16:33',1,89,'2026-04-06 18:16:33','预约备注1','17','周凯','13678901234','会员等级1','已支付'),(2,'2026-04-06 10:16:33','2222222222','场地编号2','国际高尔夫俱乐部','山地森林型','upload/changdiyuyue_国际高尔夫俱乐部1.jpg,upload/changdiyuyue_国际高尔夫俱乐部2.jpg,upload/changdiyuyue_国际高尔夫俱乐部3.jpg','1200亩',88,36,'2026-04-06 18:16:33','2026-04-06 18:16:33',2,88,'2026-04-06 18:16:33','预约备注2','18','吴芳','15178901234','会员等级2','已支付'),(3,'2026-04-06 10:16:33','3333333333','场地编号3','金湾高尔夫','滨海沙地型','upload/changdiyuyue_金湾高尔夫1.jpg,upload/changdiyuyue_金湾高尔夫2.jpg,upload/changdiyuyue_金湾高尔夫3.jpg','1000亩',156,45,'2026-04-06 18:16:33','2026-04-06 18:16:33',3,156,'2026-04-06 18:16:33','预约备注3','13','王浩','13023456789','会员等级3','已支付'),(4,'2026-04-06 10:16:33','4444444444','场地编号4','鸿华国际高尔夫','平原公园型','upload/changdiyuyue_鸿华国际高尔夫1.jpg,upload/changdiyuyue_鸿华国际高尔夫2.jpg,upload/changdiyuyue_鸿华国际高尔夫3.jpg','1100亩',92,66,'2026-04-06 18:16:33','2026-04-06 18:16:33',4,92,'2026-04-06 18:16:33','预约备注4','15','赵阳','15267890123','会员等级4','已支付'),(5,'2026-04-06 10:16:33','5555555555','场地编号5','美兰湖高尔夫','湖泊湿地型','upload/changdiyuyue_美兰湖高尔夫1.jpg,upload/changdiyuyue_美兰湖高尔夫2.jpg,upload/changdiyuyue_美兰湖高尔夫3.jpg','1300亩',127,68,'2026-04-06 18:16:33','2026-04-06 18:16:33',5,127,'2026-04-06 18:16:33','预约备注5','14','陈曦','13890123456','会员等级5','已支付'),(6,'2026-04-06 10:16:33','6666666666','场地编号6','金鸡湖高尔夫','都市园林型','upload/changdiyuyue_金鸡湖高尔夫1.jpg,upload/changdiyuyue_金鸡湖高尔夫2.jpg,upload/changdiyuyue_金鸡湖高尔夫3.jpg','850亩',178,95,'2026-04-06 18:16:33','2026-04-06 18:16:33',6,178,'2026-04-06 18:16:33','预约备注6','16','刘敏','15212345678','会员等级6','已支付'),(7,'2026-04-06 10:16:33','7777777777','场地编号7','圣山湖高尔夫球场','国际锦标赛级','upload/changdiyuyue_圣山湖高尔夫球场1.jpg,upload/changdiyuyue_圣山湖高尔夫球场2.jpg,upload/changdiyuyue_圣山湖高尔夫球场3.jpg','1800亩',111,24,'2026-04-06 18:16:33','2026-04-06 18:16:33',7,111,'2026-04-06 18:16:33','预约备注7','12','李娜','15187654321','会员等级7','已支付'),(8,'2026-04-06 10:16:33','8888888888','场地编号8','湖畔高尔夫','湖滨山地型','upload/changdiyuyue_湖畔高尔夫1.jpg,upload/changdiyuyue_湖畔高尔夫2.jpg,upload/changdiyuyue_湖畔高尔夫3.jpg','2000亩',115,37,'2026-04-06 18:16:33','2026-04-06 18:16:33',8,115,'2026-04-06 18:16:33','预约备注8','11','张强','13812345678','会员等级8','已支付');
/*!40000 ALTER TABLE `changdiyuyue` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  `type` int(11) DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL,1),(2,'picture2','upload/picture2.jpg',NULL,1),(3,'picture3','upload/picture3.jpg',NULL,1),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3),(26,'fLoginBackgroundImg','',NULL,3),(27,'fRegisterBackgroudImg','',NULL,3),(28,'fTopLogo','',NULL,3),(29,'appLoginBackgroundImg','',NULL,3),(30,'appRegisterBackgroudImg','',NULL,3),(31,'appLoginLogo','',NULL,3),(32,'appRegLogo','',NULL,3);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `diaobanshenqing`
--

DROP TABLE IF EXISTS `diaobanshenqing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `diaobanshenqing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jiaoliangonghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练工号',
  `jiaolianxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练姓名',
  `riqi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '原日期',
  `paibanshijianduan` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '排班时间段',
  `shenqingshijian` datetime DEFAULT NULL COMMENT '申请时间',
  `diaobanriqi` date DEFAULT NULL COMMENT '调班日期',
  `diaobanyuyue` longtext COLLATE utf8mb4_unicode_ci COMMENT '调班预约',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='调班申请';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `diaobanshenqing`
--

LOCK TABLES `diaobanshenqing` WRITE;
/*!40000 ALTER TABLE `diaobanshenqing` DISABLE KEYS */;
INSERT INTO `diaobanshenqing` VALUES (1,'2026-04-06 10:16:33','24','林文','原日期1','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00','2026-04-06 18:16:33','2026-04-06','调班预约1','是',''),(2,'2026-04-06 10:16:33','27','高欣','原日期2','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00','2026-04-06 18:16:33','2026-04-06','调班预约2','是',''),(3,'2026-04-06 10:16:33','26','马子轩','原日期3','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00','2026-04-06 18:16:33','2026-04-06','调班预约3','是',''),(4,'2026-04-06 10:16:33','22','陈然','原日期4','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00','2026-04-06 18:16:33','2026-04-06','调班预约4','是',''),(5,'2026-04-06 10:16:33','28','周宇恒','原日期5','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00','2026-04-06 18:16:33','2026-04-06','调班预约5','是',''),(6,'2026-04-06 10:16:33','21','梁行高','原日期6','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00','2026-04-06 18:16:33','2026-04-06','调班预约6','是',''),(7,'2026-04-06 10:16:33','23','赵思雨','原日期7','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00','2026-04-06 18:16:33','2026-04-06','调班预约7','是',''),(8,'2026-04-06 10:16:33','25','徐行达','原日期8','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00','2026-04-06 18:16:33','2026-04-06','调班预约8','是','');
/*!40000 ALTER TABLE `diaobanshenqing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discusschangdixinxi`
--

DROP TABLE IF EXISTS `discusschangdixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discusschangdixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `score` double DEFAULT NULL COMMENT '评分',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='场地信息评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discusschangdixinxi`
--

LOCK TABLES `discusschangdixinxi` WRITE;
/*!40000 ALTER TABLE `discusschangdixinxi` DISABLE KEYS */;
/*!40000 ALTER TABLE `discusschangdixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discusskechengxinxi`
--

DROP TABLE IF EXISTS `discusskechengxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discusskechengxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `score` double DEFAULT NULL COMMENT '评分',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程信息评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discusskechengxinxi`
--

LOCK TABLES `discusskechengxinxi` WRITE;
/*!40000 ALTER TABLE `discusskechengxinxi` DISABLE KEYS */;
/*!40000 ALTER TABLE `discusskechengxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discusssaishixinxi`
--

DROP TABLE IF EXISTS `discusssaishixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discusssaishixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `score` double DEFAULT NULL COMMENT '评分',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='赛事信息评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discusssaishixinxi`
--

LOCK TABLES `discusssaishixinxi` WRITE;
/*!40000 ALTER TABLE `discusssaishixinxi` DISABLE KEYS */;
/*!40000 ALTER TABLE `discusssaishixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discusszhuangbeixinxi`
--

DROP TABLE IF EXISTS `discusszhuangbeixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discusszhuangbeixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `score` double DEFAULT NULL COMMENT '评分',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='装备信息评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discusszhuangbeixinxi`
--

LOCK TABLES `discusszhuangbeixinxi` WRITE;
/*!40000 ALTER TABLE `discusszhuangbeixinxi` DISABLE KEYS */;
/*!40000 ALTER TABLE `discusszhuangbeixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `huiyuandengjitixi`
--

DROP TABLE IF EXISTS `huiyuandengjitixi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `huiyuandengjitixi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `jifenguize` longtext COLLATE utf8mb4_unicode_ci COMMENT '积分规则',
  `youhuizhengce` longtext COLLATE utf8mb4_unicode_ci COMMENT '优惠政策',
  `huiyuanxiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '会员详情',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='会员等级体系';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `huiyuandengjitixi`
--

LOCK TABLES `huiyuandengjitixi` WRITE;
/*!40000 ALTER TABLE `huiyuandengjitixi` DISABLE KEYS */;
INSERT INTO `huiyuandengjitixi` VALUES (1,'2026-04-06 10:16:33','青铜会员','upload/huiyuandengjitixi_高尔夫下场实战课1.jpg,upload/huiyuandengjitixi_高尔夫下场实战课2.jpg,upload/huiyuandengjitixi_高尔夫下场实战课3.jpg','积分规则1','优惠政策1','会员详情1',1),(2,'2026-04-06 10:16:33','青铜会员','upload/huiyuandengjitixi_高尔夫比赛技巧课1.jpg,upload/huiyuandengjitixi_高尔夫比赛技巧课2.jpg,upload/huiyuandengjitixi_高尔夫比赛技巧课3.jpg','积分规则2','优惠政策2','会员详情2',2),(3,'2026-04-06 10:16:33','青铜会员','upload/huiyuandengjitixi_高尔夫一对一私教课1.jpg,upload/huiyuandengjitixi_高尔夫一对一私教课2.jpg,upload/huiyuandengjitixi_高尔夫一对一私教课3.jpg','积分规则3','优惠政策3','会员详情3',3),(4,'2026-04-06 10:16:33','青铜会员','upload/huiyuandengjitixi_高尔夫体能专项课1.jpg,upload/huiyuandengjitixi_高尔夫体能专项课2.jpg,upload/huiyuandengjitixi_高尔夫体能专项课3.jpg','积分规则4','优惠政策4','会员详情4',4),(5,'2026-04-06 10:16:33','青铜会员','upload/huiyuandengjitixi_高尔夫零基础入门课1.jpg,upload/huiyuandengjitixi_高尔夫零基础入门课2.jpg,upload/huiyuandengjitixi_高尔夫零基础入门课3.jpg','积分规则5','优惠政策5','会员详情5',5),(6,'2026-04-06 10:16:33','青铜会员','upload/huiyuandengjitixi_高尔夫规则礼仪课1.jpg,upload/huiyuandengjitixi_高尔夫规则礼仪课2.jpg,upload/huiyuandengjitixi_高尔夫规则礼仪课3.jpg','积分规则6','优惠政策6','会员详情6',6),(7,'2026-04-06 10:16:33','青铜会员','upload/huiyuandengjitixi_高尔夫短杆精准课1.jpg,upload/huiyuandengjitixi_高尔夫短杆精准课2.jpg,upload/huiyuandengjitixi_高尔夫短杆精准课3.jpg','积分规则7','优惠政策7','会员详情7',7),(8,'2026-04-06 10:16:33','青铜会员','upload/huiyuandengjitixi_高尔夫青少年启蒙课1.jpg,upload/huiyuandengjitixi_高尔夫青少年启蒙课2.jpg,upload/huiyuandengjitixi_高尔夫青少年启蒙课3.jpg','积分规则8','优惠政策8','会员详情8',8);
/*!40000 ALTER TABLE `huiyuandengjitixi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiaolian`
--

DROP TABLE IF EXISTS `jiaolian`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiaolian` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jiaoliangonghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '教练工号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `jiaolianxingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '教练姓名',
  `xingbie` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `nianling` int(11) DEFAULT NULL COMMENT '年龄',
  `shengao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '身高/cm',
  `tizhong` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '体重/kg',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `rongyuzhengshu` longtext COLLATE utf8mb4_unicode_ci COMMENT '荣誉证书',
  `jiaoxueanli` longtext COLLATE utf8mb4_unicode_ci COMMENT '教学案例',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `jiaoliangonghao` (`jiaoliangonghao`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教练';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiaolian`
--

LOCK TABLES `jiaolian` WRITE;
/*!40000 ALTER TABLE `jiaolian` DISABLE KEYS */;
INSERT INTO `jiaolian` VALUES (21,'2026-04-06 10:16:33','24','123456','林文','男',39,'172','51','upload/jiaolian_touxiang1.jpg','','教学案例1','是',''),(22,'2026-04-06 10:16:33','27','123456','高欣','女',26,'155','42','upload/jiaolian_touxiang2.jpg','','教学案例2','是',''),(23,'2026-04-06 10:16:33','26','123456','马子轩','女',33,'160','58','upload/jiaolian_touxiang3.jpg','','教学案例3','是',''),(24,'2026-04-06 10:16:33','22','123456','陈然','男',45,'180','45','upload/jiaolian_touxiang4.jpg','','教学案例4','是',''),(25,'2026-04-06 10:16:33','28','123456','周宇恒','男',29,'170','68','upload/jiaolian_touxiang5.jpg','','教学案例5','是',''),(26,'2026-04-06 10:16:33','21','123456','梁行高','男',28,'165','48','upload/jiaolian_touxiang6.jpg','','教学案例6','是',''),(27,'2026-04-06 10:16:33','23','123456','赵思雨','女',34,'153','65','upload/jiaolian_touxiang7.jpg','','教学案例7','是',''),(28,'2026-04-06 10:16:33','25','123456','徐行达','男',38,'168','40','upload/jiaolian_touxiang8.jpg','','教学案例8','是','');
/*!40000 ALTER TABLE `jiaolian` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kechengleixing`
--

DROP TABLE IF EXISTS `kechengleixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kechengleixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `kechengleixing` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `kechengleixing` (`kechengleixing`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kechengleixing`
--

LOCK TABLES `kechengleixing` WRITE;
/*!40000 ALTER TABLE `kechengleixing` DISABLE KEYS */;
INSERT INTO `kechengleixing` VALUES (1,'2026-04-06 10:16:33','实战应用课'),(2,'2026-04-06 10:16:33','竞技提升课'),(3,'2026-04-06 10:16:33','定制教学'),(4,'2026-04-06 10:16:33','体能配套课'),(5,'2026-04-06 10:16:33','启蒙课程'),(6,'2026-04-06 10:16:33','理论课程'),(7,'2026-04-06 10:16:33','专项技术课'),(8,'2026-04-06 10:16:33','青少课程');
/*!40000 ALTER TABLE `kechengleixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kechengquxiao`
--

DROP TABLE IF EXISTS `kechengquxiao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kechengquxiao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuyuebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `kechengbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '课程编号',
  `jiaoliangonghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练工号',
  `jiaolianxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练姓名',
  `kechengmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程名称',
  `kechengleixing` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程类型',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `shangkeshiduan` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '上课时段',
  `shiyongrenqun` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用人群',
  `kechengjiage` double DEFAULT NULL COMMENT '课程价格',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `shengyuminge` int(11) DEFAULT NULL COMMENT '报名人数',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `quxiaoshijian` datetime DEFAULT NULL COMMENT '取消时间',
  `quxiaoyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '取消原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程取消';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kechengquxiao`
--

LOCK TABLES `kechengquxiao` WRITE;
/*!40000 ALTER TABLE `kechengquxiao` DISABLE KEYS */;
INSERT INTO `kechengquxiao` VALUES (1,'2026-04-06 10:16:33','预约编号1','课程编号1','24','林文','高尔夫下场实战课','实战应用课','upload/kechengquxiao_高尔夫下场实战课1.jpg,upload/kechengquxiao_高尔夫下场实战课2.jpg,upload/kechengquxiao_高尔夫下场实战课3.jpg','平日全天','掌握基础技术者',89,38,38,89,'17','周凯','13678901234','会员等级1','2026-04-06 18:16:33','取消原因1','是',''),(2,'2026-04-06 10:16:33','预约编号2','课程编号2','27','高欣','高尔夫比赛技巧课','竞技提升课','upload/kechengquxiao_高尔夫比赛技巧课1.jpg,upload/kechengquxiao_高尔夫比赛技巧课2.jpg,upload/kechengquxiao_高尔夫比赛技巧课3.jpg','周末下午','进阶/参赛球友',88,36,36,88,'18','吴芳','15178901234','会员等级2','2026-04-06 18:16:33','取消原因2','是',''),(3,'2026-04-06 10:16:33','预约编号3','课程编号3','26','马子轩','高尔夫一对一私教课','定制教学','upload/kechengquxiao_高尔夫一对一私教课1.jpg,upload/kechengquxiao_高尔夫一对一私教课2.jpg,upload/kechengquxiao_高尔夫一对一私教课3.jpg','预约制','所有水平学员',156,45,45,156,'13','王浩','13023456789','会员等级3','2026-04-06 18:16:33','取消原因3','是',''),(4,'2026-04-06 10:16:33','预约编号4','课程编号4','22','陈然','高尔夫体能专项课','体能配套课','upload/kechengquxiao_高尔夫体能专项课1.jpg,upload/kechengquxiao_高尔夫体能专项课2.jpg,upload/kechengquxiao_高尔夫体能专项课3.jpg','周中晚上','所有阶段球友',92,66,66,92,'15','赵阳','15267890123','会员等级4','2026-04-06 18:16:33','取消原因4','是',''),(5,'2026-04-06 10:16:33','预约编号5','课程编号5','28','周宇恒','高尔夫零基础入门课','启蒙课程','upload/kechengquxiao_高尔夫零基础入门课1.jpg,upload/kechengquxiao_高尔夫零基础入门课2.jpg,upload/kechengquxiao_高尔夫零基础入门课3.jpg','周末上午','零基础小白',127,68,68,127,'14','陈曦','13890123456','会员等级5','2026-04-06 18:16:33','取消原因5','是',''),(6,'2026-04-06 10:16:33','预约编号6','课程编号6','21','梁行高','高尔夫规则礼仪课','理论课程','upload/kechengquxiao_高尔夫规则礼仪课1.jpg,upload/kechengquxiao_高尔夫规则礼仪课2.jpg,upload/kechengquxiao_高尔夫规则礼仪课3.jpg','线上晚间','所有爱好者',178,95,95,178,'16','刘敏','15212345678','会员等级6','2026-04-06 18:16:33','取消原因6','是',''),(7,'2026-04-06 10:16:33','预约编号7','课程编号7','23','赵思雨','高尔夫短杆精准课','专项技术课','upload/kechengquxiao_高尔夫短杆精准课1.jpg,upload/kechengquxiao_高尔夫短杆精准课2.jpg,upload/kechengquxiao_高尔夫短杆精准课3.jpg','周中晚上','进阶球友',111,24,24,111,'12','李娜','15187654321','会员等级7','2026-04-06 18:16:33','取消原因7','是',''),(8,'2026-04-06 10:16:33','预约编号8','课程编号8','25','徐行达','高尔夫青少年启蒙课','青少课程','upload/kechengquxiao_高尔夫青少年启蒙课1.jpg,upload/kechengquxiao_高尔夫青少年启蒙课2.jpg,upload/kechengquxiao_高尔夫青少年启蒙课3.jpg','周末全天','6-16岁青少年',115,37,37,115,'11','张强','13812345678','会员等级8','2026-04-06 18:16:33','取消原因8','是','');
/*!40000 ALTER TABLE `kechengquxiao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kechengtuikuan`
--

DROP TABLE IF EXISTS `kechengtuikuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kechengtuikuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuyuebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `kechengbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '课程编号',
  `jiaoliangonghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练工号',
  `jiaolianxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练姓名',
  `kechengmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程名称',
  `kechengleixing` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程类型',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `shangkeshiduan` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '上课时段',
  `shiyongrenqun` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用人群',
  `kechengjiage` double DEFAULT NULL COMMENT '课程价格',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `shengyuminge` int(11) DEFAULT NULL COMMENT '报名人数',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `tuikuanshijian` datetime DEFAULT NULL COMMENT '退款时间',
  `tuikuanyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '退款原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程退款';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kechengtuikuan`
--

LOCK TABLES `kechengtuikuan` WRITE;
/*!40000 ALTER TABLE `kechengtuikuan` DISABLE KEYS */;
INSERT INTO `kechengtuikuan` VALUES (1,'2026-04-06 10:16:33','预约编号1','课程编号1','24','林文','高尔夫下场实战课','实战应用课','upload/kechengtuikuan_高尔夫下场实战课1.jpg,upload/kechengtuikuan_高尔夫下场实战课2.jpg,upload/kechengtuikuan_高尔夫下场实战课3.jpg','平日全天','掌握基础技术者',89,38,38,89,'17','周凯','13678901234','会员等级1','2026-04-06 18:16:33','退款原因1','是',''),(2,'2026-04-06 10:16:33','预约编号2','课程编号2','27','高欣','高尔夫比赛技巧课','竞技提升课','upload/kechengtuikuan_高尔夫比赛技巧课1.jpg,upload/kechengtuikuan_高尔夫比赛技巧课2.jpg,upload/kechengtuikuan_高尔夫比赛技巧课3.jpg','周末下午','进阶/参赛球友',88,36,36,88,'18','吴芳','15178901234','会员等级2','2026-04-06 18:16:33','退款原因2','是',''),(3,'2026-04-06 10:16:33','预约编号3','课程编号3','26','马子轩','高尔夫一对一私教课','定制教学','upload/kechengtuikuan_高尔夫一对一私教课1.jpg,upload/kechengtuikuan_高尔夫一对一私教课2.jpg,upload/kechengtuikuan_高尔夫一对一私教课3.jpg','预约制','所有水平学员',156,45,45,156,'13','王浩','13023456789','会员等级3','2026-04-06 18:16:33','退款原因3','是',''),(4,'2026-04-06 10:16:33','预约编号4','课程编号4','22','陈然','高尔夫体能专项课','体能配套课','upload/kechengtuikuan_高尔夫体能专项课1.jpg,upload/kechengtuikuan_高尔夫体能专项课2.jpg,upload/kechengtuikuan_高尔夫体能专项课3.jpg','周中晚上','所有阶段球友',92,66,66,92,'15','赵阳','15267890123','会员等级4','2026-04-06 18:16:33','退款原因4','是',''),(5,'2026-04-06 10:16:33','预约编号5','课程编号5','28','周宇恒','高尔夫零基础入门课','启蒙课程','upload/kechengtuikuan_高尔夫零基础入门课1.jpg,upload/kechengtuikuan_高尔夫零基础入门课2.jpg,upload/kechengtuikuan_高尔夫零基础入门课3.jpg','周末上午','零基础小白',127,68,68,127,'14','陈曦','13890123456','会员等级5','2026-04-06 18:16:33','退款原因5','是',''),(6,'2026-04-06 10:16:33','预约编号6','课程编号6','21','梁行高','高尔夫规则礼仪课','理论课程','upload/kechengtuikuan_高尔夫规则礼仪课1.jpg,upload/kechengtuikuan_高尔夫规则礼仪课2.jpg,upload/kechengtuikuan_高尔夫规则礼仪课3.jpg','线上晚间','所有爱好者',178,95,95,178,'16','刘敏','15212345678','会员等级6','2026-04-06 18:16:33','退款原因6','是',''),(7,'2026-04-06 10:16:33','预约编号7','课程编号7','23','赵思雨','高尔夫短杆精准课','专项技术课','upload/kechengtuikuan_高尔夫短杆精准课1.jpg,upload/kechengtuikuan_高尔夫短杆精准课2.jpg,upload/kechengtuikuan_高尔夫短杆精准课3.jpg','周中晚上','进阶球友',111,24,24,111,'12','李娜','15187654321','会员等级7','2026-04-06 18:16:33','退款原因7','是',''),(8,'2026-04-06 10:16:33','预约编号8','课程编号8','25','徐行达','高尔夫青少年启蒙课','青少课程','upload/kechengtuikuan_高尔夫青少年启蒙课1.jpg,upload/kechengtuikuan_高尔夫青少年启蒙课2.jpg,upload/kechengtuikuan_高尔夫青少年启蒙课3.jpg','周末全天','6-16岁青少年',115,37,37,115,'11','张强','13812345678','会员等级8','2026-04-06 18:16:33','退款原因8','是','');
/*!40000 ALTER TABLE `kechengtuikuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kechengxinxi`
--

DROP TABLE IF EXISTS `kechengxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kechengxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `kechengbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '课程编号',
  `jiaoliangonghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练工号',
  `jiaolianxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练姓名',
  `kechengmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程名称',
  `kechengleixing` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程类型',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `kechengjiage` double DEFAULT NULL COMMENT '课程价格',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `shangkeshiduan` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '上课时段',
  `shiyongrenqun` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用人群',
  `shengyuminge` int(11) DEFAULT NULL COMMENT '剩余名额',
  `reduciblenum` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '各时段可预约人数',
  `onshelves` int(11) DEFAULT NULL COMMENT '是否上架',
  `kechengdagang` longtext COLLATE utf8mb4_unicode_ci COMMENT '课程大纲',
  `kechengxiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '课程详情',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `totalscore` double DEFAULT '0' COMMENT '评分',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  UNIQUE KEY `kechengbianhao` (`kechengbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kechengxinxi`
--

LOCK TABLES `kechengxinxi` WRITE;
/*!40000 ALTER TABLE `kechengxinxi` DISABLE KEYS */;
INSERT INTO `kechengxinxi` VALUES (1,'2026-04-06 10:16:33','1111111111','24','林文','高尔夫下场实战课','实战应用课','upload/kechengxinxi_高尔夫下场实战课1.jpg,upload/kechengxinxi_高尔夫下场实战课2.jpg,upload/kechengxinxi_高尔夫下场实战课3.jpg',89,38,'平日全天','掌握基础技术者',38,'各时段可预约人数1',1,'球场策略+选杆逻辑+障碍处理','真实球场教学，学会根据球位制定打法','是','',0,0,1),(2,'2026-04-06 10:16:33','2222222222','27','高欣','高尔夫比赛技巧课','竞技提升课','upload/kechengxinxi_高尔夫比赛技巧课1.jpg,upload/kechengxinxi_高尔夫比赛技巧课2.jpg,upload/kechengxinxi_高尔夫比赛技巧课3.jpg',88,36,'周末下午','进阶/参赛球友',36,'各时段可预约人数2',1,'比赛心态+策略选择+压力应对','提升比赛心理素质，掌握竞技技巧，冲击更好成绩','是','',0,0,2),(3,'2026-04-06 10:16:33','3333333333','26','马子轩','高尔夫一对一私教课','定制教学','upload/kechengxinxi_高尔夫一对一私教课1.jpg,upload/kechengxinxi_高尔夫一对一私教课2.jpg,upload/kechengxinxi_高尔夫一对一私教课3.jpg',156,45,'预约制','所有水平学员',45,'各时段可预约人数3',1,'个性化定制+针对性纠错','根据学员问题定制方案，教练一对一指导','是','',0,0,3),(4,'2026-04-06 10:16:33','4444444444','22','陈然','高尔夫体能专项课','体能配套课','upload/kechengxinxi_高尔夫体能专项课1.jpg,upload/kechengxinxi_高尔夫体能专项课2.jpg,upload/kechengxinxi_高尔夫体能专项课3.jpg',92,66,'周中晚上','所有阶段球友',66,'各时段可预约人数4',1,'挥杆力量+柔韧性+核心训练','提升高尔夫专项体能，预防运动损伤，增加击球距离','是','',0,0,4),(5,'2026-04-06 10:16:33','5555555555','28','周宇恒','高尔夫零基础入门课','启蒙课程','upload/kechengxinxi_高尔夫零基础入门课1.jpg,upload/kechengxinxi_高尔夫零基础入门课2.jpg,upload/kechengxinxi_高尔夫零基础入门课3.jpg',127,68,'周末上午','零基础小白',68,'各时段可预约人数5',1,'握杆站姿+基础挥杆+礼仪规则','系统学习高尔夫基础动作与球场规则，建立正确运动习惯','是','',0,0,5),(6,'2026-04-06 10:16:33','6666666666','21','梁行高','高尔夫规则礼仪课','理论课程','upload/kechengxinxi_高尔夫规则礼仪课1.jpg,upload/kechengxinxi_高尔夫规则礼仪课2.jpg,upload/kechengxinxi_高尔夫规则礼仪课3.jpg',178,95,'线上晚间','所有爱好者',95,'各时段可预约人数6',1,'国际规则+球场礼仪+处罚判定','学习正规赛事规则与球场礼仪，避免违规丢杆','是','',0,0,6),(7,'2026-04-06 10:16:33','7777777777','23','赵思雨','高尔夫短杆精准课','专项技术课','upload/kechengxinxi_高尔夫短杆精准课1.jpg,upload/kechengxinxi_高尔夫短杆精准课2.jpg,upload/kechengxinxi_高尔夫短杆精准课3.jpg',111,24,'周中晚上','进阶球友',24,'各时段可预约人数7',1,'切杆+推杆+沙坑救球','专攻果岭周边技术，提升短杆精准度，降低杆数','是','',0,0,7),(8,'2026-04-06 10:16:33','8888888888','25','徐行达','高尔夫青少年启蒙课','青少课程','upload/kechengxinxi_高尔夫青少年启蒙课1.jpg,upload/kechengxinxi_高尔夫青少年启蒙课2.jpg,upload/kechengxinxi_高尔夫青少年启蒙课3.jpg',115,37,'周末全天','6-16岁青少年',37,'各时段可预约人数8',1,'趣味教学+基础动作+礼仪培养','适合青少年体能与兴趣培养，塑造运动礼仪与专注力','是','',0,0,8);
/*!40000 ALTER TABLE `kechengxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kechengyuyue`
--

DROP TABLE IF EXISTS `kechengyuyue`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kechengyuyue` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuyuebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `kechengbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '课程编号',
  `jiaoliangonghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练工号',
  `jiaolianxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练姓名',
  `kechengmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程名称',
  `kechengleixing` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '课程类型',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `shangkeshiduan` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '上课时段',
  `shiyongrenqun` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用人群',
  `kechengjiage` double DEFAULT NULL COMMENT '课程价格',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `shengyuminge` int(11) DEFAULT NULL COMMENT '报名人数',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `appointmentdate` date DEFAULT NULL COMMENT '预约时间',
  `timeperiod` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '时间段',
  `yuyuebeizhu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约备注',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `ispay` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yuyuebianhao` (`yuyuebianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程预约';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kechengyuyue`
--

LOCK TABLES `kechengyuyue` WRITE;
/*!40000 ALTER TABLE `kechengyuyue` DISABLE KEYS */;
INSERT INTO `kechengyuyue` VALUES (1,'2026-04-06 10:16:33','1111111111','课程编号1','24','林文','高尔夫下场实战课','实战应用课','upload/kechengyuyue_高尔夫下场实战课1.jpg,upload/kechengyuyue_高尔夫下场实战课2.jpg,upload/kechengyuyue_高尔夫下场实战课3.jpg','平日全天','掌握基础技术者',89,38,38,89,'2026-04-06','08:00-10:00','预约备注1','17','周凯','13678901234','会员等级1','是','','已支付'),(2,'2026-04-06 10:16:33','2222222222','课程编号2','27','高欣','高尔夫比赛技巧课','竞技提升课','upload/kechengyuyue_高尔夫比赛技巧课1.jpg,upload/kechengyuyue_高尔夫比赛技巧课2.jpg,upload/kechengyuyue_高尔夫比赛技巧课3.jpg','周末下午','进阶/参赛球友',88,36,36,88,'2026-04-06','08:00-10:00','预约备注2','18','吴芳','15178901234','会员等级2','是','','已支付'),(3,'2026-04-06 10:16:33','3333333333','课程编号3','26','马子轩','高尔夫一对一私教课','定制教学','upload/kechengyuyue_高尔夫一对一私教课1.jpg,upload/kechengyuyue_高尔夫一对一私教课2.jpg,upload/kechengyuyue_高尔夫一对一私教课3.jpg','预约制','所有水平学员',156,45,45,156,'2026-04-06','08:00-10:00','预约备注3','13','王浩','13023456789','会员等级3','是','','已支付'),(4,'2026-04-06 10:16:33','4444444444','课程编号4','22','陈然','高尔夫体能专项课','体能配套课','upload/kechengyuyue_高尔夫体能专项课1.jpg,upload/kechengyuyue_高尔夫体能专项课2.jpg,upload/kechengyuyue_高尔夫体能专项课3.jpg','周中晚上','所有阶段球友',92,66,66,92,'2026-04-06','08:00-10:00','预约备注4','15','赵阳','15267890123','会员等级4','是','','已支付'),(5,'2026-04-06 10:16:33','5555555555','课程编号5','28','周宇恒','高尔夫零基础入门课','启蒙课程','upload/kechengyuyue_高尔夫零基础入门课1.jpg,upload/kechengyuyue_高尔夫零基础入门课2.jpg,upload/kechengyuyue_高尔夫零基础入门课3.jpg','周末上午','零基础小白',127,68,68,127,'2026-04-06','08:00-10:00','预约备注5','14','陈曦','13890123456','会员等级5','是','','已支付'),(6,'2026-04-06 10:16:33','6666666666','课程编号6','21','梁行高','高尔夫规则礼仪课','理论课程','upload/kechengyuyue_高尔夫规则礼仪课1.jpg,upload/kechengyuyue_高尔夫规则礼仪课2.jpg,upload/kechengyuyue_高尔夫规则礼仪课3.jpg','线上晚间','所有爱好者',178,95,95,178,'2026-04-06','08:00-10:00','预约备注6','16','刘敏','15212345678','会员等级6','是','','已支付'),(7,'2026-04-06 10:16:33','7777777777','课程编号7','23','赵思雨','高尔夫短杆精准课','专项技术课','upload/kechengyuyue_高尔夫短杆精准课1.jpg,upload/kechengyuyue_高尔夫短杆精准课2.jpg,upload/kechengyuyue_高尔夫短杆精准课3.jpg','周中晚上','进阶球友',111,24,24,111,'2026-04-06','08:00-10:00','预约备注7','12','李娜','15187654321','会员等级7','是','','已支付'),(8,'2026-04-06 10:16:33','8888888888','课程编号8','25','徐行达','高尔夫青少年启蒙课','青少课程','upload/kechengyuyue_高尔夫青少年启蒙课1.jpg,upload/kechengyuyue_高尔夫青少年启蒙课2.jpg,upload/kechengyuyue_高尔夫青少年启蒙课3.jpg','周末全天','6-16岁青少年',115,37,37,115,'2026-04-06','08:00-10:00','预约备注8','11','张强','13812345678','会员等级8','是','','已支付');
/*!40000 ALTER TABLE `kechengyuyue` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `paibanxinxi`
--

DROP TABLE IF EXISTS `paibanxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `paibanxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jiaoliangonghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练工号',
  `jiaolianxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教练姓名',
  `riqi` date DEFAULT NULL COMMENT '日期',
  `paibanshijianduan` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '排班时间段',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='排班信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `paibanxinxi`
--

LOCK TABLES `paibanxinxi` WRITE;
/*!40000 ALTER TABLE `paibanxinxi` DISABLE KEYS */;
INSERT INTO `paibanxinxi` VALUES (1,'2026-04-06 10:16:33','24','林文','2026-04-06','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00'),(2,'2026-04-06 10:16:33','27','高欣','2026-04-06','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00'),(3,'2026-04-06 10:16:33','26','马子轩','2026-04-06','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00'),(4,'2026-04-06 10:16:33','22','陈然','2026-04-06','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00'),(5,'2026-04-06 10:16:33','28','周宇恒','2026-04-06','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00'),(6,'2026-04-06 10:16:33','21','梁行高','2026-04-06','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00'),(7,'2026-04-06 10:16:33','23','赵思雨','2026-04-06','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00'),(8,'2026-04-06 10:16:33','25','徐行达','2026-04-06','08:00-10:00,10:00-12:00;13:00-15:00,16:00-18:00');
/*!40000 ALTER TABLE `paibanxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `saishibaoming`
--

DROP TABLE IF EXISTS `saishibaoming`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `saishibaoming` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `baomingbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报名编号',
  `saishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事名称',
  `saishifengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事封面',
  `saishishijian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事时间',
  `saishididian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事地点',
  `baomingfei` double DEFAULT NULL COMMENT '报名费',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `baomingrenshu` int(11) DEFAULT NULL COMMENT '报名人数',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `baomingshijian` datetime DEFAULT NULL COMMENT '报名时间',
  `baomingbeizhu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报名备注',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `ispay` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (`id`),
  UNIQUE KEY `baomingbianhao` (`baomingbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='赛事报名';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `saishibaoming`
--

LOCK TABLES `saishibaoming` WRITE;
/*!40000 ALTER TABLE `saishibaoming` DISABLE KEYS */;
INSERT INTO `saishibaoming` VALUES (1,'2026-04-06 10:16:33','1111111111','中老年高尔夫友谊赛','upload/saishibaoming_中老年高尔夫友谊赛1.jpg,upload/saishibaoming_中老年高尔夫友谊赛2.jpg,upload/saishibaoming_中老年高尔夫友谊赛3.jpg','2026年4月8-9日','养生谷高尔夫球场',89,38,1,89,'2026-04-06 18:16:33','报名备注1','17','周凯','13678901234','会员等级1','是','','已支付'),(2,'2026-04-06 10:16:33','2222222222','迷你高尔夫趣味赛','upload/saishibaoming_迷你高尔夫趣味赛1.jpg,upload/saishibaoming_迷你高尔夫趣味赛2.jpg,upload/saishibaoming_迷你高尔夫趣味赛3.jpg','2026年3月26-27日','城市休闲高尔夫广场',88,36,2,88,'2026-04-06 18:16:33','报名备注2','18','吴芳','15178901234','会员等级2','是','','已支付'),(3,'2026-04-06 10:16:33','3333333333','新人高尔夫挑战赛','upload/saishibaoming_新人高尔夫挑战赛1.jpg,upload/saishibaoming_新人高尔夫挑战赛2.jpg,upload/saishibaoming_新人高尔夫挑战赛3.jpg','2026年8月12-13日','入门级高尔夫球场',156,45,3,156,'2026-04-06 18:16:33','报名备注3','13','王浩','13023456789','会员等级3','是','','已支付'),(4,'2026-04-06 10:16:33','4444444444','高尔夫企业团体赛','upload/saishibaoming_高尔夫企业团体赛1.jpg,upload/saishibaoming_高尔夫企业团体赛2.jpg,upload/saishibaoming_高尔夫企业团体赛3.jpg','2026年6月15-16日','商务高尔夫俱乐部',92,66,4,92,'2026-04-06 18:16:33','报名备注4','15','赵阳','15267890123','会员等级4','是','','已支付'),(5,'2026-04-06 10:16:33','5555555555','女子高尔夫公开赛','upload/saishibaoming_女子高尔夫公开赛1.jpg,upload/saishibaoming_女子高尔夫公开赛2.jpg,upload/saishibaoming_女子高尔夫公开赛3.jpg','2026年10月22-24日','滨海高尔夫度假村',127,68,5,127,'2026-04-06 18:16:33','报名备注5','14','陈曦','13890123456','会员等级5','是','','已支付'),(6,'2026-04-06 10:16:33','6666666666','青少年高尔夫锦标赛','upload/saishibaoming_青少年高尔夫锦标赛1.jpg,upload/saishibaoming_青少年高尔夫锦标赛2.jpg,upload/saishibaoming_青少年高尔夫锦标赛3.jpg','2026年7月25-27日','青少年高尔夫训练基地',178,95,6,178,'2026-04-06 18:16:33','报名备注6','16','刘敏','15212345678','会员等级6','是','','已支付'),(7,'2026-04-06 10:16:33','7777777777','城际高尔夫对抗赛','upload/saishibaoming_城际高尔夫对抗赛1.jpg,upload/saishibaoming_城际高尔夫对抗赛2.jpg,upload/saishibaoming_城际高尔夫对抗赛3.jpg','2026年11月18-20日','跨城市高尔夫球场（主客场）',111,24,7,111,'2026-04-06 18:16:33','报名备注7','12','李娜','15187654321','会员等级7','是','','已支付'),(8,'2026-04-06 10:16:33','8888888888','城市高尔夫联谊赛','upload/saishibaoming_城市高尔夫联谊赛1.jpg,upload/saishibaoming_城市高尔夫联谊赛2.jpg,upload/saishibaoming_城市高尔夫联谊赛3.jpg','2026年9月10-11日','城郊森林高尔夫球场',115,37,8,115,'2026-04-06 18:16:33','报名备注8','11','张强','13812345678','会员等级8','是','','已支付');
/*!40000 ALTER TABLE `saishibaoming` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `saishihuojiang`
--

DROP TABLE IF EXISTS `saishihuojiang`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `saishihuojiang` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `saishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事名称',
  `saishifengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事封面',
  `saishishijian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事时间',
  `saishididian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事地点',
  `gengxinshijian` datetime DEFAULT NULL COMMENT '更新时间',
  `huojiangrenxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '获奖人姓名',
  `huodejiangxiang` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '获得奖项',
  `huojiangmingdan` longtext COLLATE utf8mb4_unicode_ci COMMENT '获奖名单',
  `huojianggongshi` longtext COLLATE utf8mb4_unicode_ci COMMENT '获奖公示',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='赛事获奖';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `saishihuojiang`
--

LOCK TABLES `saishihuojiang` WRITE;
/*!40000 ALTER TABLE `saishihuojiang` DISABLE KEYS */;
INSERT INTO `saishihuojiang` VALUES (1,'2026-04-06 10:16:33','中老年高尔夫友谊赛','upload/saishihuojiang_中老年高尔夫友谊赛1.jpg,upload/saishihuojiang_中老年高尔夫友谊赛2.jpg,upload/saishihuojiang_中老年高尔夫友谊赛3.jpg','2026年4月8-9日','养生谷高尔夫球场','2026-04-06 18:16:33','周凯','第一名','','获奖公示1',1),(2,'2026-04-06 10:16:33','迷你高尔夫趣味赛','upload/saishihuojiang_迷你高尔夫趣味赛1.jpg,upload/saishihuojiang_迷你高尔夫趣味赛2.jpg,upload/saishihuojiang_迷你高尔夫趣味赛3.jpg','2026年3月26-27日','城市休闲高尔夫广场','2026-04-06 18:16:33','吴芳','第一名','','获奖公示2',2),(3,'2026-04-06 10:16:33','新人高尔夫挑战赛','upload/saishihuojiang_新人高尔夫挑战赛1.jpg,upload/saishihuojiang_新人高尔夫挑战赛2.jpg,upload/saishihuojiang_新人高尔夫挑战赛3.jpg','2026年8月12-13日','入门级高尔夫球场','2026-04-06 18:16:33','王浩','第一名','','获奖公示3',3),(4,'2026-04-06 10:16:33','高尔夫企业团体赛','upload/saishihuojiang_高尔夫企业团体赛1.jpg,upload/saishihuojiang_高尔夫企业团体赛2.jpg,upload/saishihuojiang_高尔夫企业团体赛3.jpg','2026年6月15-16日','商务高尔夫俱乐部','2026-04-06 18:16:33','赵阳','第一名','','获奖公示4',4),(5,'2026-04-06 10:16:33','女子高尔夫公开赛','upload/saishihuojiang_女子高尔夫公开赛1.jpg,upload/saishihuojiang_女子高尔夫公开赛2.jpg,upload/saishihuojiang_女子高尔夫公开赛3.jpg','2026年10月22-24日','滨海高尔夫度假村','2026-04-06 18:16:33','陈曦','第一名','','获奖公示5',5),(6,'2026-04-06 10:16:33','青少年高尔夫锦标赛','upload/saishihuojiang_青少年高尔夫锦标赛1.jpg,upload/saishihuojiang_青少年高尔夫锦标赛2.jpg,upload/saishihuojiang_青少年高尔夫锦标赛3.jpg','2026年7月25-27日','青少年高尔夫训练基地','2026-04-06 18:16:33','刘敏','第一名','','获奖公示6',6),(7,'2026-04-06 10:16:33','城际高尔夫对抗赛','upload/saishihuojiang_城际高尔夫对抗赛1.jpg,upload/saishihuojiang_城际高尔夫对抗赛2.jpg,upload/saishihuojiang_城际高尔夫对抗赛3.jpg','2026年11月18-20日','跨城市高尔夫球场（主客场）','2026-04-06 18:16:33','李娜','第一名','','获奖公示7',7),(8,'2026-04-06 10:16:33','城市高尔夫联谊赛','upload/saishihuojiang_城市高尔夫联谊赛1.jpg,upload/saishihuojiang_城市高尔夫联谊赛2.jpg,upload/saishihuojiang_城市高尔夫联谊赛3.jpg','2026年9月10-11日','城郊森林高尔夫球场','2026-04-06 18:16:33','张强','第一名','','获奖公示8',8);
/*!40000 ALTER TABLE `saishihuojiang` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `saishiquxiao`
--

DROP TABLE IF EXISTS `saishiquxiao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `saishiquxiao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `baomingbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报名编号',
  `saishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事名称',
  `saishifengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事封面',
  `saishishijian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事时间',
  `saishididian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事地点',
  `baomingfei` double DEFAULT NULL COMMENT '报名费',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `baomingrenshu` int(11) DEFAULT NULL COMMENT '报名人数',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `baomingshijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报名时间',
  `yonghuzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `quxiaoshijian` datetime DEFAULT NULL COMMENT '取消时间',
  `quxiaoyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '取消原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='赛事取消';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `saishiquxiao`
--

LOCK TABLES `saishiquxiao` WRITE;
/*!40000 ALTER TABLE `saishiquxiao` DISABLE KEYS */;
INSERT INTO `saishiquxiao` VALUES (1,'2026-04-06 10:16:33','报名编号1','中老年高尔夫友谊赛','upload/saishiquxiao_中老年高尔夫友谊赛1.jpg,upload/saishiquxiao_中老年高尔夫友谊赛2.jpg,upload/saishiquxiao_中老年高尔夫友谊赛3.jpg','2026年4月8-9日','养生谷高尔夫球场',89,38,1,89,'报名时间1','17','周凯','13678901234','会员等级1','2026-04-06 18:16:33','取消原因1','是',''),(2,'2026-04-06 10:16:33','报名编号2','迷你高尔夫趣味赛','upload/saishiquxiao_迷你高尔夫趣味赛1.jpg,upload/saishiquxiao_迷你高尔夫趣味赛2.jpg,upload/saishiquxiao_迷你高尔夫趣味赛3.jpg','2026年3月26-27日','城市休闲高尔夫广场',88,36,2,88,'报名时间2','18','吴芳','15178901234','会员等级2','2026-04-06 18:16:33','取消原因2','是',''),(3,'2026-04-06 10:16:33','报名编号3','新人高尔夫挑战赛','upload/saishiquxiao_新人高尔夫挑战赛1.jpg,upload/saishiquxiao_新人高尔夫挑战赛2.jpg,upload/saishiquxiao_新人高尔夫挑战赛3.jpg','2026年8月12-13日','入门级高尔夫球场',156,45,3,156,'报名时间3','13','王浩','13023456789','会员等级3','2026-04-06 18:16:33','取消原因3','是',''),(4,'2026-04-06 10:16:33','报名编号4','高尔夫企业团体赛','upload/saishiquxiao_高尔夫企业团体赛1.jpg,upload/saishiquxiao_高尔夫企业团体赛2.jpg,upload/saishiquxiao_高尔夫企业团体赛3.jpg','2026年6月15-16日','商务高尔夫俱乐部',92,66,4,92,'报名时间4','15','赵阳','15267890123','会员等级4','2026-04-06 18:16:33','取消原因4','是',''),(5,'2026-04-06 10:16:33','报名编号5','女子高尔夫公开赛','upload/saishiquxiao_女子高尔夫公开赛1.jpg,upload/saishiquxiao_女子高尔夫公开赛2.jpg,upload/saishiquxiao_女子高尔夫公开赛3.jpg','2026年10月22-24日','滨海高尔夫度假村',127,68,5,127,'报名时间5','14','陈曦','13890123456','会员等级5','2026-04-06 18:16:33','取消原因5','是',''),(6,'2026-04-06 10:16:33','报名编号6','青少年高尔夫锦标赛','upload/saishiquxiao_青少年高尔夫锦标赛1.jpg,upload/saishiquxiao_青少年高尔夫锦标赛2.jpg,upload/saishiquxiao_青少年高尔夫锦标赛3.jpg','2026年7月25-27日','青少年高尔夫训练基地',178,95,6,178,'报名时间6','16','刘敏','15212345678','会员等级6','2026-04-06 18:16:33','取消原因6','是',''),(7,'2026-04-06 10:16:33','报名编号7','城际高尔夫对抗赛','upload/saishiquxiao_城际高尔夫对抗赛1.jpg,upload/saishiquxiao_城际高尔夫对抗赛2.jpg,upload/saishiquxiao_城际高尔夫对抗赛3.jpg','2026年11月18-20日','跨城市高尔夫球场（主客场）',111,24,7,111,'报名时间7','12','李娜','15187654321','会员等级7','2026-04-06 18:16:33','取消原因7','是',''),(8,'2026-04-06 10:16:33','报名编号8','城市高尔夫联谊赛','upload/saishiquxiao_城市高尔夫联谊赛1.jpg,upload/saishiquxiao_城市高尔夫联谊赛2.jpg,upload/saishiquxiao_城市高尔夫联谊赛3.jpg','2026年9月10-11日','城郊森林高尔夫球场',115,37,8,115,'报名时间8','11','张强','13812345678','会员等级8','2026-04-06 18:16:33','取消原因8','是','');
/*!40000 ALTER TABLE `saishiquxiao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `saishixinxi`
--

DROP TABLE IF EXISTS `saishixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `saishixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `saishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事名称',
  `saishifengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事封面',
  `saishishijian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事时间',
  `saishididian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事地点',
  `baomingfei` double DEFAULT NULL COMMENT '报名费',
  `jifenyue` double DEFAULT NULL COMMENT '可获积分',
  `saishiguize` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事规则',
  `saishixiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事详情',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `totalscore` double DEFAULT '0' COMMENT '评分',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='赛事信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `saishixinxi`
--

LOCK TABLES `saishixinxi` WRITE;
/*!40000 ALTER TABLE `saishixinxi` DISABLE KEYS */;
INSERT INTO `saishixinxi` VALUES (1,'2026-04-06 10:16:33','中老年高尔夫友谊赛','upload/saishixinxi_中老年高尔夫友谊赛1.jpg,upload/saishixinxi_中老年高尔夫友谊赛2.jpg,upload/saishixinxi_中老年高尔夫友谊赛3.jpg','2026年4月8-9日','养生谷高尔夫球场',89,38,'比杆赛，18洞单轮，设置差点让步','面向45岁以上中老年球友，注重运动休闲与友谊交流，赛程宽松，配套健康保障服务',0,0,1),(2,'2026-04-06 10:16:33','迷你高尔夫趣味赛','upload/saishixinxi_迷你高尔夫趣味赛1.jpg,upload/saishixinxi_迷你高尔夫趣味赛2.jpg,upload/saishixinxi_迷你高尔夫趣味赛3.jpg','2026年3月26-27日','城市休闲高尔夫广场',88,36,'趣味比杆赛，9洞迷你球场，设置趣味障碍','面向所有年龄段高尔夫爱好者，规则简单易懂，注重趣味性，适合家庭、亲子共同参与，配套互动游戏与礼品',0,0,2),(3,'2026-04-06 10:16:33','新人高尔夫挑战赛','upload/saishixinxi_新人高尔夫挑战赛1.jpg,upload/saishixinxi_新人高尔夫挑战赛2.jpg,upload/saishixinxi_新人高尔夫挑战赛3.jpg','2026年8月12-13日','入门级高尔夫球场',156,45,'比杆赛，9洞×2轮，简化规则','面向接触高尔夫1年以内的新人，规则简化，注重基础技能比拼，帮助新人快速融入赛事氛围',0,0,3),(4,'2026-04-06 10:16:33','高尔夫企业团体赛','upload/saishixinxi_高尔夫企业团体赛1.jpg,upload/saishixinxi_高尔夫企业团体赛2.jpg,upload/saishixinxi_高尔夫企业团体赛3.jpg','2026年6月15-16日','商务高尔夫俱乐部',92,66,'四人两球赛，团队积分制，按总积分排名','邀请各企业组队参赛，每队4人，既是竞技比拼也是商务交流平台，冠军团队可获得企业宣传福利',0,0,4),(5,'2026-04-06 10:16:33','女子高尔夫公开赛','upload/saishixinxi_女子高尔夫公开赛1.jpg,upload/saishixinxi_女子高尔夫公开赛2.jpg,upload/saishixinxi_女子高尔夫公开赛3.jpg','2026年10月22-24日','滨海高尔夫度假村',127,68,'比杆赛，18洞×3轮，总杆数最少者夺冠','专为女性球友打造，设置多个组别，兼顾业余与半专业选手，配套美妆、休闲等特色活动',0,0,5),(6,'2026-04-06 10:16:33','青少年高尔夫锦标赛','upload/saishixinxi_青少年高尔夫锦标赛1.jpg,upload/saishixinxi_青少年高尔夫锦标赛2.jpg,upload/saishixinxi_青少年高尔夫锦标赛3.jpg','2026年7月25-27日','青少年高尔夫训练基地',178,95,'比杆赛，18洞×3轮，按总杆数排名','面向6-16岁青少年球友，按年龄分组竞赛，注重技能与礼仪考核，优秀选手可入选青少年培养计划',0,0,6),(7,'2026-04-06 10:16:33','城际高尔夫对抗赛','upload/saishixinxi_城际高尔夫对抗赛1.jpg,upload/saishixinxi_城际高尔夫对抗赛2.jpg,upload/saishixinxi_城际高尔夫对抗赛3.jpg','2026年11月18-20日','跨城市高尔夫球场（主客场）',111,24,'比洞赛，城市代表队对抗，累计获胜场次定胜负','由两座友好城市联合主办，每队8名选手，促进城市间高尔夫文化交流，提升区域运动水平',0,0,7),(8,'2026-04-06 10:16:33','城市高尔夫联谊赛','upload/saishixinxi_城市高尔夫联谊赛1.jpg,upload/saishixinxi_城市高尔夫联谊赛2.jpg,upload/saishixinxi_城市高尔夫联谊赛3.jpg','2026年9月10-11日','城郊森林高尔夫球场',115,37,'四人四球赛，每队2人，按团队总杆数排名','由本地高尔夫协会主办，邀请各企业、俱乐部组队参赛，以球会友，促进高尔夫运动普及',0,0,8);
/*!40000 ALTER TABLE `saishixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shenqinghuiyuanshengji`
--

DROP TABLE IF EXISTS `shenqinghuiyuanshengji`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shenqinghuiyuanshengji` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shenqingdengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '申请等级',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `shenqingcailiao` longtext COLLATE utf8mb4_unicode_ci COMMENT '申请材料',
  `shenqingshijian` datetime DEFAULT NULL COMMENT '申请时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `yonghuhuiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户会员等级',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='申请会员升级';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shenqinghuiyuanshengji`
--

LOCK TABLES `shenqinghuiyuanshengji` WRITE;
/*!40000 ALTER TABLE `shenqinghuiyuanshengji` DISABLE KEYS */;
INSERT INTO `shenqinghuiyuanshengji` VALUES (1,'2026-04-06 10:16:33','青铜会员','upload/shenqinghuiyuanshengji_高尔夫下场实战课1.jpg,upload/shenqinghuiyuanshengji_高尔夫下场实战课2.jpg,upload/shenqinghuiyuanshengji_高尔夫下场实战课3.jpg','','2026-04-06 18:16:33','17','周凯','用户会员等级1','是',''),(2,'2026-04-06 10:16:33','青铜会员','upload/shenqinghuiyuanshengji_高尔夫比赛技巧课1.jpg,upload/shenqinghuiyuanshengji_高尔夫比赛技巧课2.jpg,upload/shenqinghuiyuanshengji_高尔夫比赛技巧课3.jpg','','2026-04-06 18:16:33','18','吴芳','用户会员等级2','是',''),(3,'2026-04-06 10:16:33','青铜会员','upload/shenqinghuiyuanshengji_高尔夫一对一私教课1.jpg,upload/shenqinghuiyuanshengji_高尔夫一对一私教课2.jpg,upload/shenqinghuiyuanshengji_高尔夫一对一私教课3.jpg','','2026-04-06 18:16:33','13','王浩','用户会员等级3','是',''),(4,'2026-04-06 10:16:33','青铜会员','upload/shenqinghuiyuanshengji_高尔夫体能专项课1.jpg,upload/shenqinghuiyuanshengji_高尔夫体能专项课2.jpg,upload/shenqinghuiyuanshengji_高尔夫体能专项课3.jpg','','2026-04-06 18:16:33','15','赵阳','用户会员等级4','是',''),(5,'2026-04-06 10:16:33','青铜会员','upload/shenqinghuiyuanshengji_高尔夫零基础入门课1.jpg,upload/shenqinghuiyuanshengji_高尔夫零基础入门课2.jpg,upload/shenqinghuiyuanshengji_高尔夫零基础入门课3.jpg','','2026-04-06 18:16:33','14','陈曦','用户会员等级5','是',''),(6,'2026-04-06 10:16:33','青铜会员','upload/shenqinghuiyuanshengji_高尔夫规则礼仪课1.jpg,upload/shenqinghuiyuanshengji_高尔夫规则礼仪课2.jpg,upload/shenqinghuiyuanshengji_高尔夫规则礼仪课3.jpg','','2026-04-06 18:16:33','16','刘敏','用户会员等级6','是',''),(7,'2026-04-06 10:16:33','青铜会员','upload/shenqinghuiyuanshengji_高尔夫短杆精准课1.jpg,upload/shenqinghuiyuanshengji_高尔夫短杆精准课2.jpg,upload/shenqinghuiyuanshengji_高尔夫短杆精准课3.jpg','','2026-04-06 18:16:33','12','李娜','用户会员等级7','是',''),(8,'2026-04-06 10:16:33','青铜会员','upload/shenqinghuiyuanshengji_高尔夫青少年启蒙课1.jpg,upload/shenqinghuiyuanshengji_高尔夫青少年启蒙课2.jpg,upload/shenqinghuiyuanshengji_高尔夫青少年启蒙课3.jpg','','2026-04-06 18:16:33','11','张强','用户会员等级8','是','');
/*!40000 ALTER TABLE `shenqinghuiyuanshengji` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `refid` bigint(20) DEFAULT NULL COMMENT '商品id',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '1' COMMENT '类型',
  `inteltype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(500) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,18,'11','yonghu','用户','887cvckw1nv3avjvrlwgacpja1dz6a4n','2026-04-06 10:24:08','2026-04-06 11:24:09');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-04-06 10:16:33','admin','admin','管理员','upload/image1.jpg');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yonghu`
--

DROP TABLE IF EXISTS `yonghu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yonghuzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `yonghuxingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户姓名',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `idcard` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '身份证',
  `age` int(11) DEFAULT NULL COMMENT '年龄',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `jifenyue` double DEFAULT NULL COMMENT '积分余额',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yonghuzhanghao` (`yonghuzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yonghu`
--

LOCK TABLES `yonghu` WRITE;
/*!40000 ALTER TABLE `yonghu` DISABLE KEYS */;
INSERT INTO `yonghu` VALUES (11,'2026-04-06 10:16:33','17','123456','周凯','男','220101198603155678',39,'13678901234','青铜会员',89,'upload/yonghu_touxiang1.jpg','是',''),(12,'2026-04-06 10:16:33','18','123456','吴芳','女','230101200304166789',26,'15178901234','青铜会员',88,'upload/yonghu_touxiang2.jpg','是',''),(13,'2026-04-06 10:16:33','13','123456','王浩','女','330101199208088901',33,'13023456789','青铜会员',156,'upload/yonghu_touxiang3.jpg','是',''),(14,'2026-04-06 10:16:33','15','123456','赵阳','男','130101198501133456',45,'15267890123','青铜会员',92,'upload/yonghu_touxiang4.jpg','是',''),(15,'2026-04-06 10:16:33','14','123456','陈曦','男','420101200009099012',29,'13890123456','青铜会员',127,'upload/yonghu_touxiang5.jpg','是',''),(16,'2026-04-06 10:16:33','16','123456','刘敏','男','110101200001011234',28,'15212345678','青铜会员',178,'upload/yonghu_touxiang6.jpg','是',''),(17,'2026-04-06 10:16:33','12','123456','李娜','女','360101199106188901',34,'15187654321','青铜会员',111,'upload/yonghu_touxiang7.jpg','是',''),(18,'2026-04-06 10:16:33','11','123456','张强','男','120101198605055678',38,'13812345678','青铜会员',115,'upload/yonghu_touxiang8.jpg','是','');
/*!40000 ALTER TABLE `yonghu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhuangbeidingdan`
--

DROP TABLE IF EXISTS `zhuangbeidingdan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhuangbeidingdan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `dingdanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '订单编号',
  `zhuangbeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备编号',
  `zhuangbeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备名称',
  `zhuangbeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '装备类型',
  `zhuangbeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '装备图片',
  `zhuangbeiguige` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备规格',
  `zhuangbeijiage` double DEFAULT NULL COMMENT '装备价格',
  `kucunshuliang` int(11) DEFAULT NULL COMMENT '购买数量',
  `jifenyue` double DEFAULT NULL COMMENT '积分抵扣',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `goumaishijian` datetime DEFAULT NULL COMMENT '购买时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `yonghujifen` double DEFAULT NULL COMMENT '用户积分',
  `ispay` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (`id`),
  UNIQUE KEY `dingdanbianhao` (`dingdanbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='装备订单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhuangbeidingdan`
--

LOCK TABLES `zhuangbeidingdan` WRITE;
/*!40000 ALTER TABLE `zhuangbeidingdan` DISABLE KEYS */;
INSERT INTO `zhuangbeidingdan` VALUES (1,'2026-04-06 10:16:33','1111111111','装备编号1','高尔夫球道木','球杆','upload/zhuangbeidingdan_高尔夫球道木1.jpg,upload/zhuangbeidingdan_高尔夫球道木2.jpg,upload/zhuangbeidingdan_高尔夫球道木3.jpg','15°/43英寸/碳素SR杆身',89,38,38,89,'2026-04-06 18:16:33','17','周凯','13678901234','会员等级1',1,'已支付'),(2,'2026-04-06 10:16:33','2222222222','装备编号2','高尔夫一号木','球杆','upload/zhuangbeidingdan_高尔夫一号木1.jpg,upload/zhuangbeidingdan_高尔夫一号木2.jpg,upload/zhuangbeidingdan_高尔夫一号木3.jpg','10.5°/45英寸/碳素R杆身',88,36,36,88,'2026-04-06 18:16:33','18','吴芳','15178901234','会员等级2',2,'已支付'),(3,'2026-04-06 10:16:33','3333333333','装备编号3','高尔夫推杆','球杆','upload/zhuangbeidingdan_高尔夫推杆1.jpg,upload/zhuangbeidingdan_高尔夫推杆2.jpg,upload/zhuangbeidingdan_高尔夫推杆3.jpg','34英寸/一字型杆头',156,45,45,156,'2026-04-06 18:16:33','13','王浩','13023456789','会员等级3',3,'已支付'),(4,'2026-04-06 10:16:33','4444444444','装备编号4','高尔夫高尔夫手套','配件','upload/zhuangbeidingdan_高尔夫高尔夫手套1.jpg,upload/zhuangbeidingdan_高尔夫高尔夫手套2.jpg,upload/zhuangbeidingdan_高尔夫高尔夫手套3.jpg','左手/24码/小羊皮材质',92,66,66,92,'2026-04-06 18:16:33','15','赵阳','15267890123','会员等级4',4,'已支付'),(5,'2026-04-06 10:16:33','5555555555','装备编号5','高尔夫挖起杆','球杆','upload/zhuangbeidingdan_高尔夫挖起杆1.jpg,upload/zhuangbeidingdan_高尔夫挖起杆2.jpg,upload/zhuangbeidingdan_高尔夫挖起杆3.jpg','56°沙坑杆/35.5英寸',127,68,68,127,'2026-04-06 18:16:33','14','陈曦','13890123456','会员等级5',5,'已支付'),(6,'2026-04-06 10:16:33','6666666666','装备编号6','高尔夫双层比赛球','球','upload/zhuangbeidingdan_高尔夫双层比赛球1.jpg,upload/zhuangbeidingdan_高尔夫双层比赛球2.jpg,upload/zhuangbeidingdan_高尔夫双层比赛球3.jpg','双层结构/直径42.67mm',178,95,95,178,'2026-04-06 18:16:33','16','刘敏','15212345678','会员等级6',6,'已支付'),(7,'2026-04-06 10:16:33','7777777777','装备编号7','高尔夫7号铁杆','球杆','upload/zhuangbeidingdan_高尔夫7号铁杆1.jpg,upload/zhuangbeidingdan_高尔夫7号铁杆2.jpg,upload/zhuangbeidingdan_高尔夫7号铁杆3.jpg','37°/37.5英寸/碳素R杆身',111,24,24,111,'2026-04-06 18:16:33','12','李娜','15187654321','会员等级7',7,'已支付'),(8,'2026-04-06 10:16:33','8888888888','装备编号8','高尔夫伸缩球包','装备包','upload/zhuangbeidingdan_高尔夫伸缩球包1.jpg,upload/zhuangbeidingdan_高尔夫伸缩球包2.jpg,upload/zhuangbeidingdan_高尔夫伸缩球包3.jpg','9.5英寸/14格分隔',115,37,37,115,'2026-04-06 18:16:33','11','张强','13812345678','会员等级8',8,'已支付');
/*!40000 ALTER TABLE `zhuangbeidingdan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhuangbeileixing`
--

DROP TABLE IF EXISTS `zhuangbeileixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhuangbeileixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhuangbeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '装备类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zhuangbeileixing` (`zhuangbeileixing`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='装备类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhuangbeileixing`
--

LOCK TABLES `zhuangbeileixing` WRITE;
/*!40000 ALTER TABLE `zhuangbeileixing` DISABLE KEYS */;
INSERT INTO `zhuangbeileixing` VALUES (1,'2026-04-06 10:16:33','球杆'),(2,'2026-04-06 10:16:33','配件'),(3,'2026-04-06 10:16:33','球'),(4,'2026-04-06 10:16:33','装备包'),(5,'2026-04-06 10:16:33','装备类型5'),(6,'2026-04-06 10:16:33','装备类型6'),(7,'2026-04-06 10:16:33','装备类型7'),(8,'2026-04-06 10:16:33','装备类型8');
/*!40000 ALTER TABLE `zhuangbeileixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhuangbeiquxiao`
--

DROP TABLE IF EXISTS `zhuangbeiquxiao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhuangbeiquxiao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhuangbeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备编号',
  `zhuangbeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备名称',
  `zhuangbeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '装备类型',
  `zhuangbeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '装备图片',
  `zhuangbeiguige` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备规格',
  `zhuangbeijiage` double DEFAULT NULL COMMENT '装备价格',
  `kucunshuliang` int(11) DEFAULT NULL COMMENT '购买数量',
  `jifenyue` double DEFAULT NULL COMMENT '积分抵扣',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `goumaishijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '购买时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `yonghujifen` double DEFAULT NULL COMMENT '用户积分',
  `quxiaoshijian` datetime DEFAULT NULL COMMENT '取消时间',
  `quxiaoyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '取消原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='装备取消';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhuangbeiquxiao`
--

LOCK TABLES `zhuangbeiquxiao` WRITE;
/*!40000 ALTER TABLE `zhuangbeiquxiao` DISABLE KEYS */;
INSERT INTO `zhuangbeiquxiao` VALUES (1,'2026-04-06 10:16:33','装备编号1','高尔夫球道木','球杆','upload/zhuangbeiquxiao_高尔夫球道木1.jpg,upload/zhuangbeiquxiao_高尔夫球道木2.jpg,upload/zhuangbeiquxiao_高尔夫球道木3.jpg','15°/43英寸/碳素SR杆身',89,38,38,89,'购买时间1','17','周凯','13678901234','会员等级1',1,'2026-04-06 18:16:33','取消原因1','是',''),(2,'2026-04-06 10:16:33','装备编号2','高尔夫一号木','球杆','upload/zhuangbeiquxiao_高尔夫一号木1.jpg,upload/zhuangbeiquxiao_高尔夫一号木2.jpg,upload/zhuangbeiquxiao_高尔夫一号木3.jpg','10.5°/45英寸/碳素R杆身',88,36,36,88,'购买时间2','18','吴芳','15178901234','会员等级2',2,'2026-04-06 18:16:33','取消原因2','是',''),(3,'2026-04-06 10:16:33','装备编号3','高尔夫推杆','球杆','upload/zhuangbeiquxiao_高尔夫推杆1.jpg,upload/zhuangbeiquxiao_高尔夫推杆2.jpg,upload/zhuangbeiquxiao_高尔夫推杆3.jpg','34英寸/一字型杆头',156,45,45,156,'购买时间3','13','王浩','13023456789','会员等级3',3,'2026-04-06 18:16:33','取消原因3','是',''),(4,'2026-04-06 10:16:33','装备编号4','高尔夫高尔夫手套','配件','upload/zhuangbeiquxiao_高尔夫高尔夫手套1.jpg,upload/zhuangbeiquxiao_高尔夫高尔夫手套2.jpg,upload/zhuangbeiquxiao_高尔夫高尔夫手套3.jpg','左手/24码/小羊皮材质',92,66,66,92,'购买时间4','15','赵阳','15267890123','会员等级4',4,'2026-04-06 18:16:33','取消原因4','是',''),(5,'2026-04-06 10:16:33','装备编号5','高尔夫挖起杆','球杆','upload/zhuangbeiquxiao_高尔夫挖起杆1.jpg,upload/zhuangbeiquxiao_高尔夫挖起杆2.jpg,upload/zhuangbeiquxiao_高尔夫挖起杆3.jpg','56°沙坑杆/35.5英寸',127,68,68,127,'购买时间5','14','陈曦','13890123456','会员等级5',5,'2026-04-06 18:16:33','取消原因5','是',''),(6,'2026-04-06 10:16:33','装备编号6','高尔夫双层比赛球','球','upload/zhuangbeiquxiao_高尔夫双层比赛球1.jpg,upload/zhuangbeiquxiao_高尔夫双层比赛球2.jpg,upload/zhuangbeiquxiao_高尔夫双层比赛球3.jpg','双层结构/直径42.67mm',178,95,95,178,'购买时间6','16','刘敏','15212345678','会员等级6',6,'2026-04-06 18:16:33','取消原因6','是',''),(7,'2026-04-06 10:16:33','装备编号7','高尔夫7号铁杆','球杆','upload/zhuangbeiquxiao_高尔夫7号铁杆1.jpg,upload/zhuangbeiquxiao_高尔夫7号铁杆2.jpg,upload/zhuangbeiquxiao_高尔夫7号铁杆3.jpg','37°/37.5英寸/碳素R杆身',111,24,24,111,'购买时间7','12','李娜','15187654321','会员等级7',7,'2026-04-06 18:16:33','取消原因7','是',''),(8,'2026-04-06 10:16:33','装备编号8','高尔夫伸缩球包','装备包','upload/zhuangbeiquxiao_高尔夫伸缩球包1.jpg,upload/zhuangbeiquxiao_高尔夫伸缩球包2.jpg,upload/zhuangbeiquxiao_高尔夫伸缩球包3.jpg','9.5英寸/14格分隔',115,37,37,115,'购买时间8','11','张强','13812345678','会员等级8',8,'2026-04-06 18:16:33','取消原因8','是','');
/*!40000 ALTER TABLE `zhuangbeiquxiao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhuangbeituikuan`
--

DROP TABLE IF EXISTS `zhuangbeituikuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhuangbeituikuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhuangbeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备编号',
  `zhuangbeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备名称',
  `zhuangbeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '装备类型',
  `zhuangbeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '装备图片',
  `zhuangbeiguige` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备规格',
  `zhuangbeijiage` double DEFAULT NULL COMMENT '装备价格',
  `kucunshuliang` int(11) DEFAULT NULL COMMENT '购买数量',
  `jifenyue` double DEFAULT NULL COMMENT '积分抵扣',
  `zongfeiyong` double DEFAULT NULL COMMENT '总费用',
  `goumaishijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '购买时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `yonghujifen` double DEFAULT NULL COMMENT '用户积分',
  `tuikuanshijian` datetime DEFAULT NULL COMMENT '退款时间',
  `tuikuanyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '退款原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='装备退款';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhuangbeituikuan`
--

LOCK TABLES `zhuangbeituikuan` WRITE;
/*!40000 ALTER TABLE `zhuangbeituikuan` DISABLE KEYS */;
INSERT INTO `zhuangbeituikuan` VALUES (1,'2026-04-06 10:16:33','装备编号1','高尔夫球道木','球杆','upload/zhuangbeituikuan_高尔夫球道木1.jpg,upload/zhuangbeituikuan_高尔夫球道木2.jpg,upload/zhuangbeituikuan_高尔夫球道木3.jpg','15°/43英寸/碳素SR杆身',89,38,38,89,'购买时间1','17','周凯','13678901234','会员等级1',1,'2026-04-06 18:16:33','退款原因1','是',''),(2,'2026-04-06 10:16:33','装备编号2','高尔夫一号木','球杆','upload/zhuangbeituikuan_高尔夫一号木1.jpg,upload/zhuangbeituikuan_高尔夫一号木2.jpg,upload/zhuangbeituikuan_高尔夫一号木3.jpg','10.5°/45英寸/碳素R杆身',88,36,36,88,'购买时间2','18','吴芳','15178901234','会员等级2',2,'2026-04-06 18:16:33','退款原因2','是',''),(3,'2026-04-06 10:16:33','装备编号3','高尔夫推杆','球杆','upload/zhuangbeituikuan_高尔夫推杆1.jpg,upload/zhuangbeituikuan_高尔夫推杆2.jpg,upload/zhuangbeituikuan_高尔夫推杆3.jpg','34英寸/一字型杆头',156,45,45,156,'购买时间3','13','王浩','13023456789','会员等级3',3,'2026-04-06 18:16:33','退款原因3','是',''),(4,'2026-04-06 10:16:33','装备编号4','高尔夫高尔夫手套','配件','upload/zhuangbeituikuan_高尔夫高尔夫手套1.jpg,upload/zhuangbeituikuan_高尔夫高尔夫手套2.jpg,upload/zhuangbeituikuan_高尔夫高尔夫手套3.jpg','左手/24码/小羊皮材质',92,66,66,92,'购买时间4','15','赵阳','15267890123','会员等级4',4,'2026-04-06 18:16:33','退款原因4','是',''),(5,'2026-04-06 10:16:33','装备编号5','高尔夫挖起杆','球杆','upload/zhuangbeituikuan_高尔夫挖起杆1.jpg,upload/zhuangbeituikuan_高尔夫挖起杆2.jpg,upload/zhuangbeituikuan_高尔夫挖起杆3.jpg','56°沙坑杆/35.5英寸',127,68,68,127,'购买时间5','14','陈曦','13890123456','会员等级5',5,'2026-04-06 18:16:33','退款原因5','是',''),(6,'2026-04-06 10:16:33','装备编号6','高尔夫双层比赛球','球','upload/zhuangbeituikuan_高尔夫双层比赛球1.jpg,upload/zhuangbeituikuan_高尔夫双层比赛球2.jpg,upload/zhuangbeituikuan_高尔夫双层比赛球3.jpg','双层结构/直径42.67mm',178,95,95,178,'购买时间6','16','刘敏','15212345678','会员等级6',6,'2026-04-06 18:16:33','退款原因6','是',''),(7,'2026-04-06 10:16:33','装备编号7','高尔夫7号铁杆','球杆','upload/zhuangbeituikuan_高尔夫7号铁杆1.jpg,upload/zhuangbeituikuan_高尔夫7号铁杆2.jpg,upload/zhuangbeituikuan_高尔夫7号铁杆3.jpg','37°/37.5英寸/碳素R杆身',111,24,24,111,'购买时间7','12','李娜','15187654321','会员等级7',7,'2026-04-06 18:16:33','退款原因7','是',''),(8,'2026-04-06 10:16:33','装备编号8','高尔夫伸缩球包','装备包','upload/zhuangbeituikuan_高尔夫伸缩球包1.jpg,upload/zhuangbeituikuan_高尔夫伸缩球包2.jpg,upload/zhuangbeituikuan_高尔夫伸缩球包3.jpg','9.5英寸/14格分隔',115,37,37,115,'购买时间8','11','张强','13812345678','会员等级8',8,'2026-04-06 18:16:33','退款原因8','是','');
/*!40000 ALTER TABLE `zhuangbeituikuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhuangbeixinxi`
--

DROP TABLE IF EXISTS `zhuangbeixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhuangbeixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhuangbeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备编号',
  `zhuangbeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备名称',
  `zhuangbeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '装备类型',
  `zhuangbeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '装备图片',
  `zhuangbeiguige` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备规格',
  `zhuangbeijiage` double DEFAULT NULL COMMENT '装备价格',
  `zulinjiage` double DEFAULT NULL COMMENT '租赁价格',
  `kucunshuliang` int(11) DEFAULT NULL COMMENT '库存数量',
  `zhuyishixiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '注意事项',
  `zhuangbeixiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '装备详情',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `totalscore` double DEFAULT '0' COMMENT '评分',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zhuangbeibianhao` (`zhuangbeibianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='装备信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhuangbeixinxi`
--

LOCK TABLES `zhuangbeixinxi` WRITE;
/*!40000 ALTER TABLE `zhuangbeixinxi` DISABLE KEYS */;
INSERT INTO `zhuangbeixinxi` VALUES (1,'2026-04-06 10:16:33','1111111111','高尔夫球道木','球杆','upload/zhuangbeixinxi_高尔夫球道木1.jpg,upload/zhuangbeixinxi_高尔夫球道木2.jpg,upload/zhuangbeixinxi_高尔夫球道木3.jpg','15°/43英寸/碳素SR杆身',89,89,38,'挥杆平面保持稳定，避免捞球','用于长距离第二杆，适合球道上进攻果岭',0,0,1),(2,'2026-04-06 10:16:33','2222222222','高尔夫一号木','球杆','upload/zhuangbeixinxi_高尔夫一号木1.jpg,upload/zhuangbeixinxi_高尔夫一号木2.jpg,upload/zhuangbeixinxi_高尔夫一号木3.jpg','10.5°/45英寸/碳素R杆身',88,88,36,'避免过度发力挥杆，防止杆面闭合导致右曲','主打远距离开球，高容错率设计，适合大部分球友',0,0,2),(3,'2026-04-06 10:16:33','3333333333','高尔夫推杆','球杆','upload/zhuangbeixinxi_高尔夫推杆1.jpg,upload/zhuangbeixinxi_高尔夫推杆2.jpg,upload/zhuangbeixinxi_高尔夫推杆3.jpg','34英寸/一字型杆头',156,156,45,'保持头部稳定，直线推送','果岭推球入洞专用，强调手感与方向控制',0,0,3),(4,'2026-04-06 10:16:33','4444444444','高尔夫高尔夫手套','配件','upload/zhuangbeixinxi_高尔夫高尔夫手套1.jpg,upload/zhuangbeixinxi_高尔夫高尔夫手套2.jpg,upload/zhuangbeixinxi_高尔夫高尔夫手套3.jpg','左手/24码/小羊皮材质',92,92,66,'保持干燥，汗湿及时更换防滑','提升握杆稳定性，减少手部摩擦，防止起茧',0,0,4),(5,'2026-04-06 10:16:33','5555555555','高尔夫挖起杆','球杆','upload/zhuangbeixinxi_高尔夫挖起杆1.jpg,upload/zhuangbeixinxi_高尔夫挖起杆2.jpg,upload/zhuangbeixinxi_高尔夫挖起杆3.jpg','56°沙坑杆/35.5英寸',127,127,68,'打开杆面，利用反弹角切球','果岭周边切杆、沙坑救球专用，短杆精准控制',0,0,5),(6,'2026-04-06 10:16:33','6666666666','高尔夫双层比赛球','球','upload/zhuangbeixinxi_高尔夫双层比赛球1.jpg,upload/zhuangbeixinxi_高尔夫双层比赛球2.jpg,upload/zhuangbeixinxi_高尔夫双层比赛球3.jpg','双层结构/直径42.67mm',178,178,95,'避免高温暴晒，防止变形','远距离飞行稳定，适合业余比赛日常使用',0,0,6),(7,'2026-04-06 10:16:33','7777777777','高尔夫7号铁杆','球杆','upload/zhuangbeixinxi_高尔夫7号铁杆1.jpg,upload/zhuangbeixinxi_高尔夫7号铁杆2.jpg,upload/zhuangbeixinxi_高尔夫7号铁杆3.jpg','37°/37.5英寸/碳素R杆身',111,111,24,'重心下沉，保持杆面方正','中距离全能铁杆，练习常用，易掌握',0,0,7),(8,'2026-04-06 10:16:33','8888888888','高尔夫伸缩球包','装备包','upload/zhuangbeixinxi_高尔夫伸缩球包1.jpg,upload/zhuangbeixinxi_高尔夫伸缩球包2.jpg,upload/zhuangbeixinxi_高尔夫伸缩球包3.jpg','9.5英寸/14格分隔',115,115,37,'避免超重托运，贵重物品随身','可装14支球杆，轻便耐磨，适合下场携带',0,0,8);
/*!40000 ALTER TABLE `zhuangbeixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zujiedingdan`
--

DROP TABLE IF EXISTS `zujiedingdan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zujiedingdan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zujiebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '租借编号',
  `zhuangbeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备编号',
  `zhuangbeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备名称',
  `zhuangbeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '装备类型',
  `zhuangbeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '装备图片',
  `zhuangbeiguige` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备规格',
  `zulinjiage` double DEFAULT NULL COMMENT '租赁价格',
  `kucunshuliang` int(11) DEFAULT NULL COMMENT '租借数量',
  `jifenyue` double DEFAULT NULL COMMENT '积分抵扣',
  `zujiefeiyong` double DEFAULT NULL COMMENT '租借费用',
  `zujieshijian` datetime DEFAULT NULL COMMENT '租借时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `yonghujifen` double DEFAULT NULL COMMENT '用户积分',
  `zujiezhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '租借状态',
  `ispay` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zujiebianhao` (`zujiebianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='租借订单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zujiedingdan`
--

LOCK TABLES `zujiedingdan` WRITE;
/*!40000 ALTER TABLE `zujiedingdan` DISABLE KEYS */;
INSERT INTO `zujiedingdan` VALUES (1,'2026-04-06 10:16:33','1111111111','装备编号1','高尔夫球道木','球杆','upload/zujiedingdan_高尔夫球道木1.jpg,upload/zujiedingdan_高尔夫球道木2.jpg,upload/zujiedingdan_高尔夫球道木3.jpg','15°/43英寸/碳素SR杆身',89,38,38,89,'2026-04-06 18:16:33','17','周凯','13678901234','会员等级1',1,'已归还','已支付'),(2,'2026-04-06 10:16:33','2222222222','装备编号2','高尔夫一号木','球杆','upload/zujiedingdan_高尔夫一号木1.jpg,upload/zujiedingdan_高尔夫一号木2.jpg,upload/zujiedingdan_高尔夫一号木3.jpg','10.5°/45英寸/碳素R杆身',88,36,36,88,'2026-04-06 18:16:33','18','吴芳','15178901234','会员等级2',2,'已归还','已支付'),(3,'2026-04-06 10:16:33','3333333333','装备编号3','高尔夫推杆','球杆','upload/zujiedingdan_高尔夫推杆1.jpg,upload/zujiedingdan_高尔夫推杆2.jpg,upload/zujiedingdan_高尔夫推杆3.jpg','34英寸/一字型杆头',156,45,45,156,'2026-04-06 18:16:33','13','王浩','13023456789','会员等级3',3,'已归还','已支付'),(4,'2026-04-06 10:16:33','4444444444','装备编号4','高尔夫高尔夫手套','配件','upload/zujiedingdan_高尔夫高尔夫手套1.jpg,upload/zujiedingdan_高尔夫高尔夫手套2.jpg,upload/zujiedingdan_高尔夫高尔夫手套3.jpg','左手/24码/小羊皮材质',92,66,66,92,'2026-04-06 18:16:33','15','赵阳','15267890123','会员等级4',4,'已归还','已支付'),(5,'2026-04-06 10:16:33','5555555555','装备编号5','高尔夫挖起杆','球杆','upload/zujiedingdan_高尔夫挖起杆1.jpg,upload/zujiedingdan_高尔夫挖起杆2.jpg,upload/zujiedingdan_高尔夫挖起杆3.jpg','56°沙坑杆/35.5英寸',127,68,68,127,'2026-04-06 18:16:33','14','陈曦','13890123456','会员等级5',5,'已归还','已支付'),(6,'2026-04-06 10:16:33','6666666666','装备编号6','高尔夫双层比赛球','球','upload/zujiedingdan_高尔夫双层比赛球1.jpg,upload/zujiedingdan_高尔夫双层比赛球2.jpg,upload/zujiedingdan_高尔夫双层比赛球3.jpg','双层结构/直径42.67mm',178,95,95,178,'2026-04-06 18:16:33','16','刘敏','15212345678','会员等级6',6,'已归还','已支付'),(7,'2026-04-06 10:16:33','7777777777','装备编号7','高尔夫7号铁杆','球杆','upload/zujiedingdan_高尔夫7号铁杆1.jpg,upload/zujiedingdan_高尔夫7号铁杆2.jpg,upload/zujiedingdan_高尔夫7号铁杆3.jpg','37°/37.5英寸/碳素R杆身',111,24,24,111,'2026-04-06 18:16:33','12','李娜','15187654321','会员等级7',7,'已归还','已支付'),(8,'2026-04-06 10:16:33','8888888888','装备编号8','高尔夫伸缩球包','装备包','upload/zujiedingdan_高尔夫伸缩球包1.jpg,upload/zujiedingdan_高尔夫伸缩球包2.jpg,upload/zujiedingdan_高尔夫伸缩球包3.jpg','9.5英寸/14格分隔',115,37,37,115,'2026-04-06 18:16:33','11','张强','13812345678','会员等级8',8,'已归还','已支付');
/*!40000 ALTER TABLE `zujiedingdan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zujieguihai`
--

DROP TABLE IF EXISTS `zujieguihai`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zujieguihai` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zujiebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '租借编号',
  `zhuangbeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备编号',
  `zhuangbeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备名称',
  `zhuangbeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '装备类型',
  `zhuangbeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '装备图片',
  `zhuangbeiguige` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备规格',
  `zhuangbeijiage` double DEFAULT NULL COMMENT '装备价格',
  `kucunshuliang` int(11) DEFAULT NULL COMMENT '归还数量',
  `jifenyue` double DEFAULT NULL COMMENT '积分抵扣',
  `zujiefeiyong` double DEFAULT NULL COMMENT '租借费用',
  `zujieshijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '租借时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `guihaishijian` datetime DEFAULT NULL COMMENT '归还时间',
  `guihaibeizhu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '归还备注',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='租借归还';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zujieguihai`
--

LOCK TABLES `zujieguihai` WRITE;
/*!40000 ALTER TABLE `zujieguihai` DISABLE KEYS */;
INSERT INTO `zujieguihai` VALUES (1,'2026-04-06 10:16:33','租借编号1','装备编号1','高尔夫球道木','球杆','upload/zujieguihai_高尔夫球道木1.jpg,upload/zujieguihai_高尔夫球道木2.jpg,upload/zujieguihai_高尔夫球道木3.jpg','15°/43英寸/碳素SR杆身',89,38,38,89,'租借时间1','17','周凯','13678901234','会员等级1','2026-04-06 18:16:33','归还备注1','是',''),(2,'2026-04-06 10:16:33','租借编号2','装备编号2','高尔夫一号木','球杆','upload/zujieguihai_高尔夫一号木1.jpg,upload/zujieguihai_高尔夫一号木2.jpg,upload/zujieguihai_高尔夫一号木3.jpg','10.5°/45英寸/碳素R杆身',88,36,36,88,'租借时间2','18','吴芳','15178901234','会员等级2','2026-04-06 18:16:33','归还备注2','是',''),(3,'2026-04-06 10:16:33','租借编号3','装备编号3','高尔夫推杆','球杆','upload/zujieguihai_高尔夫推杆1.jpg,upload/zujieguihai_高尔夫推杆2.jpg,upload/zujieguihai_高尔夫推杆3.jpg','34英寸/一字型杆头',156,45,45,156,'租借时间3','13','王浩','13023456789','会员等级3','2026-04-06 18:16:33','归还备注3','是',''),(4,'2026-04-06 10:16:33','租借编号4','装备编号4','高尔夫高尔夫手套','配件','upload/zujieguihai_高尔夫高尔夫手套1.jpg,upload/zujieguihai_高尔夫高尔夫手套2.jpg,upload/zujieguihai_高尔夫高尔夫手套3.jpg','左手/24码/小羊皮材质',92,66,66,92,'租借时间4','15','赵阳','15267890123','会员等级4','2026-04-06 18:16:33','归还备注4','是',''),(5,'2026-04-06 10:16:33','租借编号5','装备编号5','高尔夫挖起杆','球杆','upload/zujieguihai_高尔夫挖起杆1.jpg,upload/zujieguihai_高尔夫挖起杆2.jpg,upload/zujieguihai_高尔夫挖起杆3.jpg','56°沙坑杆/35.5英寸',127,68,68,127,'租借时间5','14','陈曦','13890123456','会员等级5','2026-04-06 18:16:33','归还备注5','是',''),(6,'2026-04-06 10:16:33','租借编号6','装备编号6','高尔夫双层比赛球','球','upload/zujieguihai_高尔夫双层比赛球1.jpg,upload/zujieguihai_高尔夫双层比赛球2.jpg,upload/zujieguihai_高尔夫双层比赛球3.jpg','双层结构/直径42.67mm',178,95,95,178,'租借时间6','16','刘敏','15212345678','会员等级6','2026-04-06 18:16:33','归还备注6','是',''),(7,'2026-04-06 10:16:33','租借编号7','装备编号7','高尔夫7号铁杆','球杆','upload/zujieguihai_高尔夫7号铁杆1.jpg,upload/zujieguihai_高尔夫7号铁杆2.jpg,upload/zujieguihai_高尔夫7号铁杆3.jpg','37°/37.5英寸/碳素R杆身',111,24,24,111,'租借时间7','12','李娜','15187654321','会员等级7','2026-04-06 18:16:33','归还备注7','是',''),(8,'2026-04-06 10:16:33','租借编号8','装备编号8','高尔夫伸缩球包','装备包','upload/zujieguihai_高尔夫伸缩球包1.jpg,upload/zujieguihai_高尔夫伸缩球包2.jpg,upload/zujieguihai_高尔夫伸缩球包3.jpg','9.5英寸/14格分隔',115,37,37,115,'租借时间8','11','张强','13812345678','会员等级8','2026-04-06 18:16:33','归还备注8','是','');
/*!40000 ALTER TABLE `zujieguihai` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zujiequxiao`
--

DROP TABLE IF EXISTS `zujiequxiao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zujiequxiao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zujiebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '租借编号',
  `zhuangbeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备编号',
  `zhuangbeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备名称',
  `zhuangbeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '装备类型',
  `zhuangbeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '装备图片',
  `zhuangbeiguige` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备规格',
  `zulinjiage` double DEFAULT NULL COMMENT '租赁价格',
  `kucunshuliang` int(11) DEFAULT NULL COMMENT '租借数量',
  `jifenyue` double DEFAULT NULL COMMENT '积分抵扣',
  `zujiefeiyong` double DEFAULT NULL COMMENT '租借费用',
  `zujieshijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '租借时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `quxiaoshijian` datetime DEFAULT NULL COMMENT '取消时间',
  `quxiaoyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '取消原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='租借取消';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zujiequxiao`
--

LOCK TABLES `zujiequxiao` WRITE;
/*!40000 ALTER TABLE `zujiequxiao` DISABLE KEYS */;
INSERT INTO `zujiequxiao` VALUES (1,'2026-04-06 10:16:33','租借编号1','装备编号1','高尔夫球道木','球杆','upload/zujiequxiao_高尔夫球道木1.jpg,upload/zujiequxiao_高尔夫球道木2.jpg,upload/zujiequxiao_高尔夫球道木3.jpg','15°/43英寸/碳素SR杆身',89,38,38,89,'租借时间1','17','周凯','13678901234','会员等级1','2026-04-06 18:16:33','取消原因1','是',''),(2,'2026-04-06 10:16:33','租借编号2','装备编号2','高尔夫一号木','球杆','upload/zujiequxiao_高尔夫一号木1.jpg,upload/zujiequxiao_高尔夫一号木2.jpg,upload/zujiequxiao_高尔夫一号木3.jpg','10.5°/45英寸/碳素R杆身',88,36,36,88,'租借时间2','18','吴芳','15178901234','会员等级2','2026-04-06 18:16:33','取消原因2','是',''),(3,'2026-04-06 10:16:33','租借编号3','装备编号3','高尔夫推杆','球杆','upload/zujiequxiao_高尔夫推杆1.jpg,upload/zujiequxiao_高尔夫推杆2.jpg,upload/zujiequxiao_高尔夫推杆3.jpg','34英寸/一字型杆头',156,45,45,156,'租借时间3','13','王浩','13023456789','会员等级3','2026-04-06 18:16:33','取消原因3','是',''),(4,'2026-04-06 10:16:33','租借编号4','装备编号4','高尔夫高尔夫手套','配件','upload/zujiequxiao_高尔夫高尔夫手套1.jpg,upload/zujiequxiao_高尔夫高尔夫手套2.jpg,upload/zujiequxiao_高尔夫高尔夫手套3.jpg','左手/24码/小羊皮材质',92,66,66,92,'租借时间4','15','赵阳','15267890123','会员等级4','2026-04-06 18:16:33','取消原因4','是',''),(5,'2026-04-06 10:16:33','租借编号5','装备编号5','高尔夫挖起杆','球杆','upload/zujiequxiao_高尔夫挖起杆1.jpg,upload/zujiequxiao_高尔夫挖起杆2.jpg,upload/zujiequxiao_高尔夫挖起杆3.jpg','56°沙坑杆/35.5英寸',127,68,68,127,'租借时间5','14','陈曦','13890123456','会员等级5','2026-04-06 18:16:33','取消原因5','是',''),(6,'2026-04-06 10:16:33','租借编号6','装备编号6','高尔夫双层比赛球','球','upload/zujiequxiao_高尔夫双层比赛球1.jpg,upload/zujiequxiao_高尔夫双层比赛球2.jpg,upload/zujiequxiao_高尔夫双层比赛球3.jpg','双层结构/直径42.67mm',178,95,95,178,'租借时间6','16','刘敏','15212345678','会员等级6','2026-04-06 18:16:33','取消原因6','是',''),(7,'2026-04-06 10:16:33','租借编号7','装备编号7','高尔夫7号铁杆','球杆','upload/zujiequxiao_高尔夫7号铁杆1.jpg,upload/zujiequxiao_高尔夫7号铁杆2.jpg,upload/zujiequxiao_高尔夫7号铁杆3.jpg','37°/37.5英寸/碳素R杆身',111,24,24,111,'租借时间7','12','李娜','15187654321','会员等级7','2026-04-06 18:16:33','取消原因7','是',''),(8,'2026-04-06 10:16:33','租借编号8','装备编号8','高尔夫伸缩球包','装备包','upload/zujiequxiao_高尔夫伸缩球包1.jpg,upload/zujiequxiao_高尔夫伸缩球包2.jpg,upload/zujiequxiao_高尔夫伸缩球包3.jpg','9.5英寸/14格分隔',115,37,37,115,'租借时间8','11','张强','13812345678','会员等级8','2026-04-06 18:16:33','取消原因8','是','');
/*!40000 ALTER TABLE `zujiequxiao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zujietuikuan`
--

DROP TABLE IF EXISTS `zujietuikuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zujietuikuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zujiebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '租借编号',
  `zhuangbeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备编号',
  `zhuangbeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备名称',
  `zhuangbeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '装备类型',
  `zhuangbeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '装备图片',
  `zhuangbeiguige` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装备规格',
  `zulinjiage` double DEFAULT NULL COMMENT '租赁价格',
  `kucunshuliang` int(11) DEFAULT NULL COMMENT '租借数量',
  `jifenyue` double DEFAULT NULL COMMENT '积分抵扣',
  `zujiefeiyong` double DEFAULT NULL COMMENT '租借费用',
  `zujieshijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '租借时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `shoujihao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `huiyuandengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '会员等级',
  `tuikuanshijian` datetime DEFAULT NULL COMMENT '退款时间',
  `tuikuanyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '退款原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='租借退款';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zujietuikuan`
--

LOCK TABLES `zujietuikuan` WRITE;
/*!40000 ALTER TABLE `zujietuikuan` DISABLE KEYS */;
INSERT INTO `zujietuikuan` VALUES (1,'2026-04-06 10:16:33','租借编号1','装备编号1','高尔夫球道木','球杆','upload/zujietuikuan_高尔夫球道木1.jpg,upload/zujietuikuan_高尔夫球道木2.jpg,upload/zujietuikuan_高尔夫球道木3.jpg','15°/43英寸/碳素SR杆身',89,38,38,89,'租借时间1','17','周凯','13678901234','会员等级1','2026-04-06 18:16:33','退款原因1','是',''),(2,'2026-04-06 10:16:33','租借编号2','装备编号2','高尔夫一号木','球杆','upload/zujietuikuan_高尔夫一号木1.jpg,upload/zujietuikuan_高尔夫一号木2.jpg,upload/zujietuikuan_高尔夫一号木3.jpg','10.5°/45英寸/碳素R杆身',88,36,36,88,'租借时间2','18','吴芳','15178901234','会员等级2','2026-04-06 18:16:33','退款原因2','是',''),(3,'2026-04-06 10:16:33','租借编号3','装备编号3','高尔夫推杆','球杆','upload/zujietuikuan_高尔夫推杆1.jpg,upload/zujietuikuan_高尔夫推杆2.jpg,upload/zujietuikuan_高尔夫推杆3.jpg','34英寸/一字型杆头',156,45,45,156,'租借时间3','13','王浩','13023456789','会员等级3','2026-04-06 18:16:33','退款原因3','是',''),(4,'2026-04-06 10:16:33','租借编号4','装备编号4','高尔夫高尔夫手套','配件','upload/zujietuikuan_高尔夫高尔夫手套1.jpg,upload/zujietuikuan_高尔夫高尔夫手套2.jpg,upload/zujietuikuan_高尔夫高尔夫手套3.jpg','左手/24码/小羊皮材质',92,66,66,92,'租借时间4','15','赵阳','15267890123','会员等级4','2026-04-06 18:16:33','退款原因4','是',''),(5,'2026-04-06 10:16:33','租借编号5','装备编号5','高尔夫挖起杆','球杆','upload/zujietuikuan_高尔夫挖起杆1.jpg,upload/zujietuikuan_高尔夫挖起杆2.jpg,upload/zujietuikuan_高尔夫挖起杆3.jpg','56°沙坑杆/35.5英寸',127,68,68,127,'租借时间5','14','陈曦','13890123456','会员等级5','2026-04-06 18:16:33','退款原因5','是',''),(6,'2026-04-06 10:16:33','租借编号6','装备编号6','高尔夫双层比赛球','球','upload/zujietuikuan_高尔夫双层比赛球1.jpg,upload/zujietuikuan_高尔夫双层比赛球2.jpg,upload/zujietuikuan_高尔夫双层比赛球3.jpg','双层结构/直径42.67mm',178,95,95,178,'租借时间6','16','刘敏','15212345678','会员等级6','2026-04-06 18:16:33','退款原因6','是',''),(7,'2026-04-06 10:16:33','租借编号7','装备编号7','高尔夫7号铁杆','球杆','upload/zujietuikuan_高尔夫7号铁杆1.jpg,upload/zujietuikuan_高尔夫7号铁杆2.jpg,upload/zujietuikuan_高尔夫7号铁杆3.jpg','37°/37.5英寸/碳素R杆身',111,24,24,111,'租借时间7','12','李娜','15187654321','会员等级7','2026-04-06 18:16:33','退款原因7','是',''),(8,'2026-04-06 10:16:33','租借编号8','装备编号8','高尔夫伸缩球包','装备包','upload/zujietuikuan_高尔夫伸缩球包1.jpg,upload/zujietuikuan_高尔夫伸缩球包2.jpg,upload/zujietuikuan_高尔夫伸缩球包3.jpg','9.5英寸/14格分隔',115,37,37,115,'租借时间8','11','张强','13812345678','会员等级8','2026-04-06 18:16:33','退款原因8','是','');
/*!40000 ALTER TABLE `zujietuikuan` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-04-06 21:01:57
