package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.SaishihuojiangEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.SaishihuojiangVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.SaishihuojiangView;


/**
 * 赛事获奖
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public interface SaishihuojiangService extends IService<SaishihuojiangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SaishihuojiangVO> selectListVO(QueryWrapper<SaishihuojiangEntity> wrapper);
   	
   	SaishihuojiangVO selectVO(@Param("ew") QueryWrapper<SaishihuojiangEntity> wrapper);
   	
   	List<SaishihuojiangView> selectListView(QueryWrapper<SaishihuojiangEntity> wrapper);
   	
   	SaishihuojiangView selectView(@Param("ew") QueryWrapper<SaishihuojiangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<SaishihuojiangEntity> wrapper);

   	

}

