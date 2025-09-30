package org.exmaple.service.impl;

import org.exmaple.entiy.LoginInfo;
import org.exmaple.entiy.User;
import org.exmaple.mapper.UserMapper;
import org.exmaple.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.exmaple.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-09-29
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public LoginInfo login(User user) {
//        查询用户相关信息
        User user1 = userMapper.selectBynamandpwd(user);
        if(user1!=null){
            HashMap<String, Object> claims = new HashMap<>();
            claims.put("id",user1.getId());
            claims.put("name",user1.getName());
            String jwt = JwtUtils.generateJwt(claims);
            return new  LoginInfo(user1.getId(),user1.getName(),user1.getPwd(),jwt,user1.getRole());
        }
        return null;
    }
}
