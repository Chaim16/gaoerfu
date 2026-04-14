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
import com.yb.entity.ZujieguihaiEntity;
import com.yb.entity.view.ZujieguihaiView;

import com.yb.service.ZujieguihaiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 租借归还
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:45
 */
@RestController
@RequestMapping("/zujieguihai")
public class ZujieguihaiController {
    @Autowired
    private ZujieguihaiService zujieguihaiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZujieguihaiEntity zujieguihai,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			zujieguihai.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ZujieguihaiEntity> ew = new QueryWrapper<ZujieguihaiEntity>();


        //查询结果
		PageUtils page = zujieguihaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zujieguihai), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZujieguihaiEntity zujieguihai,
                @RequestParam(required = false) Double zhuangbeijiagestart,
                @RequestParam(required = false) Double zhuangbeijiageend,
                @RequestParam(required = false) Double kucunshuliangstart,
                @RequestParam(required = false) Double kucunshuliangend,
                @RequestParam(required = false) Double jifenyuestart,
                @RequestParam(required = false) Double jifenyueend,
                @RequestParam(required = false) Double zujiefeiyongstart,
                @RequestParam(required = false) Double zujiefeiyongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date guihaishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date guihaishijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ZujieguihaiEntity> ew = new QueryWrapper<ZujieguihaiEntity>();
        if(zhuangbeijiagestart!=null) ew.ge("zhuangbeijiage", zhuangbeijiagestart);
        if(zhuangbeijiageend!=null) ew.le("zhuangbeijiage", zhuangbeijiageend);
        if(kucunshuliangstart!=null) ew.ge("kucunshuliang", kucunshuliangstart);
        if(kucunshuliangend!=null) ew.le("kucunshuliang", kucunshuliangend);
        if(jifenyuestart!=null) ew.ge("jifenyue", jifenyuestart);
        if(jifenyueend!=null) ew.le("jifenyue", jifenyueend);
        if(zujiefeiyongstart!=null) ew.ge("zujiefeiyong", zujiefeiyongstart);
        if(zujiefeiyongend!=null) ew.le("zujiefeiyong", zujiefeiyongend);
        if(guihaishijianstart!=null) ew.ge("guihaishijian", guihaishijianstart);
        if(guihaishijianend!=null) ew.le("guihaishijian", guihaishijianend);

        //查询结果
		PageUtils page = zujieguihaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zujieguihai), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZujieguihaiEntity zujieguihai){
       	QueryWrapper<ZujieguihaiEntity> ew = new QueryWrapper<ZujieguihaiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zujieguihai, "zujieguihai"));
        return R.ok().put("data", zujieguihaiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZujieguihaiEntity zujieguihai){
        QueryWrapper< ZujieguihaiEntity> ew = new QueryWrapper< ZujieguihaiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zujieguihai, "zujieguihai"));
		ZujieguihaiView zujieguihaiView =  zujieguihaiService.selectView(ew);
		return R.ok("查询租借归还成功").put("data", zujieguihaiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZujieguihaiEntity zujieguihai = zujieguihaiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zujieguihai,deSens);
        return R.ok().put("data", zujieguihai);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZujieguihaiEntity zujieguihai = zujieguihaiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zujieguihai,deSens);
        return R.ok().put("data", zujieguihai);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZujieguihaiEntity zujieguihai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zujieguihai);
        zujieguihaiService.save(zujieguihai);
        return R.ok().put("data",zujieguihai.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZujieguihaiEntity zujieguihai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zujieguihai);
        zujieguihaiService.save(zujieguihai);
        return R.ok().put("data",zujieguihai.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZujieguihaiEntity zujieguihai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zujieguihai);
        //全部更新
        zujieguihaiService.updateById(zujieguihai);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZujieguihaiEntity> list = new ArrayList<ZujieguihaiEntity>();
        for(Long id : ids) {
            ZujieguihaiEntity zujieguihai = zujieguihaiService.getById(id);
            zujieguihai.setSfsh(sfsh);
            zujieguihai.setShhf(shhf);
            list.add(zujieguihai);
        }
        zujieguihaiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zujieguihaiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
