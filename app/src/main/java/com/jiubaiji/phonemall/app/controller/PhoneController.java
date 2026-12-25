package com.jiubaiji.phonemall.app.controller;

import com.jiubaiji.phonemall.app.domain.PhoneDetailVO;
import com.jiubaiji.phonemall.app.domain.PhoneListVO;
import com.jiubaiji.phonemall.app.domain.PhoneResultVO;
import com.jiubaiji.phonemall.module.entity.Phone;
import com.jiubaiji.phonemall.module.service.PhoneService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.*;

@Slf4j
@RestController
public class PhoneController {
    @Autowired
    private PhoneService phoneService;

    @RequestMapping("/phone/list")
    public PhoneResultVO list() {
        log.info("收到查询手机信息列表请求");

        List<Phone> mall = phoneService.getList();

        List<PhoneListVO> result = new ArrayList<>();
        for (Phone temp : mall) {
            PhoneListVO vo = new PhoneListVO();
            vo.setPhoneId(temp.getId()).setPhoneImage(Arrays.asList(temp.getCoverImages().split("\\$")).getFirst())
                    .setPhoneName(temp.getPhoneName()).setPrice(temp.getPrice().floatValue());
            result.add(vo);
        }
        return new PhoneResultVO(result);
    }

    @RequestMapping("/phone/detail")
    public PhoneDetailVO detail(@RequestParam("phoneId") Long phoneId) {
        log.info("查询手机详情，phoneId={}", phoneId);

        Phone mall = phoneService.getDetail(phoneId);

        PhoneDetailVO result = new PhoneDetailVO();
        if (mall.getCoverImages() != null && !mall.getCoverImages().isEmpty()) {
            result.setCoverImages(Arrays.asList(mall.getCoverImages().split("\\$")));
        } else {
            result.setCoverImages(new ArrayList<>());
        }
        result.setBrand(mall.getBrand()).setPhoneName(mall.getPhoneName())
                .setPrice(mall.getPrice().floatValue()).setPhoneDetail(mall.getPhoneDetail());
        return result;
    }
}
