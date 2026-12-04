package com.example;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class service implements BeanNameAware, InitializingBean, DisposableBean
{
    private Studentrepo studentrepo;
//    public service()
//    {
//        this.studentrepo = studentrepo;
//        System.out.printf("first");
//
//    }


    @Override
    public void setBeanName(String name) {
        System.out.println(name);
        System.out.println("third");
    }

    public service(Studentrepo studentrepo) {
        System.out.printf("first");
        this.studentrepo = studentrepo;
        System.out.println("sec");

    }


    @Override
    public void afterPropertiesSet() {
        System.out.println("afterPropertiesSet()");
    }

    public void customInit() {
        System.out.println("intialization");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("destruction");
    }
}


