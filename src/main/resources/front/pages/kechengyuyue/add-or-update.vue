  

<template>
<view class="content">
	<view :style='{"minHeight":"100%","width":"100%","padding":"60rpx 40rpx 60rpx 40rpx","background":"#FEF9F3","height":"auto"}' v-if="showType==1">
		<form :style='{"width":"100%","position":"relative","background":"none","height":"auto"}' class="app-update-pv">














































			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">预约编号</view>
				<view :style='{"padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","lineHeight":"80rpx","fontSize":"28rpx"}' class="right-input">
					{{ruleForm.yuyuebianhao}}
				</view>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">课程编号</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.kechengbianhao" v-model="ruleForm.kechengbianhao" placeholder="课程编号"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">教练工号</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.jiaoliangonghao" v-model="ruleForm.jiaoliangonghao" placeholder="教练工号"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">教练姓名</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.jiaolianxingming" v-model="ruleForm.jiaolianxingming" placeholder="教练姓名"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">课程名称</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.kechengmingcheng" v-model="ruleForm.kechengmingcheng" placeholder="课程名称"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">课程类型</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.kechengleixing" v-model="ruleForm.kechengleixing" placeholder="课程类型"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="" @tap="fengmianTap">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">封面</view>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.fengmian" :src="baseUrl+ruleForm.fengmian.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">上课时段</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.shangkeshiduan" v-model="ruleForm.shangkeshiduan" placeholder="上课时段"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">适用人群</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.shiyongrenqun" v-model="ruleForm.shiyongrenqun" placeholder="适用人群"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">课程价格</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.kechengjiage" v-model="ruleForm.kechengjiage" placeholder="课程价格" type="digit" @input="(e)=>numberChange(e,'kechengjiage')"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">可获积分</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.jifenyue" v-model="ruleForm.jifenyue" placeholder="可获积分" type="digit" @input="(e)=>numberChange(e,'jifenyue')"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">报名人数</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.shengyuminge" v-model="ruleForm.shengyuminge" placeholder="报名人数" type="number" @input="(e)=>numberChange(e,'shengyuminge')"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">总费用</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' disabled v-model="zongfeiyong" placeholder="总费用"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">预约时间</view>
				<input :disabled="ro.appointmentdate" :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-model="ruleForm.appointmentdate" placeholder="预约时间" @tap="toggleTab('appointmentdate')"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class=" select">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">时间段</view>
				<picker :disabled="ro.timeperiod" :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' @change="timeperiodChange" :value="timeperiodIndex" :range="timeperiodOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#27357C"}' class="uni-input">{{ruleForm.timeperiod?ruleForm.timeperiod:"请选择时间段"}}</view>
				</picker>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">预约备注</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yuyuebeizhu" v-model="ruleForm.yuyuebeizhu" placeholder="预约备注"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">用户账号</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuzhanghao" v-model="ruleForm.yonghuzhanghao" placeholder="用户账号"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">用户姓名</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuxingming" v-model="ruleForm.yonghuxingming" placeholder="用户姓名"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">手机号</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.shoujihao" v-model="ruleForm.shoujihao" placeholder="手机号"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">会员等级</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.huiyuandengji" v-model="ruleForm.huiyuandengji" placeholder="会员等级"  type="text"></input>
			</view>
                       
			
			<view :style='{"padding":"0","margin":"20rpx 0 0 0","flexDirection":"column","display":"flex","width":"100%","justifyContent":"center","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0px","boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 40rpx 0","color":"#fff","borderRadius":"60rpx","background":"#007FCA","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}' @tap="onSubmitTap(null)" class="bg-red">提交</button>
			</view>
		</form>
		<w-picker  mode="date" step="1" :current="false" :hasSecond="false" @confirm="appointmentdateConfirm" ref="appointmentdate" themeColor="#333333"></w-picker>
	</view>
	<view v-else-if="showType==2">
		<view style="width: 100%;display: flex;flex-wrap: wrap;padding: 10px;">
			<button style="margin: 0 10px 0 0" v-if="(userid&&isAuth('kechengyuyue','教练空闲时段'))||(!userid&&isAuthFront('kechengyuyue','教练空闲时段'))" size="mini" type="primary" @click="chartClick1()">
				教练空闲时段
			</button>
			<button style="margin: 0 10px 0 0" v-if="(userid&&isAuth('kechengyuyue','教练课程收益'))||(!userid&&isAuthFront('kechengyuyue','教练课程收益'))" size="mini" type="primary" @click="chartClick2()">
				教练课程收益
			</button>
			<button style="margin: 0 10px 0 0" v-if="(userid&&isAuth('kechengyuyue','教练订单量'))||(!userid&&isAuthFront('kechengyuyue','教练订单量'))" size="mini" type="primary" @click="chartClick3()">
				教练订单量
			</button>
		</view>
		<view style="width: 100%;">
			<view v-if="chartType1" style="width: 100%;text-align: center;line-height: 2;font-size: 12px;color: #000">
				教练空闲时段
			</view>
			<qiun-data-charts
				v-if="chartType1"
				style="width: 100%;height:"
				type="column"
				:opts="opts1"
				:chartData="chartData1">
			</qiun-data-charts>
			<view v-if="chartType2" style="width: 100%;text-align: center;line-height: 2;font-size: 12px;color: #000">
				教练课程收益
			</view>
			<qiun-data-charts
				v-if="chartType2"
				style="width: 100%;height:"
				type="line"
				:opts="opts2"
				:chartData="chartData2">
			</qiun-data-charts>
			<view v-if="chartType3" style="width: 100%;text-align: center;line-height: 2;font-size: 12px;color: #000">
				教练订单量
			</view>
			<qiun-data-charts
				v-if="chartType3"
				style="width: 100%;height:"
				type="bar"
				:opts="opts3"
				:chartData="chartData3">
			</qiun-data-charts>
		</view>
	</view>
</view>
</template>

<script>
	import wPicker from "@/components/w-picker/w-picker.vue";
	import xiaEditor from '@/components/xia-editor/xia-editor';
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	import qiunDataCharts from '@/components/qiun-data-charts/components/qiun-data-charts/qiun-data-charts.vue';
	export default {
		data() {
			return {
				cross:'',
				ruleForm: {
				yuyuebianhao: this.getUUID(),
				kechengbianhao: '',
				jiaoliangonghao: '',
				jiaolianxingming: '',
				kechengmingcheng: '',
				kechengleixing: '',
				fengmian: '',
				shangkeshiduan: '',
				shiyongrenqun: '',
				kechengjiage: '',
				jifenyue: '',
				shengyuminge: Number('1') ,
				zongfeiyong: '',
				appointmentdate: '',
				timeperiod: '',
				yuyuebeizhu: '',
				yonghuzhanghao: '',
				yonghuxingming: '',
				shoujihao: '',
				huiyuandengji: '',
				shhf: '',
				ispay: '',
				},
				timeperiodOptions: [],
				timeperiodIndex: 0,
				// 登录用户信息
				user: {},
				ro:{
				   yuyuebianhao : false,
				   kechengbianhao : false,
				   jiaoliangonghao : false,
				   jiaolianxingming : false,
				   kechengmingcheng : false,
				   kechengleixing : false,
				   fengmian : false,
				   shangkeshiduan : false,
				   shiyongrenqun : false,
				   kechengjiage : false,
				   jifenyue : false,
				   shengyuminge : false,
				   zongfeiyong : false,
				   appointmentdate : false,
				   timeperiod : false,
				   yuyuebeizhu : false,
				   yonghuzhanghao : false,
				   yonghuxingming : false,
				   shoujihao : false,
				   huiyuandengji : false,
				   sfsh : false,
				   shhf : false,
				   ispay : false,
				},
				virtualPay: false,
				showType: 1,
				userid: '',
				chartData1: {},
				opts1: {},
				chartType1: false,
				chartData2: {},
				opts2: {},
				chartType2: false,
				chartData3: {},
				opts3: {},
				chartType3: false,
			}
		},
		components: {
			wPicker,
			xiaEditor,
			multipleSelect,
			qiunDataCharts,
		},
		computed: {
			zongfeiyong : {
				get: function () {
					let c = this.ruleForm
					let a = c.kechengjiage*c.shengyuminge
					this.ruleForm.zongfeiyong = a?Number(Number(a).toFixed(2)):0
					return a?Number(Number(a).toFixed(2)):0
				}
				
			},
			baseUrl() {
				return this.$base.url;
			},
			sessionForm() {
				return uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
			},



		},
		async onLoad(options) {
			if(options.showType) {
				this.showType = 2
				if(options.userid&&options.userid!='') {
					this.userid = options.userid
				}
				return false
			}else {
				this.showType = 1
			}
			if(options.virtualPay){
				this.virtualPay = true
			}
			let table = uni.getStorageSync("nowTable");
			// 获取用户信息
			let res = await this.$api.session(table);
			this.user = res.data;
			
			// ss读取
			this.ruleForm.yonghuzhanghao = this.user.yonghuzhanghao
			this.ro.yonghuzhanghao = true;
			this.ruleForm.yonghuxingming = this.user.yonghuxingming
			this.ro.yonghuxingming = true;
			this.ruleForm.shoujihao = this.user.shoujihao
			this.ro.shoujihao = true;
			this.ruleForm.huiyuandengji = this.user.huiyuandengji
			this.ro.huiyuandengji = true;

			// 跨表
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
					if(o=='yuyuebianhao'){
						this.ruleForm.yuyuebianhao = obj[o];
						this.ro.yuyuebianhao = true;
						continue;
					}
					if(o=='kechengbianhao'){
						this.ruleForm.kechengbianhao = obj[o];
						this.ro.kechengbianhao = true;
						continue;
					}
					if(o=='jiaoliangonghao'){
						this.ruleForm.jiaoliangonghao = obj[o];
						this.ro.jiaoliangonghao = true;
						continue;
					}
					if(o=='jiaolianxingming'){
						this.ruleForm.jiaolianxingming = obj[o];
						this.ro.jiaolianxingming = true;
						continue;
					}
					if(o=='kechengmingcheng'){
						this.ruleForm.kechengmingcheng = obj[o];
						this.ro.kechengmingcheng = true;
						continue;
					}
					if(o=='kechengleixing'){
						this.ruleForm.kechengleixing = obj[o];
						this.ro.kechengleixing = true;
						continue;
					}
					if(o=='fengmian'){
						this.ruleForm.fengmian = obj[o].split(",")[0];
						this.ro.fengmian = true;
						continue;
					}
					if(o=='shangkeshiduan'){
						this.ruleForm.shangkeshiduan = obj[o];
						this.ro.shangkeshiduan = true;
						continue;
					}
					if(o=='shiyongrenqun'){
						this.ruleForm.shiyongrenqun = obj[o];
						this.ro.shiyongrenqun = true;
						continue;
					}
					if(o=='kechengjiage'){
						this.ruleForm.kechengjiage = obj[o];
						this.ro.kechengjiage = true;
						continue;
					}
					if(o=='jifenyue'){
						this.ruleForm.jifenyue = obj[o];
						this.ro.jifenyue = true;
						continue;
					}
					if(o=='shengyuminge'){
						this.ruleForm.shengyuminge = obj[o];
						this.ro.shengyuminge = true;
						continue;
					}
					if(o=='zongfeiyong'){
						this.ruleForm.zongfeiyong = obj[o];
						this.ro.zongfeiyong = true;
						continue;
					}
					if(o=='appointmentdate'){
						this.ruleForm.appointmentdate = obj[o];
						this.ro.appointmentdate = true;
						continue;
					}
					if(o=='timeperiod'){
						this.ruleForm.timeperiod = obj[o];
						for(let x in this.timeperiodOptions) {
							if(this.timeperiodOptions[x] == this.ruleForm.timeperiod) {
								this.timeperiodIndex = Number(x)
							}
						}
						this.ro.timeperiod = true;
						continue;
					}
					if(o=='yuyuebeizhu'){
						this.ruleForm.yuyuebeizhu = obj[o];
						this.ro.yuyuebeizhu = true;
						continue;
					}
					if(o=='yonghuzhanghao'){
						this.ruleForm.yonghuzhanghao = obj[o];
						this.ro.yonghuzhanghao = true;
						continue;
					}
					if(o=='yonghuxingming'){
						this.ruleForm.yonghuxingming = obj[o];
						this.ro.yonghuxingming = true;
						continue;
					}
					if(o=='shoujihao'){
						this.ruleForm.shoujihao = obj[o];
						this.ro.shoujihao = true;
						continue;
					}
					if(o=='huiyuandengji'){
						this.ruleForm.huiyuandengji = obj[o];
						this.ro.huiyuandengji = true;
						continue;
					}
				}
				this.ruleForm.shengyuminge = 0
				this.ro.shengyuminge = false
				this.ruleForm.shengyuminge=Number('1') ;
			}

			// 自定义下拉框值
			this.timeperiodOptions = "08:00-10:00,10:00-12:00,15:00-17:00,18:00-20:00".split(',')
			this.timeperiodOptions.unshift("请选择时间段");
			if(this.ruleForm.timeperiod) {
				for(let x in this.timeperiodOptions) {
					if(this.timeperiodOptions[x] == this.ruleForm.timeperiod) {
						this.timeperiodIndex = Number(x)
					}
				}
			}

			// 如果有登录，获取登录后保存的userid
			this.ruleForm.userid = uni.getStorageSync("appUserid")
			if (options.refid) {
				// 如果上一级页面传递了refid，获取改refid数据信息
				this.ruleForm.refid = Number(options.refid);
				this.ruleForm.nickname = uni.getStorageSync("nickname");
			}
			// 如果是更新操作
			if (options.id) {
				this.ruleForm.id = options.id;
				// 获取信息
				res = await this.$api.info(`kechengyuyue`, this.ruleForm.id);
				if(res.data.timeperiod) {
					for(let x in this.timeperiodOptions) {
						if(this.timeperiodOptions[x] == res.data.timeperiod) {
							this.timeperiodIndex = Number(x)
						}
					}
				}
				this.ruleForm = res.data;
			}
			this.$forceUpdate()
			if (uni.getStorageSync('raffleType') && uni.getStorageSync('raffleType') != null) {
				uni.removeStorageSync('raffleType')
				setTimeout(() => {
					this.onSubmitTap(null)
				}, 300)
			}
		},
		methods: {
			numberChange(e,name) {
				this.ruleForm[name] = Number(e.detail.value)
			},

			// 多级联动参数

			appointmentdateChange(e) {
				this.ruleForm.appointmentdate = e.target.value;
				this.$forceUpdate();
			},

			// 日长控件选择日期时间
			appointmentdateConfirm(val) {
				this.ruleForm.appointmentdate = val.result;
				this.$forceUpdate();
			},

			// 下拉变化
			timeperiodChange(e) {
				this.timeperiodIndex = e.target.value
				this.ruleForm.timeperiod = this.timeperiodOptions[this.timeperiodIndex]
			},

			fengmianTap() {
				if(this.ro.fengmian){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.fengmian = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			getUUID () {
				return new Date().getTime();
			},
			async onSubmitTap(subMitType=null) {
				let that = this
				if(!this.ruleForm.id) {
					this.ruleForm.ispay = '未支付'
				}
				if(this.ruleForm.zongfeiyong==0){
					this.$utils.msg('总费用不能为空')
					return false
				}
				if(this.ruleForm.yuyuebianhao){
					this.ruleForm.yuyuebianhao = String(this.ruleForm.yuyuebianhao)
				}
				//跨表计算判断
				var obj;
				obj = uni.getStorageSync('crossObj');
				var table = uni.getStorageSync('crossTable');
				if((parseFloat(obj.shengyuminge)<parseFloat(this.ruleForm.shengyuminge))){
					this.$utils.msg("报名人数不足");
					return
				}
				if(this.ruleForm.shengyuminge<=0){
					this.$utils.msg("报名人数不能为0");
					return
				}
				if((!this.ruleForm.kechengmingcheng)){
					this.$utils.msg(`课程名称不能为空`);
					return
				}
				if((!this.ruleForm.kechengleixing)){
					this.$utils.msg(`课程类型不能为空`);
					return
				}
				if(this.ruleForm.kechengjiage&&(!this.$validate.isNumber(this.ruleForm.kechengjiage))){
					this.$utils.msg(`课程价格应输入数字`);
					return
				}
				if(this.ruleForm.jifenyue&&(!this.$validate.isNumber(this.ruleForm.jifenyue))){
					this.$utils.msg(`可获积分应输入数字`);
					return
				}
				if(this.ruleForm.shengyuminge&&(!this.$validate.isIntNumer(this.ruleForm.shengyuminge))){
					this.$utils.msg(`报名人数应输入整数`);
					return
				}
				if(this.ruleForm.zongfeiyong&&(!this.$validate.isNumber(this.ruleForm.zongfeiyong))){
					this.$utils.msg(`总费用应输入数字`);
					return
				}
				// 冲突判定
				let type = 0
				let otj = await this.$api.list('kechengyuyue', {
					kechengmingcheng: this.ruleForm.kechengmingcheng,
					appointmentdatestart: this.ruleForm.appointmentdate,
					appointmentdateend: this.ruleForm.appointmentdate,
					timeperiod: this.ruleForm.timeperiod,
					sfsh: '是',
				})
				if(otj.data.list.length) {
					var obj = uni.getStorageSync('crossObj');
					if(obj.reduciblenum) {
						if(otj.data.list.length>=obj.reduciblenum) {
							type = 2
						}
					}else {
						type = 1
					}
				}
				if(type==1) {
					that.$utils.msg(`该时间已被预约`);
					return false
				}else if(type==2) {
					that.$utils.msg(`该时间可预约次数已达上限`);
					return false
				}
				//更新跨表属性
				var crossuserid;
				var crossrefid;
				var crossoptnum;
				if(this.cross){
					var statusColumnName = uni.getStorageSync('statusColumnName');
					var statusColumnValue = uni.getStorageSync('statusColumnValue');
					if(statusColumnName!='') {
						if(!obj) {
							obj = uni.getStorageSync('crossObj');
						}
						if(!statusColumnName.startsWith("[")) {
							for (var o in obj){
								if(o==statusColumnName){
									obj[o] = statusColumnValue;
								}
							}
							var table = uni.getStorageSync('crossTable');
							await this.$api.update(`${table}`, obj);
						} else {
								crossuserid=Number(uni.getStorageSync('appUserid'));
								crossrefid=obj['id'];
								crossoptnum=uni.getStorageSync('statusColumnName');
								crossoptnum=crossoptnum.replace(/\[/,"").replace(/\]/,"");
						}
					}
					if(crossrefid && crossuserid) {
						this.ruleForm.crossuserid=crossuserid;
						this.ruleForm.crossrefid=crossrefid;
						let params = {
							page: 1,
							limit:10,
							crossuserid:crossuserid,
							crossrefid:crossrefid,
						}
						let res = await this.$api.list(`kechengyuyue`, params);
						if (res.data.total >= crossoptnum) {
							this.$utils.msg(uni.getStorageSync('tips'));
							uni.removeStorageSync('crossCleanType');
							return false;
						}
					}
					//跨表计算
					if(!obj) {
						obj = uni.getStorageSync('crossObj');
					}
					var table = uni.getStorageSync('crossTable');
					obj.shengyuminge = parseFloat(obj.shengyuminge) - parseFloat(this.ruleForm.shengyuminge)
					await this.$api.update(`${table}`, obj);
				}
				let oet = {}
				if(this.ruleForm.id){
					await this.$api.update(`kechengyuyue`, this.ruleForm);
				}else{
					oet = await this.$api.add(`kechengyuyue`, this.ruleForm);
					 if(this.user.jifenyue>=0) {
						 this.user.jifenyue = parseFloat(this.user.jifenyue) + parseFloat(this.ruleForm.jifenyue)
						 await this.$api.update(uni.getStorageSync("nowTable"), this.user);
					 }
				}
				if(this.cross){
					uni.setStorageSync('crossCleanType',true);
				}
				that.$utils.msgBack('提交成功');
			},
			optionsChange(e) {
				this.index = e.target.value
			},
			bindDateChange(e) {
				this.date = e.target.value
			},
			getDate(type) {
				const date = new Date();
				let year = date.getFullYear();
				let month = date.getMonth() + 1;
				let day = date.getDate();
				if (type === 'start') {
					year = year - 60;
				} else if (type === 'end') {
					year = year + 2;
				}
				month = month > 9 ? month : '0' + month;;
				day = day > 9 ? day : '0' + day;
				return `${year}-${month}-${day}`;
			},
			toggleTab(str) {
				if(this.ro[str]){
					return false
				}
				this.$refs[str].show();
			},
			async chartClick1() {
				let params = {}
				let res = await this.$api.getPublic('kechengyuyue/group/timeperiod', params)
				res = res.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
					xAxis.push(res[i]['timeperiod']);
					yAxis.push(parseFloat((res[i].total)));
					pArray.push({
						value: parseFloat((res[i].total)),
						name: res[i]['timeperiod']
					})
				}
				this.opts1 = {
					color: ["#1890FF","#91CB74","#FAC858","#EE6666","#73C0DE","#3CA272","#FC8452","#9A60B4","#ea7ccc"],
					padding: [15,15,10,5],
					enableScroll: false,
					xAxis: {
						disableGrid: true,
						rotateLabel: true,
						rotateAngle: 30
					},
					legend: {
						show: false
					},
					yAxis: {},
					extra: {
						column: {
							type: "group",
							width: 30,
							activeBgColor: "#000000",
							activeBgOpacity: 0.08
						}
					}
				}
				this.chartData1 = {
					categories: xAxis,
					series: [
						{
							data: yAxis,
							name: ''
						}
					]
				};
				this.chartType1 = true
			},
			async chartClick2() {
				let params = {}
				let res = await this.$api.getPublic('kechengyuyue/value/kechengmingcheng/zongfeiyong', params)
				res = res.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
					xAxis.push(res[i]['kechengmingcheng']);
					yAxis.push(parseFloat((res[i].total)));
					pArray.push({
						value: parseFloat((res[i].total)),
						name: res[i]['kechengmingcheng']
					})
				}
				this.opts2 = {
					color: ["#1890FF","#91CB74","#FAC858","#EE6666","#73C0DE","#3CA272","#FC8452","#9A60B4","#ea7ccc"],
					padding: [15,10,0,15],
					enableScroll: false,
					legend: {
						show: false
					},
					xAxis: {
						disableGrid: true
					},
					yAxis: {
						gridType: "dash",
						dashLength: 2,
						showTitle: false
					},
					extra: {
						line: {
							type: "curve",
							width: 2,
							activeType: "hollow"
						}
					}
				}
				this.chartData2 = {
					categories: xAxis,
					series: [
						{
							data: yAxis,
							name: ''
						}
					]
				};
				this.chartType2 = true
			},
			async chartClick3() {
				let params = {}
				let res = await this.$api.getPublic('kechengyuyue/group/jiaolianxingming', params)
				res = res.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
					xAxis.push(res[i]['jiaolianxingming']);
					yAxis.push(parseFloat((res[i].total)));
					pArray.push({
						value: parseFloat((res[i].total)),
						name: res[i]['jiaolianxingming']
					})
				}
				this.opts3 = {
					color: ["#1890FF","#91CB74","#FAC858","#EE6666","#73C0DE","#3CA272","#FC8452","#9A60B4","#ea7ccc"],
					padding: [15,30,0,5],
					enableScroll: false,
					xAxis: {
						boundaryGap: "justify",
						disableGrid: false,
						min: 0,
						axisLine: false,
						max: 40
					},
					legend: {
						show: false
					},
					yAxis: {},
					extra: {
						bar: {
							type: "group",
							width: 30,
							meterBorde: 1,
							meterFillColor: "#FFFFFF",
							activeBgColor: "#000000",
							activeBgOpacity: 0.08,
							linearType: "custom",
							barBorderCircle: true,
							seriesGap: 2,
							categoryGap: 2
						}
					}
				}
				this.chartData3 = {
					categories: xAxis,
					series: [
						{
							data: yAxis,
							name: ''
						}
					]
				};
				this.chartType3 = true
			},
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
</style>
