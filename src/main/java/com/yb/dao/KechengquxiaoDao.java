package com.yb.dao;

import com.yb.entity.KechengquxiaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.KechengquxiaoVO;
import com.yb.entity.view.KechengquxiaoView;


/**
 * 课程取消
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
public interface KechengquxiaoDao extends BaseMapper<KechengquxiaoEntity> {
	
	List<KechengquxiaoVO> selectListVO(@Param("ew") QueryWrapper<KechengquxiaoEntity> wrapper);
	
	KechengquxiaoVO selectVO(@Param("ew") QueryWrapper<KechengquxiaoEntity> wrapper);
	
	List<KechengquxiaoView> selectListView(@Param("ew") QueryWrapper<KechengquxiaoEntity> wrapper);

	List<KechengquxiaoView> selectListView(Page page,@Param("ew") QueryWrapper<KechengquxiaoEntity> wrapper);

	
	KechengquxiaoView selectView(@Param("ew") QueryWrapper<KechengquxiaoEntity> wrapper);
	

}
