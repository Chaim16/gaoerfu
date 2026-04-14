package com.yb.entity.model;

import com.yb.entity.SaishiquxiaoEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 赛事取消
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
public class SaishiquxiaoModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 赛事名称
	 */
	
	private String saishimingcheng;
		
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
	 * 报名人数
	 */
	
	private Integer baomingrenshu;
		
	/**
	 * 总费用
	 */
	
	private Double zongfeiyong;
		
	/**
	 * 报名时间
	 */
	
	private String baomingshijian;
		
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
	 * 取消时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date quxiaoshijian;
		
	/**
	 * 取消原因
	 */
	
	private String quxiaoyuanyin;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
	/**
	 * 设置：赛事名称
	 */
	 
	public void setSaishimingcheng(String saishimingcheng) {
		this.saishimingcheng = saishimingcheng;
	}
	
	/**
	 * 获取：赛事名称
	 */
	public String getSaishimingcheng() {
		return saishimingcheng;
	}
				
	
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
	 * 设置：报名人数
	 */
	 
	public void setBaomingrenshu(Integer baomingrenshu) {
		this.baomingrenshu = baomingrenshu;
	}
	
	/**
	 * 获取：报名人数
	 */
	public Integer getBaomingrenshu() {
		return baomingrenshu;
	}
				
	
	/**
	 * 设置：总费用
	 */
	 
	public void setZongfeiyong(Double zongfeiyong) {
		this.zongfeiyong = zongfeiyong;
	}
	
	/**
	 * 获取：总费用
	 */
	public Double getZongfeiyong() {
		return zongfeiyong;
	}
				
	
	/**
	 * 设置：报名时间
	 */
	 
	public void setBaomingshijian(String baomingshijian) {
		this.baomingshijian = baomingshijian;
	}
	
	/**
	 * 获取：报名时间
	 */
	public String getBaomingshijian() {
		return baomingshijian;
	}
				
	
	/**
	 * 设置：用户账号
	 */
	 
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
				
	
	/**
	 * 设置：用户姓名
	 */
	 
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
	}
				
	
	/**
	 * 设置：手机号
	 */
	 
	public void setShoujihao(String shoujihao) {
		this.shoujihao = shoujihao;
	}
	
	/**
	 * 获取：手机号
	 */
	public String getShoujihao() {
		return shoujihao;
	}
				
	
	/**
	 * 设置：会员等级
	 */
	 
	public void setHuiyuandengji(String huiyuandengji) {
		this.huiyuandengji = huiyuandengji;
	}
	
	/**
	 * 获取：会员等级
	 */
	public String getHuiyuandengji() {
		return huiyuandengji;
	}
				
	
	/**
	 * 设置：取消时间
	 */
	 
	public void setQuxiaoshijian(Date quxiaoshijian) {
		this.quxiaoshijian = quxiaoshijian;
	}
	
	/**
	 * 获取：取消时间
	 */
	public Date getQuxiaoshijian() {
		return quxiaoshijian;
	}
				
	
	/**
	 * 设置：取消原因
	 */
	 
	public void setQuxiaoyuanyin(String quxiaoyuanyin) {
		this.quxiaoyuanyin = quxiaoyuanyin;
	}
	
	/**
	 * 获取：取消原因
	 */
	public String getQuxiaoyuanyin() {
		return quxiaoyuanyin;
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
