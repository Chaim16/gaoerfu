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
 * 赛事获奖
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
@TableName("saishihuojiang")
@Data
public class SaishihuojiangEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public SaishihuojiangEntity() {
		
	}
	
	public SaishihuojiangEntity(T t) {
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
	 * 赛事名称
	 */
	private String saishimingcheng;
	
	/**
	 * 赛事封面
	 */
	private String saishifengmian;
	
	/**
	 * 赛事时间
	 */
	private String saishishijian;
	
	/**
	 * 赛事地点
	 */
	private String saishididian;
	
	/**
	 * 更新时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date gengxinshijian;
	
	/**
	 * 获奖人姓名
	 */
	private String huojiangrenxingming;
	
	/**
	 * 获得奖项
	 */
	private String huodejiangxiang;
	
	/**
	 * 获奖名单
	 */
	private String huojiangmingdan;
	
	/**
	 * 获奖公示
	 */
	private String huojianggongshi;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
