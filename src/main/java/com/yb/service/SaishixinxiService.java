package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.SaishixinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.SaishixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.SaishixinxiView;


/**
 * 赛事信息
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public interface SaishixinxiService extends IService<SaishixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SaishixinxiVO> selectListVO(QueryWrapper<SaishixinxiEntity> wrapper);
   	
   	SaishixinxiVO selectVO(@Param("ew") QueryWrapper<SaishixinxiEntity> wrapper);
   	
   	List<SaishixinxiView> selectListView(QueryWrapper<SaishixinxiEntity> wrapper);
   	
   	SaishixinxiView selectView(@Param("ew") QueryWrapper<SaishixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<SaishixinxiEntity> wrapper);

   	

}

