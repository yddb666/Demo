// 窗口加载完
    // 创建Vue对象
var vue = new Vue({
    el : '#app', // 元素绑定
    data : { // 数据模型
        entity : {jobNature:"全职",workYear:"不限",education:"不限"}, // 数据封装对象(表单)
        login: {}
    },
    methods : { // 定义操作方法
        save : function () { // 添加或修改
            var url = "save"; // 添加
            if (this.entity.id){
                url = "update"; // 修改
            }
            // 发送异步请求
            axios.post("/job/" + url, this.entity)
                .then(function(response){
                    // 获取响应数据
                    if (response.data.success){ // 操作成功
                            location.href="/JobSuccess.html";
                    }else {
                        alert(response.data.message);
                    }
                }).catch(function () {
                alert("操作失败");
            });
        },
        findOne : function (id) { // 添加或修改
            // 发送异步请求
            axios.get("/job/findOne?id="+id)
                .then(function(response){
                    // 获取响应数据
                    if (response.data.success){ // 操作成功
                        vue.entity = response.data.data;
                    }else {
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
                } else {
                    alert(response.data.message);
                }
            }).catch(function () {

            });
        }
    },
    created : function () { // 创建生命周期(初始化方法)
        this.getLogin();
         var id =this.getUrlParam("id");
         if (id){
             this.findOne(id);
         }
    },
    updated : function () { // 更新数据生命周期
    }
});