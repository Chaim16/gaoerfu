package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.SaishiquxiaoEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.SaishiquxiaoVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.SaishiquxiaoView;


/**
 * 赛事取消
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
public interface SaishiquxiaoService extends IService<SaishiquxiaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SaishiquxiaoVO> selectListVO(QueryWrapper<SaishiquxiaoEntity> wrapper);
   	
   	SaishiquxiaoVO selectVO(@Param("ew") QueryWrapper<SaishiquxiaoEntity> wrapper);
   	
   	List<SaishiquxiaoView> selectListView(QueryWrapper<SaishiquxiaoEntity> wrapper);
   	
   	SaishiquxiaoView selectView(@Param("ew") QueryWrapper<SaishiquxiaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<SaishiquxiaoEntity> wrapper);

   	

}

