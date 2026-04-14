package com.yb.dao;

import com.yb.entity.ChangdituikuanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ChangdituikuanVO;
import com.yb.entity.view.ChangdituikuanView;


/**
 * 场地退款
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
public interface ChangdituikuanDao extends BaseMapper<ChangdituikuanEntity> {
	
	List<ChangdituikuanVO> selectListVO(@Param("ew") QueryWrapper<ChangdituikuanEntity> wrapper);
	
	ChangdituikuanVO selectVO(@Param("ew") QueryWrapper<ChangdituikuanEntity> wrapper);
	
	List<ChangdituikuanView> selectListView(@Param("ew") QueryWrapper<ChangdituikuanEntity> wrapper);

	List<ChangdituikuanView> selectListView(Page page,@Param("ew") QueryWrapper<ChangdituikuanEntity> wrapper);

	
	ChangdituikuanView selectView(@Param("ew") QueryWrapper<ChangdituikuanEntity> wrapper);
	

}
