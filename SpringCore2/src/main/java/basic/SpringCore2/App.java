package basic.SpringCore2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import basic.SpringCore2.entity.F1;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
      ApplicationContext ap=new ClassPathXmlApplicationContext("spring.xml");
      F1 obj= ap.getBean(F1.class);
      System.out.println(obj);
    }
}
