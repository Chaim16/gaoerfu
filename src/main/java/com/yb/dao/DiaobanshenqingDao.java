package com.yb.dao;

import com.yb.entity.DiaobanshenqingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiaobanshenqingVO;
import com.yb.entity.view.DiaobanshenqingView;


/**
 * 调班申请
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public interface DiaobanshenqingDao extends BaseMapper<DiaobanshenqingEntity> {
	
	List<DiaobanshenqingVO> selectListVO(@Param("ew") QueryWrapper<DiaobanshenqingEntity> wrapper);
	
	DiaobanshenqingVO selectVO(@Param("ew") QueryWrapper<DiaobanshenqingEntity> wrapper);
	
	List<DiaobanshenqingView> selectListView(@Param("ew") QueryWrapper<DiaobanshenqingEntity> wrapper);

	List<DiaobanshenqingView> selectListView(Page page,@Param("ew") QueryWrapper<DiaobanshenqingEntity> wrapper);

	
	DiaobanshenqingView selectView(@Param("ew") QueryWrapper<DiaobanshenqingEntity> wrapper);
	

}
