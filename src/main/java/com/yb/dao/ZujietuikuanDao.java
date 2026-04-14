package com.yb.dao;

import com.yb.entity.ZujietuikuanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ZujietuikuanVO;
import com.yb.entity.view.ZujietuikuanView;


/**
 * 租借退款
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
public interface ZujietuikuanDao extends BaseMapper<ZujietuikuanEntity> {
	
	List<ZujietuikuanVO> selectListVO(@Param("ew") QueryWrapper<ZujietuikuanEntity> wrapper);
	
	ZujietuikuanVO selectVO(@Param("ew") QueryWrapper<ZujietuikuanEntity> wrapper);
	
	List<ZujietuikuanView> selectListView(@Param("ew") QueryWrapper<ZujietuikuanEntity> wrapper);

	List<ZujietuikuanView> selectListView(Page page,@Param("ew") QueryWrapper<ZujietuikuanEntity> wrapper);

	
	ZujietuikuanView selectView(@Param("ew") QueryWrapper<ZujietuikuanEntity> wrapper);
	

}
