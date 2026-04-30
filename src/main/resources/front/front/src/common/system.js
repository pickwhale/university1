export function isAuth(tableName, key) {
  let role = localStorage.getItem("UserTableName");
  let menus = [{"backMenu":[{"child":[{"appFrontIcon":"cuIcon-album","buttons":["新增","查看","修改","删除"],"menu":"学生","menuJump":"列表","tableName":"student"}],"menu":"学生管理"},{"child":[{"appFrontIcon":"cuIcon-pay","buttons":["新增","查看","修改","删除"],"menu":"院校信息","menuJump":"列表","tableName":"universityInformation"}],"menu":"院校信息管理"},{"child":[{"appFrontIcon":"cuIcon-keyboard","buttons":["新增","查看","修改","删除"],"menu":"所在省份","menuJump":"列表","tableName":"province"}],"menu":"所在省份管理"},{"child":[{"appFrontIcon":"cuIcon-news","buttons":["新增","查看","修改","删除"],"menu":"专业信息","menuJump":"列表","tableName":"professionalInformation"}],"menu":"专业信息管理"},{"child":[{"appFrontIcon":"cuIcon-qrcode","buttons":["查看","修改","删除","审核","录取结果"],"menu":"院校报名","menuJump":"列表","tableName":"collegeApplication"}],"menu":"院校报名管理"},{"child":[{"appFrontIcon":"cuIcon-similar","buttons":["查看","修改","删除"],"menu":"录取结果","menuJump":"列表","tableName":"admissionResults"}],"menu":"录取结果管理"},{"child":[{"appFrontIcon":"cuIcon-copy","buttons":["查看","修改","删除","审核"],"menu":"专业报名","menuJump":"列表","tableName":"professionalRegistration"}],"menu":"专业报名管理"},{"child":[{"appFrontIcon":"cuIcon-album","buttons":["新增","查看","修改","删除"],"menu":"成绩信息","menuJump":"列表","tableName":"resultsInformation"}],"menu":"成绩信息管理"},{"child":[{"appFrontIcon":"cuIcon-vip","buttons":["查看","修改"],"menu":"关于我们","tableName":"aboutus"},{"appFrontIcon":"cuIcon-clothes","buttons":["查看","修改"],"menu":"系统简介","tableName":"systemintro"},{"appFrontIcon":"cuIcon-list","buttons":["新增","查看","修改","删除"],"menu":"轮播图管理","tableName":"config"},{"appFrontIcon":"cuIcon-news","buttons":["新增","查看","修改","删除"],"menu":"公告信息","tableName":"news"},{"appFrontIcon":"cuIcon-service","buttons":["新增","查看","修改","删除"],"menu":"在线留言","tableName":"chat"}],"menu":"系统管理"}],"frontMenu":[{"child":[{"appFrontIcon":"cuIcon-wenzi","buttons":["查看","报名"],"menu":"院校信息列表","menuJump":"列表","tableName":"universityInformation"}],"menu":"院校信息模块"},{"child":[{"appFrontIcon":"cuIcon-goods","buttons":["查看","报名"],"menu":"专业信息列表","menuJump":"列表","tableName":"professionalInformation"}],"menu":"专业信息模块"}],"hasBackLogin":"是","hasBackRegister":"否","hasFrontLogin":"否","hasFrontRegister":"否","roleName":"管理员","tableName":"users"},{"backMenu":[{"child":[{"appFrontIcon":"cuIcon-qrcode","buttons":["查看"],"menu":"院校报名","menuJump":"列表","tableName":"collegeApplication"}],"menu":"院校报名管理"},{"child":[{"appFrontIcon":"cuIcon-similar","buttons":["查看"],"menu":"录取结果","menuJump":"列表","tableName":"admissionResults"}],"menu":"录取结果管理"},{"child":[{"appFrontIcon":"cuIcon-copy","buttons":["查看","查看专业信息"],"menu":"专业报名","menuJump":"列表","tableName":"professionalRegistration"}],"menu":"专业报名管理"},{"child":[{"appFrontIcon":"cuIcon-album","buttons":["查看"],"menu":"成绩信息","menuJump":"列表","tableName":"resultsInformation"}],"menu":"成绩信息管理"},{"child":[{"appFrontIcon":"cuIcon-favor","buttons":["查看"],"menu":"我的收藏管理","menuJump":"1","tableName":"storeup"}],"menu":"我的收藏管理"}],"frontMenu":[{"child":[{"appFrontIcon":"cuIcon-wenzi","buttons":["查看","报名"],"menu":"院校信息列表","menuJump":"列表","tableName":"universityInformation"}],"menu":"院校信息模块"},{"child":[{"appFrontIcon":"cuIcon-goods","buttons":["查看","报名"],"menu":"专业信息列表","menuJump":"列表","tableName":"professionalInformation"}],"menu":"专业信息模块"}],"hasBackLogin":"否","hasBackRegister":"否","hasFrontLogin":"是","hasFrontRegister":"是","roleName":"学生","tableName":"student"}];
  for(let i=0;i<menus.length;i++){
    if(menus[i].tableName==role){
      for(let j=0;j<menus[i].frontMenu.length;j++){
          for(let k=0;k<menus[i].frontMenu[j].child.length;k++){
            if(tableName==menus[i].frontMenu[j].child[k].tableName){
              let buttons = menus[i].frontMenu[j].child[k].buttons.join(',');
              return buttons.indexOf(key) !== -1 || false
            }
          }
      }
    }
  }
  return false;
}

/**
 *  * 获取当前时间（yyyy-MM-dd hh:mm:ss）
 *   */
export function getCurDateTime() {
    let currentTime = new Date(),
    year = currentTime.getFullYear(),
    month = currentTime.getMonth() + 1 < 10 ? '0' + (currentTime.getMonth() + 1) : currentTime.getMonth() + 1,
    day = currentTime.getDate() < 10 ? '0' + currentTime.getDate() : currentTime.getDate(),
    hour = currentTime.getHours(),
    minute = currentTime.getMinutes(),
    second = currentTime.getSeconds();
    return year + "-" + month + "-" + day + " " +hour +":" +minute+":"+second;
}

/**
 *  * 获取当前日期（yyyy-MM-dd）
 *   */
export function getCurDate() {
    let currentTime = new Date(),
    year = currentTime.getFullYear(),
    month = currentTime.getMonth() + 1 < 10 ? '0' + (currentTime.getMonth() + 1) : currentTime.getMonth() + 1,
    day = currentTime.getDate() < 10 ? '0' + currentTime.getDate() : currentTime.getDate();
    return year + "-" + month + "-" + day;
}
