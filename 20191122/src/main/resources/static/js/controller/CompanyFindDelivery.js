// 窗口加载完
// 创建Vue对象
var vue = new Vue({
    el: '#app', // 元素绑定
    data: { // 数据模型
        entity: {status:0}, // 数据封装对象(表单)
        login: {},
        page:1,
        pageInfo:{},
        ids:[],
        checked : false
    },
    methods: { // 定义操作方法
        updateStatus:function(status){
            if (this.ids.length > 0){
                axios.get("/delivery/updateStatus?ids=" + this.ids+"&status="+status).then(function(response){
                    if (response.data.success){
                        vue.ids=[];
                        vue.search(1);
                    }else{
                        alert(response.data.message);
                    }
                }).catch(function () {
                    alert("操作失败");
                });
            }else {
                alert("请选择要操作的记录");
            }
        },
        search: function (page) { // 搜索方法
            // 发送异步请求
            this.page=page;
            axios.get("/delivery/findByPage?page="+this.page,{params:this.entity}).then(function (response) {
                // 获取响应数据
                if (response.data.success) { // 操作成功
                    vue.pageInfo = response.data.data;
                } else {
                    alert(response.data.message);
                }
            }).catch(function () {
                alert("查询失败");
            });
        },
        getLogin: function (id) { // 删除
            axios.get("/getLogin").then(function (response) {
                if (response.data.success) { // 操作成功
                    vue.login = response.data.data;
                    vue.entity.cId = vue.login.user.id;
                    this.search(1);
                } else {
                    alert(response.data.message);
                }
            }).catch(function () {

            });
        },
        formatDate: function (time) {
            var date = new Date(time);
            var year = date.getFullYear();
            /* 在日期格式中，月份是从0开始的，因此要加0
             * 使用三元表达式在小于10的前面加0，以达到格式统一  如 09:11:05
             * */
            var month = date.getMonth() + 1 < 10 ? "0" + (date.getMonth() + 1) : date.getMonth() + 1;
            var day = date.getDate() < 10 ? "0" + date.getDate() : date.getDate();
            var hours = date.getHours() < 10 ? "0" + date.getHours() : date.getHours();
            var minutes = date.getMinutes() < 10 ? "0" + date.getMinutes() : date.getMinutes();
            var seconds = date.getSeconds() < 10 ? "0" + date.getSeconds() : date.getSeconds();
            // 拼接
            return year + "-" + month + "-" + day + " " + hours + ":" + minutes + ":" + seconds;
        },
        checkAll : function (e) { // 全选复选框
            this.ids = []; // 先清空数组
            if (e.target.checked){ // 判断复选框是否选中
                for (var i = 0; i < this.pageInfo.list.length; i++){
                    this.ids.push(this.pageInfo.list[i].delivery.id);
                }
            }
        }
    },
    created: function () { // 创建生命周期(初始化方法)
        this.getLogin();

    },
    updated: function () { // 更新数据生命周期
        this.checked = (this.ids.length == this.pageInfo.list.length);
    }
});