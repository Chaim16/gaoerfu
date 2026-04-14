package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.JiaolianEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.JiaolianVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.JiaolianView;


/**
 * 教练
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:38
 */
public interface JiaolianService extends IService<JiaolianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiaolianVO> selectListVO(QueryWrapper<JiaolianEntity> wrapper);
   	
   	JiaolianVO selectVO(@Param("ew") QueryWrapper<JiaolianEntity> wrapper);
   	
   	List<JiaolianView> selectListView(QueryWrapper<JiaolianEntity> wrapper);
   	
   	JiaolianView selectView(@Param("ew") QueryWrapper<JiaolianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<JiaolianEntity> wrapper);

   	

}

