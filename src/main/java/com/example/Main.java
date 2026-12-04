package com.example;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

//        Student student = new Student("esraa",1);
//
//        Studentrepo spp=new Studentrepo();
//        service scv=new service(spp);
//        controller controller1=new controller(scv);
//
//        System.out.println(spp);





        ApplicationContext context = new ClassPathXmlApplicationContext("XML.xml");
        Studentrepo repo =context.getBean( Studentrepo.class);
        Studentrepo repo2 =context.getBean( Studentrepo.class);
        service s =context.getBean( service.class);
        service s2=context.getBean( service.class);
        controller controller = context.getBean(controller.class);
        controller controller2 = context.getBean(controller.class);

        System.out.println(repo);
        System.out.println(repo2);
        System.out.println(s);
        System.out.println(s2);
        System.out.println(controller);
        System.out.println(controller2);



//
//
//        var appco=new GenericApplicationContext();
//        appco.registerBean("controller",controller.class);
//        appco.registerBean("service",service.class, define -> define.setInitMethodName("customInit"));
//
//        appco.registerBean("Studentrepo",Studentrepo.class);
//        appco.registerBean("beanscreation", beanscreation.class);
//
//        appco.refresh();
//        controller cn = appco.getBean("controller", controller.class);
//        service si = appco.getBean("service", service.class);
//        controller cn2 = appco.getBean("controller", controller.class);
//        Studentrepo ro = appco.getBean("Studentrepo", Studentrepo.class);
//        beanscreation bc = appco.getBean("beanscreation", beanscreation.class);
//        System.out.println(cn);
//        System.out.println(cn2);
//        System.out.println(si);
//        System.out.println(ro);
//        service s1 = appco.getBean("service", service.class);
//
//
//
//
//        System.out.println(s1);
//        System.out.println(s2);
//
//        System.out.println(bc);
//        appco.close();



        var context1 = new ClassPathXmlApplicationContext("3.xml");
        imp3 obj = context1.getBean("imp3", imp3.class);
        context1.close();
    }






        }


