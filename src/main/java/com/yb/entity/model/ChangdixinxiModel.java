package com.yb.entity.model;

import com.yb.entity.ChangdixinxiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 场地信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
public class ChangdixinxiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
				
	
	/**
	 * 设置：场地名称
	 */
	 
	public void setChangdimingcheng(String changdimingcheng) {
		this.changdimingcheng = changdimingcheng;
	}
	
	/**
	 * 获取：场地名称
	 */
	public String getChangdimingcheng() {
		return changdimingcheng;
	}
				
	
	/**
	 * 设置：场地分类
	 */
	 
	public void setChangdifenlei(String changdifenlei) {
		this.changdifenlei = changdifenlei;
	}
	
	/**
	 * 获取：场地分类
	 */
	public String getChangdifenlei() {
		return changdifenlei;
	}
				
	
	/**
	 * 设置：场地图片
	 */
	 
	public void setChangditupian(String changditupian) {
		this.changditupian = changditupian;
	}
	
	/**
	 * 获取：场地图片
	 */
	public String getChangditupian() {
		return changditupian;
	}
				
	
	/**
	 * 设置：场地面积
	 */
	 
	public void setChangdimianji(String changdimianji) {
		this.changdimianji = changdimianji;
	}
	
	/**
	 * 获取：场地面积
	 */
	public String getChangdimianji() {
		return changdimianji;
	}
				
	
	/**
	 * 设置：场地价格
	 */
	 
	public void setChangdijiage(Double changdijiage) {
		this.changdijiage = changdijiage;
	}
	
	/**
	 * 获取：场地价格
	 */
	public Double getChangdijiage() {
		return changdijiage;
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
	 * 设置：场地视频
	 */
	 
	public void setChangdishipin(String changdishipin) {
		this.changdishipin = changdishipin;
	}
	
	/**
	 * 获取：场地视频
	 */
	public String getChangdishipin() {
		return changdishipin;
	}
				
	
	/**
	 * 设置：场地状态
	 */
	 
	public void setChangdizhuangtai(String changdizhuangtai) {
		this.changdizhuangtai = changdizhuangtai;
	}
	
	/**
	 * 获取：场地状态
	 */
	public String getChangdizhuangtai() {
		return changdizhuangtai;
	}
				
	
	/**
	 * 设置：场地详情
	 */
	 
	public void setChangdixiangqing(String changdixiangqing) {
		this.changdixiangqing = changdixiangqing;
	}
	
	/**
	 * 获取：场地详情
	 */
	public String getChangdixiangqing() {
		return changdixiangqing;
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
