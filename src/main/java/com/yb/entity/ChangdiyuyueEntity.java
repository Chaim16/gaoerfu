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
 * 场地预约
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
@TableName("changdiyuyue")
@Data
public class ChangdiyuyueEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ChangdiyuyueEntity() {
		
	}
	
	public ChangdiyuyueEntity(T t) {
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
	 * 开始时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date kaishishijian;
	
	/**
	 * 结束时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date jieshushijian;
	
	/**
	 * 预约时长
	 */
	private Double yuyueshizhang;
	
	/**
	 * 总费用
	 */
	private Double zongfeiyong;
	
	/**
	 * 预约时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date yuyueshijian;
	
	/**
	 * 预约备注
	 */
	private String yuyuebeizhu;
	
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
	 * 是否支付
	 */
	private String ispay;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
