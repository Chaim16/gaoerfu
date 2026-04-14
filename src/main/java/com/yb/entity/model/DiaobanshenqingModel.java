package com.yb.entity.model;

import com.yb.entity.DiaobanshenqingEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 调班申请
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public class DiaobanshenqingModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 教练姓名
	 */
	
	private String jiaolianxingming;
		
	/**
	 * 原日期
	 */
	
	private String riqi;
		
	/**
	 * 排班时间段
	 */
	
	private String paibanshijianduan;
		
	/**
	 * 申请时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date shenqingshijian;
		
	/**
	 * 调班日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date diaobanriqi;
		
	/**
	 * 调班预约
	 */
	
	private String diaobanyuyue;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
	/**
	 * 设置：教练姓名
	 */
	 
	public void setJiaolianxingming(String jiaolianxingming) {
		this.jiaolianxingming = jiaolianxingming;
	}
	
	/**
	 * 获取：教练姓名
	 */
	public String getJiaolianxingming() {
		return jiaolianxingming;
	}
				
	
	/**
	 * 设置：原日期
	 */
	 
	public void setRiqi(String riqi) {
		this.riqi = riqi;
	}
	
	/**
	 * 获取：原日期
	 */
	public String getRiqi() {
		return riqi;
	}
				
	
	/**
	 * 设置：排班时间段
	 */
	 
	public void setPaibanshijianduan(String paibanshijianduan) {
		this.paibanshijianduan = paibanshijianduan;
	}
	
	/**
	 * 获取：排班时间段
	 */
	public String getPaibanshijianduan() {
		return paibanshijianduan;
	}
				
	
	/**
	 * 设置：申请时间
	 */
	 
	public void setShenqingshijian(Date shenqingshijian) {
		this.shenqingshijian = shenqingshijian;
	}
	
	/**
	 * 获取：申请时间
	 */
	public Date getShenqingshijian() {
		return shenqingshijian;
	}
				
	
	/**
	 * 设置：调班日期
	 */
	 
	public void setDiaobanriqi(Date diaobanriqi) {
		this.diaobanriqi = diaobanriqi;
	}
	
	/**
	 * 获取：调班日期
	 */
	public Date getDiaobanriqi() {
		return diaobanriqi;
	}
				
	
	/**
	 * 设置：调班预约
	 */
	 
	public void setDiaobanyuyue(String diaobanyuyue) {
		this.diaobanyuyue = diaobanyuyue;
	}
	
	/**
	 * 获取：调班预约
	 */
	public String getDiaobanyuyue() {
		return diaobanyuyue;
	}
				
	
	/**
	 * 设置：是否审核
	 */
	 
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
				
	
	/**
	 * 设置：审核回复
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}
			
}
