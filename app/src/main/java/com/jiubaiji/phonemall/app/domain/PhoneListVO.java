package com.jiubaiji.phonemall.app.domain;

public class PhoneListVO {

    private String phoneImage;
    //private String brand;
    private String phoneName;
    private Float price;
    private Long phoneId;
    //private String phoneDetail;
    //private Long createTime;
    //private Long updateTime;
    //private Integer isDeleted;


    public Long getPhoneId() {
        return phoneId;
    }

    public void setPhoneId(Long phoneId) {
        this.phoneId = phoneId;
    }

    public String getPhoneImage() {
        return phoneImage;
    }

    public void setPhoneImage(String phoneImage) {
        this.phoneImage = phoneImage;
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

    public void setPrice(float price) {
        this.price = price;
    }


}
