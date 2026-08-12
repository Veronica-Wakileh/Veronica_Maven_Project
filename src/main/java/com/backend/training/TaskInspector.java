package com.backend.training;
import java.lang.reflect.*;

public class TaskInspector {

    Class<?> clazz;

    public void inspectObject(Object obj){
        clazz = obj.getClass();
        System.out.println("Class Name: " + clazz.getSimpleName());
        if (!(obj instanceof DataTask)){
            System.out.println("This Object is Not Supported!");
            return ;
        } else {
            System.out.println("Description: " + ((DataTask) obj).getDescription());

            try {

                Field field = clazz.getDeclaredField("description");
                field.setAccessible(true);
                System.out.println("Description: " + field.get(obj));
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
