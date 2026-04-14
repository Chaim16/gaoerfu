package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscusszhuangbeixinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscusszhuangbeixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscusszhuangbeixinxiView;


/**
 * 装备信息评论
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:46
 */
public interface DiscusszhuangbeixinxiService extends IService<DiscusszhuangbeixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusszhuangbeixinxiVO> selectListVO(QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);
   	
   	DiscusszhuangbeixinxiVO selectVO(@Param("ew") QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);
   	
   	List<DiscusszhuangbeixinxiView> selectListView(QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);
   	
   	DiscusszhuangbeixinxiView selectView(@Param("ew") QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper);

   	

}

