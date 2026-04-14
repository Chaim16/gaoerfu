package com.yb.dao;

import com.yb.entity.HuiyuandengjitixiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.HuiyuandengjitixiVO;
import com.yb.entity.view.HuiyuandengjitixiView;


/**
 * 会员等级体系
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public interface HuiyuandengjitixiDao extends BaseMapper<HuiyuandengjitixiEntity> {
	
	List<HuiyuandengjitixiVO> selectListVO(@Param("ew") QueryWrapper<HuiyuandengjitixiEntity> wrapper);
	
	HuiyuandengjitixiVO selectVO(@Param("ew") QueryWrapper<HuiyuandengjitixiEntity> wrapper);
	
	List<HuiyuandengjitixiView> selectListView(@Param("ew") QueryWrapper<HuiyuandengjitixiEntity> wrapper);

	List<HuiyuandengjitixiView> selectListView(Page page,@Param("ew") QueryWrapper<HuiyuandengjitixiEntity> wrapper);

	
	HuiyuandengjitixiView selectView(@Param("ew") QueryWrapper<HuiyuandengjitixiEntity> wrapper);
	

}
