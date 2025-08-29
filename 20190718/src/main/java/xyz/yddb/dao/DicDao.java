package xyz.yddb.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Map;

/**
 * @author yindadaibiao
 * @date 2019-07-19
 */
public interface DicDao {
    @Select("SELECT * FROM `t_dic` WHERE `key` = #{key}")
     Map<String, String> findOne(String key);

    @Insert("UPDATE `t_dic` SET `value` = #{value} WHERE `key` = #{key}")
    void update(@Param("key") String key, @Param("value") String value);
}
