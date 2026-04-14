package com.yb.dao;

import com.yb.entity.ZujieguihaiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ZujieguihaiVO;
import com.yb.entity.view.ZujieguihaiView;


/**
 * 租借归还
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:45
 */
public interface ZujieguihaiDao extends BaseMapper<ZujieguihaiEntity> {
	
	List<ZujieguihaiVO> selectListVO(@Param("ew") QueryWrapper<ZujieguihaiEntity> wrapper);
	
	ZujieguihaiVO selectVO(@Param("ew") QueryWrapper<ZujieguihaiEntity> wrapper);
	
	List<ZujieguihaiView> selectListView(@Param("ew") QueryWrapper<ZujieguihaiEntity> wrapper);

	List<ZujieguihaiView> selectListView(Page page,@Param("ew") QueryWrapper<ZujieguihaiEntity> wrapper);

	
	ZujieguihaiView selectView(@Param("ew") QueryWrapper<ZujieguihaiEntity> wrapper);
	

}
