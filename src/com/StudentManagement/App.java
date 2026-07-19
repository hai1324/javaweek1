package com.StudentManagement;

import java.util.ArrayList;
import java.util.Scanner;

import static java.lang.Math.random;

public class App {
    Scanner sc = new Scanner(System.in);
    ArrayList<User> users = new ArrayList<>();
    public void start() {
         while(true){
             System.out.println("欢迎来到学生管理系统");
             System.out.println("请选择操作1登录 2注册 3忘记密码");

             int choice = sc.nextInt();
             switch (choice){
                 case 1:
                     loginView();
                     break;
                 case 2:
                     registerView();
                     break;
                 case 3:
                     forgetPasswordView();
                     break;
                 default:
                     System.out.println("输入有误，请重新输入！");
             }
         }
    }

    //登录服务
    public void loginView(){
        String verifyCode=createRandomCode();
        for(int i = 0; i < 3; i++){
            System.out.println("请输入用户名：");
            String username = sc.next();
            System.out.println("请输入密码：");
            String password = sc.next();
            System.out.println("验证码："+verifyCode);
            System.out.println("请输入验证码：");
            String theCode=sc.next();
            //验证用户名和密码
            if(!theCode.equals(verifyCode)) {
                System.out.println("验证码错误！");
                i--;
            }
            boolean isValid = validateUser(username, password);
            if(isValid){
                System.out.println("登录成功！");
                new StudentView().start();
                break;
            }else if(i < 2){
                System.out.println("用户名或密码错误，您还有"+(2-i)+"次登录机会，请重新输入！");
            }
        }
        System.out.println("今日错误次数过多，请明日再来！");
        start();
    }
    //验证用户名和密码
    public boolean validateUser(String username, String password){
        int tryCount = 0;
        boolean nameTrue = false;
        for(User user : users){
            if(user.getUsername().equals(username)){
                nameTrue = true;
                if(user.getPassword().equals(password)){
                    return true;
                }
            }
        }if(!nameTrue){
            System.out.println("用户未注册，请先注册！");
        }
        return false;
    }
    //验证码生成
    public String createRandomCode(){
        StringBuilder alp=new StringBuilder("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ");
        StringBuilder num=new StringBuilder("01234567890");
        StringBuilder code= new StringBuilder();
        for (int i = 0; i < 5; i++) {
            code.append(String.valueOf(alp.charAt((int)(random()*26))));
        }
        code.setCharAt((int)(random()*5),num.charAt((int)(random()*10)));
        return code.toString();
    }

    //注册
    public void registerView(){
        while(true) {
            System.out.println("请输入用户名：");
            String username = sc.next();
            if (!verifyUsernameToRegister(username)) {
                continue;
            }
            System.out.println("请输入密码：");
            String password1 = sc.next();
            System.out.println("请再次输入密码：");
            String password2 = sc.next();
            if (!password1.equals(password2)) {
                System.out.println("两次输入的密码不一致，请重新输入！");
                continue;
            }
            System.out.println("请输入身份证号码：");
            String id = sc.next();
            if (!verifyIdToRegister(id)) {
                System.out.println("身份证号码输入有误，请重新输入！");
                continue;
            }
            System.out.println("请输入手机号：");
            String phone = sc.next();
            if (!verifyPhoneToRegister(phone)) {
                System.out.println("手机号输入有误，请重新输入！");
                continue;
            }
            users.add(new User(username, password1, id, phone));
            System.out.println("注册成功！");
            break;
        }
    }
    //验证用户名合规
    public boolean verifyUsernameToRegister(String username){
        for(User user: users){
            if(user.getUsername().equals(username)){
                System.out.println("用户名已存在，请重新输入！");
                return false;
            }
        }
        if(username.length()<3 || username.length()>15){
            System.out.println("用户名长度需在3~15之间，请重新输入！");
            return false;
        }else{
            String verLetters="abcdefghijklmnopqrstuvwsyzABCDEFGHIJKLMNOPQRSTUVWSYZ";
            String verNumbers="0123456789";
            boolean hasLetter = false;
            boolean hasNumber = false;
            for(int i = 0; i < username.length(); i++) {
                char c = username.charAt(i);
                if (verLetters.indexOf(c) != -1) {
                    hasLetter = true;
                } else if (verNumbers.indexOf(c) != -1) {
                    hasNumber = true;
                } else {
                    System.out.println("用户名仅能包含字母加数字!");
                    return false;
                }
            }
            if(hasLetter && hasNumber){
                return true;
            }else{
                return false;
            }
        }
    }

    //验证注册身份证号码
    public boolean verifyIdToRegister(String id){
        if(id.length()!=18){
            return false;
        }else if(id.charAt(0)=='0'){
            return false;
        }else if(id.charAt(17)!='x' && id.charAt(17)!='X'){
            if(id.charAt(17)<'0' || id.charAt(17)>'9'){
                return false;
            }
        }else{
            for(int i = 0; i < 16; i++) {
                if(id.charAt(i)<'0' || id.charAt(i)>'9'){
                    return false;
                }
            }
        }
        return true;
    }

    //验证身份证
    public boolean verifyPhoneToRegister(String phone){
        if(phone.length()!=11){
            return false;
        }else if(phone.charAt(0)=='0'){
            return false;
        }else {
            for (int i = 0; i < 11; i++){
                if (phone.charAt(i) < '0' || phone.charAt(i) > '9') {
                    return false;
                }
            }
        }return true;
    }
    //忘记密码服务
    public void forgetPasswordView(){
        System.out.println("请输入用户名：");
        String username = sc.next();
        User theUser = null;
        boolean nameExist = false;
        for(User user : users){
            if(user.getUsername().equals(username)){
                theUser=user;
                nameExist = true;
                break;
            }
        }
        if(!nameExist){
            System.out.println("未注册！");
            return;
        }
        System.out.println("请输入手机号：");
        String phone = sc.next();
        if(!theUser.getPhone().equals(phone)){
            System.out.println("手机号输入有误！");
            return;
        }
        System.out.println("请输入身份证号码：");
        String id = sc.next();
        if(!theUser.getId().equals(id)) {
            System.out.println("身份证号码输入有误！");
            return;
        }
        System.out.println("请输入新密码：");
        String password = sc.next();
        theUser.setPassword(password);
        System.out.println("密码修改成功！");
    }

}
