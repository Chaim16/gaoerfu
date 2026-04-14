  

<template>
<view class="content">
	<view :style='{"minHeight":"100%","width":"100%","padding":"60rpx 40rpx 60rpx 40rpx","background":"#FEF9F3","height":"auto"}' v-if="showType==1">
		<form :style='{"width":"100%","position":"relative","background":"none","height":"auto"}' class="app-update-pv">
























			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">用户账号</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuzhanghao" v-model="ruleForm.yonghuzhanghao" placeholder="用户账号"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">密码</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.mima" v-model="ruleForm.mima" placeholder="密码"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">用户姓名</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuxingming" v-model="ruleForm.yonghuxingming" placeholder="用户姓名"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class=" select">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">性别</view>
				<picker :disabled="ro.xingbie" :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' @change="xingbieChange" :value="xingbieIndex" :range="xingbieOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#27357C"}' class="uni-input">{{ruleForm.xingbie?ruleForm.xingbie:"请选择性别"}}</view>
				</picker>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">身份证</view>
				<input @input="idcardChange" :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.idcard" v-model="ruleForm.idcard" placeholder="身份证"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">年龄</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.age||true" v-model="ruleForm.age" placeholder="年龄" type="number"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">手机号</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.shoujihao" v-model="ruleForm.shoujihao" placeholder="手机号"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class=" select">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">会员等级</view>
				<picker :disabled="ro.huiyuandengji" :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' @change="huiyuandengjiChange" :value="huiyuandengjiIndex" :range="huiyuandengjiOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#27357C"}' class="uni-input">{{ruleForm.huiyuandengji?ruleForm.huiyuandengji:"请选择会员等级"}}</view>
				</picker>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">积分余额</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.jifenyue" v-model="ruleForm.jifenyue" placeholder="积分余额" type="digit" @input="(e)=>numberChange(e,'jifenyue')"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="" @tap="touxiangTap">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">头像</view>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.touxiang" :src="baseUrl+ruleForm.touxiang.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
            
			
			<view :style='{"padding":"0","margin":"20rpx 0 0 0","flexDirection":"column","display":"flex","width":"100%","justifyContent":"center","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0px","boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 40rpx 0","color":"#fff","borderRadius":"60rpx","background":"#007FCA","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}' @tap="onSubmitTap(null)" class="bg-red">提交</button>
			</view>
		</form>
	</view>
	<view v-else-if="showType==2">
		<view style="width: 100%;display: flex;flex-wrap: wrap;padding: 10px;">
			<button style="margin: 0 10px 0 0" v-if="(userid&&isAuth('yonghu','会员占比'))||(!userid&&isAuthFront('yonghu','会员占比'))" size="mini" type="primary" @click="chartClick1()">
				会员占比
			</button>
		</view>
		<view style="width: 100%;">
			<view v-if="chartType1" style="width: 100%;text-align: center;line-height: 2;font-size: 12px;color: #000">
				会员占比
			</view>
			<qiun-data-charts
				v-if="chartType1"
				style="width: 100%;height:"
				type="pie"
				:opts="opts1"
				:chartData="chartData1">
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
				yonghuzhanghao: '',
				mima: '',
				yonghuxingming: '',
				xingbie: '',
				idcard: '',
				age: '',
				shoujihao: '',
				huiyuandengji: '普通用户' ,
				jifenyue: Number('0') ,
				touxiang: '',
				shhf: '',
				},
				xingbieOptions: [],
				xingbieIndex: 0,
				huiyuandengjiOptions: [],
				huiyuandengjiIndex: 0,
				// 登录用户信息
				user: {},
				ro:{
				   yonghuzhanghao : false,
				   mima : false,
				   yonghuxingming : false,
				   xingbie : false,
				   idcard : false,
				   age : false,
				   shoujihao : false,
				   huiyuandengji : false,
				   jifenyue : false,
				   touxiang : false,
				   sfsh : false,
				   shhf : false,
				},
				virtualPay: false,
				showType: 1,
				userid: '',
				chartData1: {},
				opts1: {},
				chartType1: false,
			}
		},
		components: {
			wPicker,
			xiaEditor,
			multipleSelect,
			qiunDataCharts,
		},
		computed: {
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

			this.ro.huiyuandengji = true;
			this.ro.jifenyue = true;
			// 跨表
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
					if(o=='yonghuzhanghao'){
						this.ruleForm.yonghuzhanghao = obj[o];
						this.ro.yonghuzhanghao = true;
						continue;
					}
					if(o=='mima'){
						this.ruleForm.mima = obj[o];
						this.ro.mima = true;
						continue;
					}
					if(o=='yonghuxingming'){
						this.ruleForm.yonghuxingming = obj[o];
						this.ro.yonghuxingming = true;
						continue;
					}
					if(o=='xingbie'){
						this.ruleForm.xingbie = obj[o];
						for(let x in this.xingbieOptions) {
							if(this.xingbieOptions[x] == this.ruleForm.xingbie) {
								this.xingbieIndex = Number(x)
							}
						}
						this.ro.xingbie = true;
						continue;
					}
					if(o=='idcard'){
						this.ruleForm.idcard = obj[o];
						this.ro.idcard = true;
						continue;
					}
					if(o=='age'){
						this.ruleForm.age = obj[o];
						this.ro.age = true;
						continue;
					}
					if(o=='shoujihao'){
						this.ruleForm.shoujihao = obj[o];
						this.ro.shoujihao = true;
						continue;
					}
					if(o=='huiyuandengji'){
						this.ruleForm.huiyuandengji = obj[o];
						for(let x in this.huiyuandengjiOptions) {
							if(this.huiyuandengjiOptions[x] == this.ruleForm.huiyuandengji) {
								this.huiyuandengjiIndex = Number(x)
							}
						}
						this.ro.huiyuandengji = true;
						continue;
					}
					if(o=='jifenyue'){
						this.ruleForm.jifenyue = obj[o];
						this.ro.jifenyue = true;
						continue;
					}
					if(o=='touxiang'){
						this.ruleForm.touxiang = obj[o].split(",")[0];
						this.ro.touxiang = true;
						continue;
					}
				}
			}

			// 自定义下拉框值
			this.xingbieOptions = "男,女".split(',')
			this.xingbieOptions.unshift("请选择性别");
			if(this.ruleForm.xingbie) {
				for(let x in this.xingbieOptions) {
					if(this.xingbieOptions[x] == this.ruleForm.xingbie) {
						this.xingbieIndex = Number(x)
					}
				}
			}
			// 自定义下拉框值
			this.huiyuandengjiOptions = "青铜会员,白银会员,黄金会员,钻石会员,星耀会员".split(',')
			this.huiyuandengjiOptions.unshift("请选择会员等级");
			if(this.ruleForm.huiyuandengji) {
				for(let x in this.huiyuandengjiOptions) {
					if(this.huiyuandengjiOptions[x] == this.ruleForm.huiyuandengji) {
						this.huiyuandengjiIndex = Number(x)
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
				res = await this.$api.info(`yonghu`, this.ruleForm.id);
				if(res.data.xingbie) {
					for(let x in this.xingbieOptions) {
						if(this.xingbieOptions[x] == res.data.xingbie) {
							this.xingbieIndex = Number(x)
						}
					}
				}
				if(res.data.huiyuandengji) {
					for(let x in this.huiyuandengjiOptions) {
						if(this.huiyuandengjiOptions[x] == res.data.huiyuandengji) {
							this.huiyuandengjiIndex = Number(x)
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



			// 下拉变化
			xingbieChange(e) {
				this.xingbieIndex = e.target.value
				this.ruleForm.xingbie = this.xingbieOptions[this.xingbieIndex]
			},
			// 下拉变化
			huiyuandengjiChange(e) {
				this.huiyuandengjiIndex = e.target.value
				this.ruleForm.huiyuandengji = this.huiyuandengjiOptions[this.huiyuandengjiIndex]
			},

			touxiangTap() {
				if(this.ro.touxiang){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			getUUID () {
				return new Date().getTime();
			},
			async onSubmitTap(subMitType=null) {
				let that = this
				//跨表计算判断
				var obj;
				if((!this.ruleForm.yonghuzhanghao)){
					this.$utils.msg(`用户账号不能为空`);
					return
				}
				if((!this.ruleForm.mima)){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if((!this.ruleForm.yonghuxingming)){
					this.$utils.msg(`用户姓名不能为空`);
					return
				}
				if(this.ruleForm.idcard&&(!this.$validate.checkIdCard(this.ruleForm.idcard))){
					this.$utils.msg(`身份证应输入身份证格式`);
					return
				}
				if(this.ruleForm.age&&(!this.$validate.isIntNumer(this.ruleForm.age))){
					this.$utils.msg(`年龄应输入整数`);
					return
				}
				if(this.ruleForm.jifenyue&&(!this.$validate.isNumber(this.ruleForm.jifenyue))){
					this.$utils.msg(`积分余额应输入数字`);
					return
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
						let res = await this.$api.list(`yonghu`, params);
						if (res.data.total >= crossoptnum) {
							this.$utils.msg(uni.getStorageSync('tips'));
							uni.removeStorageSync('crossCleanType');
							return false;
						}
					}
					//跨表计算
				}
				let oet = {}
				if(this.ruleForm.id){
					await this.$api.update(`yonghu`, this.ruleForm);
				}else{
					oet = await this.$api.add(`yonghu`, this.ruleForm);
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
			idcardChange(e) {
				var idcard = e.detail.value
				if(this.$validate.checkIdCard(idcard)) {
					this.ruleForm.age = this.$utils.getAge(idcard)
				}else {
					this.ruleForm.age = ''
				}
				this.$forceUpdate()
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
				let res = await this.$api.getPublic('yonghu/group/huiyuandengji', params)
				res = res.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
					xAxis.push(res[i]['huiyuandengji']);
					yAxis.push(parseFloat((res[i].total)));
					pArray.push({
						value: parseFloat((res[i].total)),
						name: res[i]['huiyuandengji']
					})
				}
				this.opts1 = {
					color: ["#1890FF","#91CB74","#FAC858","#EE6666","#73C0DE","#3CA272","#FC8452","#9A60B4","#ea7ccc"],
					padding: [5,5,5,5],
					enableScroll: false,
					extra: {
						pie: {
							activeOpacity: 0.5,
							activeRadius: 10,
							offsetAngle: 0,
							labelWidth: 15,
							border: false,
							borderWidth: 3,
							borderColor: "#FFFFFF"
						}
					}
				}
				this.chartData1 = {
					series: [
						{
							data: pArray
						}
					]
				};
				this.chartType1 = true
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
