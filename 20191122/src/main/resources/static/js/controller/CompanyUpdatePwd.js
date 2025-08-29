// 窗口加载完
// 创建Vue对象
var vue = new Vue({
    el: '#app', // 元素绑定
    data: { // 数据模型
        entity: { oldPwd:"",newPwd:""}, // 数据封装对象(表单)
        login: {}

    },
    methods: { // 定义操作方法
        updatePwd: function () { // 添加或修改
            // 发送异步请求
            this.entity.id=this.login.user.id;
            axios.post("/company/updatePwd", this.entity)
                .then(function (response) {
                    // 获取响应数据
                    vue.entity= { oldPwd:"",newPwd:""};
                    alert(response.data.message);
                }).catch(function () {
                alert("修改失败");
            });
        },
        getLogin: function (id) { // 删除
            axios.get("/getLogin").then(function (response) {
                if (response.data.success) { // 操作成功
                    vue.login = response.data.data;
                } else {
                    alert(response.data.message);
                }
            }).catch(function () {

            });
        }
    },
    created: function () { // 创建生命周期(初始化方法)
        this.getLogin();

    },
    updated: function () { // 更新数据生命周期
    }
});