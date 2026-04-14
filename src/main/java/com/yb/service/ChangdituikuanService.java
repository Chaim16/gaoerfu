package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ChangdituikuanEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ChangdituikuanVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ChangdituikuanView;


/**
 * 场地退款
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
public interface ChangdituikuanService extends IService<ChangdituikuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChangdituikuanVO> selectListVO(QueryWrapper<ChangdituikuanEntity> wrapper);
   	
   	ChangdituikuanVO selectVO(@Param("ew") QueryWrapper<ChangdituikuanEntity> wrapper);
   	
   	List<ChangdituikuanView> selectListView(QueryWrapper<ChangdituikuanEntity> wrapper);
   	
   	ChangdituikuanView selectView(@Param("ew") QueryWrapper<ChangdituikuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ChangdituikuanEntity> wrapper);

   	

}

