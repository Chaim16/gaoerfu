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
 * 装备退款
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
@TableName("zhuangbeituikuan")
@Data
public class ZhuangbeituikuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZhuangbeituikuanEntity() {
		
	}
	
	public ZhuangbeituikuanEntity(T t) {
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
	 * 购买数量
	 */
	private Integer kucunshuliang;
	
	/**
	 * 积分抵扣
	 */
	private Double jifenyue;
	
	/**
	 * 总费用
	 */
	private Double zongfeiyong;
	
	/**
	 * 购买时间
	 */
	private String goumaishijian;
	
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
	 * 用户积分
	 */
	private Double yonghujifen;
	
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
