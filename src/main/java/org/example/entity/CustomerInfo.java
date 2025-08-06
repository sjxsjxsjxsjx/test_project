package org.example.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customers_info")
public class CustomerInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String sex;

    @Column(name = "household_register")
    private String householdRegister;

    @Column(name = "work_adress")
    private String workAddress;

    @Column(name = "telephone",unique = true)
    private String phoneNumber;

    @Column(name = "telephone_operate")
    private String telecomOperator;

    // 无参构造方法（必须保留，框架可能需要）
    public CustomerInfo() {}

    // 全参构造方法（方便快速初始化对象）
    public CustomerInfo(Integer id, String name, String sex, String householdRegister,
                        String workAddress, String phoneNumber, String telecomOperator) {
        this.id = id;
        this.name = name;
        this.sex = sex;
        this.householdRegister = householdRegister;
        this.workAddress = workAddress;
        this.phoneNumber = phoneNumber;
        this.telecomOperator = telecomOperator;
    }

    // Getter 和 Setter 方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getHouseholdRegister() {
        return householdRegister;
    }

    public void setHouseholdRegister(String householdRegister) {
        this.householdRegister = householdRegister;
    }

    public String getWorkAddress() {
        return workAddress;
    }

    public void setWorkAddress(String workAddress) {
        this.workAddress = workAddress;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getTelecomOperator() {
        return telecomOperator;
    }

    public void setTelecomOperator(String telecomOperator) {
        this.telecomOperator = telecomOperator;
    }

    // 重写 toString 方法（可选，但方便调试）
    @Override
    public String toString() {
        return "CustomerInfo{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", sex='" + sex + '\'' +
                ", householdRegister='" + householdRegister + '\'' +
                ", workAddress='" + workAddress + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", telecomOperator='" + telecomOperator + '\'' +
                '}';
    }
}