package com.demo.test;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.ResourceBundleMessageSource;
public class TestLocalization {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		MessageSource ms = (MessageSource)ctx.getBean(ResourceBundleMessageSource.class);
		System.out.println("1.Marathi\n2.English US\n3.English UK\n4.Others\nChoice");
		int choice = sc.nextInt();
		Locale locale = null;
		switch(choice) {
			case 1:{
				locale = new Locale("marathi","ind");
				System.out.println("Country name:"+locale.getCountry()+"Language:"+locale.getLanguage());
				break;
			}
			case 2:{
				locale = Locale.US;
				System.out.println("Country name:"+locale.getCountry()+"Language:"+locale.getLanguage());
				break;
			}
			case 3:{
				locale = Locale.UK;
				System.out.println("Country name:"+locale.getCountry()+"Language:"+locale.getLanguage());
				break;
			}
		}
		String msg1 = ms.getMessage("msg.pay",null, locale);
		String welcomemsg = ms.getMessage("msg.welcome", null, locale);
		String billmsg = ms.getMessage("msg.billmsg",null, locale);
		String currency = ms.getMessage("msg.currency", null, locale);
		
		System.out.println(msg1);
		System.out.println(welcomemsg);
		System.out.println(billmsg);
		System.out.println(currency);
		
		double amount=sc.nextDouble();
        System.out.println("Your bill amount : "+ amount+" "+currency+"is receieved");
	}
}
