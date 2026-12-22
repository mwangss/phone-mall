package com.jiubaiji.phonemall.module;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PhoneShopingMallMapper {
    @Select("SELECT SUBSTRING_INDEX(cover_images, '$', 1) phone_images,phone_name,price FROM phone_shoping_mall WHERE  is_deleted = 0")
    List<PhoneList> getInfo();

    @Select("SELECT cover_images,brand,phone_name,price,phone_detail FROM phone_shoping_mall WHERE  is_deleted = 0")
    List<PhoneDetail> getDetail();

    int insert(@Param("phoneShopingMall") PhoneShopingMall phoneShopingMall);

    int update(@Param("phoneShopingMall") PhoneShopingMall phoneShopingMall);

    @Update("UPDATE phone_shoping_mall SET is_deleted = 1, update_time = #{updateTime} WHERE id = #{phoneId}")
    int delete(@Param("phoneId") Long phoneId, @Param("updateTime") Long updateTime);

}
