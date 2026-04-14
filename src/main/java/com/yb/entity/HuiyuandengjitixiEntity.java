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
 * 会员等级体系
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
@TableName("huiyuandengjitixi")
@Data
public class HuiyuandengjitixiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public HuiyuandengjitixiEntity() {
		
	}
	
	public HuiyuandengjitixiEntity(T t) {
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
	 * 会员等级
	 */
	private String huiyuandengji;
	
	/**
	 * 封面
	 */
	private String fengmian;
	
	/**
	 * 积分规则
	 */
	private String jifenguize;
	
	/**
	 * 优惠政策
	 */
	private String youhuizhengce;
	
	/**
	 * 会员详情
	 */
	private String huiyuanxiangqing;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
