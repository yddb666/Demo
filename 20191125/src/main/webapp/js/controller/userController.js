// 窗口加载完
window.onload = function () {
    // 创建Vue对象
    var vue = new Vue({
        el: '#app', // 元素绑定
        data: { // 数据模型
            entity: {}, // 数据封装对象(表单)
            username:""
        },
        methods: { // 定义操作方法
            login: function () {
                if (!this.entity.name || !this.entity.password) {
                    alert("用户名或密码不能为空!");
                    return;
                }
                axios.post("/login",
                    this.entity)
                    .then(function (response) {
                        if (response.data) {
                            location.href = "/admin/index.html";
                        } else {
                            alert("登录失败!用户名或密码错误;");
                        }
                    });
            },
            register: function () {
                if (!this.entity.name || !this.entity.password) {
                    alert("用户名或密码不能为空!");
                    return;
                }
                axios.post("/register", this.entity)
                    .then(function (response) {
                        if (response.data) {
                            location.href = "/userLogin.html";
                        } else {
                            alert(response.data.msg);
                        }
                    });
            },
            updatePassword :function(){
                axios.post("/updatePassword", this.entity)
                    .then(function (response) {
                            parent.location.href = "/userLogin.html";
                    });
            },
            getUserName:function(){
                axios.get("/getUserName")
                    .then(function (response) {
                        vue.username=response.data;
                    });
            }
        },created : function () { // 创建生命周期(初始化方法)
            // 调用搜索方法
            this.getUserName();
        }
    });
};