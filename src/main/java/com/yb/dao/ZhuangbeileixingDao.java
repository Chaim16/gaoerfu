package com.yb.dao;

import com.yb.entity.ZhuangbeileixingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ZhuangbeileixingVO;
import com.yb.entity.view.ZhuangbeileixingView;


/**
 * 装备类型
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:38
 */
public interface ZhuangbeileixingDao extends BaseMapper<ZhuangbeileixingEntity> {
	
	List<ZhuangbeileixingVO> selectListVO(@Param("ew") QueryWrapper<ZhuangbeileixingEntity> wrapper);
	
	ZhuangbeileixingVO selectVO(@Param("ew") QueryWrapper<ZhuangbeileixingEntity> wrapper);
	
	List<ZhuangbeileixingView> selectListView(@Param("ew") QueryWrapper<ZhuangbeileixingEntity> wrapper);

	List<ZhuangbeileixingView> selectListView(Page page,@Param("ew") QueryWrapper<ZhuangbeileixingEntity> wrapper);

	
	ZhuangbeileixingView selectView(@Param("ew") QueryWrapper<ZhuangbeileixingEntity> wrapper);
	

}
