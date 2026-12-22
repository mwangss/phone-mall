package com.jiubaiji.phonemall.app.controller;

import com.jiubaiji.phonemall.module.PhoneDetail;
import com.jiubaiji.phonemall.module.PhoneList;
import com.jiubaiji.phonemall.module.PhoneShopingMall;
import com.jiubaiji.phonemall.module.PhoneShopingMallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PhoneAppController {
    @Autowired
    private PhoneShopingMallService phoneShopingMallService;

    @RequestMapping("/phone/info")
    public List<PhoneList> info() {
        return phoneShopingMallService.getInfo();
    }

    @RequestMapping("/phone/detail")
    public List<PhoneDetail> detail() {
        return phoneShopingMallService.getDetail();
    }
}
