package com.yb.dao;

import com.yb.entity.ZhuangbeituikuanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ZhuangbeituikuanVO;
import com.yb.entity.view.ZhuangbeituikuanView;


/**
 * 装备退款
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
public interface ZhuangbeituikuanDao extends BaseMapper<ZhuangbeituikuanEntity> {
	
	List<ZhuangbeituikuanVO> selectListVO(@Param("ew") QueryWrapper<ZhuangbeituikuanEntity> wrapper);
	
	ZhuangbeituikuanVO selectVO(@Param("ew") QueryWrapper<ZhuangbeituikuanEntity> wrapper);
	
	List<ZhuangbeituikuanView> selectListView(@Param("ew") QueryWrapper<ZhuangbeituikuanEntity> wrapper);

	List<ZhuangbeituikuanView> selectListView(Page page,@Param("ew") QueryWrapper<ZhuangbeituikuanEntity> wrapper);

	
	ZhuangbeituikuanView selectView(@Param("ew") QueryWrapper<ZhuangbeituikuanEntity> wrapper);
	

}
