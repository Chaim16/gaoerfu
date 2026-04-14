package com.yb.dao;

import com.yb.entity.JiaolianEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.JiaolianVO;
import com.yb.entity.view.JiaolianView;


/**
 * 教练
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:38
 */
public interface JiaolianDao extends BaseMapper<JiaolianEntity> {
	
	List<JiaolianVO> selectListVO(@Param("ew") QueryWrapper<JiaolianEntity> wrapper);
	
	JiaolianVO selectVO(@Param("ew") QueryWrapper<JiaolianEntity> wrapper);
	
	List<JiaolianView> selectListView(@Param("ew") QueryWrapper<JiaolianEntity> wrapper);

	List<JiaolianView> selectListView(Page page,@Param("ew") QueryWrapper<JiaolianEntity> wrapper);

	
	JiaolianView selectView(@Param("ew") QueryWrapper<JiaolianEntity> wrapper);
	

}
