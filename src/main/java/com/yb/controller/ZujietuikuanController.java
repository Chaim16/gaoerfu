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
import com.yb.entity.ZujietuikuanEntity;
import com.yb.entity.view.ZujietuikuanView;

import com.yb.service.ZujietuikuanService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 租借退款
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
@RestController
@RequestMapping("/zujietuikuan")
public class ZujietuikuanController {
    @Autowired
    private ZujietuikuanService zujietuikuanService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZujietuikuanEntity zujietuikuan,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			zujietuikuan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ZujietuikuanEntity> ew = new QueryWrapper<ZujietuikuanEntity>();


        //查询结果
		PageUtils page = zujietuikuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zujietuikuan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZujietuikuanEntity zujietuikuan,
                @RequestParam(required = false) Double zulinjiagestart,
                @RequestParam(required = false) Double zulinjiageend,
                @RequestParam(required = false) Double kucunshuliangstart,
                @RequestParam(required = false) Double kucunshuliangend,
                @RequestParam(required = false) Double jifenyuestart,
                @RequestParam(required = false) Double jifenyueend,
                @RequestParam(required = false) Double zujiefeiyongstart,
                @RequestParam(required = false) Double zujiefeiyongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tuikuanshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tuikuanshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ZujietuikuanEntity> ew = new QueryWrapper<ZujietuikuanEntity>();
        if(zulinjiagestart!=null) ew.ge("zulinjiage", zulinjiagestart);
        if(zulinjiageend!=null) ew.le("zulinjiage", zulinjiageend);
        if(kucunshuliangstart!=null) ew.ge("kucunshuliang", kucunshuliangstart);
        if(kucunshuliangend!=null) ew.le("kucunshuliang", kucunshuliangend);
        if(jifenyuestart!=null) ew.ge("jifenyue", jifenyuestart);
        if(jifenyueend!=null) ew.le("jifenyue", jifenyueend);
        if(zujiefeiyongstart!=null) ew.ge("zujiefeiyong", zujiefeiyongstart);
        if(zujiefeiyongend!=null) ew.le("zujiefeiyong", zujiefeiyongend);
        if(tuikuanshijianstart!=null) ew.ge("tuikuanshijian", tuikuanshijianstart);
        if(tuikuanshijianend!=null) ew.le("tuikuanshijian", tuikuanshijianend);

        //查询结果
		PageUtils page = zujietuikuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zujietuikuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZujietuikuanEntity zujietuikuan){
       	QueryWrapper<ZujietuikuanEntity> ew = new QueryWrapper<ZujietuikuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zujietuikuan, "zujietuikuan"));
        return R.ok().put("data", zujietuikuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZujietuikuanEntity zujietuikuan){
        QueryWrapper< ZujietuikuanEntity> ew = new QueryWrapper< ZujietuikuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zujietuikuan, "zujietuikuan"));
		ZujietuikuanView zujietuikuanView =  zujietuikuanService.selectView(ew);
		return R.ok("查询租借退款成功").put("data", zujietuikuanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZujietuikuanEntity zujietuikuan = zujietuikuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zujietuikuan,deSens);
        return R.ok().put("data", zujietuikuan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZujietuikuanEntity zujietuikuan = zujietuikuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zujietuikuan,deSens);
        return R.ok().put("data", zujietuikuan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZujietuikuanEntity zujietuikuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zujietuikuan);
        zujietuikuanService.save(zujietuikuan);
        return R.ok().put("data",zujietuikuan.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZujietuikuanEntity zujietuikuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zujietuikuan);
        zujietuikuanService.save(zujietuikuan);
        return R.ok().put("data",zujietuikuan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZujietuikuanEntity zujietuikuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zujietuikuan);
        //全部更新
        zujietuikuanService.updateById(zujietuikuan);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZujietuikuanEntity> list = new ArrayList<ZujietuikuanEntity>();
        for(Long id : ids) {
            ZujietuikuanEntity zujietuikuan = zujietuikuanService.getById(id);
            zujietuikuan.setSfsh(sfsh);
            zujietuikuan.setShhf(shhf);
            list.add(zujietuikuan);
        }
        zujietuikuanService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zujietuikuanService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
