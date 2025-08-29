// 窗口加载完
window.onload = function () {
    // 创建Vue对象
    var vue = new Vue({
        el: '#app', // 元素绑定
        data: { // 数据模型
            entity: {}, // 数据封装对象(表单)
            username: ""
        },
        methods: { // 定义操作方法
            login: function () {
                if (!this.entity.name || !this.entity.password) {
                    alert("用户名或密码不能为空!");
                    return;
                }
                axios.post("/admin/login", this.entity)
                    .then(function (response) {
                        if (response.data.success) {
                            location.href = "/admin/index.html";
                        } else {
                            alert(response.data.message);
                        }
                    }).catch(function () {
                    alert("登录失败!")
                });
            },
            getAdminName: function () {
                axios.get("/admin/getAdminName")
                    .then(function (response) {
                        if (response.data.success) {
                            vue.username = response.data.data;
                        } else {
                            alert(response.data.message);
                        }
                    }).catch(function () {
                    alert("获取用户名失败!")
                });
            }
        }, created: function () { // 创建生命周期(初始化方法)
            // 调用搜索方法
            this.getAdminName();
        }
    });
};