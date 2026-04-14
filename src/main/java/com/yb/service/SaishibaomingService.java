package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.SaishibaomingEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.SaishibaomingVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.SaishibaomingView;


/**
 * 赛事报名
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
public interface SaishibaomingService extends IService<SaishibaomingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SaishibaomingVO> selectListVO(QueryWrapper<SaishibaomingEntity> wrapper);
   	
   	SaishibaomingVO selectVO(@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);
   	
   	List<SaishibaomingView> selectListView(QueryWrapper<SaishibaomingEntity> wrapper);
   	
   	SaishibaomingView selectView(@Param("ew") QueryWrapper<SaishibaomingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<SaishibaomingEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<SaishibaomingEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<SaishibaomingEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<SaishibaomingEntity> wrapper);



}

