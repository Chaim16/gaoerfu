package com.yb.dao;

import com.yb.entity.ChangdiyuyueEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ChangdiyuyueVO;
import com.yb.entity.view.ChangdiyuyueView;


/**
 * 场地预约
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public interface ChangdiyuyueDao extends BaseMapper<ChangdiyuyueEntity> {
	
	List<ChangdiyuyueVO> selectListVO(@Param("ew") QueryWrapper<ChangdiyuyueEntity> wrapper);
	
	ChangdiyuyueVO selectVO(@Param("ew") QueryWrapper<ChangdiyuyueEntity> wrapper);
	
	List<ChangdiyuyueView> selectListView(@Param("ew") QueryWrapper<ChangdiyuyueEntity> wrapper);

	List<ChangdiyuyueView> selectListView(Page page,@Param("ew") QueryWrapper<ChangdiyuyueEntity> wrapper);

	
	ChangdiyuyueView selectView(@Param("ew") QueryWrapper<ChangdiyuyueEntity> wrapper);
	

}
