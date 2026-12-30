package com.jiubaiji.phonemall.console.controller;

import com.jiubaiji.phonemall.module.service.PhoneService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@Slf4j
@RestController
public class PhoneController {
    @Autowired
    private PhoneService phoneService;

    @RequestMapping("/phone/create")
    public String create(@RequestParam("coverImages") String coverImages, @RequestParam("brand") String brand,
                         @RequestParam("phoneName") String phoneName, @RequestParam("price") Float price,
                         @RequestParam("phoneDetail") String phoneDetail) {
        log.info("新增手机请求");
        BigDecimal priceb = new BigDecimal(price.toString());
        int result = phoneService.create(coverImages, brand, phoneName, priceb, phoneDetail);
        if (result != 0) {
            return "自增id是：" + result;
        } else {
            return "失败";
        }
    }

    @RequestMapping("/phone/update")
    public String update(@RequestParam("phoneId") Long phoneId, @RequestParam("coverImages") String coverImages, @RequestParam("brand") String brand,
                         @RequestParam("phoneName") String phoneName, @RequestParam("price") Float price,
                         @RequestParam("phoneDetail") String phoneDetail) {
        log.info("更新手机信息请求");
        BigDecimal priceb = new BigDecimal(price.toString());
        return 1 == phoneService.update(phoneId, coverImages, brand, phoneName, priceb, phoneDetail) ? "成功" : "失败";
    }

    @RequestMapping("/phone/delete")
    public String delete(@RequestParam("phoneId") Long phoneId) {
        log.info("删除手机信息请求，删除phoneId={}", phoneId);
        return 1 == phoneService.delete(phoneId) ? "成功" : "失败";
    }
}
