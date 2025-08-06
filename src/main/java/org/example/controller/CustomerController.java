package org.example.controller;

import org.example.entity.CustomerInfo;
import org.example.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private  final CustomerService customerService;

    // 构造方法注入 Service
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
        System.out.println("【CustomerController 构造方法】customerService 是否为 null？" + (customerService == null));
    }
    // 新增：查询单个客户（根据id）
    @GetMapping("/{id}") // 路径中的id作为参数
    public CustomerInfo getCustomer(@PathVariable Integer id) {
        return customerService.getCustomerById(id);
    }
    // 新增：按手机号查询（通过请求参数传递手机号）
    @GetMapping("/by-phone")
    public CustomerInfo getCustomerByPhone(@RequestParam String phoneNumber) {
        return customerService.getCustomerByPhone(phoneNumber);
    }
    // 新增：按手机号删除客户
    @DeleteMapping("/by-phone")
    public String deleteCustomerByPhone(@RequestParam String phoneNumber) {
        boolean isDeleted = customerService.deleteCustomerByPhone(phoneNumber);
        if (isDeleted) {
            return "手机号为 " + phoneNumber + " 的客户已成功删除";
        } else {
            return "未找到手机号为 " + phoneNumber + " 的客户";
        }
    }

    /**
     * 批量新增客户（接收前端 JSON 数据）
     * @param customerList 客户列表
     * @return 保存后的客户列表（含数据库生成的 ID）
     */
    @PostMapping("/batch")
    public List<CustomerInfo> batchAddCustomers(@RequestBody List<CustomerInfo> customerList) {
        return customerService.batchSaveCustomers(customerList);
    }

    /**
     * 生成并保存随机测试数据（用于开发环境填充数据库）
     * @param count 生成数量（默认 10 条）
     * @return 生成的随机客户列表
     */
    @PostMapping("/test/generate")
    public List<CustomerInfo> generateTestData(@RequestParam(defaultValue = "10") int count) {
        return customerService.generateAndSaveTestData(count);
    }

    /**
     * 查询所有客户数据
     * @return 客户列表
     */
    @GetMapping
    public List<CustomerInfo> getCustomers() {
        return customerService.findAllCustomers(); // 不再直接访问 customerRepository
    }
    // 新增：根据手机号修改客户信息
    @PutMapping("/by-phone")
    public String updateCustomer(@RequestParam String phoneNumber,
                                 @RequestBody CustomerInfo updateInfo) {
        CustomerInfo updated = customerService.updateCustomerByPhone(phoneNumber, updateInfo);
        if (updated != null) {
            return "手机号为 " + phoneNumber + " 的客户信息已更新";
        } else {
            return "未找到手机号为 " + phoneNumber + " 的客户";
        }
    }
}