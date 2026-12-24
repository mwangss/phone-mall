package com.jiubaiji.phonemall.app.controller;

import com.jiubaiji.phonemall.app.domain.PhoneDetailVO;
import com.jiubaiji.phonemall.app.domain.PhoneListVO;
import com.jiubaiji.phonemall.app.domain.PhoneResultVO;
import com.jiubaiji.phonemall.module.PhoneShopingMall;
import com.jiubaiji.phonemall.module.PhoneShopingMallService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@Slf4j
@RestController
public class PhoneAppController {
    @Autowired
    private PhoneShopingMallService phoneShopingMallService;

    @RequestMapping("/phone/info")
    public PhoneResultVO info() {
        log.info("收到查询手机信息列表请求");

        List<PhoneShopingMall> mall = phoneShopingMallService.getInfo();

        List<PhoneListVO> list = new ArrayList<>();
        for (PhoneShopingMall temp : mall) {
            PhoneListVO vo = new PhoneListVO();
            vo.setPhoneId(temp.getId()).setPhoneImage(temp.getCoverImages())
                    .setPhoneName(temp.getPhoneName()).setPrice(temp.getPrice());
            list.add(vo);
        }
        return new PhoneResultVO(list);
    }

    @RequestMapping("/phone/detail")
    public PhoneDetailVO detail(@RequestParam("phoneId") Long phoneId) {
        log.info("查询手机详情，phoneId={}", phoneId);

        PhoneShopingMall mall = phoneShopingMallService.getDetail(phoneId);

        PhoneDetailVO list = new PhoneDetailVO();
        if (mall.getCoverImages() != null && !mall.getCoverImages().isEmpty()) {
            list.setCoverImages(Arrays.asList(mall.getCoverImages().split("\\$")));
        } else {
            list.setCoverImages(new ArrayList<>());
        }
        list.setBrand(mall.getBrand()).setPhoneName(mall.getPhoneName())
                .setPrice(mall.getPrice()).setPhoneDetail(mall.getPhoneDetail());

        return list;

    }
}
