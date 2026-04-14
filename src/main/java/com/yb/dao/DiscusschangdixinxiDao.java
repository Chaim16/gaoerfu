package com.yb.dao;

import com.yb.entity.DiscusschangdixinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscusschangdixinxiVO;
import com.yb.entity.view.DiscusschangdixinxiView;


/**
 * 场地信息评论
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:46
 */
public interface DiscusschangdixinxiDao extends BaseMapper<DiscusschangdixinxiEntity> {
	
	List<DiscusschangdixinxiVO> selectListVO(@Param("ew") QueryWrapper<DiscusschangdixinxiEntity> wrapper);
	
	DiscusschangdixinxiVO selectVO(@Param("ew") QueryWrapper<DiscusschangdixinxiEntity> wrapper);
	
	List<DiscusschangdixinxiView> selectListView(@Param("ew") QueryWrapper<DiscusschangdixinxiEntity> wrapper);

	List<DiscusschangdixinxiView> selectListView(Page page,@Param("ew") QueryWrapper<DiscusschangdixinxiEntity> wrapper);

	
	DiscusschangdixinxiView selectView(@Param("ew") QueryWrapper<DiscusschangdixinxiEntity> wrapper);
	

}
