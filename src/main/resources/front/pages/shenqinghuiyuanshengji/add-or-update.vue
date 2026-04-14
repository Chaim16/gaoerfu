  

<template>
<view class="content">
	<view :style='{"minHeight":"100%","width":"100%","padding":"60rpx 40rpx 60rpx 40rpx","background":"#FEF9F3","height":"auto"}' v-if="showType==1">
		<form :style='{"width":"100%","position":"relative","background":"none","height":"auto"}' class="app-update-pv">


















			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class=" select">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">申请等级</view>
				<picker :disabled="ro.shenqingdengji" :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' @change="shenqingdengjiChange" :value="shenqingdengjiIndex" :range="shenqingdengjiOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#27357C"}' class="uni-input">{{ruleForm.shenqingdengji?ruleForm.shenqingdengji:"请选择申请等级"}}</view>
				</picker>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="" @tap="fengmianTap">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">封面</view>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.fengmian" :src="baseUrl+ruleForm.fengmian.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="" @tap="shenqingcailiaoTap">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">申请材料</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-if="ruleForm.shenqingcailiao"  v-model="baseUrl+ruleForm.shenqingcailiao" placeholder="申请材料"></input>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">申请时间</view>
				<input :disabled="ro.shenqingshijian" :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-model="ruleForm.shenqingshijian" placeholder="申请时间" @tap="toggleTab('shenqingshijian')"></input>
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
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">用户会员等级</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuhuiyuandengji" v-model="ruleForm.yonghuhuiyuandengji" placeholder="用户会员等级"  type="text"></input>
			</view>
         
			
			<view :style='{"padding":"0","margin":"20rpx 0 0 0","flexDirection":"column","display":"flex","width":"100%","justifyContent":"center","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0px","boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 40rpx 0","color":"#fff","borderRadius":"60rpx","background":"#007FCA","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}' @tap="onSubmitTap(null)" class="bg-red">提交</button>
			</view>
		</form>
		<w-picker  mode="dateTime" step="1" :current="false" :hasSecond="false" @confirm="shenqingshijianConfirm" ref="shenqingshijian" themeColor="#333333"></w-picker>
	</view>
</view>
</template>

<script>
	import wPicker from "@/components/w-picker/w-picker.vue";
	import xiaEditor from '@/components/xia-editor/xia-editor';
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				cross:'',
				ruleForm: {
				shenqingdengji: '',
				fengmian: '',
				shenqingcailiao: '',
				shenqingshijian: '',
				yonghuzhanghao: '',
				yonghuxingming: '',
				yonghuhuiyuandengji: '',
				shhf: '',
				},
				shenqingdengjiOptions: [],
				shenqingdengjiIndex: 0,
				// 登录用户信息
				user: {},
				ro:{
				   shenqingdengji : false,
				   fengmian : false,
				   shenqingcailiao : false,
				   shenqingshijian : false,
				   yonghuzhanghao : false,
				   yonghuxingming : false,
				   yonghuhuiyuandengji : false,
				   sfsh : false,
				   shhf : false,
				},
				virtualPay: false,
				showType: 1,
			}
		},
		components: {
			wPicker,
			xiaEditor,
			multipleSelect,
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
			if(options.virtualPay){
				this.virtualPay = true
			}
			this.ruleForm.shenqingshijian =  this.$utils.getCurDateTime();
			let table = uni.getStorageSync("nowTable");
			// 获取用户信息
			let res = await this.$api.session(table);
			this.user = res.data;
			
			// ss读取
			this.ruleForm.yonghuzhanghao = this.user.yonghuzhanghao
			this.ro.yonghuzhanghao = true;
			this.ruleForm.yonghuxingming = this.user.yonghuxingming
			this.ro.yonghuxingming = true;
			this.ruleForm.yonghuhuiyuandengji = this.user.huiyuandengji
			this.ro.yonghuhuiyuandengji = true;

			// 跨表
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
					if(o=='shenqingdengji'){
						this.ruleForm.shenqingdengji = obj[o];
						for(let x in this.shenqingdengjiOptions) {
							if(this.shenqingdengjiOptions[x] == this.ruleForm.shenqingdengji) {
								this.shenqingdengjiIndex = Number(x)
							}
						}
						this.ro.shenqingdengji = true;
						continue;
					}
					if(o=='fengmian'){
						this.ruleForm.fengmian = obj[o].split(",")[0];
						this.ro.fengmian = true;
						continue;
					}
					if(o=='shenqingcailiao'){
						this.ruleForm.shenqingcailiao = obj[o];
						this.ro.shenqingcailiao = true;
						continue;
					}
					if(o=='shenqingshijian'){
						this.ruleForm.shenqingshijian = obj[o];
						this.ro.shenqingshijian = true;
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
					if(o=='yonghuhuiyuandengji'){
						this.ruleForm.yonghuhuiyuandengji = obj[o];
						this.ro.yonghuhuiyuandengji = true;
						continue;
					}
				}
			}

			// 自定义下拉框值
			this.shenqingdengjiOptions = "青铜会员,白银会员,黄金会员,钻石会员,星耀会员".split(',')
			this.shenqingdengjiOptions.unshift("请选择申请等级");
			if(this.ruleForm.shenqingdengji) {
				for(let x in this.shenqingdengjiOptions) {
					if(this.shenqingdengjiOptions[x] == this.ruleForm.shenqingdengji) {
						this.shenqingdengjiIndex = Number(x)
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
				res = await this.$api.info(`shenqinghuiyuanshengji`, this.ruleForm.id);
				if(res.data.shenqingdengji) {
					for(let x in this.shenqingdengjiOptions) {
						if(this.shenqingdengjiOptions[x] == res.data.shenqingdengji) {
							this.shenqingdengjiIndex = Number(x)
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


			// 日长控件选择日期时间
			shenqingshijianConfirm(val) {
				this.ruleForm.shenqingshijian = val.result;
				this.$forceUpdate();
			},

			// 下拉变化
			shenqingdengjiChange(e) {
				this.shenqingdengjiIndex = e.target.value
				this.ruleForm.shenqingdengji = this.shenqingdengjiOptions[this.shenqingdengjiIndex]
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
			shenqingcailiaoTap() {
				if(this.ro.shenqingcailiao){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.shenqingcailiao = 'upload/' + res.file;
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
							var notUpdateColumn = 'huiyuandengji'.split(',')
							if(changeInList(statusColumnName,notUpdateColumn)) {
								for (var o in obj){
									if(o==statusColumnName){
										obj[o] = statusColumnValue;
									}
								}
								var table = uni.getStorageSync('crossTable');
								await this.$api.update(`${table}`, obj);
							}
							function changeInList(name,arr){
								for(let x in arr) {
									if(arr[x] == name) {
										return false
									}
								}
								return true
							}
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
						let res = await this.$api.list(`shenqinghuiyuanshengji`, params);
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
					await this.$api.update(`shenqinghuiyuanshengji`, this.ruleForm);
				}else{
					oet = await this.$api.add(`shenqinghuiyuanshengji`, this.ruleForm);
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
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
</style>
