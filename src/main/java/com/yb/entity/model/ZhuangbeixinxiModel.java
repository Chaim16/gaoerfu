package com.yb.entity.model;

import com.yb.entity.ZhuangbeixinxiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 装备信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
public class ZhuangbeixinxiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
				
	
	/**
	 * 设置：装备名称
	 */
	 
	public void setZhuangbeimingcheng(String zhuangbeimingcheng) {
		this.zhuangbeimingcheng = zhuangbeimingcheng;
	}
	
	/**
	 * 获取：装备名称
	 */
	public String getZhuangbeimingcheng() {
		return zhuangbeimingcheng;
	}
				
	
	/**
	 * 设置：装备类型
	 */
	 
	public void setZhuangbeileixing(String zhuangbeileixing) {
		this.zhuangbeileixing = zhuangbeileixing;
	}
	
	/**
	 * 获取：装备类型
	 */
	public String getZhuangbeileixing() {
		return zhuangbeileixing;
	}
				
	
	/**
	 * 设置：装备图片
	 */
	 
	public void setZhuangbeitupian(String zhuangbeitupian) {
		this.zhuangbeitupian = zhuangbeitupian;
	}
	
	/**
	 * 获取：装备图片
	 */
	public String getZhuangbeitupian() {
		return zhuangbeitupian;
	}
				
	
	/**
	 * 设置：装备规格
	 */
	 
	public void setZhuangbeiguige(String zhuangbeiguige) {
		this.zhuangbeiguige = zhuangbeiguige;
	}
	
	/**
	 * 获取：装备规格
	 */
	public String getZhuangbeiguige() {
		return zhuangbeiguige;
	}
				
	
	/**
	 * 设置：装备价格
	 */
	 
	public void setZhuangbeijiage(Double zhuangbeijiage) {
		this.zhuangbeijiage = zhuangbeijiage;
	}
	
	/**
	 * 获取：装备价格
	 */
	public Double getZhuangbeijiage() {
		return zhuangbeijiage;
	}
				
	
	/**
	 * 设置：租赁价格
	 */
	 
	public void setZulinjiage(Double zulinjiage) {
		this.zulinjiage = zulinjiage;
	}
	
	/**
	 * 获取：租赁价格
	 */
	public Double getZulinjiage() {
		return zulinjiage;
	}
				
	
	/**
	 * 设置：库存数量
	 */
	 
	public void setKucunshuliang(Integer kucunshuliang) {
		this.kucunshuliang = kucunshuliang;
	}
	
	/**
	 * 获取：库存数量
	 */
	public Integer getKucunshuliang() {
		return kucunshuliang;
	}
				
	
	/**
	 * 设置：注意事项
	 */
	 
	public void setZhuyishixiang(String zhuyishixiang) {
		this.zhuyishixiang = zhuyishixiang;
	}
	
	/**
	 * 获取：注意事项
	 */
	public String getZhuyishixiang() {
		return zhuyishixiang;
	}
				
	
	/**
	 * 设置：装备详情
	 */
	 
	public void setZhuangbeixiangqing(String zhuangbeixiangqing) {
		this.zhuangbeixiangqing = zhuangbeixiangqing;
	}
	
	/**
	 * 获取：装备详情
	 */
	public String getZhuangbeixiangqing() {
		return zhuangbeixiangqing;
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
