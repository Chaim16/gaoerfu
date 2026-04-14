package com.yb.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.yb.utils.*;
import com.yb.service.*;
import com.yb.entity.*;
import com.yb.entity.view.*;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.yb.annotation.IgnoreAuth;
import com.yb.entity.SaishihuojiangEntity;
import com.yb.entity.view.SaishihuojiangView;

import com.yb.service.SaishihuojiangService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.StoreupService;
import com.yb.entity.StoreupEntity;

/**
 * 赛事获奖
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
@RestController
@RequestMapping("/saishihuojiang")
public class SaishihuojiangController {
    @Autowired
    private SaishihuojiangService saishihuojiangService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SaishihuojiangEntity saishihuojiang,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<SaishihuojiangEntity> ew = new QueryWrapper<SaishihuojiangEntity>();


        //查询结果
		PageUtils page = saishihuojiangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishihuojiang), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,SaishihuojiangEntity saishihuojiang,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date gengxinshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date gengxinshijianend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<SaishihuojiangEntity> ew = new QueryWrapper<SaishihuojiangEntity>();
        if(gengxinshijianstart!=null) ew.ge("gengxinshijian", gengxinshijianstart);
        if(gengxinshijianend!=null) ew.le("gengxinshijian", gengxinshijianend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = saishihuojiangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishihuojiang), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SaishihuojiangEntity saishihuojiang){
       	QueryWrapper<SaishihuojiangEntity> ew = new QueryWrapper<SaishihuojiangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( saishihuojiang, "saishihuojiang"));
        return R.ok().put("data", saishihuojiangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SaishihuojiangEntity saishihuojiang){
        QueryWrapper< SaishihuojiangEntity> ew = new QueryWrapper< SaishihuojiangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( saishihuojiang, "saishihuojiang"));
		SaishihuojiangView saishihuojiangView =  saishihuojiangService.selectView(ew);
		return R.ok("查询赛事获奖成功").put("data", saishihuojiangView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SaishihuojiangEntity saishihuojiang = saishihuojiangService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishihuojiang,deSens);
        return R.ok().put("data", saishihuojiang);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SaishihuojiangEntity saishihuojiang = saishihuojiangService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishihuojiang,deSens);
        return R.ok().put("data", saishihuojiang);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SaishihuojiangEntity saishihuojiang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishihuojiang);
        saishihuojiangService.save(saishihuojiang);
        return R.ok().put("data",saishihuojiang.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody SaishihuojiangEntity saishihuojiang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishihuojiang);
        saishihuojiangService.save(saishihuojiang);
        return R.ok().put("data",saishihuojiang.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody SaishihuojiangEntity saishihuojiang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishihuojiang);
        //全部更新
        saishihuojiangService.updateById(saishihuojiang);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        saishihuojiangService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
