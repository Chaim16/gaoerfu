package com.yb.entity.model;

import com.yb.entity.HuiyuandengjitixiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 会员等级体系
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public class HuiyuandengjitixiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
				
	
	/**
	 * 设置：封面
	 */
	 
	public void setFengmian(String fengmian) {
		this.fengmian = fengmian;
	}
	
	/**
	 * 获取：封面
	 */
	public String getFengmian() {
		return fengmian;
	}
				
	
	/**
	 * 设置：积分规则
	 */
	 
	public void setJifenguize(String jifenguize) {
		this.jifenguize = jifenguize;
	}
	
	/**
	 * 获取：积分规则
	 */
	public String getJifenguize() {
		return jifenguize;
	}
				
	
	/**
	 * 设置：优惠政策
	 */
	 
	public void setYouhuizhengce(String youhuizhengce) {
		this.youhuizhengce = youhuizhengce;
	}
	
	/**
	 * 获取：优惠政策
	 */
	public String getYouhuizhengce() {
		return youhuizhengce;
	}
				
	
	/**
	 * 设置：会员详情
	 */
	 
	public void setHuiyuanxiangqing(String huiyuanxiangqing) {
		this.huiyuanxiangqing = huiyuanxiangqing;
	}
	
	/**
	 * 获取：会员详情
	 */
	public String getHuiyuanxiangqing() {
		return huiyuanxiangqing;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
