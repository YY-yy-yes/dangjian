package org.exmaple.mapper;

import org.apache.ibatis.annotations.Select;
import org.exmaple.entiy.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * 用户表 Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-09-29
 */
public interface UserMapper extends BaseMapper<User> {

    @Select("select id,name,pwd,role from user where name=#{name} and pwd=#{pwd}")
    User selectBynamandpwd(User user);
}
