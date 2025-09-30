package org.exmaple.service;

import org.exmaple.entiy.LoginInfo;
import org.exmaple.entiy.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author author
 * @since 2025-09-29
 */
public interface IUserService extends IService<User> {



    LoginInfo login(User user);
}
