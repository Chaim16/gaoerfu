package com.yb.dao;

import com.yb.entity.SaishixinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.SaishixinxiVO;
import com.yb.entity.view.SaishixinxiView;


/**
 * 赛事信息
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public interface SaishixinxiDao extends BaseMapper<SaishixinxiEntity> {
	
	List<SaishixinxiVO> selectListVO(@Param("ew") QueryWrapper<SaishixinxiEntity> wrapper);
	
	SaishixinxiVO selectVO(@Param("ew") QueryWrapper<SaishixinxiEntity> wrapper);
	
	List<SaishixinxiView> selectListView(@Param("ew") QueryWrapper<SaishixinxiEntity> wrapper);

	List<SaishixinxiView> selectListView(Page page,@Param("ew") QueryWrapper<SaishixinxiEntity> wrapper);

	
	SaishixinxiView selectView(@Param("ew") QueryWrapper<SaishixinxiEntity> wrapper);
	

}
