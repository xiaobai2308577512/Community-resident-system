/*
 Navicat Premium Dump SQL

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80038 (8.0.38)
 Source Host           : localhost:3306
 Source Schema         : community_db

 Target Server Type    : MySQL
 Target Server Version : 80038 (8.0.38)
 File Encoding         : 65001

 Date: 18/06/2026 10:58:27
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for activity_enrollment
-- ----------------------------
DROP TABLE IF EXISTS `activity_enrollment`;
CREATE TABLE `activity_enrollment`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `activity_id` bigint NOT NULL,
  `enrolled_at` datetime(6) NOT NULL,
  `resident_id` bigint NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UKfsablw6g0wp6tl09ycgo2mkwj`(`activity_id` ASC, `resident_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 99 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of activity_enrollment
-- ----------------------------
INSERT INTO `activity_enrollment` VALUES (1, 1, '2026-06-15 09:00:24.394732', 1);
INSERT INTO `activity_enrollment` VALUES (2, 1, '2026-06-15 09:00:24.400733', 2);
INSERT INTO `activity_enrollment` VALUES (3, 1, '2026-06-15 09:00:24.406050', 3);
INSERT INTO `activity_enrollment` VALUES (4, 1, '2026-06-15 09:00:24.412670', 4);
INSERT INTO `activity_enrollment` VALUES (5, 1, '2026-06-15 09:00:24.417669', 5);
INSERT INTO `activity_enrollment` VALUES (6, 1, '2026-06-15 09:00:24.422748', 6);
INSERT INTO `activity_enrollment` VALUES (7, 1, '2026-06-15 09:00:24.427757', 7);
INSERT INTO `activity_enrollment` VALUES (8, 1, '2026-06-15 09:00:24.432756', 8);
INSERT INTO `activity_enrollment` VALUES (9, 1, '2026-06-15 09:00:24.436757', 9);
INSERT INTO `activity_enrollment` VALUES (10, 1, '2026-06-15 09:00:24.441233', 10);
INSERT INTO `activity_enrollment` VALUES (11, 2, '2026-06-15 09:00:24.446267', 1);
INSERT INTO `activity_enrollment` VALUES (12, 2, '2026-06-15 09:00:24.451268', 2);
INSERT INTO `activity_enrollment` VALUES (13, 2, '2026-06-15 09:00:24.456271', 3);
INSERT INTO `activity_enrollment` VALUES (14, 2, '2026-06-15 09:00:24.460780', 4);
INSERT INTO `activity_enrollment` VALUES (15, 2, '2026-06-15 09:00:24.465134', 5);
INSERT INTO `activity_enrollment` VALUES (16, 2, '2026-06-15 09:00:24.470141', 6);
INSERT INTO `activity_enrollment` VALUES (17, 2, '2026-06-15 09:00:24.474921', 7);
INSERT INTO `activity_enrollment` VALUES (18, 2, '2026-06-15 09:00:24.478932', 8);
INSERT INTO `activity_enrollment` VALUES (19, 2, '2026-06-15 09:00:24.483312', 9);
INSERT INTO `activity_enrollment` VALUES (20, 2, '2026-06-15 09:00:24.488132', 10);
INSERT INTO `activity_enrollment` VALUES (21, 2, '2026-06-15 09:00:24.492351', 11);
INSERT INTO `activity_enrollment` VALUES (22, 2, '2026-06-15 09:00:24.496361', 12);
INSERT INTO `activity_enrollment` VALUES (23, 3, '2026-06-15 09:00:24.501360', 1);
INSERT INTO `activity_enrollment` VALUES (24, 3, '2026-06-15 09:00:24.506360', 2);
INSERT INTO `activity_enrollment` VALUES (25, 3, '2026-06-15 09:00:24.511363', 3);
INSERT INTO `activity_enrollment` VALUES (26, 3, '2026-06-15 09:00:24.516367', 4);
INSERT INTO `activity_enrollment` VALUES (27, 3, '2026-06-15 09:00:24.521368', 5);
INSERT INTO `activity_enrollment` VALUES (28, 3, '2026-06-15 09:00:24.526328', 6);
INSERT INTO `activity_enrollment` VALUES (29, 3, '2026-06-15 09:00:24.530331', 7);
INSERT INTO `activity_enrollment` VALUES (30, 3, '2026-06-15 09:00:24.534329', 8);
INSERT INTO `activity_enrollment` VALUES (31, 3, '2026-06-15 09:00:24.538613', 9);
INSERT INTO `activity_enrollment` VALUES (32, 4, '2026-06-15 09:00:24.542840', 1);
INSERT INTO `activity_enrollment` VALUES (33, 4, '2026-06-15 09:00:24.546289', 2);
INSERT INTO `activity_enrollment` VALUES (34, 4, '2026-06-15 09:00:24.551710', 4);
INSERT INTO `activity_enrollment` VALUES (35, 4, '2026-06-15 09:00:24.556852', 8);
INSERT INTO `activity_enrollment` VALUES (36, 4, '2026-06-15 09:00:24.560863', 13);
INSERT INTO `activity_enrollment` VALUES (37, 4, '2026-06-15 09:00:24.565312', 14);
INSERT INTO `activity_enrollment` VALUES (38, 4, '2026-06-15 09:00:24.569742', 15);
INSERT INTO `activity_enrollment` VALUES (39, 4, '2026-06-15 09:00:24.574044', 22);
INSERT INTO `activity_enrollment` VALUES (40, 5, '2026-06-15 09:00:24.578517', 1);
INSERT INTO `activity_enrollment` VALUES (41, 5, '2026-06-15 09:00:24.583111', 2);
INSERT INTO `activity_enrollment` VALUES (42, 5, '2026-06-15 09:00:24.587544', 3);
INSERT INTO `activity_enrollment` VALUES (43, 5, '2026-06-15 09:00:24.591989', 4);
INSERT INTO `activity_enrollment` VALUES (44, 5, '2026-06-15 09:00:24.597001', 5);
INSERT INTO `activity_enrollment` VALUES (45, 6, '2026-06-15 09:00:24.601000', 1);
INSERT INTO `activity_enrollment` VALUES (46, 6, '2026-06-15 09:00:24.608962', 2);
INSERT INTO `activity_enrollment` VALUES (47, 6, '2026-06-15 09:00:24.614962', 3);
INSERT INTO `activity_enrollment` VALUES (48, 6, '2026-06-15 09:00:24.618961', 11);
INSERT INTO `activity_enrollment` VALUES (49, 6, '2026-06-15 09:00:24.625288', 13);
INSERT INTO `activity_enrollment` VALUES (50, 6, '2026-06-15 09:00:24.632297', 14);
INSERT INTO `activity_enrollment` VALUES (51, 7, '2026-06-15 09:00:24.636615', 1);
INSERT INTO `activity_enrollment` VALUES (52, 7, '2026-06-15 09:00:24.639622', 2);
INSERT INTO `activity_enrollment` VALUES (53, 7, '2026-06-15 09:00:24.644766', 3);
INSERT INTO `activity_enrollment` VALUES (54, 7, '2026-06-15 09:00:24.648917', 4);
INSERT INTO `activity_enrollment` VALUES (55, 7, '2026-06-15 09:00:24.652275', 5);
INSERT INTO `activity_enrollment` VALUES (56, 7, '2026-06-15 09:00:24.657291', 6);
INSERT INTO `activity_enrollment` VALUES (57, 7, '2026-06-15 09:00:24.661412', 7);
INSERT INTO `activity_enrollment` VALUES (58, 8, '2026-06-15 09:00:24.665826', 1);
INSERT INTO `activity_enrollment` VALUES (59, 8, '2026-06-15 09:00:24.669836', 2);
INSERT INTO `activity_enrollment` VALUES (60, 8, '2026-06-15 09:00:24.672840', 3);
INSERT INTO `activity_enrollment` VALUES (61, 8, '2026-06-15 09:00:24.677879', 4);
INSERT INTO `activity_enrollment` VALUES (62, 8, '2026-06-15 09:00:24.681258', 5);
INSERT INTO `activity_enrollment` VALUES (63, 8, '2026-06-15 09:00:24.684551', 6);
INSERT INTO `activity_enrollment` VALUES (64, 9, '2026-06-15 09:00:24.687146', 3);
INSERT INTO `activity_enrollment` VALUES (65, 9, '2026-06-15 09:00:24.693158', 11);
INSERT INTO `activity_enrollment` VALUES (66, 9, '2026-06-15 09:00:24.696639', 13);
INSERT INTO `activity_enrollment` VALUES (67, 9, '2026-06-15 09:00:24.700041', 14);
INSERT INTO `activity_enrollment` VALUES (68, 9, '2026-06-15 09:00:24.704152', 1);
INSERT INTO `activity_enrollment` VALUES (69, 9, '2026-06-15 09:00:24.709164', 2);
INSERT INTO `activity_enrollment` VALUES (70, 10, '2026-06-15 09:00:24.713163', 1);
INSERT INTO `activity_enrollment` VALUES (71, 10, '2026-06-15 09:00:24.716162', 2);
INSERT INTO `activity_enrollment` VALUES (72, 10, '2026-06-15 09:00:24.720619', 3);
INSERT INTO `activity_enrollment` VALUES (73, 10, '2026-06-15 09:00:24.725876', 4);
INSERT INTO `activity_enrollment` VALUES (74, 10, '2026-06-15 09:00:24.730268', 5);
INSERT INTO `activity_enrollment` VALUES (75, 10, '2026-06-15 09:00:24.733716', 6);
INSERT INTO `activity_enrollment` VALUES (76, 10, '2026-06-15 09:00:24.738759', 7);
INSERT INTO `activity_enrollment` VALUES (77, 10, '2026-06-15 09:00:24.741832', 8);
INSERT INTO `activity_enrollment` VALUES (78, 10, '2026-06-15 09:00:24.744902', 9);
INSERT INTO `activity_enrollment` VALUES (79, 10, '2026-06-15 09:00:24.748058', 10);
INSERT INTO `activity_enrollment` VALUES (80, 10, '2026-06-15 09:00:24.753103', 11);
INSERT INTO `activity_enrollment` VALUES (81, 10, '2026-06-15 09:00:24.757325', 12);
INSERT INTO `activity_enrollment` VALUES (82, 11, '2026-06-15 09:00:24.761102', 22);
INSERT INTO `activity_enrollment` VALUES (83, 11, '2026-06-15 09:00:24.765367', 12);
INSERT INTO `activity_enrollment` VALUES (84, 11, '2026-06-15 09:00:24.771091', 18);
INSERT INTO `activity_enrollment` VALUES (85, 11, '2026-06-15 09:00:24.775105', 15);
INSERT INTO `activity_enrollment` VALUES (86, 11, '2026-06-15 09:00:24.779106', 8);
INSERT INTO `activity_enrollment` VALUES (87, 11, '2026-06-15 09:00:24.783107', 6);
INSERT INTO `activity_enrollment` VALUES (88, 11, '2026-06-15 09:00:24.787107', 7);
INSERT INTO `activity_enrollment` VALUES (89, 11, '2026-06-15 09:00:24.791106', 16);
INSERT INTO `activity_enrollment` VALUES (90, 11, '2026-06-15 09:00:24.795103', 19);
INSERT INTO `activity_enrollment` VALUES (91, 11, '2026-06-15 09:00:24.799104', 20);
INSERT INTO `activity_enrollment` VALUES (92, 12, '2026-06-15 09:00:24.802516', 1);
INSERT INTO `activity_enrollment` VALUES (93, 12, '2026-06-15 09:00:24.806832', 2);
INSERT INTO `activity_enrollment` VALUES (94, 12, '2026-06-15 09:00:24.810068', 3);
INSERT INTO `activity_enrollment` VALUES (95, 12, '2026-06-15 09:00:24.813251', 4);
INSERT INTO `activity_enrollment` VALUES (96, 6, '2026-06-15 09:03:54.244901', 4);
INSERT INTO `activity_enrollment` VALUES (97, 6, '2026-06-16 00:12:04.640256', 5);
INSERT INTO `activity_enrollment` VALUES (98, 6, '2026-06-16 03:28:05.514523', 6);

-- ----------------------------
-- Table structure for announcement
-- ----------------------------
DROP TABLE IF EXISTS `announcement`;
CREATE TABLE `announcement`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `published_at` datetime(6) NOT NULL,
  `publisher_id` bigint NULL DEFAULT NULL,
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `is_top` bit(1) NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of announcement
-- ----------------------------
INSERT INTO `announcement` VALUES (1, '各位居民：\n\n根据国务院办公厅关于2024年春节假期安排的通知，结合本社区实际情况，社区服务中心春节放假安排如下：\n\n放假时间：2月9日（除夕）至2月17日（正月初八）\n\n值班安排：每天上午9:00-11:00有值班人员\n\n请大家合理安排办事时间，祝大家春节快乐！', '2026-06-08 09:00:24.309174', 1, '春节放假通知', b'1');
INSERT INTO `announcement` VALUES (2, '尊敬的各位居民：\n\n自2024年1月1日起，本小区将严格执行新的垃圾分类规定。请大家按照分类指引正确投放垃圾：\n\n- 可回收物：蓝色垃圾桶\n- 有害垃圾：红色垃圾桶\n- 厨余垃圾：绿色垃圾桶\n- 其他垃圾：灰色垃圾桶\n\n感谢大家的配合！', '2026-06-08 09:00:24.313554', 2, '垃圾分类新规', b'1');
INSERT INTO `announcement` VALUES (3, '为确保小区消防安全，本周末将进行消防安全检查，请各位居民配合：\n\n1. 请勿占用消防通道\n2. 检查家中电器设备\n3. 清理阳台堆积物\n\n如有疑问，请联系物业：12345678', '2026-06-08 09:00:24.319565', 2, '消防安全检查通知', b'0');
INSERT INTO `announcement` VALUES (4, '社区将联合卫生服务中心开展老年人免费体检活动：\n\n时间：每月15日上午8:00-11:00\n地点：社区卫生服务中心\n对象：65岁以上老年人\n\n请携带身份证前往。', '2026-06-08 09:00:24.324566', 2, '老年人免费体检活动', b'0');

-- ----------------------------
-- Table structure for community_activity
-- ----------------------------
DROP TABLE IF EXISTS `community_activity`;
CREATE TABLE `community_activity`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) NOT NULL,
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  `end_time` datetime(6) NULL DEFAULT NULL,
  `location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `quota` int NOT NULL,
  `start_time` datetime(6) NOT NULL,
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of community_activity
-- ----------------------------
INSERT INTO `community_activity` VALUES (1, '2026-06-15 09:00:24.335563', '一年一度的社区春节联欢晚会即将举行，欢迎各位居民踊跃参与！\n\n节目形式：歌曲、舞蹈、小品、乐器演奏等\n\n报名地点：社区服务中心', '2026-05-17 09:00:24.335563', '社区活动中心', 100, '2026-05-16 09:00:24.335563', '春节联欢晚会');
INSERT INTO `community_activity` VALUES (2, '2026-06-15 09:00:24.339566', '欢度元宵，猜灯谜赢好礼！\n\n活动内容：传统灯谜竞猜、灯笼制作\n奖品：精美小礼品', '2026-05-21 12:00:24.335563', '社区广场', 80, '2026-05-21 09:00:24.335563', '元宵节猜灯谜');
INSERT INTO `community_activity` VALUES (3, '2026-06-15 09:00:24.344110', '关爱女性，健康同行\n\n内容：健康讲座、免费体检、插花体验', '2026-05-31 13:00:24.335563', '社区卫生服务中心', 60, '2026-05-31 09:00:24.335563', '三八妇女节活动');
INSERT INTO `community_activity` VALUES (4, '2026-06-15 09:00:24.349116', '春暖花开，让我们一起走出家门，享受春天！\n\n集合地点：社区广场\n出发时间：上午9:00\n路线：社区周边公园（全程约3公里）', '2026-06-22 11:00:24.335563', '社区广场', 50, '2026-06-22 09:00:24.335563', '春季健步行');
INSERT INTO `community_activity` VALUES (5, '2026-06-15 09:00:24.353117', '增进亲子感情，锻炼动手能力！\n\n内容：风筝制作、绘画、黏土等\n对象：3-12岁儿童及家长', '2026-06-29 12:00:24.335563', '社区活动室', 30, '2026-06-29 09:00:24.335563', '亲子手工活动');
INSERT INTO `community_activity` VALUES (6, '2026-06-15 09:00:24.357116', '邀请专业医生讲解春季养生知识\n\n内容：饮食调理、运动保健、常见病预防\n主讲：市人民医院内科专家', '2026-07-06 11:00:24.335563', '社区会议室', 80, '2026-07-06 09:00:24.335563', '健康养生讲座');
INSERT INTO `community_activity` VALUES (7, '2026-06-15 09:00:24.363506', '以棋会友，乐在\'棋\'中\n\n比赛形式：个人赛，淘汰制\n奖项：一等奖1名、二等奖2名、三等奖3名', '2026-06-25 14:00:24.335563', '社区棋牌室', 40, '2026-06-25 09:00:24.335563', '象棋比赛');
INSERT INTO `community_activity` VALUES (8, '2026-06-15 09:00:24.367516', '跳出健康，跳出快乐！\n\n内容：广场舞基础教学、成品舞学习\n适合人群：热爱舞蹈的居民朋友', '2026-06-20 11:00:24.335563', '社区广场', 100, '2026-06-20 09:00:24.335563', '广场舞培训班');
INSERT INTO `community_activity` VALUES (9, '2026-06-15 09:00:24.370522', '弘扬传统文化，品味书法魅力\n\n内容：书法作品展示、现场书写、点评交流', '2026-07-03 13:00:24.335563', '社区文化活动中心', 35, '2026-07-03 09:00:24.335563', '书法交流活动');
INSERT INTO `community_activity` VALUES (10, '2026-06-15 09:00:24.375084', '培养阅读习惯，陪伴快乐成长\n\n对象：4-10岁儿童\n内容：绘本故事分享、亲子共读', '2026-06-18 11:00:24.335563', '社区图书室', 20, '2026-06-18 09:00:24.335563', '儿童绘本阅读');
INSERT INTO `community_activity` VALUES (11, '2026-06-15 09:00:24.380321', '关爱健康，服务社区\n\n服务内容：血压血糖检测、中医问诊、用药咨询\n温馨提示：请携带身份证', '2026-06-27 15:00:24.335563', '社区卫生服务中心', 150, '2026-06-27 09:00:24.335563', '义诊活动');
INSERT INTO `community_activity` VALUES (12, '2026-06-15 09:00:24.385287', '绿色社区，从我做起\n\n内容：垃圾分类讲解、环保知识问答、废旧物品兑换', '2026-06-23 12:00:24.335563', '社区宣传栏前', 60, '2026-06-23 09:00:24.335563', '环保知识宣传');

-- ----------------------------
-- Table structure for convenience_service
-- ----------------------------
DROP TABLE IF EXISTS `convenience_service`;
CREATE TABLE `convenience_service`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `applicant_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `service_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `status` enum('PENDING','PROCESSING','DONE','CANCELLED') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of convenience_service
-- ----------------------------
INSERT INTO `convenience_service` VALUES (1, '孙七', '2026-06-15 09:00:24.944697', '家里的洗衣机坏了，需要维修人员上门检查', '13500135005', '家电维修', 'PENDING');
INSERT INTO `convenience_service` VALUES (2, '赵六', '2026-06-15 09:00:24.948972', '想咨询关于儿童疫苗接种的相关问题', '13600136004', '医疗咨询', 'PENDING');
INSERT INTO `convenience_service` VALUES (3, '钱进', '2026-06-15 09:00:24.953973', '厨房下水道堵塞，需要专业人员疏通', '13266778899', '管道疏通', 'PENDING');
INSERT INTO `convenience_service` VALUES (4, '杨帆', '2026-06-15 09:00:24.957612', '钥匙丢失，需要开锁服务', '13955667788', '开锁服务', 'PENDING');
INSERT INTO `convenience_service` VALUES (5, '吴九', '2026-06-15 09:00:24.961622', '行动不便，需要代购日常用品，请送货上门', '13300133007', '代购服务', 'PROCESSING');
INSERT INTO `convenience_service` VALUES (6, '林小红', '2026-06-15 09:00:24.964979', '需要周末上门打扫卫生，三室一厅', '13377889900', '家政服务', 'PROCESSING');
INSERT INTO `convenience_service` VALUES (7, '黄磊', '2026-06-15 09:00:24.969992', '咨询房屋装修报价和设计方案', '13488990011', '装修咨询', 'PROCESSING');
INSERT INTO `convenience_service` VALUES (8, '韩梅梅', '2026-06-15 09:00:24.973989', '下个月需要搬家，咨询搬家费用', '13844556677', '搬家服务', 'PROCESSING');
INSERT INTO `convenience_service` VALUES (9, '王五', '2026-06-15 09:00:24.979278', '需要上门打扫卫生，面积约85平米', '13700137003', '家政服务', 'DONE');
INSERT INTO `convenience_service` VALUES (10, '周八', '2026-06-15 09:00:24.984088', '空调不制冷，需要加氟', '13400134006', '家电维修', 'DONE');
INSERT INTO `convenience_service` VALUES (11, '刘芳', '2026-06-15 09:00:24.989428', '马桶漏水，需要维修', '13811223344', '管道维修', 'DONE');
INSERT INTO `convenience_service` VALUES (12, '陈静', '2026-06-15 09:00:24.994748', '咨询劳动纠纷相关法律问题', '13833445566', '法律咨询', 'DONE');
INSERT INTO `convenience_service` VALUES (13, '周八', '2026-06-15 09:00:24.998767', '咨询关于房屋租赁的法律问题', '13400134006', '法律咨询', 'PENDING');
INSERT INTO `convenience_service` VALUES (14, '高建国', '2026-06-15 09:00:25.004037', '冰箱不制冷（用户取消）', '13600112233', '家电维修', 'PROCESSING');

-- ----------------------------
-- Table structure for epidemic_registration
-- ----------------------------
DROP TABLE IF EXISTS `epidemic_registration`;
CREATE TABLE `epidemic_registration`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `health_code` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `id_card` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `operator_id` bigint NULL DEFAULT NULL,
  `person_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `register_time` datetime(6) NOT NULL,
  `symptom` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `temperature` decimal(4, 1) NULL DEFAULT NULL,
  `travel_history` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 26 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of epidemic_registration
-- ----------------------------
INSERT INTO `epidemic_registration` VALUES (1, '绿码', '110101198501151234', 2, '张三', '13800138001', '2026-06-14 09:00:24.822095', '无', 36.5, '近期无外出');
INSERT INTO `epidemic_registration` VALUES (2, '绿码', '110101198805202345', 2, '李四', '13900139002', '2026-06-13 09:00:24.822095', '无', 36.7, '上周去过超市');
INSERT INTO `epidemic_registration` VALUES (3, '绿码', '110101199203121234', 2, '刘芳', '13811223344', '2026-06-14 09:00:24.822095', '无', 36.4, '无');
INSERT INTO `epidemic_registration` VALUES (4, '绿码', '110101198706081234', 2, '赵强', '13822334455', '2026-06-12 09:00:24.822095', '无', 36.6, '出差返回');
INSERT INTO `epidemic_registration` VALUES (5, '绿码', '110101199508251234', 2, '陈静', '13833445566', '2026-06-14 09:00:24.822095', '无', 36.8, '无');
INSERT INTO `epidemic_registration` VALUES (6, '绿码', '110101196003103456', 3, '王五', '13700137003', '2026-06-11 09:00:24.822095', '无', 36.3, '近期无外出');
INSERT INTO `epidemic_registration` VALUES (7, '绿码', '110101197011251234', 3, '孙丽', '13744556677', '2026-06-13 09:00:24.822095', '无', 36.5, '无');
INSERT INTO `epidemic_registration` VALUES (8, '绿码', '110101199007154567', 3, '赵六', '13600136004', '2026-06-14 09:00:24.822095', '无', 36.4, '无');
INSERT INTO `epidemic_registration` VALUES (9, '绿码', '110101196508121234', 3, '周明', '13555667788', '2026-06-10 09:00:24.822095', '无', 36.2, '近期无外出');
INSERT INTO `epidemic_registration` VALUES (10, '绿码', '110101198209206789', 2, '周八', '13400134006', '2026-06-14 09:00:24.822095', '无', 36.6, '无');
INSERT INTO `epidemic_registration` VALUES (11, '绿码', '110101195504157890', 3, '吴九', '13300133007', '2026-06-09 09:00:24.822095', '无', 36.3, '近期无外出');
INSERT INTO `epidemic_registration` VALUES (12, '绿码', '110101199511258901', 2, '郑十', '13200132008', '2026-06-13 09:00:24.822095', '无', 36.7, '无');
INSERT INTO `epidemic_registration` VALUES (13, '绿码', '110101199110231234', 2, '钱进', '13266778899', '2026-06-14 09:00:24.822095', '无', 36.5, '去过外地');
INSERT INTO `epidemic_registration` VALUES (14, '绿码', '110101198412301234', 3, '林小红', '13377889900', '2026-06-12 09:00:24.822095', '无', 36.4, '无');
INSERT INTO `epidemic_registration` VALUES (15, '绿码', '110101198301021234', 2, '黄磊', '13488990011', '2026-06-14 09:00:24.822095', '无', 36.6, '无');
INSERT INTO `epidemic_registration` VALUES (16, '绿码', '110101199006171234', 3, '何丽', '13599001122', '2026-06-11 09:00:24.822095', '无', 36.8, '无');
INSERT INTO `epidemic_registration` VALUES (17, '绿码', '110101199203141234', 2, '马超', '13711223344', '2026-06-13 09:00:24.822095', '无', 36.5, '去过风险区');
INSERT INTO `epidemic_registration` VALUES (18, '绿码', '110101198809091234', 3, '韩梅梅', '13844556677', '2026-06-14 09:00:24.822095', '无', 36.4, '无');
INSERT INTO `epidemic_registration` VALUES (19, '绿码', '110101199305221234', 2, '杨帆', '13955667788', '2026-06-10 09:00:24.822095', '无', 36.6, '无');
INSERT INTO `epidemic_registration` VALUES (20, '绿码', '110101198706151234', 3, '董洁', '13966778899', '2026-06-12 09:00:24.822095', '无', 36.3, '近期无外出');
INSERT INTO `epidemic_registration` VALUES (21, '黄码', '110101197512085678', 3, '孙七', '13500135005', '2026-06-14 09:00:24.822095', '轻微咳嗽', 36.8, '去过菜市场');
INSERT INTO `epidemic_registration` VALUES (22, '黄码', '110101195502031234', 3, '高建国', '13600112233', '2026-06-13 09:00:24.822095', '无', 36.9, '外地返回');
INSERT INTO `epidemic_registration` VALUES (23, '黄码', '110101197808081234', 2, '李老板', '13799887766', '2026-06-14 09:00:24.822095', '无', 36.7, '跨省出行');
INSERT INTO `epidemic_registration` VALUES (24, '红码', '110101199001011234', 3, '张红', '13800001111', '2026-06-14 09:00:24.822095', '发热', 37.2, '中高风险区返回');
INSERT INTO `epidemic_registration` VALUES (25, '红码', '110101198502021234', 3, '王强', '13900002222', '2026-06-13 09:00:24.822095', '咳嗽', 37.5, '确诊病例接触');

-- ----------------------------
-- Table structure for family_member
-- ----------------------------
DROP TABLE IF EXISTS `family_member`;
CREATE TABLE `family_member`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `birth_date` date NULL DEFAULT NULL,
  `id_card` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `relation` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `resident_id` bigint NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of family_member
-- ----------------------------
INSERT INTO `family_member` VALUES (1, '2015-06-01', '110101201506011234', '张小明', '', '儿子', 1);
INSERT INTO `family_member` VALUES (2, '1986-08-15', '110101198608152345', '李小红', '13800138009', '配偶', 1);
INSERT INTO `family_member` VALUES (3, '2012-03-10', '110101201203103456', '李小华', '', '女儿', 2);
INSERT INTO `family_member` VALUES (4, '1988-10-20', '110101198810204567', '王小芳', '13900139008', '女儿', 6);
INSERT INTO `family_member` VALUES (5, '2018-01-15', '110101201801155678', '赵小刚', '', '儿子', 8);
INSERT INTO `family_member` VALUES (6, '1989-12-01', '110101198912016789', '孙小美', '13600136008', '配偶', 8);
INSERT INTO `family_member` VALUES (7, '2015-03-03', '110101201503035678', '刘小明', '', '儿子', 3);
INSERT INTO `family_member` VALUES (8, '1990-05-05', '110101199005056789', '赵小燕', '13822334466', '配偶', 4);
INSERT INTO `family_member` VALUES (9, '2011-08-08', '110101201108088901', '周小虎', '', '儿子', 11);
INSERT INTO `family_member` VALUES (10, '2015-08-18', '110101201508188902', '周小凤', '', '女儿', 11);
INSERT INTO `family_member` VALUES (11, '1956-03-25', '110101195603257890', '吴小兰', '13300133008', '配偶', 12);
INSERT INTO `family_member` VALUES (12, '2020-06-15', '110101202006151234', '郑小鹏', '', '儿子', 13);
INSERT INTO `family_member` VALUES (13, '1992-07-17', '110101199207177890', '钱小丽', '13266778800', '配偶', 14);

-- ----------------------------
-- Table structure for house
-- ----------------------------
DROP TABLE IF EXISTS `house`;
CREATE TABLE `house`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `area_sqm` decimal(10, 2) NULL DEFAULT NULL,
  `building` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `property_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `room_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of house
-- ----------------------------
INSERT INTO `house` VALUES (1, 85.50, '1号楼', '2026-06-15 09:00:23.956976', '普通住宅', '101', '1单元');
INSERT INTO `house` VALUES (2, 92.30, '1号楼', '2026-06-15 09:00:23.966571', '普通住宅', '102', '1单元');
INSERT INTO `house` VALUES (3, 85.50, '1号楼', '2026-06-15 09:00:23.971817', '普通住宅', '201', '1单元');
INSERT INTO `house` VALUES (4, 92.30, '1号楼', '2026-06-15 09:00:23.978022', '普通住宅', '202', '1单元');
INSERT INTO `house` VALUES (5, 88.00, '1号楼', '2026-06-15 09:00:23.985028', '普通住宅', '301', '1单元');
INSERT INTO `house` VALUES (6, 86.20, '1号楼', '2026-06-15 09:00:23.991850', '普通住宅', '101', '2单元');
INSERT INTO `house` VALUES (7, 91.50, '1号楼', '2026-06-15 09:00:23.996159', '普通住宅', '102', '2单元');
INSERT INTO `house` VALUES (8, 105.80, '1号楼', '2026-06-15 09:00:24.001159', '普通住宅', '301', '2单元');
INSERT INTO `house` VALUES (9, 89.60, '1号楼', '2026-06-15 09:00:24.005159', '普通住宅', '302', '2单元');
INSERT INTO `house` VALUES (10, 105.80, '1号楼', '2026-06-15 09:00:24.010233', '普通住宅', '401', '2单元');
INSERT INTO `house` VALUES (11, 78.20, '2号楼', '2026-06-15 09:00:24.013995', '普通住宅', '101', '1单元');
INSERT INTO `house` VALUES (12, 79.50, '2号楼', '2026-06-15 09:00:24.017337', '普通住宅', '102', '1单元');
INSERT INTO `house` VALUES (13, 88.00, '2号楼', '2026-06-15 09:00:24.023492', '普通住宅', '201', '1单元');
INSERT INTO `house` VALUES (14, 85.30, '2号楼', '2026-06-15 09:00:24.027663', '普通住宅', '202', '1单元');
INSERT INTO `house` VALUES (15, 88.00, '2号楼', '2026-06-15 09:00:24.031843', '普通住宅', '301', '1单元');
INSERT INTO `house` VALUES (16, 120.00, '2号楼', '2026-06-15 09:00:24.036855', '复式', '401', '2单元');
INSERT INTO `house` VALUES (17, 95.50, '2号楼', '2026-06-15 09:00:24.043151', '普通住宅', '402', '2单元');
INSERT INTO `house` VALUES (18, 95.50, '2号楼', '2026-06-15 09:00:24.047232', '普通住宅', '501', '2单元');
INSERT INTO `house` VALUES (19, 90.00, '3号楼', '2026-06-15 09:00:24.052280', '普通住宅', '101', '1单元');
INSERT INTO `house` VALUES (20, 90.00, '3号楼', '2026-06-15 09:00:24.056844', '普通住宅', '201', '1单元');
INSERT INTO `house` VALUES (21, 110.50, '3号楼', '2026-06-15 09:00:24.060842', '普通住宅', '502', '1单元');
INSERT INTO `house` VALUES (22, 110.50, '3号楼', '2026-06-15 09:00:24.066049', '普通住宅', '601', '1单元');
INSERT INTO `house` VALUES (23, 135.00, '3号楼', '2026-06-15 09:00:24.072318', '复式', '601', '2单元');
INSERT INTO `house` VALUES (24, 140.00, '3号楼', '2026-06-15 09:00:24.077157', '复式', '701', '2单元');
INSERT INTO `house` VALUES (25, 65.00, '4号楼', '2026-06-15 09:00:24.084400', '商铺', '101', '1单元');
INSERT INTO `house` VALUES (26, 58.00, '4号楼', '2026-06-15 09:00:24.090038', '商铺', '102', '1单元');
INSERT INTO `house` VALUES (27, 72.00, '4号楼', '2026-06-15 09:00:24.094820', '商铺', '103', '1单元');
INSERT INTO `house` VALUES (28, 180.00, '4号楼', '2026-06-15 09:00:24.099490', '商铺', '201', '2单元');

-- ----------------------------
-- Table structure for resident
-- ----------------------------
DROP TABLE IF EXISTS `resident`;
CREATE TABLE `resident`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `address_detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `birth_date` date NULL DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `education` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `gender` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `house_id` bigint NULL DEFAULT NULL,
  `id_card` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `nation` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `occupation` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `remark` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `special_tags` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `updated_at` datetime(6) NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of resident
-- ----------------------------
INSERT INTO `resident` VALUES (1, '1号楼1单元101室', '1985-01-15', '2026-06-15 09:00:24.108663', '本科', '男', 1, '110101198501151234', '张三', '汉族', '工程师', '13800138001', '', '', '2026-06-15 09:00:24.108663');
INSERT INTO `resident` VALUES (2, '1号楼1单元102室', '1988-05-20', '2026-06-15 09:00:24.116505', '硕士', '女', 2, '110101198805202345', '李四', '汉族', '教师', '13900139002', '', '', '2026-06-15 09:00:24.116505');
INSERT INTO `resident` VALUES (3, '1号楼1单元201室', '1992-03-12', '2026-06-15 09:00:24.124505', '本科', '女', 1, '110101199203121234', '刘芳', '汉族', '护士', '13811223344', '', '', '2026-06-15 09:00:24.124505');
INSERT INTO `resident` VALUES (4, '1号楼1单元202室', '1987-06-08', '2026-06-15 09:00:24.130715', '高中', '男', 2, '110101198706081234', '赵强', '汉族', '司机', '13822334455', '', '', '2026-06-15 09:00:24.130715');
INSERT INTO `resident` VALUES (5, '1号楼1单元301室', '1995-08-25', '2026-06-15 09:00:24.136780', '大专', '女', 3, '110101199508251234', '陈静', '汉族', '销售', '13833445566', '', '', '2026-06-15 09:00:24.136780');
INSERT INTO `resident` VALUES (6, '1号楼2单元101室', '1960-03-10', '2026-06-15 09:00:24.142729', '大专', '男', 6, '110101196003103456', '王五', '汉族', '退休', '13700137003', '空巢老人', '老人', '2026-06-15 09:00:24.142729');
INSERT INTO `resident` VALUES (7, '1号楼2单元102室', '1970-11-25', '2026-06-15 09:00:24.149195', '高中', '女', 7, '110101197011251234', '孙丽', '满族', '个体', '13744556677', '', '', '2026-06-15 09:00:24.149195');
INSERT INTO `resident` VALUES (8, '1号楼2单元301室', '1990-07-15', '2026-06-15 09:00:24.153429', '本科', '女', 8, '110101199007154567', '赵六', '回族', '医生', '13600136004', '', '', '2026-06-15 09:00:24.153429');
INSERT INTO `resident` VALUES (9, '1号楼2单元302室', '1975-12-08', '2026-06-15 09:00:24.157778', '高中', '男', 9, '110101197512085678', '孙七', '汉族', '工人', '13500135005', '', '低保', '2026-06-15 09:00:24.157778');
INSERT INTO `resident` VALUES (10, '1号楼2单元401室', '1965-08-12', '2026-06-15 09:00:24.165779', '初中', '男', 10, '110101196508121234', '周明', '汉族', '退休', '13555667788', '退伍军人', '老人,优抚', '2026-06-15 09:00:24.165779');
INSERT INTO `resident` VALUES (11, '2号楼1单元101室', '1982-09-20', '2026-06-15 09:00:24.170781', '本科', '女', 11, '110101198209206789', '周八', '满族', '会计', '13400134006', '', '', '2026-06-15 09:00:24.170781');
INSERT INTO `resident` VALUES (12, '2号楼1单元102室', '1955-04-15', '2026-06-15 09:00:24.176785', '初中', '男', 12, '110101195504157890', '吴九', '汉族', '退休', '13300133007', '', '老人', '2026-06-15 09:00:24.176785');
INSERT INTO `resident` VALUES (13, '2号楼1单元201室', '1995-11-25', '2026-06-15 09:00:24.183184', '硕士', '女', 13, '110101199511258901', '郑十', '汉族', '设计师', '13200132008', '', '', '2026-06-15 09:00:24.183184');
INSERT INTO `resident` VALUES (14, '2号楼1单元202室', '1991-10-23', '2026-06-15 09:00:24.189276', '本科', '男', 14, '110101199110231234', '钱进', '汉族', '程序员', '13266778899', '', '', '2026-06-15 09:00:24.189276');
INSERT INTO `resident` VALUES (15, '2号楼1单元301室', '1984-12-30', '2026-06-15 09:00:24.195333', '本科', '女', 15, '110101198412301234', '林小红', '汉族', '律师', '13377889900', '', '', '2026-06-15 09:00:24.195333');
INSERT INTO `resident` VALUES (16, '2号楼2单元401室', '1983-01-02', '2026-06-15 09:00:24.199939', '硕士', '男', 16, '110101198301021234', '黄磊', '汉族', '金融', '13488990011', '', '', '2026-06-15 09:00:24.199939');
INSERT INTO `resident` VALUES (17, '2号楼2单元402室', '1990-06-17', '2026-06-15 09:00:24.204294', '本科', '女', 17, '110101199006171234', '何丽', '汉族', '记者', '13599001122', '', '', '2026-06-15 09:00:24.204294');
INSERT INTO `resident` VALUES (18, '2号楼2单元501室', '1955-02-03', '2026-06-15 09:00:24.208815', '小学', '男', 18, '110101195502031234', '高建国', '汉族', '退休', '13600112233', '', '老人', '2026-06-15 09:00:24.208815');
INSERT INTO `resident` VALUES (19, '3号楼1单元101室', '1992-03-14', '2026-06-15 09:00:24.213125', '本科', '男', 19, '110101199203141234', '马超', '回族', '厨师', '13711223344', '', '', '2026-06-15 09:00:24.213125');
INSERT INTO `resident` VALUES (20, '3号楼1单元201室', '1988-09-09', '2026-06-15 09:00:24.216608', '大专', '女', 20, '110101198809091234', '韩梅梅', '汉族', '营业员', '13844556677', '', '', '2026-06-15 09:00:24.216608');
INSERT INTO `resident` VALUES (21, '3号楼1单元502室', '1993-05-22', '2026-06-15 09:00:24.220617', '博士', '男', 21, '110101199305221234', '杨帆', '汉族', '研究员', '13955667788', '', '', '2026-06-15 09:00:24.220617');
INSERT INTO `resident` VALUES (22, '3号楼1单元601室', '1987-06-15', '2026-06-15 09:00:24.226626', '硕士', '女', 22, '110101198706151234', '董洁', '汉族', '公务员', '13966778899', '', '', '2026-06-15 09:00:24.226626');
INSERT INTO `resident` VALUES (23, '4号楼1单元101室', '1978-08-08', '2026-06-15 09:00:24.231618', '高中', '男', 24, '110101197808081234', '李老板', '汉族', '商户', '13799887766', '便利店老板', '', '2026-06-15 09:00:24.231618');

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) NOT NULL,
  `enabled` bit(1) NOT NULL,
  `password` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `real_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `role` enum('SUPER_ADMIN','COMMUNITY_ADMIN','GRID_WORKER') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `username` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UK_51bvuyvihefoh4kp5syh2jpi4`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, '2026-06-15 09:00:23.605565', b'1', '$2a$10$1lgfAmbT6yDN/WXiPZMjsexqnc1H70HfSyX14Nl/wINuZsuKPjPkO', '系统管理员', 'SUPER_ADMIN', 'admin');
INSERT INTO `sys_user` VALUES (2, '2026-06-15 09:00:23.758118', b'1', '$2a$10$ZwcrgPbhscg5otSwQuplE.qvA9g.ug0LMQySVJXdigcx6fN6HRp/i', '社区管理员', 'COMMUNITY_ADMIN', 'community');
INSERT INTO `sys_user` VALUES (3, '2026-06-15 09:00:23.850694', b'1', '$2a$10$VAmx0ZB.b0PorVNC77YzrueF3PeAsa08J7E7g/7SYNG3JYfv7c4re', '网格员', 'GRID_WORKER', 'grid');

SET FOREIGN_KEY_CHECKS = 1;
