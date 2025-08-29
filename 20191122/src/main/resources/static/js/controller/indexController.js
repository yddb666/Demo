window.onload = function () {
    var vue = new Vue({
        el: '#app',
        data: {
            success: false,
            msg: "",
            entity: {
                username: "",
                password: "",
                type: "0"
            }
        },
        methods: {
            login: function () {
                axios.post("/login", this.entity).then(function (response) {
                    if (response.data.success) {
                        if (vue.entity.type == 0) {
                            window.location.href = "/UserFindDelivery.html";
                        } else if (vue.entity.type == 1) {
                            window.location.href = "/JobList.html";
                        }
                    } else {
                        vue.success = true;
                        vue.msg = response.data.message;
                    }
                }).catch(function () {
                    vue.success = true;
                    vue.msg = "登录失败";
                });
            },
            register: function () {
                axios.post("/register", this.entity).then(function (response) {
                    if (response.data.success) {
                        window.location.href = "/index.html";
                    } else {
                        vue.success = true;
                        vue.msg = response.data.message;
                    }
                }).catch(function () {
                    vue.success = true;
                    vue.msg = "注册失败";
                });
            }
        },
        created: function () {
        },
        updated: function () {
        }
    });
};