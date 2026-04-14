  

<template>
<view class="content">
	<view :style='{"minHeight":"100%","width":"100%","padding":"60rpx 40rpx 60rpx 40rpx","background":"#FEF9F3","height":"auto"}' v-if="showType==1">
		<form :style='{"width":"100%","position":"relative","background":"none","height":"auto"}' class="app-update-pv">


























			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">装备编号</view>
				<view :style='{"padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","lineHeight":"80rpx","fontSize":"28rpx"}' class="right-input">
					{{ruleForm.zhuangbeibianhao}}
				</view>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">装备名称</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.zhuangbeimingcheng" v-model="ruleForm.zhuangbeimingcheng" placeholder="装备名称"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class=" select">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">装备类型</view>
				<picker :disabled="ro.zhuangbeileixing" :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' @change="zhuangbeileixingChange" :value="zhuangbeileixingIndex" :range="zhuangbeileixingOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#27357C"}' class="uni-input">{{ruleForm.zhuangbeileixing?ruleForm.zhuangbeileixing:"请选择装备类型"}}</view>
				</picker>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="" @tap="zhuangbeitupianTap">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">装备图片</view>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.zhuangbeitupian" :src="baseUrl+ruleForm.zhuangbeitupian.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","margin":"0 0 0 160rpx","borderRadius":"100%","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">装备规格</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.zhuangbeiguige" v-model="ruleForm.zhuangbeiguige" placeholder="装备规格"  type="text"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">装备价格</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.zhuangbeijiage" v-model="ruleForm.zhuangbeijiage" placeholder="装备价格" type="digit" @input="(e)=>numberChange(e,'zhuangbeijiage')"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">租赁价格</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.zulinjiage" v-model="ruleForm.zulinjiage" placeholder="租赁价格" type="digit" @input="(e)=>numberChange(e,'zulinjiage')"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">库存数量</view>
				<input :style='{"border":"none","padding":"0px 24rpx 0 24rpx","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.kucunshuliang" v-model="ruleForm.kucunshuliang" placeholder="库存数量" type="number" @input="(e)=>numberChange(e,'kucunshuliang')"></input>
			</view>
             
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class="">
				<view :style='{"padding":"0 0 0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">注意事项</view>
				<textarea :style='{"border":"0","padding":"20rpx 24rpx 0 24rpx","margin":"0px","color":"#333","borderRadius":"60rpx","flex":"1","background":"#fff","fontSize":"28rpx","height":"240rpx"}' v-model="ruleForm.zhuyishixiang" placeholder="注意事项" :maxlength="-1" :disabled="ro.zhuyishixiang"></textarea>
			</view>
			<view :style='{"width":"100%","padding":"12rpx 0","margin":"0 0 24rpx 0","height":"auto"}' class="">
				<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#333","fontWeight":"500"}' class="title">装备详情</view>
				<xia-editor ref="zhuangbeixiangqing" :style='{"minHeight":"300rpx","border":"2rpx solid #efefef","boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","padding":"20rpx","borderRadius":"60rpx","background":"#FFFFFF","width":"100%","height":"auto"}' v-model="ruleForm.zhuangbeixiangqing" placeholder="装备详情" @editorChange="zhuangbeixiangqingChange"></xia-editor>
			</view>
			
			<view :style='{"padding":"0","margin":"20rpx 0 0 0","flexDirection":"column","display":"flex","width":"100%","justifyContent":"center","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0px","boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 40rpx 0","color":"#fff","borderRadius":"60rpx","background":"#007FCA","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}' @tap="onSubmitTap(null)" class="bg-red">提交</button>
			</view>
		</form>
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
				zhuangbeibianhao: this.getUUID(),
				zhuangbeimingcheng: '',
				zhuangbeileixing: '',
				zhuangbeitupian: '',
				zhuangbeiguige: '',
				zhuangbeijiage: '',
				zulinjiage: '',
				kucunshuliang: '',
				zhuyishixiang: '',
				zhuangbeixiangqing: '',
				discussnum: '',
				totalscore: '',
				storeupnum: '',
				},
				zhuangbeileixingOptions: [],
				zhuangbeileixingIndex: 0,
				// 登录用户信息
				user: {},
				ro:{
				   zhuangbeibianhao : false,
				   zhuangbeimingcheng : false,
				   zhuangbeileixing : false,
				   zhuangbeitupian : false,
				   zhuangbeiguige : false,
				   zhuangbeijiage : false,
				   zulinjiage : false,
				   kucunshuliang : false,
				   zhuyishixiang : false,
				   zhuangbeixiangqing : false,
				   discussnum : false,
				   totalscore : false,
				   storeupnum : false,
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
			let table = uni.getStorageSync("nowTable");
			// 获取用户信息
			let res = await this.$api.session(table);
			this.user = res.data;
			
			// ss读取

			// 跨表
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
					if(o=='zhuangbeibianhao'){
						this.ruleForm.zhuangbeibianhao = obj[o];
						this.ro.zhuangbeibianhao = true;
						continue;
					}
					if(o=='zhuangbeimingcheng'){
						this.ruleForm.zhuangbeimingcheng = obj[o];
						this.ro.zhuangbeimingcheng = true;
						continue;
					}
					if(o=='zhuangbeileixing'){
						this.ruleForm.zhuangbeileixing = obj[o];
						for(let x in this.zhuangbeileixingOptions) {
							if(this.zhuangbeileixingOptions[x] == this.ruleForm.zhuangbeileixing) {
								this.zhuangbeileixingIndex = Number(x)
							}
						}
						this.ro.zhuangbeileixing = true;
						continue;
					}
					if(o=='zhuangbeitupian'){
						this.ruleForm.zhuangbeitupian = obj[o].split(",")[0];
						this.ro.zhuangbeitupian = true;
						continue;
					}
					if(o=='zhuangbeiguige'){
						this.ruleForm.zhuangbeiguige = obj[o];
						this.ro.zhuangbeiguige = true;
						continue;
					}
					if(o=='zhuangbeijiage'){
						this.ruleForm.zhuangbeijiage = obj[o];
						this.ro.zhuangbeijiage = true;
						continue;
					}
					if(o=='zulinjiage'){
						this.ruleForm.zulinjiage = obj[o];
						this.ro.zulinjiage = true;
						continue;
					}
					if(o=='kucunshuliang'){
						this.ruleForm.kucunshuliang = obj[o];
						this.ro.kucunshuliang = true;
						continue;
					}
					if(o=='zhuyishixiang'){
						this.ruleForm.zhuyishixiang = obj[o];
						this.ro.zhuyishixiang = true;
						continue;
					}
					if(o=='zhuangbeixiangqing'){
						this.ruleForm.zhuangbeixiangqing = obj[o];
						this.ro.zhuangbeixiangqing = true;
						continue;
					}
					if(o=='discussnum'){
						this.ruleForm.discussnum = obj[o];
						this.ro.discussnum = true;
						continue;
					}
					if(o=='totalscore'){
						this.ruleForm.totalscore = obj[o];
						this.ro.totalscore = true;
						continue;
					}
					if(o=='storeupnum'){
						this.ruleForm.storeupnum = obj[o];
						this.ro.storeupnum = true;
						continue;
					}
				}
			}

			var zhuangbeileixingRefParams = {}
			// 下拉框
			res = await this.$api.option(`zhuangbeileixing`,`zhuangbeileixing`,zhuangbeileixingRefParams);
			this.zhuangbeileixingOptions = res.data;
			this.zhuangbeileixingOptions.unshift("请选择装备类型");
			if(this.ruleForm.zhuangbeileixing) {
				for(let x in this.zhuangbeileixingOptions) {
					if(this.zhuangbeileixingOptions[x] == this.ruleForm.zhuangbeileixing) {
						this.zhuangbeileixingIndex = Number(x)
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
				res = await this.$api.info(`zhuangbeixinxi`, this.ruleForm.id);
				if(res.data.zhuangbeileixing) {
					for(let x in this.zhuangbeileixingOptions) {
						if(this.zhuangbeileixingOptions[x] == res.data.zhuangbeileixing) {
							this.zhuangbeileixingIndex = Number(x)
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
			zhuangbeixiangqingChange(e) {
				this.ruleForm.zhuangbeixiangqing = e
			},

			// 多级联动参数



			// 下拉变化
			zhuangbeileixingChange(e) {
				this.zhuangbeileixingIndex = e.target.value
				this.ruleForm.zhuangbeileixing = this.zhuangbeileixingOptions[this.zhuangbeileixingIndex]
			},

			zhuangbeitupianTap() {
				if(this.ro.zhuangbeitupian){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.zhuangbeitupian = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			getUUID () {
				return new Date().getTime();
			},
			async onSubmitTap(subMitType=null) {
				let that = this
				if(this.ruleForm.zhuangbeibianhao){
					this.ruleForm.zhuangbeibianhao = String(this.ruleForm.zhuangbeibianhao)
				}
				//跨表计算判断
				var obj;
				if((!this.ruleForm.zhuangbeileixing)){
					this.$utils.msg(`装备类型不能为空`);
					return
				}
				if(this.ruleForm.zhuangbeijiage&&(!this.$validate.isNumber(this.ruleForm.zhuangbeijiage))){
					this.$utils.msg(`装备价格应输入数字`);
					return
				}
				if(this.ruleForm.zulinjiage&&(!this.$validate.isNumber(this.ruleForm.zulinjiage))){
					this.$utils.msg(`租赁价格应输入数字`);
					return
				}
				if(this.ruleForm.kucunshuliang&&(!this.$validate.isIntNumer(this.ruleForm.kucunshuliang))){
					this.$utils.msg(`库存数量应输入整数`);
					return
				}
				if(this.ruleForm.discussnum&&(!this.$validate.isIntNumer(this.ruleForm.discussnum))){
					this.$utils.msg(`评论数应输入整数`);
					return
				}
				if(this.ruleForm.totalscore&&(!this.$validate.isNumber(this.ruleForm.totalscore))){
					this.$utils.msg(`评分应输入数字`);
					return
				}
				if(this.ruleForm.storeupnum&&(!this.$validate.isIntNumer(this.ruleForm.storeupnum))){
					this.$utils.msg(`收藏数应输入整数`);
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
						let res = await this.$api.list(`zhuangbeixinxi`, params);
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
					await this.$api.update(`zhuangbeixinxi`, this.ruleForm);
				}else{
					oet = await this.$api.add(`zhuangbeixinxi`, this.ruleForm);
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
