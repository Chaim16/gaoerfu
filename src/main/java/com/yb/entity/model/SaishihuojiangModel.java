package com.yb.entity.model;

import com.yb.entity.SaishihuojiangEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 赛事获奖
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public class SaishihuojiangModel  implements Serializable {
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
	 * 设置：更新时间
	 */
	 
	public void setGengxinshijian(Date gengxinshijian) {
		this.gengxinshijian = gengxinshijian;
	}
	
	/**
	 * 获取：更新时间
	 */
	public Date getGengxinshijian() {
		return gengxinshijian;
	}
				
	
	/**
	 * 设置：获奖人姓名
	 */
	 
	public void setHuojiangrenxingming(String huojiangrenxingming) {
		this.huojiangrenxingming = huojiangrenxingming;
	}
	
	/**
	 * 获取：获奖人姓名
	 */
	public String getHuojiangrenxingming() {
		return huojiangrenxingming;
	}
				
	
	/**
	 * 设置：获得奖项
	 */
	 
	public void setHuodejiangxiang(String huodejiangxiang) {
		this.huodejiangxiang = huodejiangxiang;
	}
	
	/**
	 * 获取：获得奖项
	 */
	public String getHuodejiangxiang() {
		return huodejiangxiang;
	}
				
	
	/**
	 * 设置：获奖名单
	 */
	 
	public void setHuojiangmingdan(String huojiangmingdan) {
		this.huojiangmingdan = huojiangmingdan;
	}
	
	/**
	 * 获取：获奖名单
	 */
	public String getHuojiangmingdan() {
		return huojiangmingdan;
	}
				
	
	/**
	 * 设置：获奖公示
	 */
	 
	public void setHuojianggongshi(String huojianggongshi) {
		this.huojianggongshi = huojianggongshi;
	}
	
	/**
	 * 获取：获奖公示
	 */
	public String getHuojianggongshi() {
		return huojianggongshi;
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
