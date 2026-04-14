package com.yb.dao;

import com.yb.entity.ZujiedingdanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ZujiedingdanVO;
import com.yb.entity.view.ZujiedingdanView;


/**
 * 租借订单
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
public interface ZujiedingdanDao extends BaseMapper<ZujiedingdanEntity> {
	
	List<ZujiedingdanVO> selectListVO(@Param("ew") QueryWrapper<ZujiedingdanEntity> wrapper);
	
	ZujiedingdanVO selectVO(@Param("ew") QueryWrapper<ZujiedingdanEntity> wrapper);
	
	List<ZujiedingdanView> selectListView(@Param("ew") QueryWrapper<ZujiedingdanEntity> wrapper);

	List<ZujiedingdanView> selectListView(Page page,@Param("ew") QueryWrapper<ZujiedingdanEntity> wrapper);

	
	ZujiedingdanView selectView(@Param("ew") QueryWrapper<ZujiedingdanEntity> wrapper);
	

}
