package com.jiubaiji.phonemall.module.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Phone {
    private Long id;
    private String coverImages;
    private String brand;
    private String phoneName;
    private BigDecimal price;
    private String phoneDetail;
    private Long createTime;
    private Long updateTime;
    private Byte isDeleted;

}
