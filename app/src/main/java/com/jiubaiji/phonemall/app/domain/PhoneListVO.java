package com.jiubaiji.phonemall.app.domain;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
public class PhoneListVO {
    private String phoneImage;
    private String phoneName;
    private Float price;
    private Long phoneId;
}
