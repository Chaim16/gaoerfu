package com.yb.dao;

import com.yb.entity.ZhuangbeidingdanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ZhuangbeidingdanVO;
import com.yb.entity.view.ZhuangbeidingdanView;


/**
 * 装备订单
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
public interface ZhuangbeidingdanDao extends BaseMapper<ZhuangbeidingdanEntity> {
	
	List<ZhuangbeidingdanVO> selectListVO(@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);
	
	ZhuangbeidingdanVO selectVO(@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);
	
	List<ZhuangbeidingdanView> selectListView(@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);

	List<ZhuangbeidingdanView> selectListView(Page page,@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);

	
	ZhuangbeidingdanView selectView(@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);



}
