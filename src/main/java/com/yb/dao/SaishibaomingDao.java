package com.yb.dao;

import com.yb.entity.SaishibaomingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.SaishibaomingVO;
import com.yb.entity.view.SaishibaomingView;


/**
 * 赛事报名
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
public interface SaishibaomingDao extends BaseMapper<SaishibaomingEntity> {
	
	List<SaishibaomingVO> selectListVO(@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);
	
	SaishibaomingVO selectVO(@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);
	
	List<SaishibaomingView> selectListView(@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);

	List<SaishibaomingView> selectListView(Page page,@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);

	
	SaishibaomingView selectView(@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);



}
