package org.example.puestamarchahibernateintellij;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;

public class TestConexionHibernate {
    public static void main(String[] args) {

        //-----------conexion mysql-----------
        try {
            //creo un objeto configuration que cargará el fichero hibernate-mysql.cfg.xml
            Configuration cfgMySQL = new Configuration();
            cfgMySQL.configure("hibernate-mysql.cfg.xml");

            //creo un serviceRegistry aplicando todas las propiedades del fichero xml
            ServiceRegistry srMySQL = new StandardServiceRegistryBuilder()
                    .applySettings(cfgMySQL.getProperties())
                    .build();

            //creo una sessionfactory para mysql (la fabrica que generará sesiones/ conexiones)
            SessionFactory sfMySQL = cfgMySQL.buildSessionFactory(srMySQL);

            //abro una sesion (una conexión real con mysql)
            Session sMySQL = sfMySQL.openSession();

            //inicio una transaccion (aunque no hagamos nada, sirve para comprobar conexion)
            sMySQL.beginTransaction();
            System.out.println("Conexión correcta con MySQL (practica)");
            sMySQL.getTransaction().commit();

            //cierro sesion y sessionfactory para liberar recursos
            sMySQL.close();
            sfMySQL.close();

        } catch (Exception e) {
            System.out.println("ERROR al conectar con MySQL");
            e.printStackTrace();
        }

        //-----------conexion postgresql-----------
        try {
            //cargar la configuracion de hibernate-postgres.cfg.xml
            Configuration cfgPG = new Configuration();
            cfgPG.configure("hibernate-postgres.cfg.xml");

            //crear el serviceRegistry aplicando las propiedades del xml (url, usuario, etc)
            ServiceRegistry srPG = new StandardServiceRegistryBuilder()
                    .applySettings(cfgPG.getProperties())
                    .build();

            //crear la sessionfactory para postgresql
            SessionFactory sfPG = cfgPG.buildSessionFactory(srPG);

            //abrir una sesion (conexion real con postgres)
            Session sPG = sfPG.openSession();

            //iniciar transaccion para probar la conexion
            sPG.beginTransaction();
            System.out.println("Conexión correcta con PostgreSQL (practica)");
            sPG.getTransaction().commit();

            //cerrar sesion y sessionfactory
            sPG.close();
            sfPG.close();

        } catch (Exception e) {
            System.out.println("ERROR al conectar con PostgreSQL");
            e.printStackTrace();
        }

    }
}
