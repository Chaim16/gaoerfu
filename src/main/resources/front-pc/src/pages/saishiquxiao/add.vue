




































<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="报名编号" prop="baomingbianhao">
				<el-input v-model="ruleForm.baomingbianhao" 
					placeholder="报名编号" clearable :readonly="ro.baomingbianhao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="赛事名称" prop="saishimingcheng">
				<el-input v-model="ruleForm.saishimingcheng" 
					placeholder="赛事名称" clearable :readonly="ro.saishimingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="赛事封面" v-if="type!='cross' || (type=='cross' && !ro.saishifengmian)" prop="saishifengmian">
				<file-upload
					tip="点击上传赛事封面"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.saishifengmian"
					:fileUrls="ruleForm.saishifengmian?ruleForm.saishifengmian:''"
					@change="saishifengmianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="赛事封面" prop="saishifengmian">
				<img v-if="ruleForm.saishifengmian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.saishifengmian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.saishifengmian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="赛事时间" prop="saishishijian">
				<el-input v-model="ruleForm.saishishijian" 
					placeholder="赛事时间" clearable :readonly="ro.saishishijian"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="赛事地点" prop="saishididian">
				<el-input v-model="ruleForm.saishididian" 
					placeholder="赛事地点" clearable :readonly="ro.saishididian"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="报名费" prop="baomingfei">
				<el-input-number v-model="ruleForm.baomingfei" placeholder="报名费" :disabled="ro.baomingfei"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="可获积分" prop="jifenyue">
				<el-input-number v-model="ruleForm.jifenyue" placeholder="可获积分" :disabled="ro.jifenyue"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="报名人数" prop="baomingrenshu">
				<el-input v-model.number="ruleForm.baomingrenshu" 
					placeholder="报名人数" clearable :readonly="ro.baomingrenshu"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="总费用" prop="zongfeiyong">
				<el-input-number v-model="ruleForm.zongfeiyong" placeholder="总费用" :disabled="ro.zongfeiyong"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="报名时间" prop="baomingshijian">
				<el-input v-model="ruleForm.baomingshijian" 
					placeholder="报名时间" clearable :readonly="ro.baomingshijian"></el-input>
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
			<el-form-item class="add-item" label="取消时间" prop="quxiaoshijian">
				<el-date-picker
					:disabled="ro.quxiaoshijian"
					value-format="yyyy-MM-dd HH:mm:ss"
					v-model="ruleForm.quxiaoshijian" 
					type="datetime"
					placeholder="取消时间">
				</el-date-picker>
			</el-form-item>
			<el-form-item class="add-item" label="取消原因" prop="quxiaoyuanyin">
				<el-input
					type="textarea"
					:rows="8"
					:disabled="ro.quxiaoyuanyin"
					placeholder="取消原因"
					v-model="ruleForm.quxiaoyuanyin">
					</el-input>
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
					baomingbianhao : false,
					saishimingcheng : false,
					saishifengmian : false,
					saishishijian : false,
					saishididian : false,
					baomingfei : false,
					jifenyue : false,
					baomingrenshu : false,
					zongfeiyong : false,
					baomingshijian : false,
					yonghuzhanghao : false,
					yonghuxingming : false,
					shoujihao : false,
					huiyuandengji : false,
					quxiaoshijian : false,
					quxiaoyuanyin : false,
					sfsh : false,
					shhf : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					baomingbianhao: '',
					saishimingcheng: '',
					saishifengmian: '',
					saishishijian: '',
					saishididian: '',
					baomingfei: '',
					jifenyue: '',
					baomingrenshu: '',
					zongfeiyong: '',
					baomingshijian: '',
					yonghuzhanghao: '',
					yonghuxingming: '',
					shoujihao: '',
					huiyuandengji: '',
					quxiaoshijian: '',
					quxiaoyuanyin: '',
				},

				rules: {
					baomingbianhao: [
					],
					saishimingcheng: [
					],
					saishifengmian: [
					],
					saishishijian: [
					],
					saishididian: [
					],
					baomingfei: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					jifenyue: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					baomingrenshu: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					zongfeiyong: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					baomingshijian: [
					],
					yonghuzhanghao: [
					],
					yonghuxingming: [
					],
					shoujihao: [
					],
					huiyuandengji: [
					],
					quxiaoshijian: [
					],
					quxiaoyuanyin: [
					],
					sfsh: [
					],
					shhf: [
					],
				},
				centerType: false,
			};
		},
		computed: {
			sessionForm() {
				return JSON.parse(localStorage.getItem('sessionForm'))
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
			this.ruleForm.quxiaoshijian = this.getCurDateTime()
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
							this.ruleForm.saishifengmian = obj[o]?obj[o].split(",")[0]:'';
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
						if(o=='baomingfei'){
							this.ruleForm.baomingfei = obj[o];
							this.ro.baomingfei = true;
							continue;
						}
						if(o=='jifenyue'){
							this.ruleForm.jifenyue = obj[o];
							this.ro.jifenyue = true;
							continue;
						}
						if(o=='baomingrenshu'){
							this.ruleForm.baomingrenshu = obj[o];
							this.ro.baomingrenshu = true;
							continue;
						}
						if(o=='zongfeiyong'){
							this.ruleForm.zongfeiyong = obj[o];
							this.ro.zongfeiyong = true;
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
						if(o=='quxiaoshijian'){
							this.ruleForm.quxiaoshijian = obj[o];
							this.ro.quxiaoshijian = true;
							continue;
						}
						if(o=='quxiaoyuanyin'){
							this.ruleForm.quxiaoyuanyin = obj[o];
							this.ro.quxiaoyuanyin = true;
							continue;
						}
					}
				}else if(type=='edit'){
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
					}
				});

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
				await this.$http.get(`saishiquxiao/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit(subMitType=null) {
				if((parseFloat(this.uObject.jifenyue) - parseFloat(this.ruleForm.jifenyue)) < 0){
					this.$message({
						message: "您的可获积分不足",
						type: 'error',
						duration: 1500
					});
					return false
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
						}

						let changeType = true
						let errMsg = ''
						let hasBackType = false
						await this.$http.post(`saishiquxiao/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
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
										this.$router.go(-1);
										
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
			saishifengmianUploadChange(fileUrls) {
				this.ruleForm.saishifengmian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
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
