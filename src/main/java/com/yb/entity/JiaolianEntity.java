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
 * 教练
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:38
 */
@TableName("jiaolian")
@Data
public class JiaolianEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JiaolianEntity() {
		
	}
	
	public JiaolianEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId
	private Long id;
	/**
	 * 教练工号
	 */
	private String jiaoliangonghao;
	
	/**
	 * 密码
	 */
	private String mima;
	
	/**
	 * 教练姓名
	 */
	private String jiaolianxingming;
	
	/**
	 * 性别
	 */
	private String xingbie;
	
	/**
	 * 年龄
	 */
	private Integer nianling;
	
	/**
	 * 身高/cm
	 */
	private String shengao;
	
	/**
	 * 体重/kg
	 */
	private String tizhong;
	
	/**
	 * 头像
	 */
	private String touxiang;
	
	/**
	 * 荣誉证书
	 */
	private String rongyuzhengshu;
	
	/**
	 * 教学案例
	 */
	private String jiaoxueanli;
	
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
