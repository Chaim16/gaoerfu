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
import com.yb.entity.ZhuangbeixinxiEntity;
import com.yb.entity.view.ZhuangbeixinxiView;

import com.yb.service.ZhuangbeixinxiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.StoreupService;
import com.yb.entity.StoreupEntity;

/**
 * 装备信息
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
@RestController
@RequestMapping("/zhuangbeixinxi")
public class ZhuangbeixinxiController {
    @Autowired
    private ZhuangbeixinxiService zhuangbeixinxiService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhuangbeixinxiEntity zhuangbeixinxi,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ZhuangbeixinxiEntity> ew = new QueryWrapper<ZhuangbeixinxiEntity>();


        //查询结果
		PageUtils page = zhuangbeixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuangbeixinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZhuangbeixinxiEntity zhuangbeixinxi,
                @RequestParam(required = false) Double zhuangbeijiagestart,
                @RequestParam(required = false) Double zhuangbeijiageend,
                @RequestParam(required = false) Double zulinjiagestart,
                @RequestParam(required = false) Double zulinjiageend,
                @RequestParam(required = false) Double kucunshuliangstart,
                @RequestParam(required = false) Double kucunshuliangend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double totalscorestart,
                @RequestParam(required = false) Double totalscoreend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ZhuangbeixinxiEntity> ew = new QueryWrapper<ZhuangbeixinxiEntity>();
        if(zhuangbeijiagestart!=null) ew.ge("zhuangbeijiage", zhuangbeijiagestart);
        if(zhuangbeijiageend!=null) ew.le("zhuangbeijiage", zhuangbeijiageend);
        if(zulinjiagestart!=null) ew.ge("zulinjiage", zulinjiagestart);
        if(zulinjiageend!=null) ew.le("zulinjiage", zulinjiageend);
        if(kucunshuliangstart!=null) ew.ge("kucunshuliang", kucunshuliangstart);
        if(kucunshuliangend!=null) ew.le("kucunshuliang", kucunshuliangend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(totalscorestart!=null) ew.ge("totalscore", totalscorestart);
        if(totalscoreend!=null) ew.le("totalscore", totalscoreend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = zhuangbeixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuangbeixinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhuangbeixinxiEntity zhuangbeixinxi){
       	QueryWrapper<ZhuangbeixinxiEntity> ew = new QueryWrapper<ZhuangbeixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhuangbeixinxi, "zhuangbeixinxi"));
        return R.ok().put("data", zhuangbeixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhuangbeixinxiEntity zhuangbeixinxi){
        QueryWrapper< ZhuangbeixinxiEntity> ew = new QueryWrapper< ZhuangbeixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhuangbeixinxi, "zhuangbeixinxi"));
		ZhuangbeixinxiView zhuangbeixinxiView =  zhuangbeixinxiService.selectView(ew);
		return R.ok("查询装备信息成功").put("data", zhuangbeixinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhuangbeixinxiEntity zhuangbeixinxi = zhuangbeixinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuangbeixinxi,deSens);
        return R.ok().put("data", zhuangbeixinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhuangbeixinxiEntity zhuangbeixinxi = zhuangbeixinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuangbeixinxi,deSens);
        return R.ok().put("data", zhuangbeixinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhuangbeixinxiEntity zhuangbeixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeixinxi);
        zhuangbeixinxiService.save(zhuangbeixinxi);
        return R.ok().put("data",zhuangbeixinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhuangbeixinxiEntity zhuangbeixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeixinxi);
        zhuangbeixinxiService.save(zhuangbeixinxi);
        return R.ok().put("data",zhuangbeixinxi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhuangbeixinxiEntity zhuangbeixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeixinxi);
        //全部更新
        zhuangbeixinxiService.updateById(zhuangbeixinxi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhuangbeixinxiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
