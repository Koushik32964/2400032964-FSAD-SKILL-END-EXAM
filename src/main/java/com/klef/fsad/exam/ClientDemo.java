package com.klef.fsad.exam;

import java.util.Scanner;
import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
  public static void main(String args[])
  {
      ClientDemo demo = new ClientDemo();
      demo.addProject();
      demo.displayProject();
  }

  
  public void addProject()
  {
      Configuration cfg = new Configuration();
      cfg.configure("hibernate.cfg.xml");
      
      SessionFactory sf = cfg.buildSessionFactory();
      
      Session session = sf.openSession();
      
      Project p = new Project();
      p.setName("AI Project");
      p.setDescription("Machine Learning System");
      p.setDate(new Date());
      p.setStatus("Active");
      
      Transaction t = session.beginTransaction();
      
      session.persist(p);   
      
      t.commit();
      
      System.out.println("Project Inserted Successfully");
      System.out.println("Generated ID = " + p.getId());
      
      session.close();
      sf.close();
  }

 
  public void displayProject()
  {
      Configuration cfg = new Configuration();
      cfg.configure("hibernate.cfg.xml");
      
      SessionFactory sf = cfg.buildSessionFactory();
      
      Session session = sf.openSession();
      
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter Project ID:");
      int id = sc.nextInt();
      
      Project p = session.find(Project.class, id);
      
      if(p != null)
      {
          System.out.println("Project Found:");
          System.out.println("ID = " + p.getId());
          System.out.println("Name = " + p.getName());
          System.out.println("Description = " + p.getDescription());
          System.out.println("Date = " + p.getDate());
          System.out.println("Status = " + p.getStatus());
      }
      else
      {
          System.out.println("Project ID Not Found");
      }
      
      session.close();
      sc.close();
      sf.close();
  }
}