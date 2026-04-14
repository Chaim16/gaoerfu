package com.yb.entity.model;

import com.yb.entity.ZhuangbeituikuanEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 装备退款
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
public class ZhuangbeituikuanModel  implements Serializable {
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
	 * 设置：购买数量
	 */
	 
	public void setKucunshuliang(Integer kucunshuliang) {
		this.kucunshuliang = kucunshuliang;
	}
	
	/**
	 * 获取：购买数量
	 */
	public Integer getKucunshuliang() {
		return kucunshuliang;
	}
				
	
	/**
	 * 设置：积分抵扣
	 */
	 
	public void setJifenyue(Double jifenyue) {
		this.jifenyue = jifenyue;
	}
	
	/**
	 * 获取：积分抵扣
	 */
	public Double getJifenyue() {
		return jifenyue;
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
	 * 设置：购买时间
	 */
	 
	public void setGoumaishijian(String goumaishijian) {
		this.goumaishijian = goumaishijian;
	}
	
	/**
	 * 获取：购买时间
	 */
	public String getGoumaishijian() {
		return goumaishijian;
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
	 * 设置：用户积分
	 */
	 
	public void setYonghujifen(Double yonghujifen) {
		this.yonghujifen = yonghujifen;
	}
	
	/**
	 * 获取：用户积分
	 */
	public Double getYonghujifen() {
		return yonghujifen;
	}
				
	
	/**
	 * 设置：退款时间
	 */
	 
	public void setTuikuanshijian(Date tuikuanshijian) {
		this.tuikuanshijian = tuikuanshijian;
	}
	
	/**
	 * 获取：退款时间
	 */
	public Date getTuikuanshijian() {
		return tuikuanshijian;
	}
				
	
	/**
	 * 设置：退款原因
	 */
	 
	public void setTuikuanyuanyin(String tuikuanyuanyin) {
		this.tuikuanyuanyin = tuikuanyuanyin;
	}
	
	/**
	 * 获取：退款原因
	 */
	public String getTuikuanyuanyin() {
		return tuikuanyuanyin;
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
