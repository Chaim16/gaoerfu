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
import com.yb.entity.ZujiedingdanEntity;
import com.yb.entity.view.ZujiedingdanView;

import com.yb.service.ZujiedingdanService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 租借订单
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
@RestController
@RequestMapping("/zujiedingdan")
public class ZujiedingdanController {
    @Autowired
    private ZujiedingdanService zujiedingdanService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZujiedingdanEntity zujiedingdan,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			zujiedingdan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ZujiedingdanEntity> ew = new QueryWrapper<ZujiedingdanEntity>();


        //查询结果
		PageUtils page = zujiedingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zujiedingdan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZujiedingdanEntity zujiedingdan,
                @RequestParam(required = false) Double zulinjiagestart,
                @RequestParam(required = false) Double zulinjiageend,
                @RequestParam(required = false) Double kucunshuliangstart,
                @RequestParam(required = false) Double kucunshuliangend,
                @RequestParam(required = false) Double jifenyuestart,
                @RequestParam(required = false) Double jifenyueend,
                @RequestParam(required = false) Double zujiefeiyongstart,
                @RequestParam(required = false) Double zujiefeiyongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date zujieshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date zujieshijianend,
                @RequestParam(required = false) Double yonghujifenstart,
                @RequestParam(required = false) Double yonghujifenend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ZujiedingdanEntity> ew = new QueryWrapper<ZujiedingdanEntity>();
        if(zulinjiagestart!=null) ew.ge("zulinjiage", zulinjiagestart);
        if(zulinjiageend!=null) ew.le("zulinjiage", zulinjiageend);
        if(kucunshuliangstart!=null) ew.ge("kucunshuliang", kucunshuliangstart);
        if(kucunshuliangend!=null) ew.le("kucunshuliang", kucunshuliangend);
        if(jifenyuestart!=null) ew.ge("jifenyue", jifenyuestart);
        if(jifenyueend!=null) ew.le("jifenyue", jifenyueend);
        if(zujiefeiyongstart!=null) ew.ge("zujiefeiyong", zujiefeiyongstart);
        if(zujiefeiyongend!=null) ew.le("zujiefeiyong", zujiefeiyongend);
        if(zujieshijianstart!=null) ew.ge("zujieshijian", zujieshijianstart);
        if(zujieshijianend!=null) ew.le("zujieshijian", zujieshijianend);
        if(yonghujifenstart!=null) ew.ge("yonghujifen", yonghujifenstart);
        if(yonghujifenend!=null) ew.le("yonghujifen", yonghujifenend);

        //查询结果
		PageUtils page = zujiedingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zujiedingdan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZujiedingdanEntity zujiedingdan){
       	QueryWrapper<ZujiedingdanEntity> ew = new QueryWrapper<ZujiedingdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zujiedingdan, "zujiedingdan"));
        return R.ok().put("data", zujiedingdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZujiedingdanEntity zujiedingdan){
        QueryWrapper< ZujiedingdanEntity> ew = new QueryWrapper< ZujiedingdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zujiedingdan, "zujiedingdan"));
		ZujiedingdanView zujiedingdanView =  zujiedingdanService.selectView(ew);
		return R.ok("查询租借订单成功").put("data", zujiedingdanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZujiedingdanEntity zujiedingdan = zujiedingdanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zujiedingdan,deSens);
        return R.ok().put("data", zujiedingdan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZujiedingdanEntity zujiedingdan = zujiedingdanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zujiedingdan,deSens);
        return R.ok().put("data", zujiedingdan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZujiedingdanEntity zujiedingdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zujiedingdan);
        zujiedingdanService.save(zujiedingdan);
        return R.ok().put("data",zujiedingdan.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZujiedingdanEntity zujiedingdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zujiedingdan);
        zujiedingdanService.save(zujiedingdan);
        return R.ok().put("data",zujiedingdan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZujiedingdanEntity zujiedingdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zujiedingdan);
        //全部更新
        zujiedingdanService.updateById(zujiedingdan);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zujiedingdanService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
