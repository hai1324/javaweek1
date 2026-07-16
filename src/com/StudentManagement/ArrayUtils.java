package com.StudentManagement;

public class ArrayUtils {
    private ArrayUtils() {

    }

    public static int findIndexById(Student[] students,int id,int count){
        //遍历查询
        for (int i = 0 ;i < count ; i ++){
            if(id == students[i].getId()){
                return i;
            }
        }
        return -1;
    }
}
