package com.yb.dao;

import com.yb.entity.ShenqinghuiyuanshengjiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ShenqinghuiyuanshengjiVO;
import com.yb.entity.view.ShenqinghuiyuanshengjiView;


/**
 * 申请会员升级
 * 
 * @author 
 * @email 
 * @date 2026-04-06 18:15:45
 */
public interface ShenqinghuiyuanshengjiDao extends BaseMapper<ShenqinghuiyuanshengjiEntity> {
	
	List<ShenqinghuiyuanshengjiVO> selectListVO(@Param("ew") QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);
	
	ShenqinghuiyuanshengjiVO selectVO(@Param("ew") QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);
	
	List<ShenqinghuiyuanshengjiView> selectListView(@Param("ew") QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);

	List<ShenqinghuiyuanshengjiView> selectListView(Page page,@Param("ew") QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);

	
	ShenqinghuiyuanshengjiView selectView(@Param("ew") QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);
	

}
