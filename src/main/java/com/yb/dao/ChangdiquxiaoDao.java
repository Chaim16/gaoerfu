package com.yb.dao;

import com.yb.entity.ChangdiquxiaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ChangdiquxiaoVO;
import com.yb.entity.view.ChangdiquxiaoView;


/**
 * 场地取消
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public interface ChangdiquxiaoDao extends BaseMapper<ChangdiquxiaoEntity> {
	
	List<ChangdiquxiaoVO> selectListVO(@Param("ew") QueryWrapper<ChangdiquxiaoEntity> wrapper);
	
	ChangdiquxiaoVO selectVO(@Param("ew") QueryWrapper<ChangdiquxiaoEntity> wrapper);
	
	List<ChangdiquxiaoView> selectListView(@Param("ew") QueryWrapper<ChangdiquxiaoEntity> wrapper);

	List<ChangdiquxiaoView> selectListView(Page page,@Param("ew") QueryWrapper<ChangdiquxiaoEntity> wrapper);

	
	ChangdiquxiaoView selectView(@Param("ew") QueryWrapper<ChangdiquxiaoEntity> wrapper);
	

}
