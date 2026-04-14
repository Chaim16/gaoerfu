package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ChangdiyuyueEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ChangdiyuyueVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ChangdiyuyueView;


/**
 * 场地预约
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public interface ChangdiyuyueService extends IService<ChangdiyuyueEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChangdiyuyueVO> selectListVO(QueryWrapper<ChangdiyuyueEntity> wrapper);
   	
   	ChangdiyuyueVO selectVO(@Param("ew") QueryWrapper<ChangdiyuyueEntity> wrapper);
   	
   	List<ChangdiyuyueView> selectListView(QueryWrapper<ChangdiyuyueEntity> wrapper);
   	
   	ChangdiyuyueView selectView(@Param("ew") QueryWrapper<ChangdiyuyueEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ChangdiyuyueEntity> wrapper);

   	

}

