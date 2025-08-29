// 窗口加载完
// 创建Vue对象
var vue = new Vue({
    el: '#app', // 元素绑定
    data: { // 数据模型
        entity: {type:2}, // 数据封装对象(表单)
        login: {},
        page:1,
        pageInfo:{}

    },
    methods: { // 定义操作方法
        del:function(id){
            // 发送异步请求
            axios.get("/file/delete?id="+id).then(function (response) {
                // 获取响应数据
                if (response.data.success) { // 操作成功
                    vue.search(1);
                } else {
                    alert(response.data.message);
                }
            }).catch(function () {
                alert("删除失败");
            });
        },
        search: function (page) { // 搜索方法
            // 发送异步请求
            this.page=page;
            axios.get("/file/findByPage?page="+this.page,{params:this.entity}).then(function (response) {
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
                    vue.entity.uId = vue.login.user.id;
                    this.search(1);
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