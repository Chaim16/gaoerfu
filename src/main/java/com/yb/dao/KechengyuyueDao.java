package com.yb.dao;

import com.yb.entity.KechengyuyueEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.KechengyuyueVO;
import com.yb.entity.view.KechengyuyueView;


/**
 * 课程预约
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
public interface KechengyuyueDao extends BaseMapper<KechengyuyueEntity> {
	
	List<KechengyuyueVO> selectListVO(@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);
	
	KechengyuyueVO selectVO(@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);
	
	List<KechengyuyueView> selectListView(@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);

	List<KechengyuyueView> selectListView(Page page,@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);

	
	KechengyuyueView selectView(@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);



}
