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
import com.yb.entity.ZhuangbeituikuanEntity;
import com.yb.entity.view.ZhuangbeituikuanView;

import com.yb.service.ZhuangbeituikuanService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 装备退款
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
@RestController
@RequestMapping("/zhuangbeituikuan")
public class ZhuangbeituikuanController {
    @Autowired
    private ZhuangbeituikuanService zhuangbeituikuanService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhuangbeituikuanEntity zhuangbeituikuan,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			zhuangbeituikuan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ZhuangbeituikuanEntity> ew = new QueryWrapper<ZhuangbeituikuanEntity>();


        //查询结果
		PageUtils page = zhuangbeituikuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuangbeituikuan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZhuangbeituikuanEntity zhuangbeituikuan,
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
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tuikuanshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tuikuanshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ZhuangbeituikuanEntity> ew = new QueryWrapper<ZhuangbeituikuanEntity>();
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
        if(tuikuanshijianstart!=null) ew.ge("tuikuanshijian", tuikuanshijianstart);
        if(tuikuanshijianend!=null) ew.le("tuikuanshijian", tuikuanshijianend);

        //查询结果
		PageUtils page = zhuangbeituikuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuangbeituikuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhuangbeituikuanEntity zhuangbeituikuan){
       	QueryWrapper<ZhuangbeituikuanEntity> ew = new QueryWrapper<ZhuangbeituikuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhuangbeituikuan, "zhuangbeituikuan"));
        return R.ok().put("data", zhuangbeituikuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhuangbeituikuanEntity zhuangbeituikuan){
        QueryWrapper< ZhuangbeituikuanEntity> ew = new QueryWrapper< ZhuangbeituikuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhuangbeituikuan, "zhuangbeituikuan"));
		ZhuangbeituikuanView zhuangbeituikuanView =  zhuangbeituikuanService.selectView(ew);
		return R.ok("查询装备退款成功").put("data", zhuangbeituikuanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhuangbeituikuanEntity zhuangbeituikuan = zhuangbeituikuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuangbeituikuan,deSens);
        return R.ok().put("data", zhuangbeituikuan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhuangbeituikuanEntity zhuangbeituikuan = zhuangbeituikuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuangbeituikuan,deSens);
        return R.ok().put("data", zhuangbeituikuan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhuangbeituikuanEntity zhuangbeituikuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeituikuan);
        zhuangbeituikuanService.save(zhuangbeituikuan);
        return R.ok().put("data",zhuangbeituikuan.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhuangbeituikuanEntity zhuangbeituikuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeituikuan);
        zhuangbeituikuanService.save(zhuangbeituikuan);
        return R.ok().put("data",zhuangbeituikuan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhuangbeituikuanEntity zhuangbeituikuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeituikuan);
        //全部更新
        zhuangbeituikuanService.updateById(zhuangbeituikuan);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZhuangbeituikuanEntity> list = new ArrayList<ZhuangbeituikuanEntity>();
        for(Long id : ids) {
            ZhuangbeituikuanEntity zhuangbeituikuan = zhuangbeituikuanService.getById(id);
            zhuangbeituikuan.setSfsh(sfsh);
            zhuangbeituikuan.setShhf(shhf);
            list.add(zhuangbeituikuan);
        }
        zhuangbeituikuanService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhuangbeituikuanService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
