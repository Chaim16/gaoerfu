package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ChangdifenleiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ChangdifenleiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ChangdifenleiView;


/**
 * 场地分类
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
public interface ChangdifenleiService extends IService<ChangdifenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChangdifenleiVO> selectListVO(QueryWrapper<ChangdifenleiEntity> wrapper);
   	
   	ChangdifenleiVO selectVO(@Param("ew") QueryWrapper<ChangdifenleiEntity> wrapper);
   	
   	List<ChangdifenleiView> selectListView(QueryWrapper<ChangdifenleiEntity> wrapper);
   	
   	ChangdifenleiView selectView(@Param("ew") QueryWrapper<ChangdifenleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ChangdifenleiEntity> wrapper);

   	

}

