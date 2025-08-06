package org.example.dao;

import org.example.entity.CustomerInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CustomerInfoRepository extends JpaRepository<CustomerInfo, Integer> {
    // 无需自定义方法，直接使用 JpaRepository 提供的 saveAll()
    Optional<CustomerInfo> findByPhoneNumber(String phoneNumber);
    // 新增：按手机号删除
    void deleteByPhoneNumber(String phoneNumber);
}