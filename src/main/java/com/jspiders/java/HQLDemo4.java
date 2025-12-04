package com.jspiders.java;

public class HQLDemo4 {
    public static void main(String[] args) {
        //load configuration
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");

        //build session factory
        SessionFactory sessionFactory = config.buildSessionFactory();
        System.out.println("sessionFactory created..");

        //step:1->get criteriaBuilder
        HibernateCriteriaBuilder cd = session.getCriteriaBuilder();

        //step:2 ->create Dynamic-Query using CriteriaBuilder with Entity class
        JpaCriteriaQuery<Movie>query =cb.createQuery(Movie.class);

        //step:3 ->define the table name
        JpaCriteriaQuery<Movie>table = query.from(Movie.class);

        //Step:4-> Define the conditions/criteria/predicates
        JpaPredicate condition1 =cd.equal(table.get("status").MovieStatus.AVAILABLE);

        //step:5->Build the query using table and conditions
        query.select(table).where(condition1);

        Query<Movie>query1=session.createQuery(query);
        List<Movie> resultList = query1.getResultList();

        for(Movie mov : )



        //close session
        session.close();
        System.out.println("session closed..");
        //close session factory
        sessionFactory.close();
        System.out.println("sessionFactory closed..");

        System.out.println("Program ends...");
    }
}


