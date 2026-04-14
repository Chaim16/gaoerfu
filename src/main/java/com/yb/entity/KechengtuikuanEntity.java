package com.yb.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;


/**
 * 课程退款
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
@TableName("kechengtuikuan")
@Data
public class KechengtuikuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public KechengtuikuanEntity() {
		
	}
	
	public KechengtuikuanEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 预约编号
	 */
	private String yuyuebianhao;
	
	/**
	 * 课程编号
	 */
	private String kechengbianhao;
	
	/**
	 * 教练工号
	 */
	private String jiaoliangonghao;
	
	/**
	 * 教练姓名
	 */
	private String jiaolianxingming;
	
	/**
	 * 课程名称
	 */
	private String kechengmingcheng;
	
	/**
	 * 课程类型
	 */
	private String kechengleixing;
	
	/**
	 * 封面
	 */
	private String fengmian;
	
	/**
	 * 上课时段
	 */
	private String shangkeshiduan;
	
	/**
	 * 适用人群
	 */
	private String shiyongrenqun;
	
	/**
	 * 课程价格
	 */
	private Double kechengjiage;
	
	/**
	 * 可获积分
	 */
	private Double jifenyue;
	
	/**
	 * 报名人数
	 */
	private Integer shengyuminge;
	
	/**
	 * 总费用
	 */
	private Double zongfeiyong;
	
	/**
	 * 用户账号
	 */
	private String yonghuzhanghao;
	
	/**
	 * 用户姓名
	 */
	private String yonghuxingming;
	
	/**
	 * 手机号
	 */
	private String shoujihao;
	
	/**
	 * 会员等级
	 */
	private String huiyuandengji;
	
	/**
	 * 退款时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date tuikuanshijian;
	
	/**
	 * 退款原因
	 */
	private String tuikuanyuanyin;
	
	/**
	 * 是否审核
	 */
	private String sfsh;
	
	/**
	 * 审核回复
	 */
	private String shhf;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
