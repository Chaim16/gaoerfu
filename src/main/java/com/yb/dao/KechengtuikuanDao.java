package com.yb.dao;

import com.yb.entity.KechengtuikuanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.KechengtuikuanVO;
import com.yb.entity.view.KechengtuikuanView;


/**
 * 课程退款
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
public interface KechengtuikuanDao extends BaseMapper<KechengtuikuanEntity> {
	
	List<KechengtuikuanVO> selectListVO(@Param("ew") QueryWrapper<KechengtuikuanEntity> wrapper);
	
	KechengtuikuanVO selectVO(@Param("ew") QueryWrapper<KechengtuikuanEntity> wrapper);
	
	List<KechengtuikuanView> selectListView(@Param("ew") QueryWrapper<KechengtuikuanEntity> wrapper);

	List<KechengtuikuanView> selectListView(Page page,@Param("ew") QueryWrapper<KechengtuikuanEntity> wrapper);

	
	KechengtuikuanView selectView(@Param("ew") QueryWrapper<KechengtuikuanEntity> wrapper);
	

}
