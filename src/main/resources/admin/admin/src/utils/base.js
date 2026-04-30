const base = {
    get() {
        return {
            url : "http://localhost:8080/university/",
            name: "university",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/university/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "高校研招信息与专业信息共享系统"
        } 
    }
}
export default base
