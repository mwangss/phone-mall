package com.jiubaiji.phonemall.module;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhoneShopingMallService {
    @Autowired
    private PhoneShopingMallMapper phoneShopingMallMapper;
    public List<PhoneShopingMall> getInfo() {
        return phoneShopingMallMapper.getInfo();
    }
    public PhoneShopingMall getDetail(Long phoneId) {
        return phoneShopingMallMapper.getDetail(phoneId);
    }

    public int create(String coverImages,String brand,String phoneName,float price,String phoneDetail)
    {
        PhoneShopingMall phone = new PhoneShopingMall();
        phone.setCoverImages(coverImages);
        phone.setBrand(brand);
        phone.setPhoneName(phoneName);
        phone.setPrice(price);
        phone.setPhoneDetail(phoneDetail);
        long now = System.currentTimeMillis() / 1000;   // 当前时间戳（秒）
        phone.setCreateTime(now);
        phone.setUpdateTime(now);
        phone.setIsDeleted(0);
        return phoneShopingMallMapper.insert(phone);
    }

    public int update(Long phoneId,String coverImages,String brand,String phoneName,float price,String phoneDetail)
    {
        PhoneShopingMall phone1 = new PhoneShopingMall();
        phone1.setId(phoneId);
        phone1.setCoverImages(coverImages);
        phone1.setBrand(brand);
        phone1.setPhoneName(phoneName);
        phone1.setPrice(price);
        phone1.setPhoneDetail(phoneDetail);
        long now = System.currentTimeMillis() / 1000;   // 当前时间戳（秒）
        phone1.setUpdateTime(now);
        return phoneShopingMallMapper.update(phone1);
    }
    public int delete(Long phoneId) {
        return phoneShopingMallMapper.delete(phoneId, System.currentTimeMillis() / 1000);
    }


}
