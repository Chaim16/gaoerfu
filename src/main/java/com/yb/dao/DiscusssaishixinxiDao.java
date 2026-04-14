package com.yb.dao;

import com.yb.entity.DiscusssaishixinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscusssaishixinxiVO;
import com.yb.entity.view.DiscusssaishixinxiView;


/**
 * 赛事信息评论
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:46
 */
public interface DiscusssaishixinxiDao extends BaseMapper<DiscusssaishixinxiEntity> {
	
	List<DiscusssaishixinxiVO> selectListVO(@Param("ew") QueryWrapper<DiscusssaishixinxiEntity> wrapper);
	
	DiscusssaishixinxiVO selectVO(@Param("ew") QueryWrapper<DiscusssaishixinxiEntity> wrapper);
	
	List<DiscusssaishixinxiView> selectListView(@Param("ew") QueryWrapper<DiscusssaishixinxiEntity> wrapper);

	List<DiscusssaishixinxiView> selectListView(Page page,@Param("ew") QueryWrapper<DiscusssaishixinxiEntity> wrapper);

	
	DiscusssaishixinxiView selectView(@Param("ew") QueryWrapper<DiscusssaishixinxiEntity> wrapper);
	

}
