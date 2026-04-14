package com.yb.dao;

import com.yb.entity.SaishiquxiaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.SaishiquxiaoVO;
import com.yb.entity.view.SaishiquxiaoView;


/**
 * 赛事取消
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
public interface SaishiquxiaoDao extends BaseMapper<SaishiquxiaoEntity> {
	
	List<SaishiquxiaoVO> selectListVO(@Param("ew") QueryWrapper<SaishiquxiaoEntity> wrapper);
	
	SaishiquxiaoVO selectVO(@Param("ew") QueryWrapper<SaishiquxiaoEntity> wrapper);
	
	List<SaishiquxiaoView> selectListView(@Param("ew") QueryWrapper<SaishiquxiaoEntity> wrapper);

	List<SaishiquxiaoView> selectListView(Page page,@Param("ew") QueryWrapper<SaishiquxiaoEntity> wrapper);

	
	SaishiquxiaoView selectView(@Param("ew") QueryWrapper<SaishiquxiaoEntity> wrapper);
	

}
