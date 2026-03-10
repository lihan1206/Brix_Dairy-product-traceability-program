package com.dairy.trace.config;

import com.dairy.trace.entity.*;
import com.dairy.trace.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private MilkSourceRepository milkSourceRepository;
    @Autowired
    private TransportRepository transportRepository;
    @Autowired
    private ProductionRepository productionRepository;
    @Autowired
    private QualityReportRepository qualityReportRepository;
    @Autowired
    private StorageRepository storageRepository;
    @Autowired
    private DeliveryRepository deliveryRepository;
    @Autowired
    private ProductInfoRepository productInfoRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        initializeUsers();
        initializeTraceDataSafely();
    }

    private void initializeUsers() {
        logger.info("检查并初始化默认用户...");
        ensureUser("admin", "123456", "ADMIN", "系统管理员", "13800000000");
        ensureUser("farm01", "123456", "FARM", "内蒙古锡林郭勒牧场", "13811111111");
        ensureUser("factory01", "123456", "FACTORY", "呼和浩特第一加工厂", "13822222222");
        ensureUser("logistics01", "123456", "LOGISTICS", "嘉里大通物流", "13833333333");
        ensureUser("retailer01", "123456", "RETAILER", "北京物美超市", "13844444444");
        ensureUser("consumer01", "123456", "CONSUMER", "北京王先生", "13855555555");
    }

    private void initializeTraceDataSafely() {
        try {
            if (!shouldInitializeTraceData()) {
                logger.info("检测到已有溯源业务数据，跳过初始化。");
                return;
            }

            logger.info("正在初始化完整的全生命周期溯源数据...");

            String batch1 = "BATCH-20240310-001";
            String qr1 = "QR2024031001";
            Long farmId = getUserIdByUsername("farm01");
            Long factoryId = getUserIdByUsername("factory01");
            Long logisticsId = getUserIdByUsername("logistics01");
            Long retailerId = getUserIdByUsername("retailer01");

            MilkSource ms1 = new MilkSource();
            ms1.setCowNumber("COW-88888");
            ms1.setMilkingTime(LocalDateTime.now().minusDays(10));
            ms1.setTestData("{\"蛋白质\": \"3.6g\", \"脂肪\": \"4.4g\", \"体细胞\": \"<20万\"}");
            ms1.setBatchNumber(batch1);
            ms1.setFarmId(farmId);
            ms1.setImageUrl("/images/farm.png");
            milkSourceRepository.save(ms1);

            Transport t1 = new Transport();
            t1.setBatchNumber(batch1);
            t1.setVehicleNumber("蒙A88888");
            t1.setTemperature("4℃");
            t1.setDepartureTime(LocalDateTime.now().minusDays(9));
            t1.setArrivalTime(LocalDateTime.now().minusDays(9).plusHours(5));
            t1.setFarmId(farmId);
            transportRepository.save(t1);

            Production p1 = new Production();
            p1.setBatchNumber(batch1);
            p1.setProductName("特仑苏有机纯牛奶 250mL");
            p1.setAdditives("无防腐剂添加");
            p1.setProductionTime(LocalDateTime.now().minusDays(8));
            p1.setFactoryId(factoryId);
            p1.setImageUrl("/images/factory.png");
            productionRepository.save(p1);

            QualityReport qrpt1 = new QualityReport();
            qrpt1.setBatchNumber(batch1);
            qrpt1.setMicrobialIndicators("{\"菌落总数\": \"<10CFU\", \"大肠菌群\": \"未检出\"}");
            qrpt1.setNutritionInfo("{\"钙\": \"120mg\", \"维生素D\": \"1.0μg\"}");
            qrpt1.setPassed(true);
            qrpt1.setFactoryId(factoryId);
            qrpt1.setImageUrl("/images/quality.png");
            qualityReportRepository.save(qrpt1);

            Storage s1 = new Storage();
            s1.setBatchNumber(batch1);
            s1.setTemperature("3.5℃");
            s1.setHumidity("55%");
            s1.setRecordTime(LocalDateTime.now().minusDays(7));
            s1.setLogisticsId(logisticsId);
            storageRepository.save(s1);

            Delivery d1 = new Delivery();
            d1.setBatchNumber(batch1);
            d1.setRecipient("物美超市双井店负责人");
            d1.setRecipientPhone("13866667777");
            d1.setAddress("北京市朝阳区广渠路31号");
            d1.setDeliveryTime(LocalDateTime.now().minusDays(6));
            d1.setLogisticsId(logisticsId);
            d1.setImageUrl("/images/delivery.png");
            deliveryRepository.save(d1);

            ProductInfo pi1 = new ProductInfo();
            pi1.setQrCode(qr1);
            pi1.setBatchNumber(batch1);
            pi1.setShelfLocation("乳制品区-03号冷藏柜");
            pi1.setPromotionInfo("买一箱送一瓶");
            pi1.setRetailerId(retailerId);
            pi1.setImageUrl("/images/retail.png");
            productInfoRepository.save(pi1);

            logger.info("溯源数据初始化完成: {}", batch1);
        } catch (Exception e) {
            logger.error("溯源演示数据初始化失败，已跳过，不影响系统启动。", e);
        }
    }

    private boolean shouldInitializeTraceData() {
        return milkSourceRepository.count() == 0
                && transportRepository.count() == 0
                && productionRepository.count() == 0
                && qualityReportRepository.count() == 0
                && storageRepository.count() == 0
                && deliveryRepository.count() == 0
                && productInfoRepository.count() == 0;
    }

    private void ensureUser(String username, String password, String role, String realName, String phone) {
        if (userRepository.existsByUsername(username)) {
            return;
        }
        createUser(username, password, role, realName, phone);
    }

    private Long getUserIdByUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.map(User::getId)
                .orElseThrow(() -> new IllegalStateException("缺少初始化用户: " + username));
    }

    private void createUser(String username, String password, String role, String realName, String phone) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        user.setRealName(realName);
        user.setPhone(phone);
        user.setEnabled(true);
        userRepository.save(user);
        logger.info("创建用户: {} ({})", username, role);
    }
}
