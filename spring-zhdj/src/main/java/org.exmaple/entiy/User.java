package org.exmaple.entiy;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDate;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 用户表
 * </p>
 *
 * @author author
 * @since 2025-09-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 头像URL
     */
    @TableField("avatar_url")
    private String avatarUrl;

    /**
     * 手机号
     */
    @TableField("phone")
    private String phone;

    /**
     * 真实姓名
     */
    @TableField("name")
    private String name;

    /**
     * 身份证号
     */
    @TableField("id_card")
    private String idCard;

    /**
     * 状态：0正常 1锁定
     */
    @TableField("status")
    private Boolean status;

    /**
     * 工资
     */
    @TableField("salary")
    private Integer salary;

    /**
     * 1正式党员 2预备党员 3积极分子 4发展对象
     */
    @TableField("member_type")
    private Boolean memberType;

    /**
     * 入党日期（预备党员）
     */
    @TableField("join_date")
    private LocalDate joinDate;

    /**
     * 转正日期
     */
    @TableField("formal_date")
    private LocalDate formalDate;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;

    /**
     * 1活跃 2转出
     */
    @TableField("lifecycle_status")
    private Boolean lifecycleStatus;

    /**
     * 转出日期
     */
    @TableField("out_date")
    private LocalDate outDate;

    /**
     * 密码
     */
    @TableField("pwd")
    private String pwd;

    /**
     * 角色
     */
    @TableField("role")
    private String role;


}
