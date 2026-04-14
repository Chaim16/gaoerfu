package com.yb.entity.model;

import com.yb.entity.ZujieguihaiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 租借归还
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-06 18:15:45
 */
public class ZujieguihaiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
	 * 归还数量
	 */
	
	private Integer kucunshuliang;
		
	/**
	 * 积分抵扣
	 */
	
	private Double jifenyue;
		
	/**
	 * 租借费用
	 */
	
	private Double zujiefeiyong;
		
	/**
	 * 租借时间
	 */
	
	private String zujieshijian;
		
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
	 * 归还时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date guihaishijian;
		
	/**
	 * 归还备注
	 */
	
	private String guihaibeizhu;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
	/**
	 * 设置：装备编号
	 */
	 
	public void setZhuangbeibianhao(String zhuangbeibianhao) {
		this.zhuangbeibianhao = zhuangbeibianhao;
	}
	
	/**
	 * 获取：装备编号
	 */
	public String getZhuangbeibianhao() {
		return zhuangbeibianhao;
	}
				
	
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
	 * 设置：归还数量
	 */
	 
	public void setKucunshuliang(Integer kucunshuliang) {
		this.kucunshuliang = kucunshuliang;
	}
	
	/**
	 * 获取：归还数量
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
	 * 设置：租借费用
	 */
	 
	public void setZujiefeiyong(Double zujiefeiyong) {
		this.zujiefeiyong = zujiefeiyong;
	}
	
	/**
	 * 获取：租借费用
	 */
	public Double getZujiefeiyong() {
		return zujiefeiyong;
	}
				
	
	/**
	 * 设置：租借时间
	 */
	 
	public void setZujieshijian(String zujieshijian) {
		this.zujieshijian = zujieshijian;
	}
	
	/**
	 * 获取：租借时间
	 */
	public String getZujieshijian() {
		return zujieshijian;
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
	 * 设置：归还时间
	 */
	 
	public void setGuihaishijian(Date guihaishijian) {
		this.guihaishijian = guihaishijian;
	}
	
	/**
	 * 获取：归还时间
	 */
	public Date getGuihaishijian() {
		return guihaishijian;
	}
				
	
	/**
	 * 设置：归还备注
	 */
	 
	public void setGuihaibeizhu(String guihaibeizhu) {
		this.guihaibeizhu = guihaibeizhu;
	}
	
	/**
	 * 获取：归还备注
	 */
	public String getGuihaibeizhu() {
		return guihaibeizhu;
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
