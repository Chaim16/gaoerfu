package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ChangdiquxiaoEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ChangdiquxiaoVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ChangdiquxiaoView;


/**
 * 场地取消
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
public interface ChangdiquxiaoService extends IService<ChangdiquxiaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChangdiquxiaoVO> selectListVO(QueryWrapper<ChangdiquxiaoEntity> wrapper);
   	
   	ChangdiquxiaoVO selectVO(@Param("ew") QueryWrapper<ChangdiquxiaoEntity> wrapper);
   	
   	List<ChangdiquxiaoView> selectListView(QueryWrapper<ChangdiquxiaoEntity> wrapper);
   	
   	ChangdiquxiaoView selectView(@Param("ew") QueryWrapper<ChangdiquxiaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ChangdiquxiaoEntity> wrapper);

   	

}

