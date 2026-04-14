package com.yb.dao;

import com.yb.entity.ZujiequxiaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ZujiequxiaoVO;
import com.yb.entity.view.ZujiequxiaoView;


/**
 * 租借取消
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
public interface ZujiequxiaoDao extends BaseMapper<ZujiequxiaoEntity> {
	
	List<ZujiequxiaoVO> selectListVO(@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);
	
	ZujiequxiaoVO selectVO(@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);
	
	List<ZujiequxiaoView> selectListView(@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);

	List<ZujiequxiaoView> selectListView(Page page,@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);

	
	ZujiequxiaoView selectView(@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);



}
