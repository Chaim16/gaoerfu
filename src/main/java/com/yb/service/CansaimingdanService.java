package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.CansaimingdanEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.CansaimingdanVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.CansaimingdanView;


/**
 * 参赛名单
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public interface CansaimingdanService extends IService<CansaimingdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CansaimingdanVO> selectListVO(QueryWrapper<CansaimingdanEntity> wrapper);
   	
   	CansaimingdanVO selectVO(@Param("ew") QueryWrapper<CansaimingdanEntity> wrapper);
   	
   	List<CansaimingdanView> selectListView(QueryWrapper<CansaimingdanEntity> wrapper);
   	
   	CansaimingdanView selectView(@Param("ew") QueryWrapper<CansaimingdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CansaimingdanEntity> wrapper);

   	

}

