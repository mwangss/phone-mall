package com.jiubaiji.phonemall.module;

import lombok.Data;

@Data
public class PhoneShopingMall {
    private Long id;
    private String coverImages;
    private String brand;
    private String phoneName;
    private Float price;
    private String phoneDetail;
    private Long createTime;
    private Long updateTime;
    private Integer isDeleted;


}
