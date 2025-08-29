// 窗口加载完
    // 创建Vue对象
var vue = new Vue({
    el : '#app', // 元素绑定
    data : { // 数据模型
        login: {}
    },
    methods : { // 定义操作方法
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
    created : function () { // 创建生命周期(初始化方法)
        this.getLogin();
    },
    updated : function () { // 更新数据生命周期
    }
});