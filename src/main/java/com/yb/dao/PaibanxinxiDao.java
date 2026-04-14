package com.yb.dao;

import com.yb.entity.PaibanxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.PaibanxinxiVO;
import com.yb.entity.view.PaibanxinxiView;


/**
 * 排班信息
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public interface PaibanxinxiDao extends BaseMapper<PaibanxinxiEntity> {
	
	List<PaibanxinxiVO> selectListVO(@Param("ew") QueryWrapper<PaibanxinxiEntity> wrapper);
	
	PaibanxinxiVO selectVO(@Param("ew") QueryWrapper<PaibanxinxiEntity> wrapper);
	
	List<PaibanxinxiView> selectListView(@Param("ew") QueryWrapper<PaibanxinxiEntity> wrapper);

	List<PaibanxinxiView> selectListView(Page page,@Param("ew") QueryWrapper<PaibanxinxiEntity> wrapper);

	
	PaibanxinxiView selectView(@Param("ew") QueryWrapper<PaibanxinxiEntity> wrapper);
	

}
