package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiaobanshenqingEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiaobanshenqingVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiaobanshenqingView;


/**
 * 调班申请
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public interface DiaobanshenqingService extends IService<DiaobanshenqingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiaobanshenqingVO> selectListVO(QueryWrapper<DiaobanshenqingEntity> wrapper);
   	
   	DiaobanshenqingVO selectVO(@Param("ew") QueryWrapper<DiaobanshenqingEntity> wrapper);
   	
   	List<DiaobanshenqingView> selectListView(QueryWrapper<DiaobanshenqingEntity> wrapper);
   	
   	DiaobanshenqingView selectView(@Param("ew") QueryWrapper<DiaobanshenqingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiaobanshenqingEntity> wrapper);

   	

}

