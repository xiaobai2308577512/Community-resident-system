package com.community.bootstrap;

import com.community.domain.entity.*;
import com.community.domain.repository.*;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Component
public class DataInitializer implements ApplicationRunner {

    private final SysUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final HouseRepository houseRepository;
    private final ResidentRepository residentRepository;
    private final FamilyMemberRepository familyMemberRepository;
    private final AnnouncementRepository announcementRepository;
    private final CommunityActivityRepository activityRepository;
    private final ActivityEnrollmentRepository enrollmentRepository;
    private final EpidemicRegistrationRepository epidemicRepository;
    private final ConvenienceServiceRepository convenienceServiceRepository;

    public DataInitializer(SysUserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           HouseRepository houseRepository,
                           ResidentRepository residentRepository,
                           FamilyMemberRepository familyMemberRepository,
                           AnnouncementRepository announcementRepository,
                           CommunityActivityRepository activityRepository,
                           ActivityEnrollmentRepository enrollmentRepository,
                           EpidemicRegistrationRepository epidemicRepository,
                           ConvenienceServiceRepository convenienceServiceRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.houseRepository = houseRepository;
        this.residentRepository = residentRepository;
        this.familyMemberRepository = familyMemberRepository;
        this.announcementRepository = announcementRepository;
        this.activityRepository = activityRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.epidemicRepository = epidemicRepository;
        this.convenienceServiceRepository = convenienceServiceRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        initUsers();
        initHouses();
        initResidents();
        initFamilyMembers();
        initAnnouncements();
        initActivities();
        initActivityEnrollments();
        initEpidemicRegistrations();
        initConvenienceServices();
    }

    private void initUsers() {
        seedUser("admin", "系统管理员", "admin123", UserRole.SUPER_ADMIN);
        seedUser("community", "社区管理员", "community123", UserRole.COMMUNITY_ADMIN);
        seedUser("grid", "网格员", "grid123", UserRole.GRID_WORKER);
    }

    private void seedUser(String username, String realName, String rawPassword, UserRole role) {
        if (userRepository.findByUsername(username).isEmpty()) {
            SysUser u = new SysUser();
            u.setUsername(username);
            u.setPassword(passwordEncoder.encode(rawPassword));
            u.setRealName(realName);
            u.setRole(role);
            u.setEnabled(true);
            userRepository.save(u);
        }
    }

    private void initHouses() {
        if (houseRepository.count() == 0) {
            // 1号楼 - 5个单元
            createHouse("1号楼", "1单元", "101", new BigDecimal("85.50"), "普通住宅");
            createHouse("1号楼", "1单元", "102", new BigDecimal("92.30"), "普通住宅");
            createHouse("1号楼", "1单元", "201", new BigDecimal("85.50"), "普通住宅");
            createHouse("1号楼", "1单元", "202", new BigDecimal("92.30"), "普通住宅");
            createHouse("1号楼", "1单元", "301", new BigDecimal("88.00"), "普通住宅");
            createHouse("1号楼", "2单元", "101", new BigDecimal("86.20"), "普通住宅");
            createHouse("1号楼", "2单元", "102", new BigDecimal("91.50"), "普通住宅");
            createHouse("1号楼", "2单元", "301", new BigDecimal("105.80"), "普通住宅");
            createHouse("1号楼", "2单元", "302", new BigDecimal("89.60"), "普通住宅");
            createHouse("1号楼", "2单元", "401", new BigDecimal("105.80"), "普通住宅");

            // 2号楼 - 4个单元
            createHouse("2号楼", "1单元", "101", new BigDecimal("78.20"), "普通住宅");
            createHouse("2号楼", "1单元", "102", new BigDecimal("79.50"), "普通住宅");
            createHouse("2号楼", "1单元", "201", new BigDecimal("88.00"), "普通住宅");
            createHouse("2号楼", "1单元", "202", new BigDecimal("85.30"), "普通住宅");
            createHouse("2号楼", "1单元", "301", new BigDecimal("88.00"), "普通住宅");
            createHouse("2号楼", "2单元", "401", new BigDecimal("120.00"), "复式");
            createHouse("2号楼", "2单元", "402", new BigDecimal("95.50"), "普通住宅");
            createHouse("2号楼", "2单元", "501", new BigDecimal("95.50"), "普通住宅");

            // 3号楼 - 商铺和住宅混合
            createHouse("3号楼", "1单元", "101", new BigDecimal("90.00"), "普通住宅");
            createHouse("3号楼", "1单元", "201", new BigDecimal("90.00"), "普通住宅");
            createHouse("3号楼", "1单元", "502", new BigDecimal("110.50"), "普通住宅");
            createHouse("3号楼", "1单元", "601", new BigDecimal("110.50"), "普通住宅");
            createHouse("3号楼", "2单元", "601", new BigDecimal("135.00"), "复式");
            createHouse("3号楼", "2单元", "701", new BigDecimal("140.00"), "复式");

            // 4号楼 - 商铺
            createHouse("4号楼", "1单元", "101", new BigDecimal("65.00"), "商铺");
            createHouse("4号楼", "1单元", "102", new BigDecimal("58.00"), "商铺");
            createHouse("4号楼", "1单元", "103", new BigDecimal("72.00"), "商铺");
            createHouse("4号楼", "2单元", "201", new BigDecimal("180.00"), "商铺");
        }
    }

    private void createHouse(String building, String unit, String roomNo, BigDecimal area, String type) {
        House h = new House();
        h.setBuilding(building);
        h.setUnit(unit);
        h.setRoomNo(roomNo);
        h.setAreaSqm(area);
        h.setPropertyType(type);
        houseRepository.save(h);
    }

    private void initResidents() {
        if (residentRepository.count() == 0) {
            // 居民数据 - 多样化，包含不同年龄段、性别、职业、民族等
            // 1号楼1单元
            createResident("张三", "男", "110101198501151234", "13800138001",
                    LocalDate.of(1985, 1, 15), "汉族", "本科", "工程师",
                    1L, "1号楼1单元101室", "", "");
            createResident("李四", "女", "110101198805202345", "13900139002",
                    LocalDate.of(1988, 5, 20), "汉族", "硕士", "教师",
                    2L, "1号楼1单元102室", "", "");
            createResident("刘芳", "女", "110101199203121234", "13811223344",
                    LocalDate.of(1992, 3, 12), "汉族", "本科", "护士",
                    1L, "1号楼1单元201室", "", "");
            createResident("赵强", "男", "110101198706081234", "13822334455",
                    LocalDate.of(1987, 6, 8), "汉族", "高中", "司机",
                    2L, "1号楼1单元202室", "", "");
            createResident("陈静", "女", "110101199508251234", "13833445566",
                    LocalDate.of(1995, 8, 25), "汉族", "大专", "销售",
                    3L, "1号楼1单元301室", "", "");

            // 1号楼2单元
            createResident("王五", "男", "110101196003103456", "13700137003",
                    LocalDate.of(1960, 3, 10), "汉族", "大专", "退休",
                    6L, "1号楼2单元101室", "老人", "空巢老人");
            createResident("孙丽", "女", "110101197011251234", "13744556677",
                    LocalDate.of(1970, 11, 25), "满族", "高中", "个体",
                    7L, "1号楼2单元102室", "", "");
            createResident("赵六", "女", "110101199007154567", "13600136004",
                    LocalDate.of(1990, 7, 15), "回族", "本科", "医生",
                    8L, "1号楼2单元301室", "", "");
            createResident("孙七", "男", "110101197512085678", "13500135005",
                    LocalDate.of(1975, 12, 8), "汉族", "高中", "工人",
                    9L, "1号楼2单元302室", "低保", "");
            createResident("周明", "男", "110101196508121234", "13555667788",
                    LocalDate.of(1965, 8, 12), "汉族", "初中", "退休",
                    10L, "1号楼2单元401室", "老人,优抚", "退伍军人");

            // 2号楼1单元
            createResident("周八", "女", "110101198209206789", "13400134006",
                    LocalDate.of(1982, 9, 20), "满族", "本科", "会计",
                    11L, "2号楼1单元101室", "", "");
            createResident("吴九", "男", "110101195504157890", "13300133007",
                    LocalDate.of(1955, 4, 15), "汉族", "初中", "退休",
                    12L, "2号楼1单元102室", "老人", "");
            createResident("郑十", "女", "110101199511258901", "13200132008",
                    LocalDate.of(1995, 11, 25), "汉族", "硕士", "设计师",
                    13L, "2号楼1单元201室", "", "");
            createResident("钱进", "男", "110101199110231234", "13266778899",
                    LocalDate.of(1991, 10, 23), "汉族", "本科", "程序员",
                    14L, "2号楼1单元202室", "", "");
            createResident("林小红", "女", "110101198412301234", "13377889900",
                    LocalDate.of(1984, 12, 30), "汉族", "本科", "律师",
                    15L, "2号楼1单元301室", "", "");

            // 2号楼2单元
            createResident("黄磊", "男", "110101198301021234", "13488990011",
                    LocalDate.of(1983, 1, 2), "汉族", "硕士", "金融",
                    16L, "2号楼2单元401室", "", "");
            createResident("何丽", "女", "110101199006171234", "13599001122",
                    LocalDate.of(1990, 6, 17), "汉族", "本科", "记者",
                    17L, "2号楼2单元402室", "", "");
            createResident("高建国", "男", "110101195502031234", "13600112233",
                    LocalDate.of(1955, 2, 3), "汉族", "小学", "退休",
                    18L, "2号楼2单元501室", "老人", "");

            // 3号楼
            createResident("马超", "男", "110101199203141234", "13711223344",
                    LocalDate.of(1992, 3, 14), "回族", "本科", "厨师",
                    19L, "3号楼1单元101室", "", "");
            createResident("韩梅梅", "女", "110101198809091234", "13844556677",
                    LocalDate.of(1988, 9, 9), "汉族", "大专", "营业员",
                    20L, "3号楼1单元201室", "", "");
            createResident("杨帆", "男", "110101199305221234", "13955667788",
                    LocalDate.of(1993, 5, 22), "汉族", "博士", "研究员",
                    21L, "3号楼1单元502室", "", "");
            createResident("董洁", "女", "110101198706151234", "13966778899",
                    LocalDate.of(1987, 6, 15), "汉族", "硕士", "公务员",
                    22L, "3号楼1单元601室", "", "");

            // 4号楼商铺
            createResident("李老板", "男", "110101197808081234", "13799887766",
                    LocalDate.of(1978, 8, 8), "汉族", "高中", "商户",
                    24L, "4号楼1单元101室", "", "便利店老板");
        }
    }

    private void createResident(String name, String gender, String idCard, String phone,
                                LocalDate birthDate, String nation, String education,
                                String occupation, Long houseId, String addressDetail,
                                String specialTags, String remark) {
        Resident r = new Resident();
        r.setName(name);
        r.setGender(gender);
        r.setIdCard(idCard);
        r.setPhone(phone);
        r.setBirthDate(birthDate);
        r.setNation(nation);
        r.setEducation(education);
        r.setOccupation(occupation);
        r.setHouseId(houseId);
        r.setAddressDetail(addressDetail);
        r.setSpecialTags(specialTags);
        r.setRemark(remark);
        residentRepository.save(r);
    }

    private void initFamilyMembers() {
        if (familyMemberRepository.count() == 0) {
            // 张三的家庭成员
            createFamilyMember(1L, "张小明", "儿子", "110101201506011234", "", LocalDate.of(2015, 6, 1));
            createFamilyMember(1L, "李小红", "配偶", "110101198608152345", "13800138009", LocalDate.of(1986, 8, 15));

            // 李四的家庭成员
            createFamilyMember(2L, "李小华", "女儿", "110101201203103456", "", LocalDate.of(2012, 3, 10));

            // 王五的家庭成员
            createFamilyMember(6L, "王小芳", "女儿", "110101198810204567", "13900139008", LocalDate.of(1988, 10, 20));

            // 赵六的家庭成员
            createFamilyMember(8L, "赵小刚", "儿子", "110101201801155678", "", LocalDate.of(2018, 1, 15));
            createFamilyMember(8L, "孙小美", "配偶", "110101198912016789", "13600136008", LocalDate.of(1989, 12, 1));

            // 刘芳的家庭成员
            createFamilyMember(3L, "刘小明", "儿子", "110101201503035678", "", LocalDate.of(2015, 3, 3));

            // 赵强的家庭成员
            createFamilyMember(4L, "赵小燕", "配偶", "110101199005056789", "13822334466", LocalDate.of(1990, 5, 5));

            // 周八的家庭成员
            createFamilyMember(11L, "周小虎", "儿子", "110101201108088901", "", LocalDate.of(2011, 8, 8));
            createFamilyMember(11L, "周小凤", "女儿", "110101201508188902", "", LocalDate.of(2015, 8, 18));

            // 吴九的家庭成员
            createFamilyMember(12L, "吴小兰", "配偶", "110101195603257890", "13300133008", LocalDate.of(1956, 3, 25));

            // 郑十的家庭成员
            createFamilyMember(13L, "郑小鹏", "儿子", "110101202006151234", "", LocalDate.of(2020, 6, 15));

            // 钱进的配偶
            createFamilyMember(14L, "钱小丽", "配偶", "110101199207177890", "13266778800", LocalDate.of(1992, 7, 17));
        }
    }

    private void createFamilyMember(Long residentId, String name, String relation,
                                    String idCard, String phone, LocalDate birthDate) {
        FamilyMember fm = new FamilyMember();
        fm.setResidentId(residentId);
        fm.setName(name);
        fm.setRelation(relation);
        fm.setIdCard(idCard);
        fm.setPhone(phone);
        fm.setBirthDate(birthDate);
        familyMemberRepository.save(fm);
    }

    private void initAnnouncements() {
        if (announcementRepository.count() == 0) {
            createAnnouncement("春节放假通知",
                    "各位居民：\n\n根据国务院办公厅关于2024年春节假期安排的通知，结合本社区实际情况，社区服务中心春节放假安排如下：\n\n放假时间：2月9日（除夕）至2月17日（正月初八）\n\n值班安排：每天上午9:00-11:00有值班人员\n\n请大家合理安排办事时间，祝大家春节快乐！",
                    1L, true);
            createAnnouncement("垃圾分类新规",
                    "尊敬的各位居民：\n\n自2024年1月1日起，本小区将严格执行新的垃圾分类规定。请大家按照分类指引正确投放垃圾：\n\n- 可回收物：蓝色垃圾桶\n- 有害垃圾：红色垃圾桶\n- 厨余垃圾：绿色垃圾桶\n- 其他垃圾：灰色垃圾桶\n\n感谢大家的配合！",
                    2L, true);
            createAnnouncement("消防安全检查通知",
                    "为确保小区消防安全，本周末将进行消防安全检查，请各位居民配合：\n\n1. 请勿占用消防通道\n2. 检查家中电器设备\n3. 清理阳台堆积物\n\n如有疑问，请联系物业：12345678",
                    2L, false);
            createAnnouncement("老年人免费体检活动",
                    "社区将联合卫生服务中心开展老年人免费体检活动：\n\n时间：每月15日上午8:00-11:00\n地点：社区卫生服务中心\n对象：65岁以上老年人\n\n请携带身份证前往。",
                    2L, false);
        }
    }

    private void createAnnouncement(String title, String content, Long publisherId, boolean top) {
        Announcement a = new Announcement();
        a.setTitle(title);
        a.setContent(content);
        a.setPublisherId(publisherId);
        a.setTop(top);
        a.setPublishedAt(Instant.now().minus(7, ChronoUnit.DAYS));
        announcementRepository.save(a);
    }

    private void initActivities() {
        if (activityRepository.count() == 0) {
            Instant now = Instant.now();

            // 已结束的活动
            createActivity("春节联欢晚会",
                    "一年一度的社区春节联欢晚会即将举行，欢迎各位居民踊跃参与！\n\n节目形式：歌曲、舞蹈、小品、乐器演奏等\n\n报名地点：社区服务中心",
                    "社区活动中心",
                    now.minus(30, ChronoUnit.DAYS),
                    now.minus(29, ChronoUnit.DAYS),
                    100);

            createActivity("元宵节猜灯谜",
                    "欢度元宵，猜灯谜赢好礼！\n\n活动内容：传统灯谜竞猜、灯笼制作\n奖品：精美小礼品",
                    "社区广场",
                    now.minus(25, ChronoUnit.DAYS),
                    now.minus(25, ChronoUnit.DAYS).plus(3, ChronoUnit.HOURS),
                    80);

            createActivity("三八妇女节活动",
                    "关爱女性，健康同行\n\n内容：健康讲座、免费体检、插花体验",
                    "社区卫生服务中心",
                    now.minus(15, ChronoUnit.DAYS),
                    now.minus(15, ChronoUnit.DAYS).plus(4, ChronoUnit.HOURS),
                    60);

            // 即将开始的活动
            createActivity("春季健步行",
                    "春暖花开，让我们一起走出家门，享受春天！\n\n集合地点：社区广场\n出发时间：上午9:00\n路线：社区周边公园（全程约3公里）",
                    "社区广场",
                    now.plus(7, ChronoUnit.DAYS),
                    now.plus(7, ChronoUnit.DAYS).plus(2, ChronoUnit.HOURS),
                    50);

            createActivity("亲子手工活动",
                    "增进亲子感情，锻炼动手能力！\n\n内容：风筝制作、绘画、黏土等\n对象：3-12岁儿童及家长",
                    "社区活动室",
                    now.plus(14, ChronoUnit.DAYS),
                    now.plus(14, ChronoUnit.DAYS).plus(3, ChronoUnit.HOURS),
                    30);

            createActivity("健康养生讲座",
                    "邀请专业医生讲解春季养生知识\n\n内容：饮食调理、运动保健、常见病预防\n主讲：市人民医院内科专家",
                    "社区会议室",
                    now.plus(21, ChronoUnit.DAYS),
                    now.plus(21, ChronoUnit.DAYS).plus(2, ChronoUnit.HOURS),
                    80);

            createActivity("象棋比赛",
                    "以棋会友，乐在'棋'中\n\n比赛形式：个人赛，淘汰制\n奖项：一等奖1名、二等奖2名、三等奖3名",
                    "社区棋牌室",
                    now.plus(10, ChronoUnit.DAYS),
                    now.plus(10, ChronoUnit.DAYS).plus(5, ChronoUnit.HOURS),
                    40);

            createActivity("广场舞培训班",
                    "跳出健康，跳出快乐！\n\n内容：广场舞基础教学、成品舞学习\n适合人群：热爱舞蹈的居民朋友",
                    "社区广场",
                    now.plus(5, ChronoUnit.DAYS),
                    now.plus(5, ChronoUnit.DAYS).plus(2, ChronoUnit.HOURS),
                    100);

            createActivity("书法交流活动",
                    "弘扬传统文化，品味书法魅力\n\n内容：书法作品展示、现场书写、点评交流",
                    "社区文化活动中心",
                    now.plus(18, ChronoUnit.DAYS),
                    now.plus(18, ChronoUnit.DAYS).plus(4, ChronoUnit.HOURS),
                    35);

            createActivity("儿童绘本阅读",
                    "培养阅读习惯，陪伴快乐成长\n\n对象：4-10岁儿童\n内容：绘本故事分享、亲子共读",
                    "社区图书室",
                    now.plus(3, ChronoUnit.DAYS),
                    now.plus(3, ChronoUnit.DAYS).plus(2, ChronoUnit.HOURS),
                    20);

            createActivity("义诊活动",
                    "关爱健康，服务社区\n\n服务内容：血压血糖检测、中医问诊、用药咨询\n温馨提示：请携带身份证",
                    "社区卫生服务中心",
                    now.plus(12, ChronoUnit.DAYS),
                    now.plus(12, ChronoUnit.DAYS).plus(6, ChronoUnit.HOURS),
                    150);

            createActivity("环保知识宣传",
                    "绿色社区，从我做起\n\n内容：垃圾分类讲解、环保知识问答、废旧物品兑换",
                    "社区宣传栏前",
                    now.plus(8, ChronoUnit.DAYS),
                    now.plus(8, ChronoUnit.DAYS).plus(3, ChronoUnit.HOURS),
                    60);
        }
    }

    private void createActivity(String title, String description, String location,
                                Instant startTime, Instant endTime, int quota) {
        CommunityActivity activity = new CommunityActivity();
        activity.setTitle(title);
        activity.setDescription(description);
        activity.setLocation(location);
        activity.setStartTime(startTime);
        activity.setEndTime(endTime);
        activity.setQuota(quota);
        activityRepository.save(activity);
    }

    private void initActivityEnrollments() {
        if (enrollmentRepository.count() == 0) {
            // 已结束活动报名（仅供参考，不计入统计）
            // 春节联欢晚会(1): 50人报名
            for (int i = 1; i <= 10; i++) {
                createEnrollment(1L, (long) i);
            }
            // 元宵节猜灯谜(2): 60人
            for (int i = 1; i <= 12; i++) {
                createEnrollment(2L, (long) i);
            }
            // 三八妇女节(3): 45人
            for (int i = 1; i <= 9; i++) {
                createEnrollment(3L, (long) i);
            }

            // 春季健步行(4): 8/50人报名
            createEnrollment(4L, 1L);  // 张三
            createEnrollment(4L, 2L);  // 李四
            createEnrollment(4L, 4L);  // 赵强
            createEnrollment(4L, 8L);  // 赵六
            createEnrollment(4L, 13L); // 郑十
            createEnrollment(4L, 14L); // 钱进
            createEnrollment(4L, 15L); // 林小红
            createEnrollment(4L, 22L); // 董洁

            // 广场舞培训班(5): 15/100人报名
            for (int i = 1; i <= 5; i++) {
                createEnrollment(5L, (long) i);
            }

            // 儿童绘本阅读(6): 12/20人报名
            createEnrollment(6L, 1L);   // 张三
            createEnrollment(6L, 2L);   // 李四
            createEnrollment(6L, 3L);   // 刘芳
            createEnrollment(6L, 11L);  // 周八
            createEnrollment(6L, 13L);  // 郑十
            createEnrollment(6L, 14L);  // 钱进

            // 环保知识宣传(7): 25/60人报名
            for (int i = 1; i <= 7; i++) {
                createEnrollment(7L, (long) i);
            }

            // 象棋比赛(8): 18/40人报名
            for (int i = 1; i <= 6; i++) {
                createEnrollment(8L, (long) i);
            }

            // 亲子手工活动(9): 6/30人报名
            createEnrollment(9L, 3L);   // 刘芳
            createEnrollment(9L, 11L);  // 周八
            createEnrollment(9L, 13L); // 郑十
            createEnrollment(9L, 14L);  // 钱进
            createEnrollment(9L, 1L);  // 张三
            createEnrollment(9L, 2L);  // 李四

            // 义诊活动(10): 35/150人报名
            for (int i = 1; i <= 12; i++) {
                createEnrollment(10L, (long) i);
            }

            // 健康养生讲座(11): 10/80人报名
            createEnrollment(11L, 22L);  // 董洁
            createEnrollment(11L, 12L);  // 吴九
            createEnrollment(11L, 18L);  // 高建国
            createEnrollment(11L, 15L);  // 林小红
            createEnrollment(11L, 8L);   // 赵六
            createEnrollment(11L, 6L);   // 王五
            createEnrollment(11L, 7L);   // 孙丽
            createEnrollment(11L, 16L);  // 黄磊
            createEnrollment(11L, 19L);  // 马超
            createEnrollment(11L, 20L);  // 韩梅梅

            // 书法交流活动(12): 8/35人报名
            for (int i = 1; i <= 4; i++) {
                createEnrollment(12L, (long) i);
            }
        }
    }

    private void createEnrollment(Long activityId, Long residentId) {
        ActivityEnrollment enrollment = new ActivityEnrollment();
        enrollment.setActivityId(activityId);
        enrollment.setResidentId(residentId);
        enrollmentRepository.save(enrollment);
    }

    private void initEpidemicRegistrations() {
        if (epidemicRepository.count() == 0) {
            Instant now = Instant.now();

            // 绿码人员 - 大部分
            createEpidemicRegistration("张三", "110101198501151234", "13800138001",
                    new BigDecimal("36.5"), "绿码", "近期无外出", "无", 2L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("李四", "110101198805202345", "13900139002",
                    new BigDecimal("36.7"), "绿码", "上周去过超市", "无", 2L, now.minus(2, ChronoUnit.DAYS));
            createEpidemicRegistration("刘芳", "110101199203121234", "13811223344",
                    new BigDecimal("36.4"), "绿码", "无", "无", 2L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("赵强", "110101198706081234", "13822334455",
                    new BigDecimal("36.6"), "绿码", "出差返回", "无", 2L, now.minus(3, ChronoUnit.DAYS));
            createEpidemicRegistration("陈静", "110101199508251234", "13833445566",
                    new BigDecimal("36.8"), "绿码", "无", "无", 2L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("王五", "110101196003103456", "13700137003",
                    new BigDecimal("36.3"), "绿码", "近期无外出", "无", 3L, now.minus(4, ChronoUnit.DAYS));
            createEpidemicRegistration("孙丽", "110101197011251234", "13744556677",
                    new BigDecimal("36.5"), "绿码", "无", "无", 3L, now.minus(2, ChronoUnit.DAYS));
            createEpidemicRegistration("赵六", "110101199007154567", "13600136004",
                    new BigDecimal("36.4"), "绿码", "无", "无", 3L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("周明", "110101196508121234", "13555667788",
                    new BigDecimal("36.2"), "绿码", "近期无外出", "无", 3L, now.minus(5, ChronoUnit.DAYS));
            createEpidemicRegistration("周八", "110101198209206789", "13400134006",
                    new BigDecimal("36.6"), "绿码", "无", "无", 2L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("吴九", "110101195504157890", "13300133007",
                    new BigDecimal("36.3"), "绿码", "近期无外出", "无", 3L, now.minus(6, ChronoUnit.DAYS));
            createEpidemicRegistration("郑十", "110101199511258901", "13200132008",
                    new BigDecimal("36.7"), "绿码", "无", "无", 2L, now.minus(2, ChronoUnit.DAYS));
            createEpidemicRegistration("钱进", "110101199110231234", "13266778899",
                    new BigDecimal("36.5"), "绿码", "去过外地", "无", 2L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("林小红", "110101198412301234", "13377889900",
                    new BigDecimal("36.4"), "绿码", "无", "无", 3L, now.minus(3, ChronoUnit.DAYS));
            createEpidemicRegistration("黄磊", "110101198301021234", "13488990011",
                    new BigDecimal("36.6"), "绿码", "无", "无", 2L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("何丽", "110101199006171234", "13599001122",
                    new BigDecimal("36.8"), "绿码", "无", "无", 3L, now.minus(4, ChronoUnit.DAYS));
            createEpidemicRegistration("马超", "110101199203141234", "13711223344",
                    new BigDecimal("36.5"), "绿码", "去过风险区", "无", 2L, now.minus(2, ChronoUnit.DAYS));
            createEpidemicRegistration("韩梅梅", "110101198809091234", "13844556677",
                    new BigDecimal("36.4"), "绿码", "无", "无", 3L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("杨帆", "110101199305221234", "13955667788",
                    new BigDecimal("36.6"), "绿码", "无", "无", 2L, now.minus(5, ChronoUnit.DAYS));
            createEpidemicRegistration("董洁", "110101198706151234", "13966778899",
                    new BigDecimal("36.3"), "绿码", "近期无外出", "无", 3L, now.minus(3, ChronoUnit.DAYS));

            // 黄码人员 - 有外出或接触史
            createEpidemicRegistration("孙七", "110101197512085678", "13500135005",
                    new BigDecimal("36.8"), "黄码", "去过菜市场", "轻微咳嗽", 3L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("高建国", "110101195502031234", "13600112233",
                    new BigDecimal("36.9"), "黄码", "外地返回", "无", 3L, now.minus(2, ChronoUnit.DAYS));
            createEpidemicRegistration("李老板", "110101197808081234", "13799887766",
                    new BigDecimal("36.7"), "黄码", "跨省出行", "无", 2L, now.minus(1, ChronoUnit.DAYS));

            // 红码人员 - 需要隔离
            createEpidemicRegistration("张红", "110101199001011234", "13800001111",
                    new BigDecimal("37.2"), "红码", "中高风险区返回", "发热", 3L, now.minus(1, ChronoUnit.DAYS));
            createEpidemicRegistration("王强", "110101198502021234", "13900002222",
                    new BigDecimal("37.5"), "红码", "确诊病例接触", "咳嗽", 3L, now.minus(2, ChronoUnit.DAYS));
        }
    }

    private void createEpidemicRegistration(String name, String idCard, String phone,
                                            BigDecimal temperature, String healthCode,
                                            String travelHistory, String symptom, Long operatorId, Instant registerTime) {
        EpidemicRegistration reg = new EpidemicRegistration();
        reg.setPersonName(name);
        reg.setIdCard(idCard);
        reg.setPhone(phone);
        reg.setTemperature(temperature);
        reg.setHealthCode(healthCode);
        reg.setTravelHistory(travelHistory);
        reg.setSymptom(symptom);
        reg.setOperatorId(operatorId);
        reg.setRegisterTime(registerTime);
        epidemicRepository.save(reg);
    }

    private void initConvenienceServices() {
        if (convenienceServiceRepository.count() == 0) {
            // 待处理
            createServiceRequest("孙七", "13500135005", "家电维修",
                    "家里的洗衣机坏了，需要维修人员上门检查",
                    ConvenienceServiceRequest.Status.PENDING);
            createServiceRequest("赵六", "13600136004", "医疗咨询",
                    "想咨询关于儿童疫苗接种的相关问题",
                    ConvenienceServiceRequest.Status.PENDING);
            createServiceRequest("钱进", "13266778899", "管道疏通",
                    "厨房下水道堵塞，需要专业人员疏通",
                    ConvenienceServiceRequest.Status.PENDING);
            createServiceRequest("杨帆", "13955667788", "开锁服务",
                    "钥匙丢失，需要开锁服务",
                    ConvenienceServiceRequest.Status.PENDING);

            // 处理中
            createServiceRequest("吴九", "13300133007", "代购服务",
                    "行动不便，需要代购日常用品，请送货上门",
                    ConvenienceServiceRequest.Status.PROCESSING);
            createServiceRequest("林小红", "13377889900", "家政服务",
                    "需要周末上门打扫卫生，三室一厅",
                    ConvenienceServiceRequest.Status.PROCESSING);
            createServiceRequest("黄磊", "13488990011", "装修咨询",
                    "咨询房屋装修报价和设计方案",
                    ConvenienceServiceRequest.Status.PROCESSING);
            createServiceRequest("韩梅梅", "13844556677", "搬家服务",
                    "下个月需要搬家，咨询搬家费用",
                    ConvenienceServiceRequest.Status.PROCESSING);

            // 已完成
            createServiceRequest("王五", "13700137003", "家政服务",
                    "需要上门打扫卫生，面积约85平米",
                    ConvenienceServiceRequest.Status.DONE);
            createServiceRequest("周八", "13400134006", "家电维修",
                    "空调不制冷，需要加氟",
                    ConvenienceServiceRequest.Status.DONE);
            createServiceRequest("刘芳", "13811223344", "管道维修",
                    "马桶漏水，需要维修",
                    ConvenienceServiceRequest.Status.DONE);
            createServiceRequest("陈静", "13833445566", "法律咨询",
                    "咨询劳动纠纷相关法律问题",
                    ConvenienceServiceRequest.Status.DONE);

            // 已取消
            createServiceRequest("周八", "13400134006", "法律咨询",
                    "咨询关于房屋租赁的法律问题",
                    ConvenienceServiceRequest.Status.CANCELLED);
            createServiceRequest("高建国", "13600112233", "家电维修",
                    "冰箱不制冷（用户取消）",
                    ConvenienceServiceRequest.Status.CANCELLED);
        }
    }

    private void createServiceRequest(String name, String phone, String serviceType,
                                      String description, ConvenienceServiceRequest.Status status) {
        ConvenienceServiceRequest req = new ConvenienceServiceRequest();
        req.setApplicantName(name);
        req.setPhone(phone);
        req.setServiceType(serviceType);
        req.setDescription(description);
        req.setStatus(status);
        convenienceServiceRepository.save(req);
    }
}