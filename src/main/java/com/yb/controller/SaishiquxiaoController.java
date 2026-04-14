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
import com.yb.entity.SaishiquxiaoEntity;
import com.yb.entity.view.SaishiquxiaoView;

import com.yb.service.SaishiquxiaoService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 赛事取消
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
@RestController
@RequestMapping("/saishiquxiao")
public class SaishiquxiaoController {
    @Autowired
    private SaishiquxiaoService saishiquxiaoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SaishiquxiaoEntity saishiquxiao,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			saishiquxiao.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<SaishiquxiaoEntity> ew = new QueryWrapper<SaishiquxiaoEntity>();


        //查询结果
		PageUtils page = saishiquxiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishiquxiao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,SaishiquxiaoEntity saishiquxiao,
                @RequestParam(required = false) Double baomingfeistart,
                @RequestParam(required = false) Double baomingfeiend,
                @RequestParam(required = false) Double jifenyuestart,
                @RequestParam(required = false) Double jifenyueend,
                @RequestParam(required = false) Double baomingrenshustart,
                @RequestParam(required = false) Double baomingrenshuend,
                @RequestParam(required = false) Double zongfeiyongstart,
                @RequestParam(required = false) Double zongfeiyongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<SaishiquxiaoEntity> ew = new QueryWrapper<SaishiquxiaoEntity>();
        if(baomingfeistart!=null) ew.ge("baomingfei", baomingfeistart);
        if(baomingfeiend!=null) ew.le("baomingfei", baomingfeiend);
        if(jifenyuestart!=null) ew.ge("jifenyue", jifenyuestart);
        if(jifenyueend!=null) ew.le("jifenyue", jifenyueend);
        if(baomingrenshustart!=null) ew.ge("baomingrenshu", baomingrenshustart);
        if(baomingrenshuend!=null) ew.le("baomingrenshu", baomingrenshuend);
        if(zongfeiyongstart!=null) ew.ge("zongfeiyong", zongfeiyongstart);
        if(zongfeiyongend!=null) ew.le("zongfeiyong", zongfeiyongend);
        if(quxiaoshijianstart!=null) ew.ge("quxiaoshijian", quxiaoshijianstart);
        if(quxiaoshijianend!=null) ew.le("quxiaoshijian", quxiaoshijianend);

        //查询结果
		PageUtils page = saishiquxiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishiquxiao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SaishiquxiaoEntity saishiquxiao){
       	QueryWrapper<SaishiquxiaoEntity> ew = new QueryWrapper<SaishiquxiaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( saishiquxiao, "saishiquxiao"));
        return R.ok().put("data", saishiquxiaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SaishiquxiaoEntity saishiquxiao){
        QueryWrapper< SaishiquxiaoEntity> ew = new QueryWrapper< SaishiquxiaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( saishiquxiao, "saishiquxiao"));
		SaishiquxiaoView saishiquxiaoView =  saishiquxiaoService.selectView(ew);
		return R.ok("查询赛事取消成功").put("data", saishiquxiaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SaishiquxiaoEntity saishiquxiao = saishiquxiaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishiquxiao,deSens);
        return R.ok().put("data", saishiquxiao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SaishiquxiaoEntity saishiquxiao = saishiquxiaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishiquxiao,deSens);
        return R.ok().put("data", saishiquxiao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SaishiquxiaoEntity saishiquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishiquxiao);
        saishiquxiaoService.save(saishiquxiao);
        return R.ok().put("data",saishiquxiao.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody SaishiquxiaoEntity saishiquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishiquxiao);
        saishiquxiaoService.save(saishiquxiao);
        return R.ok().put("data",saishiquxiao.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody SaishiquxiaoEntity saishiquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishiquxiao);
        //全部更新
        saishiquxiaoService.updateById(saishiquxiao);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<SaishiquxiaoEntity> list = new ArrayList<SaishiquxiaoEntity>();
        for(Long id : ids) {
            SaishiquxiaoEntity saishiquxiao = saishiquxiaoService.getById(id);
            saishiquxiao.setSfsh(sfsh);
            saishiquxiao.setShhf(shhf);
            list.add(saishiquxiao);
        }
        saishiquxiaoService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        saishiquxiaoService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
