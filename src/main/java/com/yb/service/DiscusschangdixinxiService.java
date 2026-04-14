package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscusschangdixinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscusschangdixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscusschangdixinxiView;


/**
 * 场地信息评论
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:46
 */
public interface DiscusschangdixinxiService extends IService<DiscusschangdixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusschangdixinxiVO> selectListVO(QueryWrapper<DiscusschangdixinxiEntity> wrapper);
   	
   	DiscusschangdixinxiVO selectVO(@Param("ew") QueryWrapper<DiscusschangdixinxiEntity> wrapper);
   	
   	List<DiscusschangdixinxiView> selectListView(QueryWrapper<DiscusschangdixinxiEntity> wrapper);
   	
   	DiscusschangdixinxiView selectView(@Param("ew") QueryWrapper<DiscusschangdixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscusschangdixinxiEntity> wrapper);

   	

}

