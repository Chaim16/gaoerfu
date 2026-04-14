  

<template>
<view class="content">
	<view :style='{"minHeight":"100%","width":"100%","padding":"60rpx 40rpx 60rpx 40rpx","background":"#FEF9F3","height":"auto"}' v-if="showType==1">
		<form :style='{"width":"100%","position":"relative","background":"none","height":"auto"}' class="app-update-pv">




























			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">报名编号</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.baomingbianhao" v-model="ruleForm.baomingbianhao" placeholder="报名编号"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">赛事名称</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.saishimingcheng" v-model="ruleForm.saishimingcheng" placeholder="赛事名称"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="" @tap="saishifengmianTap">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">赛事封面</view>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.saishifengmian" :src="baseUrl+ruleForm.saishifengmian.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">赛事时间</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.saishishijian" v-model="ruleForm.saishishijian" placeholder="赛事时间"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">赛事地点</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.saishididian" v-model="ruleForm.saishididian" placeholder="赛事地点"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">报名时间</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.baomingshijian" v-model="ruleForm.baomingshijian" placeholder="报名时间"  type="text"></input>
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
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">发布时间</view>
				<input :disabled="ro.fabushijian" :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-model="ruleForm.fabushijian" placeholder="发布时间" @tap="toggleTab('fabushijian')"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="" @tap="cansaimingdanTap">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">参赛名单</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-if="ruleForm.cansaimingdan"  v-model="baseUrl+ruleForm.cansaimingdan" placeholder="参赛名单"></input>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">参赛备注</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.cansaibeizhu" v-model="ruleForm.cansaibeizhu" placeholder="参赛备注"  type="text"></input>
			</view>
              
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">注意事项</view>
				<textarea :style='{"border":"0","padding":"20rpx 24rpx 0 24rpx","margin":"0px","color":"#333","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","height":"240rpx"}' v-model="ruleForm.zhuyishixiang" placeholder="注意事项" :maxlength="-1" :disabled="ro.zhuyishixiang"></textarea>
			</view>
			
			<view :style='{"padding":"0","margin":"20rpx 0 0 0","flexDirection":"column","display":"flex","width":"100%","justifyContent":"center","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0px","boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 40rpx 0","color":"#fff","borderRadius":"60rpx","background":"#007FCA","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}' @tap="onSubmitTap(null)" class="bg-red">提交</button>
			</view>
		</form>
		<w-picker  mode="dateTime" step="1" :current="false" :hasSecond="false" @confirm="fabushijianConfirm" ref="fabushijian" themeColor="#333333"></w-picker>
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
				baomingbianhao: '',
				saishimingcheng: '',
				saishifengmian: '',
				saishishijian: '',
				saishididian: '',
				baomingshijian: '',
				yonghuzhanghao: '',
				yonghuxingming: '',
				shoujihao: '',
				huiyuandengji: '',
				fabushijian: '',
				cansaimingdan: '',
				cansaibeizhu: '',
				zhuyishixiang: '',
				},
				// 登录用户信息
				user: {},
				ro:{
				   baomingbianhao : false,
				   saishimingcheng : false,
				   saishifengmian : false,
				   saishishijian : false,
				   saishididian : false,
				   baomingshijian : false,
				   yonghuzhanghao : false,
				   yonghuxingming : false,
				   shoujihao : false,
				   huiyuandengji : false,
				   fabushijian : false,
				   cansaimingdan : false,
				   cansaibeizhu : false,
				   zhuyishixiang : false,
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
			this.ruleForm.fabushijian =  this.$utils.getCurDateTime();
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
					if(o=='baomingbianhao'){
						this.ruleForm.baomingbianhao = obj[o];
						this.ro.baomingbianhao = true;
						continue;
					}
					if(o=='saishimingcheng'){
						this.ruleForm.saishimingcheng = obj[o];
						this.ro.saishimingcheng = true;
						continue;
					}
					if(o=='saishifengmian'){
						this.ruleForm.saishifengmian = obj[o].split(",")[0];
						this.ro.saishifengmian = true;
						continue;
					}
					if(o=='saishishijian'){
						this.ruleForm.saishishijian = obj[o];
						this.ro.saishishijian = true;
						continue;
					}
					if(o=='saishididian'){
						this.ruleForm.saishididian = obj[o];
						this.ro.saishididian = true;
						continue;
					}
					if(o=='baomingshijian'){
						this.ruleForm.baomingshijian = obj[o];
						this.ro.baomingshijian = true;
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
					if(o=='fabushijian'){
						this.ruleForm.fabushijian = obj[o];
						this.ro.fabushijian = true;
						continue;
					}
					if(o=='cansaimingdan'){
						this.ruleForm.cansaimingdan = obj[o];
						this.ro.cansaimingdan = true;
						continue;
					}
					if(o=='cansaibeizhu'){
						this.ruleForm.cansaibeizhu = obj[o];
						this.ro.cansaibeizhu = true;
						continue;
					}
					if(o=='zhuyishixiang'){
						this.ruleForm.zhuyishixiang = obj[o];
						this.ro.zhuyishixiang = true;
						continue;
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
				res = await this.$api.info(`cansaimingdan`, this.ruleForm.id);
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
			fabushijianConfirm(val) {
				this.ruleForm.fabushijian = val.result;
				this.$forceUpdate();
			},


			saishifengmianTap() {
				if(this.ro.saishifengmian){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.saishifengmian = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			cansaimingdanTap() {
				if(this.ro.cansaimingdan){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.cansaimingdan = 'upload/' + res.file;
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
						let res = await this.$api.list(`cansaimingdan`, params);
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
					await this.$api.update(`cansaimingdan`, this.ruleForm);
				}else{
					oet = await this.$api.add(`cansaimingdan`, this.ruleForm);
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
