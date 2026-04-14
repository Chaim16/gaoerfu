package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.KechengtuikuanEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.KechengtuikuanVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.KechengtuikuanView;


/**
 * 课程退款
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
public interface KechengtuikuanService extends IService<KechengtuikuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KechengtuikuanVO> selectListVO(QueryWrapper<KechengtuikuanEntity> wrapper);
   	
   	KechengtuikuanVO selectVO(@Param("ew") QueryWrapper<KechengtuikuanEntity> wrapper);
   	
   	List<KechengtuikuanView> selectListView(QueryWrapper<KechengtuikuanEntity> wrapper);
   	
   	KechengtuikuanView selectView(@Param("ew") QueryWrapper<KechengtuikuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<KechengtuikuanEntity> wrapper);

   	

}

