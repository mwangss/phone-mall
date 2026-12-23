package com.jiubaiji.phonemall.app.domain;

import java.util.List;

public class PhoneDetailVO {
    //private Long id;
    private List<String> coverImages;
    private String brand;
    private String phoneName;
    private Float price;
    private String phoneDetail;
    //private Long createTime;
    //private Long updateTime;
    //private Integer isDeleted;


    public List<String> getCoverImages() {
        return coverImages;
    }

    public void setCoverImages(List<String> coverImages) {
        this.coverImages = coverImages;
    }



    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getPhoneName() {
        return phoneName;
    }

    public void setPhoneName(String phoneName) {
        this.phoneName = phoneName;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public String getPhoneDetail() {
        return phoneDetail;
    }

    public void setPhoneDetail(String phoneDetail) {
        this.phoneDetail = phoneDetail;
    }


}
