package com.yb.entity.model;

import com.yb.entity.SaishixinxiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 赛事信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public class SaishixinxiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
	 * 报名费
	 */
	
	private Double baomingfei;
		
	/**
	 * 可获积分
	 */
	
	private Double jifenyue;
		
	/**
	 * 赛事规则
	 */
	
	private String saishiguize;
		
	/**
	 * 赛事详情
	 */
	
	private String saishixiangqing;
		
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
				
	
	/**
	 * 设置：赛事封面
	 */
	 
	public void setSaishifengmian(String saishifengmian) {
		this.saishifengmian = saishifengmian;
	}
	
	/**
	 * 获取：赛事封面
	 */
	public String getSaishifengmian() {
		return saishifengmian;
	}
				
	
	/**
	 * 设置：赛事时间
	 */
	 
	public void setSaishishijian(String saishishijian) {
		this.saishishijian = saishishijian;
	}
	
	/**
	 * 获取：赛事时间
	 */
	public String getSaishishijian() {
		return saishishijian;
	}
				
	
	/**
	 * 设置：赛事地点
	 */
	 
	public void setSaishididian(String saishididian) {
		this.saishididian = saishididian;
	}
	
	/**
	 * 获取：赛事地点
	 */
	public String getSaishididian() {
		return saishididian;
	}
				
	
	/**
	 * 设置：报名费
	 */
	 
	public void setBaomingfei(Double baomingfei) {
		this.baomingfei = baomingfei;
	}
	
	/**
	 * 获取：报名费
	 */
	public Double getBaomingfei() {
		return baomingfei;
	}
				
	
	/**
	 * 设置：可获积分
	 */
	 
	public void setJifenyue(Double jifenyue) {
		this.jifenyue = jifenyue;
	}
	
	/**
	 * 获取：可获积分
	 */
	public Double getJifenyue() {
		return jifenyue;
	}
				
	
	/**
	 * 设置：赛事规则
	 */
	 
	public void setSaishiguize(String saishiguize) {
		this.saishiguize = saishiguize;
	}
	
	/**
	 * 获取：赛事规则
	 */
	public String getSaishiguize() {
		return saishiguize;
	}
				
	
	/**
	 * 设置：赛事详情
	 */
	 
	public void setSaishixiangqing(String saishixiangqing) {
		this.saishixiangqing = saishixiangqing;
	}
	
	/**
	 * 获取：赛事详情
	 */
	public String getSaishixiangqing() {
		return saishixiangqing;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：评分
	 */
	 
	public void setTotalscore(Double totalscore) {
		this.totalscore = totalscore;
	}
	
	/**
	 * 获取：评分
	 */
	public Double getTotalscore() {
		return totalscore;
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
