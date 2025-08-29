// 窗口加载完
window.onload = function () {
    // 创建Vue对象
    var vue = new Vue({
        el: '#app', // 元素绑定
        data: { // 数据模型
            entity: {},// 数据封装对象(表单)
            login: {
                type: 0,
                user: {
                    name: '未登录',
                    isRoot:0
                }
            }
        },
        methods: { // 定义操作方法
            adminLogin: function () {
                // 发送异步请求
                axios.post("/index/admin/login", this.entity)
                    .then(function (response) {
                        // 获取响应数据
                        if (response.data.success) { // 操作成功
                            // 重新加载数据
                            window.location.href = "/admin/index.html";
                        } else {
                            alert(response.data.msg);
                        }
                    });
            },
            adminLogout: function () {
                // 发送异步请求
                axios.get("/index/admin/logout")
                    .then(function (response) {
                        window.location.href = "/admin/login.html";
                    });
            },
            getLogin: function () {
                // 发送异步请求
                axios.get("/index/admin/getLogin")
                    .then(function (response) {
                        if (response.data) {
                            vue.login = response.data;
                        }

                    });
            }
        },
        created: function () { // 创建生命周期(初始化方法)
            this.getLogin();
        },
        updated: function () { // 更新数据生命周期
        }
    });
};