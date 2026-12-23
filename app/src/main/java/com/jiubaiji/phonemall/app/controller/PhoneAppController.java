package com.jiubaiji.phonemall.app.controller;

import com.jiubaiji.phonemall.app.domain.PhoneDetailVO;
import com.jiubaiji.phonemall.app.domain.PhoneListVO;
import com.jiubaiji.phonemall.module.PhoneShopingMall;
import com.jiubaiji.phonemall.module.PhoneShopingMallService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
public class PhoneAppController {
    @Autowired
    private PhoneShopingMallService phoneShopingMallService;

    @RequestMapping("/phone/info")
    public Map<String, Object> info() {
        List<PhoneShopingMall> mall = phoneShopingMallService.getInfo();

        List<PhoneListVO> list = new ArrayList<>();
        for (PhoneShopingMall temp : mall) {
            PhoneListVO vo = new PhoneListVO();
            vo.setPhoneId(temp.getId());
            vo.setPhoneImage(temp.getCoverImages());
            vo.setPhoneName(temp.getPhoneName());
            vo.setPrice(temp.getPrice());
            list.add(vo);
        }
        return Collections.singletonMap("list", list);
    }

    @RequestMapping("/phone/detail")
    public PhoneDetailVO detail(@RequestParam("phoneId") Long phoneId) {
        PhoneShopingMall mall = phoneShopingMallService.getDetail(phoneId);

        PhoneDetailVO list = new PhoneDetailVO();
        if (mall.getCoverImages() != null && !mall.getCoverImages().isEmpty()) {
            list.setCoverImages(Arrays.asList(mall.getCoverImages().split("\\$")));
        } else {
            list.setCoverImages(new ArrayList<>());
        }
        list.setBrand(mall.getBrand());
        list.setPhoneName(mall.getPhoneName());
        list.setPrice(mall.getPrice());
        list.setPhoneDetail(mall.getPhoneDetail());

        return list;

    }
}
