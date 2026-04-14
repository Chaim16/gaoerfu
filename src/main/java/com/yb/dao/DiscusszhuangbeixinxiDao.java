package com.yb.dao;

import com.yb.entity.DiscusszhuangbeixinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscusszhuangbeixinxiVO;
import com.yb.entity.view.DiscusszhuangbeixinxiView;


/**
 * 装备信息评论
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:46
 */
public interface DiscusszhuangbeixinxiDao extends BaseMapper<DiscusszhuangbeixinxiEntity> {
	
	List<DiscusszhuangbeixinxiVO> selectListVO(@Param("ew") QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);
	
	DiscusszhuangbeixinxiVO selectVO(@Param("ew") QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);
	
	List<DiscusszhuangbeixinxiView> selectListView(@Param("ew") QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);

	List<DiscusszhuangbeixinxiView> selectListView(Page page,@Param("ew") QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);

	
	DiscusszhuangbeixinxiView selectView(@Param("ew") QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);
	

}
