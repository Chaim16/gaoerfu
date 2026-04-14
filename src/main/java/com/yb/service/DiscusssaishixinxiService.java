package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscusssaishixinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscusssaishixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscusssaishixinxiView;


/**
 * 赛事信息评论
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:46
 */
public interface DiscusssaishixinxiService extends IService<DiscusssaishixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusssaishixinxiVO> selectListVO(QueryWrapper<DiscusssaishixinxiEntity> wrapper);
   	
   	DiscusssaishixinxiVO selectVO(@Param("ew") QueryWrapper<DiscusssaishixinxiEntity> wrapper);
   	
   	List<DiscusssaishixinxiView> selectListView(QueryWrapper<DiscusssaishixinxiEntity> wrapper);
   	
   	DiscusssaishixinxiView selectView(@Param("ew") QueryWrapper<DiscusssaishixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscusssaishixinxiEntity> wrapper);

   	

}

