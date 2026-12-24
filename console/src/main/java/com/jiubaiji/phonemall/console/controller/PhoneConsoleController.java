package com.jiubaiji.phonemall.console.controller;

import com.jiubaiji.phonemall.module.PhoneShopingMallService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class PhoneConsoleController {
    @Autowired
    private PhoneShopingMallService phoneShopingMallService;

    @RequestMapping("/phone/create")
    public String create(@RequestParam("coverImage") String coverImages, @RequestParam("brand") String brand,
                         @RequestParam("phoneName") String phoneName, @RequestParam("price") float price,
                         @RequestParam("phoneDetail") String phoneDetail) {
        log.info("新增手机请求");
        return 1 == phoneShopingMallService.create(coverImages, brand, phoneName, price, phoneDetail) ? "成功" : "失败";
    }

    @RequestMapping("/phone/update")
    public String update(@RequestParam("phoneId") Long phoneId, @RequestParam("coverImage") String coverImages, @RequestParam("brand") String brand,
                         @RequestParam("phoneName") String phoneName, @RequestParam("price") float price,
                         @RequestParam("phoneDetail") String phoneDetail) {
        log.info("更新手机信息请求");
        return 1 == phoneShopingMallService.update(phoneId, coverImages, brand, phoneName, price, phoneDetail) ? "成功" : "失败";

    }

    @RequestMapping("/phone/delete")
    public String delete(@RequestParam("phoneId") Long phoneId) {
        log.info("删除手机信息请求，删除phoneId={}",phoneId);
        return 1 == phoneShopingMallService.delete(phoneId) ? "成功" : "失败";

    }
}
