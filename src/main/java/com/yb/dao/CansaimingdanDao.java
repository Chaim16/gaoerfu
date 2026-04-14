package com.yb.dao;

import com.yb.entity.CansaimingdanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.CansaimingdanVO;
import com.yb.entity.view.CansaimingdanView;


/**
 * 参赛名单
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public interface CansaimingdanDao extends BaseMapper<CansaimingdanEntity> {
	
	List<CansaimingdanVO> selectListVO(@Param("ew") QueryWrapper<CansaimingdanEntity> wrapper);
	
	CansaimingdanVO selectVO(@Param("ew") QueryWrapper<CansaimingdanEntity> wrapper);
	
	List<CansaimingdanView> selectListView(@Param("ew") QueryWrapper<CansaimingdanEntity> wrapper);

	List<CansaimingdanView> selectListView(Page page,@Param("ew") QueryWrapper<CansaimingdanEntity> wrapper);

	
	CansaimingdanView selectView(@Param("ew") QueryWrapper<CansaimingdanEntity> wrapper);
	

}
