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
 * 装备信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
@TableName("zhuangbeixinxi")
@Data
public class ZhuangbeixinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZhuangbeixinxiEntity() {
		
	}
	
	public ZhuangbeixinxiEntity(T t) {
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
	 * 装备编号
	 */
	private String zhuangbeibianhao;
	
	/**
	 * 装备名称
	 */
	private String zhuangbeimingcheng;
	
	/**
	 * 装备类型
	 */
	private String zhuangbeileixing;
	
	/**
	 * 装备图片
	 */
	private String zhuangbeitupian;
	
	/**
	 * 装备规格
	 */
	private String zhuangbeiguige;
	
	/**
	 * 装备价格
	 */
	private Double zhuangbeijiage;
	
	/**
	 * 租赁价格
	 */
	private Double zulinjiage;
	
	/**
	 * 库存数量
	 */
	private Integer kucunshuliang;
	
	/**
	 * 注意事项
	 */
	private String zhuyishixiang;
	
	/**
	 * 装备详情
	 */
	private String zhuangbeixiangqing;
	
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
