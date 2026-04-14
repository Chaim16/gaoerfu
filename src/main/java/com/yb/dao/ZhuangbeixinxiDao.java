package com.yb.dao;

import com.yb.entity.ZhuangbeixinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ZhuangbeixinxiVO;
import com.yb.entity.view.ZhuangbeixinxiView;


/**
 * 装备信息
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
public interface ZhuangbeixinxiDao extends BaseMapper<ZhuangbeixinxiEntity> {
	
	List<ZhuangbeixinxiVO> selectListVO(@Param("ew") QueryWrapper<ZhuangbeixinxiEntity> wrapper);
	
	ZhuangbeixinxiVO selectVO(@Param("ew") QueryWrapper<ZhuangbeixinxiEntity> wrapper);
	
	List<ZhuangbeixinxiView> selectListView(@Param("ew") QueryWrapper<ZhuangbeixinxiEntity> wrapper);

	List<ZhuangbeixinxiView> selectListView(Page page,@Param("ew") QueryWrapper<ZhuangbeixinxiEntity> wrapper);

	
	ZhuangbeixinxiView selectView(@Param("ew") QueryWrapper<ZhuangbeixinxiEntity> wrapper);
	

}
