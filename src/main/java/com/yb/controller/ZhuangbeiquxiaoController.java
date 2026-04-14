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
import com.yb.entity.ZhuangbeiquxiaoEntity;
import com.yb.entity.view.ZhuangbeiquxiaoView;

import com.yb.service.ZhuangbeiquxiaoService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 装备取消
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
@RestController
@RequestMapping("/zhuangbeiquxiao")
public class ZhuangbeiquxiaoController {
    @Autowired
    private ZhuangbeiquxiaoService zhuangbeiquxiaoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhuangbeiquxiaoEntity zhuangbeiquxiao,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			zhuangbeiquxiao.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ZhuangbeiquxiaoEntity> ew = new QueryWrapper<ZhuangbeiquxiaoEntity>();


        //查询结果
		PageUtils page = zhuangbeiquxiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuangbeiquxiao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZhuangbeiquxiaoEntity zhuangbeiquxiao,
                @RequestParam(required = false) Double zhuangbeijiagestart,
                @RequestParam(required = false) Double zhuangbeijiageend,
                @RequestParam(required = false) Double kucunshuliangstart,
                @RequestParam(required = false) Double kucunshuliangend,
                @RequestParam(required = false) Double jifenyuestart,
                @RequestParam(required = false) Double jifenyueend,
                @RequestParam(required = false) Double zongfeiyongstart,
                @RequestParam(required = false) Double zongfeiyongend,
                @RequestParam(required = false) Double yonghujifenstart,
                @RequestParam(required = false) Double yonghujifenend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ZhuangbeiquxiaoEntity> ew = new QueryWrapper<ZhuangbeiquxiaoEntity>();
        if(zhuangbeijiagestart!=null) ew.ge("zhuangbeijiage", zhuangbeijiagestart);
        if(zhuangbeijiageend!=null) ew.le("zhuangbeijiage", zhuangbeijiageend);
        if(kucunshuliangstart!=null) ew.ge("kucunshuliang", kucunshuliangstart);
        if(kucunshuliangend!=null) ew.le("kucunshuliang", kucunshuliangend);
        if(jifenyuestart!=null) ew.ge("jifenyue", jifenyuestart);
        if(jifenyueend!=null) ew.le("jifenyue", jifenyueend);
        if(zongfeiyongstart!=null) ew.ge("zongfeiyong", zongfeiyongstart);
        if(zongfeiyongend!=null) ew.le("zongfeiyong", zongfeiyongend);
        if(yonghujifenstart!=null) ew.ge("yonghujifen", yonghujifenstart);
        if(yonghujifenend!=null) ew.le("yonghujifen", yonghujifenend);
        if(quxiaoshijianstart!=null) ew.ge("quxiaoshijian", quxiaoshijianstart);
        if(quxiaoshijianend!=null) ew.le("quxiaoshijian", quxiaoshijianend);

        //查询结果
		PageUtils page = zhuangbeiquxiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuangbeiquxiao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhuangbeiquxiaoEntity zhuangbeiquxiao){
       	QueryWrapper<ZhuangbeiquxiaoEntity> ew = new QueryWrapper<ZhuangbeiquxiaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhuangbeiquxiao, "zhuangbeiquxiao"));
        return R.ok().put("data", zhuangbeiquxiaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhuangbeiquxiaoEntity zhuangbeiquxiao){
        QueryWrapper< ZhuangbeiquxiaoEntity> ew = new QueryWrapper< ZhuangbeiquxiaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhuangbeiquxiao, "zhuangbeiquxiao"));
		ZhuangbeiquxiaoView zhuangbeiquxiaoView =  zhuangbeiquxiaoService.selectView(ew);
		return R.ok("查询装备取消成功").put("data", zhuangbeiquxiaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhuangbeiquxiaoEntity zhuangbeiquxiao = zhuangbeiquxiaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuangbeiquxiao,deSens);
        return R.ok().put("data", zhuangbeiquxiao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhuangbeiquxiaoEntity zhuangbeiquxiao = zhuangbeiquxiaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuangbeiquxiao,deSens);
        return R.ok().put("data", zhuangbeiquxiao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhuangbeiquxiaoEntity zhuangbeiquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeiquxiao);
        zhuangbeiquxiaoService.save(zhuangbeiquxiao);
        return R.ok().put("data",zhuangbeiquxiao.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhuangbeiquxiaoEntity zhuangbeiquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeiquxiao);
        zhuangbeiquxiaoService.save(zhuangbeiquxiao);
        return R.ok().put("data",zhuangbeiquxiao.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhuangbeiquxiaoEntity zhuangbeiquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeiquxiao);
        //全部更新
        zhuangbeiquxiaoService.updateById(zhuangbeiquxiao);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZhuangbeiquxiaoEntity> list = new ArrayList<ZhuangbeiquxiaoEntity>();
        for(Long id : ids) {
            ZhuangbeiquxiaoEntity zhuangbeiquxiao = zhuangbeiquxiaoService.getById(id);
            zhuangbeiquxiao.setSfsh(sfsh);
            zhuangbeiquxiao.setShhf(shhf);
            list.add(zhuangbeiquxiao);
        }
        zhuangbeiquxiaoService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhuangbeiquxiaoService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
