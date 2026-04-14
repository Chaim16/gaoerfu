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
 * 场地信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
@TableName("changdixinxi")
@Data
public class ChangdixinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ChangdixinxiEntity() {
		
	}
	
	public ChangdixinxiEntity(T t) {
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
	 * 场地编号
	 */
	private String changdibianhao;
	
	/**
	 * 场地名称
	 */
	private String changdimingcheng;
	
	/**
	 * 场地分类
	 */
	private String changdifenlei;
	
	/**
	 * 场地图片
	 */
	private String changditupian;
	
	/**
	 * 场地面积
	 */
	private String changdimianji;
	
	/**
	 * 场地价格
	 */
	private Double changdijiage;
	
	/**
	 * 可获积分
	 */
	private Double jifenyue;
	
	/**
	 * 场地视频
	 */
	private String changdishipin;
	
	/**
	 * 场地状态
	 */
	private String changdizhuangtai;
	
	/**
	 * 场地详情
	 */
	private String changdixiangqing;
	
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
