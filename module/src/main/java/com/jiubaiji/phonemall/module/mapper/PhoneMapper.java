package com.jiubaiji.phonemall.module.mapper;

import com.jiubaiji.phonemall.module.entity.Phone;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PhoneMapper {
    @Select("SELECT cover_images,phone_name,price,id FROM phone WHERE  is_deleted = 0")
    List<Phone> getList();

    @Select("SELECT cover_images,brand,phone_name,price,phone_detail FROM phone WHERE id = #{phoneId} and is_deleted = 0")
    Phone getDetail(@Param("phoneId") Long phoneId);

    int insert(@Param("phone") Phone phone);

    int update(@Param("phone") Phone phone);

    @Update("UPDATE phone SET is_deleted = 1, update_time = #{updateTime} WHERE id = #{phoneId}")
    int delete(@Param("phoneId") Long phoneId, @Param("updateTime") Long updateTime);

}
