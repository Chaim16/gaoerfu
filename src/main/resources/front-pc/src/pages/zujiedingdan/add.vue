




































<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="租借编号" prop="zujiebianhao">
				<el-input v-model="ruleForm.zujiebianhao" placeholder="租借编号" disabled></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="装备编号" prop="zhuangbeibianhao">
				<el-input v-model="ruleForm.zhuangbeibianhao" 
					placeholder="装备编号" clearable :readonly="ro.zhuangbeibianhao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="装备名称" prop="zhuangbeimingcheng">
				<el-input v-model="ruleForm.zhuangbeimingcheng" 
					placeholder="装备名称" clearable :readonly="ro.zhuangbeimingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="装备类型" prop="zhuangbeileixing">
				<el-input v-model="ruleForm.zhuangbeileixing" 
					placeholder="装备类型" clearable :readonly="ro.zhuangbeileixing"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="装备图片" v-if="type!='cross' || (type=='cross' && !ro.zhuangbeitupian)" prop="zhuangbeitupian">
				<file-upload
					tip="点击上传装备图片"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.zhuangbeitupian"
					:fileUrls="ruleForm.zhuangbeitupian?ruleForm.zhuangbeitupian:''"
					@change="zhuangbeitupianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="装备图片" prop="zhuangbeitupian">
				<img v-if="ruleForm.zhuangbeitupian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.zhuangbeitupian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.zhuangbeitupian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="装备规格" prop="zhuangbeiguige">
				<el-input v-model="ruleForm.zhuangbeiguige" 
					placeholder="装备规格" clearable :readonly="ro.zhuangbeiguige"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="租赁价格" prop="zulinjiage">
				<el-input-number v-model="ruleForm.zulinjiage" placeholder="租赁价格" :disabled="ro.zulinjiage"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="租借数量" prop="kucunshuliang">
				<el-input v-model.number="ruleForm.kucunshuliang" 
					placeholder="租借数量" clearable :readonly="ro.kucunshuliang"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="积分抵扣" prop="jifenyue">
				<el-input-number v-model="ruleForm.jifenyue" placeholder="积分抵扣" :disabled="ro.jifenyue"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="租借费用" prop="zujiefeiyong">
				<el-input v-model="zujiefeiyong" placeholder="租借费用" disabled></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="租借时间" prop="zujieshijian">
				<el-date-picker
					:disabled="ro.zujieshijian"
					value-format="yyyy-MM-dd HH:mm:ss"
					v-model="ruleForm.zujieshijian" 
					type="datetime"
					placeholder="租借时间">
				</el-date-picker>
			</el-form-item>
			<el-form-item class="add-item" label="用户账号" prop="yonghuzhanghao">
				<el-input v-model="ruleForm.yonghuzhanghao" 
					placeholder="用户账号" clearable :readonly="ro.yonghuzhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="用户姓名" prop="yonghuxingming">
				<el-input v-model="ruleForm.yonghuxingming" 
					placeholder="用户姓名" clearable :readonly="ro.yonghuxingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="手机号" prop="shoujihao">
				<el-input v-model="ruleForm.shoujihao" 
					placeholder="手机号" clearable :readonly="ro.shoujihao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="会员等级" prop="huiyuandengji">
				<el-input v-model="ruleForm.huiyuandengji" 
					placeholder="会员等级" clearable :readonly="ro.huiyuandengji"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="用户积分" prop="yonghujifen">
				<el-input-number v-model="ruleForm.yonghujifen" placeholder="用户积分" :disabled="ro.yonghujifen"></el-input-number>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit(null)">
					<span class="icon iconfont icon-xiugai13"></span>
					<span class="text">提交</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu7"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				uObject: null,
				baseUrl: '',
				ro:{
					zujiebianhao : false,
					zhuangbeibianhao : false,
					zhuangbeimingcheng : false,
					zhuangbeileixing : false,
					zhuangbeitupian : false,
					zhuangbeiguige : false,
					zulinjiage : false,
					kucunshuliang : false,
					jifenyue : false,
					zujiefeiyong : false,
					zujieshijian : false,
					yonghuzhanghao : false,
					yonghuxingming : false,
					shoujihao : false,
					huiyuandengji : false,
					yonghujifen : false,
					zujiezhuangtai : false,
					ispay : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					zujiebianhao: this.getUUID(),
					zhuangbeibianhao: '',
					zhuangbeimingcheng: '',
					zhuangbeileixing: '',
					zhuangbeitupian: '',
					zhuangbeiguige: '',
					zulinjiage: '',
					kucunshuliang: '',
					jifenyue: '',
					zujiefeiyong: '',
					zujieshijian: '',
					yonghuzhanghao: '',
					yonghuxingming: '',
					shoujihao: '',
					huiyuandengji: '',
					yonghujifen: '',
					zujiezhuangtai: '借用中' ,
				},
				zujiezhuangtaiOptions: [],

				rules: {
					zujiebianhao: [
					],
					zhuangbeibianhao: [
					],
					zhuangbeimingcheng: [
					],
					zhuangbeileixing: [
						{ required: true, message: '装备类型不能为空', trigger: 'blur' },
					],
					zhuangbeitupian: [
					],
					zhuangbeiguige: [
					],
					zulinjiage: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					kucunshuliang: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					jifenyue: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					zujiefeiyong: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					zujieshijian: [
					],
					yonghuzhanghao: [
					],
					yonghuxingming: [
					],
					shoujihao: [
					],
					huiyuandengji: [
					],
					yonghujifen: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					zujiezhuangtai: [
					],
					ispay: [
					],
				},
				centerType: false,
			};
		},
		computed: {
			sessionForm() {
				return JSON.parse(localStorage.getItem('sessionForm'))
			},
			zujiefeiyong : {
				get: function () {
					let c = this.ruleForm
					let a = c.zulinjiage*c.kucunshuliang-c.jifenyue
					this.ruleForm.zujiefeiyong = a?Number(Number(a).toFixed(2)):0
					return a?Number(Number(a).toFixed(2)):0
				}
				
			},



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
			this.ruleForm.zujieshijian = this.getCurDateTime()
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file ){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='zujiebianhao'){
							this.ruleForm.zujiebianhao = obj[o];
							this.ro.zujiebianhao = true;
							continue;
						}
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
							this.ro.zhuangbeileixing = true;
							continue;
						}
						if(o=='zhuangbeitupian'){
							this.ruleForm.zhuangbeitupian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.zhuangbeitupian = true;
							continue;
						}
						if(o=='zhuangbeiguige'){
							this.ruleForm.zhuangbeiguige = obj[o];
							this.ro.zhuangbeiguige = true;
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
						if(o=='jifenyue'){
							this.ruleForm.jifenyue = obj[o];
							this.ro.jifenyue = true;
							continue;
						}
						if(o=='zujiefeiyong'){
							this.ruleForm.zujiefeiyong = obj[o];
							this.ro.zujiefeiyong = true;
							continue;
						}
						if(o=='zujieshijian'){
							this.ruleForm.zujieshijian = obj[o];
							this.ro.zujieshijian = true;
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
						if(o=='yonghujifen'){
							this.ruleForm.yonghujifen = obj[o];
							this.ro.yonghujifen = true;
							continue;
						}
						if(o=='zujiezhuangtai'){
							this.ruleForm.zujiezhuangtai = obj[o];
							this.ro.zujiezhuangtai = true;
							continue;
						}
					}
					this.ruleForm.kucunshuliang = 0
					this.ro.kucunshuliang = false
					this.ruleForm.zujiezhuangtai = '借用中'; 				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						this.uObject = res.data.data;
						if((json.yonghuzhanghao!=''&&json.yonghuzhanghao) || json.yonghuzhanghao==0){
							this.ruleForm.yonghuzhanghao = json.yonghuzhanghao;
							this.ro.yonghuzhanghao = true;
						}
						if((json.yonghuxingming!=''&&json.yonghuxingming) || json.yonghuxingming==0){
							this.ruleForm.yonghuxingming = json.yonghuxingming;
							this.ro.yonghuxingming = true;
						}
						if((json.shoujihao!=''&&json.shoujihao) || json.shoujihao==0){
							this.ruleForm.shoujihao = json.shoujihao;
							this.ro.shoujihao = true;
						}
						if((json.huiyuandengji!=''&&json.huiyuandengji) || json.huiyuandengji==0){
							this.ruleForm.huiyuandengji = json.huiyuandengji;
							this.ro.huiyuandengji = true;
						}
						if((json.jifenyue!=''&&json.jifenyue) || json.jifenyue==0){
							this.ruleForm.yonghujifen = json.jifenyue;
							this.ro.yonghujifen = true;
						}
						this.ro.zujiezhuangtai = true;
					}
				});
				this.zujiezhuangtaiOptions = "已归还,借用中".split(',')

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit(null)
					}, 300)
				}
			},

			// 多级联动参数
			// 多级联动参数
			async info() {
				await this.$http.get(`zujiedingdan/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit(subMitType=null) {
				if((parseFloat(this.uObject.jifenyue) - parseFloat(this.ruleForm.jifenyue)) < 0){
					this.$message({
						message: "您的积分抵扣不足",
						type: 'error',
						duration: 1500
					});
					return false
				}
				if(this.ruleForm.zujiefeiyong==0){
					this.$message.error('租借费用不能为空')
					return false
				}
				if(this.ruleForm.zujiebianhao){
					this.ruleForm.zujiebianhao = String(this.ruleForm.zujiebianhao)
				}
				if(!this.ruleForm.kucunshuliang&&this.ruleForm.kucunshuliang!=0){
					this.$message.error("租借数量不能为空");
					return
				}
				var obj = JSON.parse(localStorage.getItem('crossObj'));
				if(obj.kucunshuliang<this.ruleForm.kucunshuliang){
					this.$message.error("租借数量不足");
					return
				}
				if(this.ruleForm.jifenyue>this.ruleForm.yonghujifen){
					this.$message.error("积分抵扣不能超过用户积分");
					return
				}
				if(!this.ruleForm.id) {
					delete this.ruleForm.userid
				}
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
							// 跨表计算
							var obj = JSON.parse(localStorage.getItem('crossObj'));
							var table = localStorage.getItem('crossTable');
						}

						let changeType = true
						let errMsg = ''
						let hasBackType = false
						await this.$http.post(`zujiedingdan/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								if(this.uObject.jifenyue>=0){
									this.uObject.jifenyue = Number((parseFloat(this.uObject.jifenyue) - parseFloat(this.ruleForm.jifenyue)).toFixed(2))
									await this.$http.post(this.userTableName+'/update', this.uObject).then(res => {});
									localStorage.setItem('sessionForm',JSON.stringify(this.uObject))
								}
								await this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										if(this.isBackAuth('zujiedingdan','支付')&&this.type=='cross'){
											this.$confirm('是否跳转支付？') .then(_ => {
												let jumpParams = {
													id: res.data.data,
													centerType: 1
												}
												this.$router.push({path: '/index/zujiedingdanDetail', query: jumpParams});
											}).catch(_ => {
												this.$router.go(-1);
											});
										}else {
											this.$router.go(-1);
										}
										
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			zhuangbeitupianUploadChange(fileUrls) {
				this.ruleForm.zhuangbeitupian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 20px 10% 40px;
		margin: 10px auto;
		background: none;
		width: 100%;
		position: relative;
		.add-update-form {
			border: 0px solid #eee;
			border-radius: 10px;
			padding: 40px 20% 20px 10%;
			background: none;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				border: 1px solid #707070;
				padding: 0;
				box-shadow: 0px 10px 30px 1px rgba(0,0,0,0.16);
				margin: 0 0 24px;
				background: none;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #333;
					white-space: nowrap;
					font-weight: 500;
					width: 200px;
					font-size: 16px;
					line-height: 40px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 200px;
				}
				.el-input {
					width: 100%;
				}
				.el-input /deep/ .el-input__inner {
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input-number__decrease {
					display: none;
				}
				.el-input-number /deep/ .el-input-number__increase {
					display: none;
				}
				.el-select {
					width: 100%;
				}
				.el-select /deep/ .el-input__inner {
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: rgba(64, 158, 255, 1);
					background: none;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: #eee;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-date-editor {
					width: 100%;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #666;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: #eee;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				/deep/ .el-upload--picture-card {
					background: transparent;
					border: 0;
					border-radius: 0;
					width: auto;
					height: auto;
					line-height: initial;
					vertical-align: middle;
				}
				/deep/ .upload .upload-img {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload__tip {
					color: #666;
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					background: none;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: none;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: #123;
					font-size: 16px;
				}
				/deep/ textarea::placeholder {
					color: #123;
					font-size: 16px;
				}
				.editor {
					background-color: none;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 100%;
					border-color: #ccc;
					border-width: 0;
					border-style: solid;
					height: auto;
				}
				.editor /deep/.ql-toolbar {
					border: 1px solid #eee;
					background: none;
					border-width: 1px 1px 0;
				}
				.editor /deep/.ql-container {
					border: 1px solid #eee;
					background: none;
					min-height: 180px;
				}
				.editor /deep/.ql-container .ql-blank::before {
					color: #999;
					background: none;
				}
				.upload-img {
					object-fit: cover;
					width: 120px;
					height: 120px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #FCB700;
					width: auto;
					height: 34px;
				}
				.viewBtn:hover {
					opacity: 0.7;
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #666;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #ddd;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
					opacity: 0.8;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 20px auto;
				width: 100%;
				text-align: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0 20px 0 0;
					display: inline-block;
					font-size: 14px;
					line-height: 40px;
					border-radius: 4px;
					outline: none;
					background: #FCB700;
					width: auto;
					min-width: 120px;
					height: 40px;
					.icon {
						color: rgba(255, 255, 255, 1);
					}
					.text {
						color: rgba(255, 255, 255, 1);
						font-size: 16px;
					}
				}
				.submitBtn:hover {
					opacity: 0.7;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
				.closeBtn {
					border: 1px solid #ff000020;
					cursor: pointer;
					padding: 0 15px 0 10px;
					margin: 0 20px 0 0;
					display: inline-block;
					font-size: 16px;
					line-height: 40px;
					border-radius: 4px;
					outline: none;
					background: #ff000010;
					width: auto;
					min-width: 120px;
					height: 40px;
					.icon {
						color: #cc0000;
						font-size: 18px;
					}
					.text {
						color: #cc0000;
						font-size: 16px;
					}
				}
				.closeBtn:hover {
					opacity: 0.7;
					.icon {
					}
					.text {
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
