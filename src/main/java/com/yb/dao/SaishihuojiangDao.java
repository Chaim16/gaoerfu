package com.yb.dao;

import com.yb.entity.SaishihuojiangEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.SaishihuojiangVO;
import com.yb.entity.view.SaishihuojiangView;


/**
 * 赛事获奖
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public interface SaishihuojiangDao extends BaseMapper<SaishihuojiangEntity> {
	
	List<SaishihuojiangVO> selectListVO(@Param("ew") QueryWrapper<SaishihuojiangEntity> wrapper);
	
	SaishihuojiangVO selectVO(@Param("ew") QueryWrapper<SaishihuojiangEntity> wrapper);
	
	List<SaishihuojiangView> selectListView(@Param("ew") QueryWrapper<SaishihuojiangEntity> wrapper);

	List<SaishihuojiangView> selectListView(Page page,@Param("ew") QueryWrapper<SaishihuojiangEntity> wrapper);

	
	SaishihuojiangView selectView(@Param("ew") QueryWrapper<SaishihuojiangEntity> wrapper);
	

}
