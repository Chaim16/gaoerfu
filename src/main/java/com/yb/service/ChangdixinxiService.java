package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ChangdixinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ChangdixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ChangdixinxiView;


/**
 * 场地信息
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
public interface ChangdixinxiService extends IService<ChangdixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChangdixinxiVO> selectListVO(QueryWrapper<ChangdixinxiEntity> wrapper);
   	
   	ChangdixinxiVO selectVO(@Param("ew") QueryWrapper<ChangdixinxiEntity> wrapper);
   	
   	List<ChangdixinxiView> selectListView(QueryWrapper<ChangdixinxiEntity> wrapper);
   	
   	ChangdixinxiView selectView(@Param("ew") QueryWrapper<ChangdixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ChangdixinxiEntity> wrapper);

   	

}

