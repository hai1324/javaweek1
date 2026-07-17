package com.StudentManagement;

import java.util.Scanner;
import java.util.ArrayList;

public class StudentView {
    Scanner sc = new Scanner(System.in);
    //创建一个数组，存储学生对象
    ArrayList<Student> students = new ArrayList<>();
    public void start(){
        while (true){
            System.out.println("--------------------------学生管理系统-------------------------");
            System.out.println("1.添加学生");
            System.out.println("2.修改学生");
            System.out.println("3.删除学生");
            System.out.println("4.查看学生");
            System.out.println("5.退出系统");
            System.out.print("请选择（1-5）：");
            int num=sc.nextInt();
            switch (num){
                case 1:
                    addStudent();
                    break;
                case 2:
                    updateStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    findAllStudent();
                    break;
                case 5:
                    System.out.println("-------------------------------------------------------------");
                    System.out.println("是否退出?按0为退出/按9为取消");
                    int key = sc.nextInt();
                    if (key == 0) {
                        System.out.println("再见,欢迎再来");
                        return;//结束方法
                    } else if (key == 9) {
                        break;
                    }
                default:
                    System.out.println("输入有误，请重新输入！");
            }
        }
    }

    private void findAllStudent(){
        System.out.println("-------------------------------------------------------------");
        System.out.println("学号"+"\t"+"姓名"+"\t"+"年龄"+"\t"+"性别");
        /*
          排序是为了防止:删除完之后再重新添加之前删除的序号对应的学生而发生乱序的情况
        */
        students.sort((s1,s2)->s1.getId()-s2.getId());
        //如果count为0（没有学生）
        if(students.isEmpty()){
            System.out.println("对不起，现在班级没有学生，待开班。。。。。。");
        }else{
            //有学生，正常遍历
            for (Student stu : students) {
                System.out.println(stu.getId()+"\t"+stu.getName()+"\t"+stu.getAge()+"\t"+stu.getGender());
            }
        }
    }

    private void deleteStudent(){
        System.out.println("-------------------------------------------------------------");
        //1.输入要删除的学生学号
        System.out.println("请您输入要删除的学生学号:");
        int id = sc.nextInt();
        //2.根据id查询学生对应的索引位置
        int removeIndex = ArrayUtils.findIndexById(students, id);
        if(removeIndex == -1){
            System.out.println("对不起，您输入的学号不存在，请重新输入！");
            return;
        }

        //复制被删除元素前面一部分
        //src：源数组 → students（要复制数据的原数组）
        //srcPos：源数组起始复制下标 → 0 从数组第 0 位开始拿元素
        //dest：目标数组 → newStudents（复制到这个新数组里）
        //destPos：目标数组存放起始下标 → 0 从新数组 0 号位置开始放
        //length：要复制多少个元素 → removeIndex 一共复制 removeIndex 个元素
//        System.arraycopy(students,0,newStudents,0,removeIndex);
//        //再复制被删除元素后面一部分
//        System.arraycopy(students,removeIndex+1,newStudents,removeIndex,students.length-removeIndex-1);

//        //将新数组的地址值给老数组
//        students = newStudents;
//        //删除完之后count--
//        count--;
        students.remove(removeIndex);
        System.out.println("删除成功");
    }

    private void updateStudent(){
        System.out.println("-------------------------------------------------------------");
        //1.录入要修改的学生学号  id
        System.out.println("请您输入要修改的学生学号:");
        int id = sc.nextInt();
        /*
          2.注意:修改完之后不能直接将id当成索引去存储新的学生对象
            原因:id和学生在数组中的索引不是对应的
            解决:根据id查询对应的学生在数组中的索引位置
         */
        int updateIndex = ArrayUtils.findIndexById(students,id);
        if(updateIndex == -1){
            System.out.println("对不起，您输入的学号不存在，请重新输入！");
            return;
        }
        System.out.println("请您输入学生姓名:");
        String name = sc.next();
        System.out.println("请您输入学生年龄:");
        int age = sc.nextInt();
        System.out.println("请您输入学生性别:");
        String sex = sc.next();
        Student student = new Student(id, name, age, sex);
        students.set(updateIndex,student);
        System.out.println("修改成功!!!");
    }

    private void addStudent(){
        System.out.println("-------------------------------------------------------------");
        //1.键盘录入学生信息
        System.out.println("请您输入学生学号：");
        int id = sc.nextInt();
        Boolean exist = false;
        for(Student s:students){
            if(s.getId()==id){
                System.out.println("该学号已存在，请重新输入！");
                exist = true;
                break;
            }
        }
        if(exist){
            return;
        }
        System.out.println("请您输入学生姓名：");
        String name = sc.next();
        System.out.println("请您输入学生年龄：");
        int age = sc.nextInt();
        System.out.println("请您输入学生性别：");
        String gender = sc.next();
        //2.将学生信息封装到对象中
        Student student = new Student(id,name,age,gender);
        //3.将封装好的对象放到students数组中
        students.add(student);
        //4.记录存储了多少个对象
        System.out.println("添加成功！！");
    }
}
