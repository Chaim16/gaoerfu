package com.yb.entity.view;

import com.yb.entity.DiscusssaishixinxiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 赛事信息评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-04-06 18:15:46
 */
@TableName("discusssaishixinxi")
public class DiscusssaishixinxiView  extends DiscusssaishixinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscusssaishixinxiView(){
	}
 
 	public DiscusssaishixinxiView(DiscusssaishixinxiEntity discusssaishixinxiEntity){
 	try {
			BeanUtils.copyProperties(discusssaishixinxiEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
