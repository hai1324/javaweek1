package com.StudentManagement;

import java.util.ArrayList;
import java.util.Scanner;

import java.util.Random;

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
        int i=0;
        while(i < 3){
            String verifyCode=createRandomCode();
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
                continue;
            }
            int isValid = validateUser(username, password);
            if(isValid==0){
                System.out.println("登录成功！");
                new StudentView().start();
                break;
            }else if(isValid==-1){
                i++;
                System.out.println("密码错误，您还有"+(3-i)+"次登录机会，请重新输入！");
            }else{
                System.out.println("用户名不存在，请先注册！按1继续选择登录，按2前往注册。");
                int choice=sc.nextInt();
                if(choice==2){
                    registerView();
                }
            }
        }
        System.out.println("今日错误次数过多，请明日再来！");
    }
    //验证用户名和密码
    public int validateUser(String username, String password){
        boolean nameTrue = false;
        for(User user : users){
            if(user.getUsername().equals(username)){
                nameTrue = true;
                if(user.getPassword().equals(password)){
                    return 0;
                }
            }
        }if(!nameTrue){
            return 1;
        }
        return -1;
    }
    //验证码生成
    public String createRandomCode(){
        StringBuilder alp=new StringBuilder("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ");
        StringBuilder num=new StringBuilder("0123456789");
        StringBuilder code= new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            code.append(alp.charAt(random.nextInt(alp.length())));
        }
        code.setCharAt(random.nextInt(4),num.charAt(random.nextInt(num.length())));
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
            String verLetters="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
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
            }else if(!hasLetter){
                System.out.println("用户名不能纯数字，必须包含字母！");
            }else{
                System.out.println("用户名不能纯字母，必须包含数字！");

            }
            return false;
        }
    }

    //验证注册身份证号码
    public boolean verifyIdToRegister(String id){
        if(id.length()!=18){
            System.out.println("身份证必须18位！");
            return false;
        }
        if(id.charAt(0)=='0'){
            System.out.println("身份证不能以0开头！");
            return false;
        }
        for(int i = 0; i < 17; i++) {
            if(id.charAt(i)<'0' || id.charAt(i)>'9') {
                return false;
            }
        }
        if(id.charAt(17)!='x' && id.charAt(17)!='X'){
            if(id.charAt(17)<'0' || id.charAt(17)>'9'){
                return false;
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
        System.out.println("请输入身份证号码：");
        String id = sc.next();
        if(!theUser.getPhone().equals(phone)||!theUser.getId().equals(id)){
            System.out.println("身份信息不匹配！");
            return;
        }
        System.out.println("请输入新密码：");
        String password1 = sc.next();
        System.out.println("请再次输入新密码：");
        String password2 = sc.next();
        if(!password1.equals(password2)) {
            System.out.println("两次输入密码不一致，请重新输入！");
            return;
        }
        theUser.setPassword(password1);
        System.out.println("密码修改成功！");
    }
}
