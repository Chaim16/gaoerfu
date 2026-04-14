package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.HuiyuandengjitixiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.HuiyuandengjitixiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.HuiyuandengjitixiView;


/**
 * 会员等级体系
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public interface HuiyuandengjitixiService extends IService<HuiyuandengjitixiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuiyuandengjitixiVO> selectListVO(QueryWrapper<HuiyuandengjitixiEntity> wrapper);
   	
   	HuiyuandengjitixiVO selectVO(@Param("ew") QueryWrapper<HuiyuandengjitixiEntity> wrapper);
   	
   	List<HuiyuandengjitixiView> selectListView(QueryWrapper<HuiyuandengjitixiEntity> wrapper);
   	
   	HuiyuandengjitixiView selectView(@Param("ew") QueryWrapper<HuiyuandengjitixiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<HuiyuandengjitixiEntity> wrapper);

   	

}

