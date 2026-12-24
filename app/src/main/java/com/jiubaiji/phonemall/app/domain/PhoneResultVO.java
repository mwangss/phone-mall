package com.jiubaiji.phonemall.app.domain;

import lombok.Data;

import java.util.List;
@Data
public class PhoneResultVO {
    private List<PhoneListVO> list;

    public PhoneResultVO(List<PhoneListVO> list) {
        this.list = list;
    }

//    public List<PhoneListVO> getList() {
//        return list;
//    }

}
