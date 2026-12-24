package com.jiubaiji.phonemall.app.domain;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

@Data
@Accessors(chain = true)
public class PhoneDetailVO {

    private List<String> coverImages;
    private String brand;
    private String phoneName;
    private BigDecimal price;
    private String phoneDetail;

}
