














































<template>
	<div class="addEdit-block">
		<el-form
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
		>
			<template >
				<el-form-item class="input" v-if="type!='info'" label="预约编号" prop="yuyuebianhao" >
					<el-input v-model="ruleForm.yuyuebianhao" placeholder="预约编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.yuyuebianhao" label="预约编号" prop="yuyuebianhao" >
					<el-input v-model="ruleForm.yuyuebianhao" placeholder="预约编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="课程编号" prop="kechengbianhao" >
					<el-input v-model="ruleForm.kechengbianhao" placeholder="课程编号" clearable  :readonly="ro.kechengbianhao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="课程编号" prop="kechengbianhao" >
					<el-input v-model="ruleForm.kechengbianhao" placeholder="课程编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="教练工号" prop="jiaoliangonghao" >
					<el-input v-model="ruleForm.jiaoliangonghao" placeholder="教练工号" clearable  :readonly="ro.jiaoliangonghao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="教练工号" prop="jiaoliangonghao" >
					<el-input v-model="ruleForm.jiaoliangonghao" placeholder="教练工号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="教练姓名" prop="jiaolianxingming" >
					<el-input v-model="ruleForm.jiaolianxingming" placeholder="教练姓名" clearable  :readonly="ro.jiaolianxingming"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="教练姓名" prop="jiaolianxingming" >
					<el-input v-model="ruleForm.jiaolianxingming" placeholder="教练姓名" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="课程名称" prop="kechengmingcheng" >
					<el-input v-model="ruleForm.kechengmingcheng" placeholder="课程名称" clearable  :readonly="ro.kechengmingcheng"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="课程名称" prop="kechengmingcheng" >
					<el-input v-model="ruleForm.kechengmingcheng" placeholder="课程名称" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="课程类型" prop="kechengleixing" >
					<el-input v-model="ruleForm.kechengleixing" placeholder="课程类型" clearable  :readonly="ro.kechengleixing"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="课程类型" prop="kechengleixing" >
					<el-input v-model="ruleForm.kechengleixing" placeholder="课程类型" readonly></el-input>
				</el-form-item>
				<el-form-item class="upload" v-if="type!='info' && !ro.fengmian" label="封面" prop="fengmian" >
					<file-upload
						tip="点击上传封面"
						action="file/upload"
						:limit="3"
						:disabled="ro.fengmian"
						:multiple="true"
						:fileUrls="ruleForm.fengmian?ruleForm.fengmian:''"
						@change="fengmianUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item class="upload" v-else-if="ruleForm.fengmian" label="封面" prop="fengmian" >
					<img v-if="ruleForm.fengmian.substring(0,4)=='http'&&ruleForm.fengmian.split(',w').length>1" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.fengmian" width="100" height="100" @click="imgPreView(ruleForm.tupian)">
					<img v-else-if="ruleForm.fengmian.substring(0,4)=='http'" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.fengmian.split(',')[0]" width="100" height="100" @click="imgPreView(ruleForm.tupian.split(',')[0])">
					<img v-else class="upload-img" style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in ruleForm.fengmian.split(',')" :src="$base.url+item" width="100" height="100" @click="imgPreView($base.url+item)">
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="上课时段" prop="shangkeshiduan" >
					<el-input v-model="ruleForm.shangkeshiduan" placeholder="上课时段" clearable  :readonly="ro.shangkeshiduan"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="上课时段" prop="shangkeshiduan" >
					<el-input v-model="ruleForm.shangkeshiduan" placeholder="上课时段" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="适用人群" prop="shiyongrenqun" >
					<el-input v-model="ruleForm.shiyongrenqun" placeholder="适用人群" clearable  :readonly="ro.shiyongrenqun"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="适用人群" prop="shiyongrenqun" >
					<el-input v-model="ruleForm.shiyongrenqun" placeholder="适用人群" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="课程价格" prop="kechengjiage" >
					<el-input-number v-model="ruleForm.kechengjiage" placeholder="课程价格" :disabled="ro.kechengjiage"></el-input-number>
				</el-form-item>
				<el-form-item v-else class="input" label="课程价格" prop="kechengjiage" >
					<el-input v-model="ruleForm.kechengjiage" placeholder="课程价格" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="可获积分" prop="jifenyue" >
					<el-input-number v-model="ruleForm.jifenyue" placeholder="可获积分" :disabled="ro.jifenyue"></el-input-number>
				</el-form-item>
				<el-form-item v-else class="input" label="可获积分" prop="jifenyue" >
					<el-input v-model="ruleForm.jifenyue" placeholder="可获积分" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="报名人数" prop="shengyuminge" >
					<el-input v-model.number="ruleForm.shengyuminge" placeholder="报名人数" clearable  :readonly="ro.shengyuminge"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="报名人数" prop="shengyuminge" >
					<el-input v-model="ruleForm.shengyuminge" placeholder="报名人数" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'" label="总费用" prop="zongfeiyong" >
					<el-input v-model="zongfeiyong" placeholder="总费用" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.zongfeiyong" label="总费用" prop="zongfeiyong" >
					<el-input v-model="ruleForm.zongfeiyong" placeholder="总费用" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="预约时间" prop="appointmentdate" >
					<el-date-picker
						format="yyyy 年 MM 月 dd 日"
						value-format="yyyy-MM-dd"
						v-model="ruleForm.appointmentdate" 
						type="date"
						:readonly="ro.appointmentdate"
						placeholder="预约时间"
					></el-date-picker> 
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.appointmentdate" label="预约时间" prop="appointmentdate" >
					<el-input v-model="ruleForm.appointmentdate" placeholder="预约时间" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="时间段" prop="timeperiod" >
					<el-select :disabled="ro.timeperiod" v-model="ruleForm.timeperiod" placeholder="请选择时间段"  filterable>
						<el-option
							v-for="(item,index) in timeperiodOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="时间段" prop="timeperiod" >
					<el-input v-model="ruleForm.timeperiod"
						placeholder="时间段" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="预约备注" prop="yuyuebeizhu" >
					<el-input v-model="ruleForm.yuyuebeizhu" placeholder="预约备注" clearable  :readonly="ro.yuyuebeizhu"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="预约备注" prop="yuyuebeizhu" >
					<el-input v-model="ruleForm.yuyuebeizhu" placeholder="预约备注" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="用户账号" prop="yonghuzhanghao" >
					<el-input v-model="ruleForm.yonghuzhanghao" placeholder="用户账号" clearable  :readonly="ro.yonghuzhanghao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="用户账号" prop="yonghuzhanghao" >
					<el-input v-model="ruleForm.yonghuzhanghao" placeholder="用户账号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="用户姓名" prop="yonghuxingming" >
					<el-input v-model="ruleForm.yonghuxingming" placeholder="用户姓名" clearable  :readonly="ro.yonghuxingming"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="用户姓名" prop="yonghuxingming" >
					<el-input v-model="ruleForm.yonghuxingming" placeholder="用户姓名" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="手机号" prop="shoujihao" >
					<el-input v-model="ruleForm.shoujihao" placeholder="手机号" clearable  :readonly="ro.shoujihao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="手机号" prop="shoujihao" >
					<el-input v-model="ruleForm.shoujihao" placeholder="手机号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="会员等级" prop="huiyuandengji" >
					<el-input v-model="ruleForm.huiyuandengji" placeholder="会员等级" clearable  :readonly="ro.huiyuandengji"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="会员等级" prop="huiyuandengji" >
					<el-input v-model="ruleForm.huiyuandengji" placeholder="会员等级" readonly></el-input>
				</el-form-item>
			</template>
			<el-form-item class="btn">
				<el-button class="btn3"  v-if="type!='info'" type="success" @click="onSubmit">
					<span class="icon iconfont icon-queren15"></span>
					提交
				</el-button>
				<el-button class="btn4" v-if="type!='info'" type="success" @click="back()">
					<span class="icon iconfont icon-guanbi2"></span>
					取消
				</el-button>
				<el-button class="btn5" v-if="type=='info'" type="success" @click="back()">
					<span class="icon iconfont icon-fanhui13"></span>
					返回
				</el-button>
			</el-form-item>
		</el-form>
    

	</div>
</template>
<script>
	import { 
		isNumber,
		isIntNumer,
	} from "@/utils/validate";
	export default {
		data() {
			var validateNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isNumber(value)) {
					callback(new Error("请输入数字"));
				} else {
					callback();
				}
			};
			var validateIntNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isIntNumer(value)) {
					callback(new Error("请输入整数"));
				} else {
					callback();
				}
			};
			return {
				id: '',
				uObject: null,
				type: '',
			
			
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
					shengyuminge: Number('1'),
					zongfeiyong: '',
					appointmentdate: '',
					timeperiod: '',
					yuyuebeizhu: '',
					yonghuzhanghao: '',
					yonghuxingming: '',
					shoujihao: '',
					huiyuandengji: '',
					sfsh: '待审核',
					shhf: '',
					ispay: '未支付',
				},
				timeperiodOptions: [],

				rules: {
					yuyuebianhao: [
					],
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
					shangkeshiduan: [
					],
					shiyongrenqun: [
					],
					kechengjiage: [
						{ validator: validateNumber, trigger: 'blur' },
					],
					jifenyue: [
						{ validator: validateNumber, trigger: 'blur' },
					],
					shengyuminge: [
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					zongfeiyong: [
						{ validator: validateNumber, trigger: 'blur' },
					],
					appointmentdate: [
					],
					timeperiod: [
					],
					yuyuebeizhu: [
					],
					yonghuzhanghao: [
					],
					yonghuxingming: [
					],
					shoujihao: [
					],
					huiyuandengji: [
					],
					sfsh: [
					],
					shhf: [
					],
					ispay: [
					],
				},
			};
		},
		props: ["parent"],
		computed: {
			sessionForm() {
				return JSON.parse(this.$storage.getObj('userForm'))
			},
			sessionTable() {
				return this.$storage.get('sessionTable')
			},
			zongfeiyong : {
				get: function () {
					let c = this.ruleForm
					let a = c.kechengjiage*c.shengyuminge
					this.ruleForm.zongfeiyong = a?Number(Number(a).toFixed(2)):0
					return a?Number(Number(a).toFixed(2)):0
				}
			},



		},
		components: {
		},
		created() {
		},
		methods: {
			imgPreView(url){
				this.$parent.imgPreView(url)
			},
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(id,type ) {
				if (id) {
					this.id = id;
					this.type = type;
				}
				if(this.type=='info'||this.type=='else'||this.type=='msg'){
					this.info(id);
				}else if(this.type=='logistics'){
					for(let x in this.ro) {
						this.ro[x] = true
					}
					this.logistics=false;
					this.info(id);
				}else if(this.type=='cross'){
					var obj = this.$storage.getObj('crossObj');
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
							this.ruleForm.fengmian = obj[o];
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
					this.ruleForm.shengyuminge = Number('1'); 				}

				// 获取用户信息
				this.$http({
					url: `${this.sessionTable}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
						this.uObject = data.data;
						if(((json.yonghuzhanghao!=''&&json.yonghuzhanghao) || json.yonghuzhanghao==0) && this.sessionTable!="users"){
							this.ruleForm.yonghuzhanghao = json.yonghuzhanghao
							this.ro.yonghuzhanghao = true;
						}
						if(((json.yonghuxingming!=''&&json.yonghuxingming) || json.yonghuxingming==0) && this.sessionTable!="users"){
							this.ruleForm.yonghuxingming = json.yonghuxingming
							this.ro.yonghuxingming = true;
						}
						if(((json.shoujihao!=''&&json.shoujihao) || json.shoujihao==0) && this.sessionTable!="users"){
							this.ruleForm.shoujihao = json.shoujihao
							this.ro.shoujihao = true;
						}
						if(((json.huiyuandengji!=''&&json.huiyuandengji) || json.huiyuandengji==0) && this.sessionTable!="users"){
							this.ruleForm.huiyuandengji = json.huiyuandengji
							this.ro.huiyuandengji = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
				this.timeperiodOptions = "08:00-10:00,10:00-12:00,15:00-17:00,18:00-20:00".split(',')
			
			},
			// 多级联动参数

			async info(id) {
				await this.$http({
					url: `kechengyuyue/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						//解决前台上传图片后台不显示的问题
						let reg=new RegExp('../../../upload','g')//g代表全部
					} else {
						this.$message.error(data.msg);
					}
				});
			},

			// 提交
			async onSubmit() {
					if(!this.ruleForm.id) {
						this.ruleForm.ispay = '未支付'
					}
					if(this.ruleForm.zongfeiyong==0){
						this.$message.error('总费用不能为空')
						return false
					}
					if(this.ruleForm.yuyuebianhao) {
						this.ruleForm.yuyuebianhao = String(this.ruleForm.yuyuebianhao)
					}
					if(this.ruleForm.fengmian!=null) {
						this.ruleForm.fengmian = this.ruleForm.fengmian.replace(new RegExp(this.$base.url,"g"),"");
					}
					var objcross = this.$storage.getObj('crossObj');
					var table = this.$storage.getObj('crossTable');
					if(objcross!=null) {
						if(!this.ruleForm.shengyuminge&&this.ruleForm.shengyuminge!=0){
							this.$message.error("报名人数不能为空");
							return
						}
						if(objcross.shengyuminge<this.ruleForm.shengyuminge){
							this.$message.error("报名人数不足");
							return
						}
					}
					if(!this.ruleForm.id) {
						delete this.ruleForm.userid
					}
					await this.$refs["ruleForm"].validate(async valid => {
						if (valid) {
							let type = 0
							await this.$http.get('kechengyuyue/list', {
								params: {
									// 标题设置了吗
									kechengmingcheng: this.ruleForm.kechengmingcheng,
									appointmentdatestart: this.ruleForm.appointmentdate,
									appointmentdateend: this.ruleForm.appointmentdate,
									timeperiod: this.ruleForm.timeperiod,
									sfsh: '是',
								}
							}).then(rs=>{
								if(rs.data.data.list.length) {
									var obj = JSON.parse(localStorage.getItem('crossObj'));
									if(obj.reduciblenum) {
										if(rs.data.data.list.length>=obj.reduciblenum) {
											type = 2
										}
									}else {
										type = 1
									}
								}
							})
							if(type==1) {
								this.$message.error(`该时间已被预约`)
								return false
							}else if(type==2) {
								this.$message.error(`该时间可预约次数已达上限`)
								return false
							}
							if(this.type=='cross'){
								var statusColumnName = this.$storage.get('statusColumnName');
								var statusColumnValue = this.$storage.get('statusColumnValue');
								if(statusColumnName!='') {
									var obj = this.$storage.getObj('crossObj');
									if(statusColumnName && !statusColumnName.startsWith("[")) {
										for (var o in obj){
											if(o==statusColumnName){
												obj[o] = statusColumnValue;
											}
										}
										var table = this.$storage.get('crossTable');
										await this.$http({
											url: `${table}/update`,
											method: "post",
											data: obj
										}).then(({ data }) => {});
									}
								}
								// 跨表计算
								var objcross = this.$storage.getObj('crossObj');
								var table = this.$storage.get('crossTable');
								objcross.shengyuminge = Number((parseFloat(objcross.shengyuminge) - parseFloat(this.ruleForm.shengyuminge)).toFixed(2))
								await this.$http({
									url: `${table}/update`,
									method: "post",
									data: objcross
								}).then(({ data }) => {});
							}
							await this.$http({
								url: `kechengyuyue/${!this.ruleForm.id ? "save" : "update"}`,
								method: "post",
								data: this.ruleForm
							}).then(async ({ data }) => {
								if (data && data.code === 0) {
									if(this.uObject.jifenyue>=0){
										this.uObject.jifenyue = parseFloat(this.uObject.jifenyue) + parseFloat(this.ruleForm.jifenyue)
										await this.$http({url: `${this.sessionTable}/update`,method: "post",data: this.uObject}).then(res => {});
									}
									this.$message({
										message: "操作成功",
										type: "success",
										duration: 1500,
										onClose: () => {
											this.parent.showFlag = true;
											this.parent.addOrUpdateFlag = false;
											this.parent.kechengyuyueCrossAddOrUpdateFlag = false;
											this.parent.search();
										}
									});
								} else {
									this.$message.error(data.msg);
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
				this.parent.showFlag = true;
				this.parent.addOrUpdateFlag = false;
				this.parent.kechengyuyueCrossAddOrUpdateFlag = false;
			},
			fengmianUploadChange(fileUrls) {
				this.ruleForm.fengmian = fileUrls;
			},
		}
	};
</script>
<style lang="scss" scoped>
	.addEdit-block {
		padding: 10px;
	}
	.add-update-preview {
		border: 0px solid #e5e7eb;
		border-radius: 10px;
		padding: 50px 20% 30px 10%;
		box-shadow: none;
		background: #fff;
		display: flex;
		flex-wrap: wrap;
	}
	.amap-wrapper {
		width: 100%;
		height: 500px;
	}
	
	.search-box {
		position: absolute;
	}
	
	.el-date-editor.el-input {
		width: auto;
	}
	.add-update-preview /deep/ .el-form-item {
		margin: 0 0 20px 0;
		width: 48%;
	}
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
	.add-update-preview /deep/ .el-form-item.editorBox {
		margin: 0 0 20px 0;
		width: 100%;
	}
	.add-update-preview .el-form-item.editorBox /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		font-weight: 500;
		width: 180px;
		font-size: 14px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.editorBox /deep/ .el-form-item__content {
		margin: 0;
		display: flex;
		align-items: center;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor {
		box-shadow: none;
		max-width: 100% !important;
		width: 100%;
		height: auto;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-toolbar {
		border: 1px solid #eee;
		border-radius: 4px 4px 0 0;
		background: none;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-container {
		border: 1px solid #eee;
		border-radius: 0 0 4px 4px;
		background: none;
		min-height: 200px;
		border-width: 0px 1px 1px;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-container .ql-blank::before {
		color: #999;
	}
	
	.add-update-preview /deep/ .el-form-item.textBox {
		margin: 0 0 20px 0;
		width: 100%;
	}
	.add-update-preview .el-form-item.textBox /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.textBox /deep/ .el-form-item__content {
		margin: 0;
		display: flex;
		align-items: center;
	}
	.add-update-preview /deep/.el-form-item.textBox span.text {
		padding: 0;
		color: #666;
		font-weight: 500;
		display: inline-block;
		font-size: 16px;
		line-height: 40px;
	}
	
	.add-update-preview .el-input {
		width: 100%;
	}
	.add-update-preview .el-input /deep/ .el-input__inner {
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input /deep/ .el-input__inner[readonly="readonly"] {
		border: 0px solid #ddd;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #999;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number {
		text-align: left;
		width: 100%;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .is-disabled .el-input__inner {
		text-align: left;
		border: 0px solid #ddd;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #999;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	.add-update-preview .el-select {
		width: 100%;
	}
	.add-update-preview .el-select /deep/ .el-input__inner {
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 0 10px;
		box-shadow: none;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-select /deep/ .is-disabled .el-input__inner {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 10px;
		box-shadow: none;
		outline: none;
		color: #999;
		background: #f5f5f5;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-date-editor {
		width: 100%;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 0 10px 0 30px;
		box-shadow: none;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 10px 0 30px;
		box-shadow: none;
		outline: none;
		color: #999;
		background: #f5f5f5;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .viewBtn {
		border: 0;
		cursor: pointer;
		border-radius: 4px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #fff;
		background: #1678ff50;
		width: auto;
		font-size: 14px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .viewBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .downBtn {
		border: 0;
		cursor: pointer;
		border-radius: 4px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #fff;
		background: #1678ff50;
		width: auto;
		font-size: 14px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .downBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .unBtn {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #000;
		background: #eee;
		width: auto;
		font-size: 14px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #000;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .unBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .upload .upload-img {
		border: 1px solid #eee;
		cursor: pointer;
		border-radius: 6px;
		color: #999;
		width: 80px;
		font-size: 26px;
		line-height: 80px;
		text-align: center;
		height: 80px;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
		border: 1px solid #eee;
		cursor: pointer;
		border-radius: 6px;
		color: #999;
		width: 80px;
		font-size: 26px;
		line-height: 80px;
		text-align: center;
		height: 80px;
	}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
		border: 1px solid #eee;
		cursor: pointer;
		border-radius: 6px;
		color: #999;
		width: 80px;
		font-size: 26px;
		line-height: 80px;
		text-align: center;
		height: 80px;
	}
	.add-update-preview /deep/ .el-upload__tip {
		color: #838fa1;
	}
	.add-update-preview /deep/ .el-form-item.fileupload {
		margin: 0 0 20px 0;
		width: 48%;
	}
	.add-update-preview .el-form-item.fileupload /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.fileupload /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
	.add-update-preview .el-form-item.fileupload /deep/ .el-upload-dragger {
		border: 1px solid #eee;
		cursor: pointer;
		background-color: #fff;
		border-radius: 6px;
		padding: 0px 20px 20px;
		overflow: hidden;
		width: auto;
		box-sizing: border-box;
		text-align: center;
		height: auto;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-icon-upload {
		margin: 0;
		color: #1678ff50;
		font-size: 60px;
		line-height: 1;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-upload__text {
		color: #606266;
		textalign: center;
		fontsize: 14px;
		line-height: 1;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-upload__text em {
		fontstyle: normal;
		color: #000;
	}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 12px;
		box-shadow: none;
		outline: none;
		color: #666;
		width: 100%;
		font-size: 16px;
		height: auto;
	}
	.add-update-preview .el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 12px;
		box-shadow: none;
		outline: none;
		color: #666;
		width: 100%;
		font-size: 16px;
		height: auto;
	}
	.add-update-preview /deep/ .el-form-item.btn {
		padding: 0;
		margin: 10px auto 0;
		display: flex;
		width: 100%;
		justify-content: center;
		.btn1 {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #fff;
			background: #1678ff80;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #333;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn1:hover {
			opacity: 0.8;
		}
		.btn2 {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #fff;
			background: #1678ff80;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #333;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn2:hover {
			opacity: 0.8;
		}
		.btn3 {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #fff;
			background: #1678ff80;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn3:hover {
			opacity: 0.8;
		}
		.btn4 {
			border: 1px solid #eee;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #000;
			background: #f5f5f5;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn4:hover {
			opacity: 0.8;
		}
		.btn5 {
			border: 1px solid #eee;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #000;
			background: #f5f5f5;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #333;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn5:hover {
			opacity: 0.8;
		}
	}
	.add-update-preview .el-form-item.btn /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.btn /deep/ .el-form-item__content {
	}
</style>
