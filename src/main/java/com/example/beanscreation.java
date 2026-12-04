package com.example;

import org.springframework.beans.factory.config.BeanPostProcessor;
public class beanscreation implements BeanPostProcessor{

    @Override
    public Object postProcessBeforeInitialization(
            Object bean, String beanName
    ){
        System.out.println("postProcessBeforeInitialization");
        return bean;
    }

 @Override
 public  Object postProcessAfterInitialization(
        Object bean, String beanName){
        System.out.println("postProcessAfterInitialization");
        return bean;
 }
}
