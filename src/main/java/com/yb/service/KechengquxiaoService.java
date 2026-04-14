package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.KechengquxiaoEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.KechengquxiaoVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.KechengquxiaoView;


/**
 * 课程取消
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
public interface KechengquxiaoService extends IService<KechengquxiaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KechengquxiaoVO> selectListVO(QueryWrapper<KechengquxiaoEntity> wrapper);
   	
   	KechengquxiaoVO selectVO(@Param("ew") QueryWrapper<KechengquxiaoEntity> wrapper);
   	
   	List<KechengquxiaoView> selectListView(QueryWrapper<KechengquxiaoEntity> wrapper);
   	
   	KechengquxiaoView selectView(@Param("ew") QueryWrapper<KechengquxiaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<KechengquxiaoEntity> wrapper);

   	

}

