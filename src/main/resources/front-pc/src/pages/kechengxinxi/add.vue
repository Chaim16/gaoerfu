








































<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="课程编号" prop="kechengbianhao">
				<el-input v-model="ruleForm.kechengbianhao" placeholder="课程编号" disabled></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="教练工号" prop="jiaoliangonghao">
				<el-select  @change="jiaoliangonghaoChange" v-model="ruleForm.jiaoliangonghao" placeholder="请选择教练工号" :disabled="ro.jiaoliangonghao" filterable>
					<el-option
						v-for="(item,index) in jiaoliangonghaoOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="教练姓名" prop="jiaolianxingming">
				<el-input v-model="ruleForm.jiaolianxingming" 
					placeholder="教练姓名" clearable :readonly="ro.jiaolianxingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="课程名称" prop="kechengmingcheng">
				<el-input v-model="ruleForm.kechengmingcheng" 
					placeholder="课程名称" clearable :readonly="ro.kechengmingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item"  label="课程类型" prop="kechengleixing">
				<el-select v-model="ruleForm.kechengleixing" placeholder="请选择课程类型" :disabled="ro.kechengleixing"  filterable>
					<el-option
						v-for="(item,index) in kechengleixingOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="封面" v-if="type!='cross' || (type=='cross' && !ro.fengmian)" prop="fengmian">
				<file-upload
					tip="点击上传封面"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.fengmian"
					:fileUrls="ruleForm.fengmian?ruleForm.fengmian:''"
					@change="fengmianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="封面" prop="fengmian">
				<img v-if="ruleForm.fengmian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.fengmian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.fengmian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="课程价格" prop="kechengjiage">
				<el-input-number v-model="ruleForm.kechengjiage" placeholder="课程价格" :disabled="ro.kechengjiage"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="可获积分" prop="jifenyue">
				<el-input-number v-model="ruleForm.jifenyue" placeholder="可获积分" :disabled="ro.jifenyue"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="上课时段" prop="shangkeshiduan">
				<el-input v-model="ruleForm.shangkeshiduan" 
					placeholder="上课时段" clearable :readonly="ro.shangkeshiduan"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="适用人群" prop="shiyongrenqun">
				<el-input v-model="ruleForm.shiyongrenqun" 
					placeholder="适用人群" clearable :readonly="ro.shiyongrenqun"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="剩余名额" prop="shengyuminge">
				<el-input v-model.number="ruleForm.shengyuminge" 
					placeholder="剩余名额" clearable :readonly="ro.shengyuminge"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="各时段可预约人数" prop="reduciblenum">
				<el-input v-model="ruleForm.reduciblenum" 
					placeholder="各时段可预约人数" clearable :readonly="ro.reduciblenum"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="课程大纲" prop="kechengdagang">
				<el-input
					type="textarea"
					:rows="8"
					:disabled="ro.kechengdagang"
					placeholder="课程大纲"
					v-model="ruleForm.kechengdagang">
					</el-input>
			</el-form-item>
			<el-form-item class="add-item" label="课程详情" prop="kechengxiangqing">
				<editor 
					v-model="ruleForm.kechengxiangqing" 
					class="editor" 
					myQuillEditor="kechengxiangqing"
					action="file/upload">
				</editor>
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
				baseUrl: '',
				ro:{
					kechengbianhao : false,
					jiaoliangonghao : false,
					jiaolianxingming : false,
					kechengmingcheng : false,
					kechengleixing : false,
					fengmian : false,
					kechengjiage : false,
					jifenyue : false,
					shangkeshiduan : false,
					shiyongrenqun : false,
					shengyuminge : false,
					reduciblenum : false,
					onshelves : false,
					kechengdagang : false,
					kechengxiangqing : false,
					sfsh : false,
					shhf : false,
					discussnum : false,
					totalscore : false,
					storeupnum : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					kechengbianhao: this.getUUID(),
					jiaoliangonghao: '',
					jiaolianxingming: '',
					kechengmingcheng: '',
					kechengleixing: '',
					fengmian: '',
					kechengjiage: '',
					jifenyue: '',
					shangkeshiduan: '',
					shiyongrenqun: '',
					shengyuminge: '',
					reduciblenum: '',
					onshelves: Number('1') ,
					kechengdagang: '',
					kechengxiangqing: '',
					discussnum: '',
					totalscore: '',
					storeupnum: '',
				},
				jiaoliangonghaoOptions: [],
				kechengleixingOptions: [],

				rules: {
					kechengbianhao: [
					],
					jiaoliangonghao: [
					],
					jiaolianxingming: [
					],
					kechengmingcheng: [
						{ required: true, message: '课程名称不能为空', trigger: 'blur' },
					],
					kechengleixing: [
						{ required: true, message: '课程类型不能为空', trigger: 'blur' },
					],
					fengmian: [
					],
					kechengjiage: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					jifenyue: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					shangkeshiduan: [
					],
					shiyongrenqun: [
					],
					shengyuminge: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					reduciblenum: [
					],
					onshelves: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					kechengdagang: [
					],
					kechengxiangqing: [
					],
					sfsh: [
					],
					shhf: [
					],
					discussnum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					totalscore: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					storeupnum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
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
							this.ruleForm.fengmian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.fengmian = true;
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
						if(o=='shengyuminge'){
							this.ruleForm.shengyuminge = obj[o];
							this.ro.shengyuminge = true;
							continue;
						}
						if(o=='reduciblenum'){
							this.ruleForm.reduciblenum = obj[o];
							this.ro.reduciblenum = true;
							continue;
						}
						if(o=='onshelves'){
							this.ruleForm.onshelves = obj[o];
							this.ro.onshelves = true;
							continue;
						}
						if(o=='kechengdagang'){
							this.ruleForm.kechengdagang = obj[o];
							this.ro.kechengdagang = true;
							continue;
						}
						if(o=='kechengxiangqing'){
							this.ruleForm.kechengxiangqing = obj[o];
							this.ro.kechengxiangqing = true;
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
					this.ruleForm.onshelves = Number('1'); 				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						if((json.jiaoliangonghao!=''&&json.jiaoliangonghao) || json.jiaoliangonghao==0){
							this.ruleForm.jiaoliangonghao = json.jiaoliangonghao;
							this.ro.jiaoliangonghao = true;
						}
						if((json.jiaolianxingming!=''&&json.jiaolianxingming) || json.jiaolianxingming==0){
							this.ruleForm.jiaolianxingming = json.jiaolianxingming;
							this.ro.jiaolianxingming = true;
						}
					}
				});
				this.$http.get('option/jiaolian/jiaoliangonghao', {}).then(res => {
					if (res.data.code == 0) {
						this.jiaoliangonghaoOptions = res.data.data;
					}
				});
				this.$http.get('option/kechengleixing/kechengleixing', {}).then(res => {
					if (res.data.code == 0) {
						this.kechengleixingOptions = res.data.data;
					}
				});

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit(null)
					}, 300)
				}
			},
			// 下二随
			jiaoliangonghaoChange () {
				this.$http.get('follow/jiaolian/jiaoliangonghao?columnValue=' + this.ruleForm.jiaoliangonghao, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						if(res.data.data.jiaolianxingming){
							this.ruleForm.jiaolianxingming = res.data.data.jiaolianxingming
						}
					}
				});
			},

			// 多级联动参数
			// 多级联动参数
			async info() {
				await this.$http.get(`kechengxinxi/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit(subMitType=null) {
				if(this.ruleForm.kechengbianhao){
					this.ruleForm.kechengbianhao = String(this.ruleForm.kechengbianhao)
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

						await this.$http.post(`kechengxinxi/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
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
			fengmianUploadChange(fileUrls) {
				this.ruleForm.fengmian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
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
