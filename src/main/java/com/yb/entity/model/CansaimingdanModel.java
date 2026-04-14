package com.yb.entity.model;

import com.yb.entity.CansaimingdanEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 参赛名单
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public class CansaimingdanModel  implements Serializable {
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
	 * 发布时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date fabushijian;
		
	/**
	 * 参赛名单
	 */
	
	private String cansaimingdan;
		
	/**
	 * 参赛备注
	 */
	
	private String cansaibeizhu;
		
	/**
	 * 注意事项
	 */
	
	private String zhuyishixiang;
				
	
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
	 * 设置：发布时间
	 */
	 
	public void setFabushijian(Date fabushijian) {
		this.fabushijian = fabushijian;
	}
	
	/**
	 * 获取：发布时间
	 */
	public Date getFabushijian() {
		return fabushijian;
	}
				
	
	/**
	 * 设置：参赛名单
	 */
	 
	public void setCansaimingdan(String cansaimingdan) {
		this.cansaimingdan = cansaimingdan;
	}
	
	/**
	 * 获取：参赛名单
	 */
	public String getCansaimingdan() {
		return cansaimingdan;
	}
				
	
	/**
	 * 设置：参赛备注
	 */
	 
	public void setCansaibeizhu(String cansaibeizhu) {
		this.cansaibeizhu = cansaibeizhu;
	}
	
	/**
	 * 获取：参赛备注
	 */
	public String getCansaibeizhu() {
		return cansaibeizhu;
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
			
}
