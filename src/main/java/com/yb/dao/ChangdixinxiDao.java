package com.yb.dao;

import com.yb.entity.ChangdixinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ChangdixinxiVO;
import com.yb.entity.view.ChangdixinxiView;


/**
 * 场地信息
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
public interface ChangdixinxiDao extends BaseMapper<ChangdixinxiEntity> {
	
	List<ChangdixinxiVO> selectListVO(@Param("ew") QueryWrapper<ChangdixinxiEntity> wrapper);
	
	ChangdixinxiVO selectVO(@Param("ew") QueryWrapper<ChangdixinxiEntity> wrapper);
	
	List<ChangdixinxiView> selectListView(@Param("ew") QueryWrapper<ChangdixinxiEntity> wrapper);

	List<ChangdixinxiView> selectListView(Page page,@Param("ew") QueryWrapper<ChangdixinxiEntity> wrapper);

	
	ChangdixinxiView selectView(@Param("ew") QueryWrapper<ChangdixinxiEntity> wrapper);
	

}
