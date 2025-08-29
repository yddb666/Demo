// 窗口加载完
// 创建Vue对象
var vue = new Vue({
    el: '#app', // 元素绑定
    data: { // 数据模型
        entity: {type:1 }, // 数据封装对象(表单)
        login: {}

    },
    methods: { // 定义操作方法
        uploadFile: function () { // 删除
            var formData = new FormData();
            formData.append("file",file.files[0]);
            axios({
                method:"post",
                url:"/file/uploadFile",
                data:formData,
                headers:{"Content-Type":"multipart/from-data"}
            }).then(function (response) {
                if (response.data.success){
                    vue.entity.url = response.data.data;
                }
                alert(response.data.message);
            }).catch(function () {
                alert("上传失败");
            });
        },
        save : function () { // 添加或修改
            // 发送异步请求
            axios.post("/file/save", this.entity)
                .then(function(response){
                    if (response.data.success){
                        window.location.href='ResumeList.html';
                    } else{
                        // 获取响应数据
                        alert(response.data.message);
                    }
                }).catch(function () {
                alert("操作失败");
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