package org.example.utils;

import org.example.entity.CustomerInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 随机数据生成工具类，用于创建测试数据
 */
public class RandomDataUtils {
    private static final Random RANDOM = ThreadLocalRandom.current();

    // 常用姓氏
    private static final List<String> LAST_NAMES = Arrays.asList(
            "赵", "钱", "孙", "李", "周", "吴", "郑", "王", "张", "刘",
            "陈", "杨", "黄", "赵", "吴", "周", "徐", "孙", "马", "朱"
    );

    // 常用名字（男）
    private static final List<String> MALE_FIRST_NAMES = Arrays.asList(
            "伟", "强", "军", "杰", "磊", "涛", "明", "刚", "平", "辉",
            "俊", "飞", "凯", "斌", "洋", "勇", "伟", "杰", "磊", "强"
    );

    // 常用名字（女）
    private static final List<String> FEMALE_FIRST_NAMES = Arrays.asList(
            "芳", "娜", "丽", "娟", "敏", "静", "英", "丹", "桂", "凤",
            "秀", "兰", "霞", "婷", "慧", "莹", "晶", "雪", "琳", "琴"
    );

    // 省份列表（用于户籍地址）
    private static final List<String> PROVINCES = Arrays.asList(
            "北京", "天津", "河北", "山西", "内蒙古", "辽宁", "吉林", "黑龙江",
            "上海", "江苏", "浙江", "安徽", "福建", "江西", "山东", "河南",
            "湖北", "湖南", "广东", "广西", "海南", "重庆", "四川", "贵州",
            "云南", "西藏", "陕西", "甘肃", "青海", "宁夏", "新疆"
    );

    // 运营商列表
    private static final List<String> TELECOM_OPERATORS = Arrays.asList(
            "移动", "联通", "电信", "广电"
    );

    // 手机号前缀
    private static final List<String> PHONE_PREFIXES = Arrays.asList(
            "130", "131", "132", "133", "134", "135", "136", "137", "138", "139",
            "145", "147", "150", "151", "152", "153", "155", "156", "157", "158", "159",
            "166", "170", "171", "172", "173", "175", "176", "177", "178", "180", "181",
            "182", "183", "184", "185", "186", "187", "188", "189", "198", "199"
    );

    /**
     * 生成随机姓名
     * @param isMale 是否为男性
     * @return 随机姓名
     */
    public static String generateName(boolean isMale) {
        String lastName = LAST_NAMES.get(RANDOM.nextInt(LAST_NAMES.size()));
        String firstName = isMale ?
                MALE_FIRST_NAMES.get(RANDOM.nextInt(MALE_FIRST_NAMES.size())) :
                FEMALE_FIRST_NAMES.get(RANDOM.nextInt(FEMALE_FIRST_NAMES.size()));
        return lastName + firstName;
    }

    /**
     * 生成随机性别
     * @return "男" 或 "女"
     */
    public static String generateSex() {
        return RANDOM.nextBoolean() ? "男" : "女";
    }

    /**
     * 生成随机手机号
     * @return 11位手机号
     */
    public static String generatePhoneNumber() {
        String prefix = PHONE_PREFIXES.get(RANDOM.nextInt(PHONE_PREFIXES.size()));
        StringBuilder sb = new StringBuilder(prefix);
        for (int i = 0; i < 8; i++) {
            sb.append(RANDOM.nextInt(10));
        }
        return sb.toString();
    }

    /**
     * 生成随机户籍地址
     * @return 省份+随机地址描述
     */
    public static String generateHouseholdRegister() {
        String province = PROVINCES.get(RANDOM.nextInt(PROVINCES.size()));
        return province + "省" + generateRandomAddressDetail();
    }

    /**
     * 生成随机工作地址
     * @return 省份+随机地址描述
     */
    public static String generateWorkAddress() {
        String province = PROVINCES.get(RANDOM.nextInt(PROVINCES.size()));
        return province + "市" + generateRandomAddressDetail();
    }

    /**
     * 生成随机地址详情
     */
    private static String generateRandomAddressDetail() {
        return "第" + (RANDOM.nextInt(100) + 1) + "街道" +
                (RANDOM.nextInt(1000) + 100) + "号" +
                (RANDOM.nextInt(100) + 1) + "栋" +
                (RANDOM.nextInt(100) + 1) + "单元" +
                (RANDOM.nextInt(1000) + 1000) + "室";
    }

    /**
     * 生成随机运营商
     * @return 运营商名称
     */
    public static String generateTelecomOperator() {
        return TELECOM_OPERATORS.get(RANDOM.nextInt(TELECOM_OPERATORS.size()));
    }

    /**
     * 生成单个随机客户信息
     * @return 客户实体（与数据库字段完全对应）
     */
    public static CustomerInfo generateCustomer() {
        boolean isMale = RANDOM.nextBoolean();
        String name = generateName(isMale);
        String sex = isMale ? "男" : "女";
        String phoneNumber = generatePhoneNumber(); // 对应数据库 telephone 字段
        String householdRegister = generateHouseholdRegister();
        String workAddress = generateWorkAddress();
        String telecomOperator = generateTelecomOperator(); // 对应数据库 telephone_operate 字段

        // 参数顺序与 CustomerInfo 构造方法一致
        return new CustomerInfo(null, name, sex, householdRegister, workAddress, phoneNumber, telecomOperator);
    }

    /**
     * 生成多个随机客户信息
     * @param count 生成数量
     * @return 客户列表
     */
    public static List<CustomerInfo> generateCustomers(int count) {
        List<CustomerInfo> customers = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            customers.add(generateCustomer());
        }
        return customers;
    }
}