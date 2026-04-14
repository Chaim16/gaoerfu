package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.KechengyuyueEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.KechengyuyueVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.KechengyuyueView;


/**
 * 课程预约
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
public interface KechengyuyueService extends IService<KechengyuyueEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KechengyuyueVO> selectListVO(QueryWrapper<KechengyuyueEntity> wrapper);
   	
   	KechengyuyueVO selectVO(@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);
   	
   	List<KechengyuyueView> selectListView(QueryWrapper<KechengyuyueEntity> wrapper);
   	
   	KechengyuyueView selectView(@Param("ew") QueryWrapper<KechengyuyueEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<KechengyuyueEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<KechengyuyueEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<KechengyuyueEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<KechengyuyueEntity> wrapper);



}

