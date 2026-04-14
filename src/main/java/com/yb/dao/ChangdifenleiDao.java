package com.yb.dao;

import com.yb.entity.ChangdifenleiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ChangdifenleiVO;
import com.yb.entity.view.ChangdifenleiView;


/**
 * 场地分类
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
public interface ChangdifenleiDao extends BaseMapper<ChangdifenleiEntity> {
	
	List<ChangdifenleiVO> selectListVO(@Param("ew") QueryWrapper<ChangdifenleiEntity> wrapper);
	
	ChangdifenleiVO selectVO(@Param("ew") QueryWrapper<ChangdifenleiEntity> wrapper);
	
	List<ChangdifenleiView> selectListView(@Param("ew") QueryWrapper<ChangdifenleiEntity> wrapper);

	List<ChangdifenleiView> selectListView(Page page,@Param("ew") QueryWrapper<ChangdifenleiEntity> wrapper);

	
	ChangdifenleiView selectView(@Param("ew") QueryWrapper<ChangdifenleiEntity> wrapper);
	

}
