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
import com.yb.entity.SaishixinxiEntity;
import com.yb.entity.view.SaishixinxiView;

import com.yb.service.SaishixinxiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.StoreupService;
import com.yb.entity.StoreupEntity;

/**
 * 赛事信息
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
@RestController
@RequestMapping("/saishixinxi")
public class SaishixinxiController {
    @Autowired
    private SaishixinxiService saishixinxiService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SaishixinxiEntity saishixinxi,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<SaishixinxiEntity> ew = new QueryWrapper<SaishixinxiEntity>();


        //查询结果
		PageUtils page = saishixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishixinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,SaishixinxiEntity saishixinxi,
                @RequestParam(required = false) Double baomingfeistart,
                @RequestParam(required = false) Double baomingfeiend,
                @RequestParam(required = false) Double jifenyuestart,
                @RequestParam(required = false) Double jifenyueend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double totalscorestart,
                @RequestParam(required = false) Double totalscoreend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<SaishixinxiEntity> ew = new QueryWrapper<SaishixinxiEntity>();
        if(baomingfeistart!=null) ew.ge("baomingfei", baomingfeistart);
        if(baomingfeiend!=null) ew.le("baomingfei", baomingfeiend);
        if(jifenyuestart!=null) ew.ge("jifenyue", jifenyuestart);
        if(jifenyueend!=null) ew.le("jifenyue", jifenyueend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(totalscorestart!=null) ew.ge("totalscore", totalscorestart);
        if(totalscoreend!=null) ew.le("totalscore", totalscoreend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = saishixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishixinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SaishixinxiEntity saishixinxi){
       	QueryWrapper<SaishixinxiEntity> ew = new QueryWrapper<SaishixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( saishixinxi, "saishixinxi"));
        return R.ok().put("data", saishixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SaishixinxiEntity saishixinxi){
        QueryWrapper< SaishixinxiEntity> ew = new QueryWrapper< SaishixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( saishixinxi, "saishixinxi"));
		SaishixinxiView saishixinxiView =  saishixinxiService.selectView(ew);
		return R.ok("查询赛事信息成功").put("data", saishixinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SaishixinxiEntity saishixinxi = saishixinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishixinxi,deSens);
        return R.ok().put("data", saishixinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SaishixinxiEntity saishixinxi = saishixinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishixinxi,deSens);
        return R.ok().put("data", saishixinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SaishixinxiEntity saishixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishixinxi);
        saishixinxiService.save(saishixinxi);
        return R.ok().put("data",saishixinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody SaishixinxiEntity saishixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishixinxi);
        saishixinxiService.save(saishixinxi);
        return R.ok().put("data",saishixinxi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody SaishixinxiEntity saishixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishixinxi);
        //全部更新
        saishixinxiService.updateById(saishixinxi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        saishixinxiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
