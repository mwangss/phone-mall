package com.jiubaiji.phonemall.module.service;


import com.jiubaiji.phonemall.module.entity.Phone;
import com.jiubaiji.phonemall.module.mapper.PhoneMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PhoneService {
    @Autowired
    private PhoneMapper phoneMapper;

    public List<Phone> getList() {
        return phoneMapper.getList();
    }

    public Phone getDetail(Long phoneId) {
        return phoneMapper.getDetail(phoneId);
    }

    public int create(String coverImages, String brand, String phoneName, BigDecimal price, String phoneDetail) {
        Phone phone = new Phone();
        phone.setCoverImages(coverImages);
        phone.setBrand(brand);
        phone.setPhoneName(phoneName);
        phone.setPrice(price);
        phone.setPhoneDetail(phoneDetail);
        long now = System.currentTimeMillis() / 1000;   // 当前时间戳（秒）
        phone.setCreateTime(now);
        phone.setUpdateTime(now);
        phone.setIsDeleted((byte) 0);
        int rows = phoneMapper.insert(phone);
        if (rows == 1) {
            return phone.getId().intValue();
        } else {
            return 0;
        }
    }

    public int update(Long phoneId, String coverImages, String brand, String phoneName, BigDecimal price, String phoneDetail) {
        Phone phone1 = new Phone();
        phone1.setId(phoneId);
        phone1.setCoverImages(coverImages);
        phone1.setBrand(brand);
        phone1.setPhoneName(phoneName);
        phone1.setPrice(price);
        phone1.setPhoneDetail(phoneDetail);
        long now = System.currentTimeMillis() / 1000;   // 当前时间戳（秒）
        phone1.setUpdateTime(now);
        return phoneMapper.update(phone1);
    }

    public int delete(Long phoneId) {
        return phoneMapper.delete(phoneId, System.currentTimeMillis() / 1000);
    }

}
