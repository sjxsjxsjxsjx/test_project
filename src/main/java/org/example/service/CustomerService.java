package org.example.service;

import org.example.dao.CustomerInfoRepository;
import org.example.entity.CustomerInfo;
import org.example.utils.RandomDataUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {

    public  final CustomerInfoRepository customerRepository;

    // 构造方法注入 Repository
    public CustomerService(CustomerInfoRepository customerRepository) {
        this.customerRepository = customerRepository;
        System.out.println("【CustomerService 构造方法】customerRepository 是否为 null？" + (customerRepository == null));
    }
    // 新增：按手机号删除客户
    @Transactional
    public boolean deleteCustomerByPhone(String phoneNumber) {
        // 先检查客户是否存在
        if (customerRepository.findByPhoneNumber(phoneNumber).isPresent()) {
            customerRepository.deleteByPhoneNumber(phoneNumber);
            return true; // 删除成功
        }
        return false; // 客户不存在，删除失败
    }
    // 新增：根据id查询单个客户
    public CustomerInfo getCustomerById(Integer id) {
        // 如果找不到客户，返回null（或抛异常，根据需求选择）
        return customerRepository.findById(id).orElse(null);
    }
    // 新增：根据手机号查询单个客户
    public CustomerInfo getCustomerByPhone(String phoneNumber) {
        // 如果找不到，返回null
        return customerRepository.findByPhoneNumber(phoneNumber).orElse(null);
    }

    // 新增：查询所有客户的方法
    public List<CustomerInfo> findAllCustomers() {
        return customerRepository.findAll(); // 在这里调用 findAll()
    }
    @Transactional
    public List<CustomerInfo> batchSaveCustomers(List<CustomerInfo> customerList) {
        // 调用 JPA 内置的 saveAll 方法
        return customerRepository.saveAll(customerList);
    }

    /**
     * 生成并批量保存随机测试数据
     * @param count 生成数量
     * @return 保存后的随机客户列表
     */
    @Transactional
    public List<CustomerInfo> generateAndSaveTestData(int count) {
        List<CustomerInfo> testData = RandomDataUtils.generateCustomers(count);
        return customerRepository.saveAll(testData);
    }
    // 新增：根据手机号修改客户信息
    @Transactional
    public CustomerInfo updateCustomerByPhone(String phoneNumber, CustomerInfo updateInfo) {
        // 1. 先查询原客户是否存在
        return customerRepository.findByPhoneNumber(phoneNumber)
                .map(existingCustomer -> {
                    // 2. 存在则更新字段（只更新非空的字段）
                    if (updateInfo.getName() != null) {
                        existingCustomer.setName(updateInfo.getName());
                    }
                    if (updateInfo.getSex() != null) {
                        existingCustomer.setSex(updateInfo.getSex());
                    }
                    if (updateInfo.getHouseholdRegister() != null) {
                        existingCustomer.setHouseholdRegister(updateInfo.getHouseholdRegister());
                    }
                    if (updateInfo.getWorkAddress() != null) {
                        existingCustomer.setWorkAddress(updateInfo.getWorkAddress());
                    }
                    if (updateInfo.getTelecomOperator() != null) {
                        existingCustomer.setTelecomOperator(updateInfo.getTelecomOperator());
                    }
                    // 注意：不允许修改手机号本身，避免唯一约束问题

                    // 3. 保存更新后的客户信息
                    return customerRepository.save(existingCustomer);
                })
                .orElse(null); // 4. 不存在则返回null
    }
}