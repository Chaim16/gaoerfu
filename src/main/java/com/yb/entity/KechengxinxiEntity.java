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
 * 课程信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
@TableName("kechengxinxi")
@Data
public class KechengxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public KechengxinxiEntity() {
		
	}
	
	public KechengxinxiEntity(T t) {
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
	 * 课程价格
	 */
	private Double kechengjiage;
	
	/**
	 * 可获积分
	 */
	private Double jifenyue;
	
	/**
	 * 上课时段
	 */
	private String shangkeshiduan;
	
	/**
	 * 适用人群
	 */
	private String shiyongrenqun;
	
	/**
	 * 剩余名额
	 */
	private Integer shengyuminge;
	
	/**
	 * 各时段可预约人数
	 */
	private String reduciblenum;
	
	/**
	 * 是否上架
	 */
	private Integer onshelves;
	
	/**
	 * 课程大纲
	 */
	private String kechengdagang;
	
	/**
	 * 课程详情
	 */
	private String kechengxiangqing;
	
	/**
	 * 是否审核
	 */
	private String sfsh;
	
	/**
	 * 审核回复
	 */
	private String shhf;
	
	/**
	 * 评论数
	 */
	private Integer discussnum;
	
	/**
	 * 评分
	 */
	private Double totalscore;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
