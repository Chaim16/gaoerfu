package com.yb.entity.view;

import com.yb.entity.ZujietuikuanEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 租借退款
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
@TableName("zujietuikuan")
public class ZujietuikuanView  extends ZujietuikuanEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZujietuikuanView(){
	}
 
 	public ZujietuikuanView(ZujietuikuanEntity zujietuikuanEntity){
 	try {
			BeanUtils.copyProperties(zujietuikuanEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
