package com.yb.dao;

import com.yb.entity.ZhuangbeiquxiaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ZhuangbeiquxiaoVO;
import com.yb.entity.view.ZhuangbeiquxiaoView;


/**
 * 装备取消
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
public interface ZhuangbeiquxiaoDao extends BaseMapper<ZhuangbeiquxiaoEntity> {
	
	List<ZhuangbeiquxiaoVO> selectListVO(@Param("ew") QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);
	
	ZhuangbeiquxiaoVO selectVO(@Param("ew") QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);
	
	List<ZhuangbeiquxiaoView> selectListView(@Param("ew") QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);

	List<ZhuangbeiquxiaoView> selectListView(Page page,@Param("ew") QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);

	
	ZhuangbeiquxiaoView selectView(@Param("ew") QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);
	

}
