package com.StudentManagement;

import java.util.ArrayList;

public class ArrayUtils {
    private ArrayUtils() {

    }

    public static int findIndexById(ArrayList<Student> students, int id){
        //遍历查询
        for (int i = 0 ;i < students.size(); i ++){
            if(id == students.get(i).getId()){
                return i;
            }
        }
        return -1;
    }
}
