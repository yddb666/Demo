    var vue = new Vue({
        el: '#app',
        data: {
            id: "",
            company: {},
            job: {},
            resumeList: [],
            videoList: [],
            entity:{},
            login:{}
        },
        methods: {
            delivery: function(){
                if (!this.entity.rId||!this.entity.vId){
                    alert("请选择简历或者自我介绍视频");
                    return ;
                }
                axios.post("/delivery/save",this.entity).then(function (response) {
                        $.colorbox.close();
                        alert(response.data.message);
                }).catch(function () {
                    alert("投递失败");
                });
            },
            findJob: function () {
                axios.get("/job/findJob?id=" + this.id).then(function (response) {
                    if (response.data.success) { // 操作成功
                        vue.job = response.data.data.job;
                        vue.entity.jId = vue.job.id;
                        vue.company = response.data.data.company;
                        vue.entity.cId = vue.company.id;
                    } else {
                        alert(response.data.message);
                    }
                }).catch(function () {

                });
            },
            findResume: function () {
                axios.get("/file/findAll?type=1").then(function (response) {
                    if (response.data.success) { // 操作成功
                        vue.resumeList = response.data.data;
                    } else {
                        alert(response.data.message);
                    }
                }).catch(function () {

                });
            },
            findVideo: function () {
                axios.get("/file/findAll?type=2").then(function (response) {
                    if (response.data.success) { // 操作成功
                        vue.videoList = response.data.data;
                    } else {
                        alert(response.data.message);
                    }
                }).catch(function () {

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
            }
        },
        created: function () {
            this.id = this.getUrlParam("id");
            this.getLogin();
            this.findJob();
            this.findVideo();
            this.findResume();
        },
        updated: function () {
        }
    });
