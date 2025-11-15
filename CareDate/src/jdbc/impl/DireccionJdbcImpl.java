package jdbc.impl;

import model.Direccion;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class DireccionJdbcImpl extends Conexion<Direccion> implements DireccionJdbc {

    private static DireccionJdbcImpl direccionJdbc;
    private SessionFactory sessionFactory;


    private DireccionJdbcImpl() {

        sessionFactory = new org.hibernate.cfg.Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Direccion.class)
                .buildSessionFactory();
    }


    public static DireccionJdbcImpl getInstance() {
        if (direccionJdbc == null) {
            direccionJdbc = new DireccionJdbcImpl();
        }
        return direccionJdbc;
    }

    @Override
    public boolean save(Direccion direccion) {
        Session session = sessionFactory.getCurrentSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            session.save(direccion);

            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("❌ Error al guardar dirección: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Direccion findById(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        Direccion direccion = null;

        try {

            session.beginTransaction();


            direccion = session.get(Direccion.class, id);


            session.getTransaction().commit();
        } catch (Exception e) {
            System.out.println("❌ Error al encontrar dirección por ID: " + e.getMessage());
        }
        return direccion;
    }

    @Override
    public List<Direccion> findAll() {
        Session session = sessionFactory.getCurrentSession();
        List<Direccion> direcciones = null;

        try {

            session.beginTransaction();


            direcciones = session.createQuery("from Direccion", Direccion.class).getResultList();


            session.getTransaction().commit();
        } catch (Exception e) {
            System.out.println("❌ Error al obtener todas las direcciones: " + e.getMessage());
        }
        return direcciones;
    }


    public boolean guardarRelacionPacienteDireccion(int idPaciente, int idDireccion) {
        Session session = sessionFactory.getCurrentSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();


            String query = "INSERT INTO relDirPac (idRelDirPac, idDireccion, idPaciente) VALUES (:idRelDirPac, :idDireccion, :idPaciente)";
            session.createQuery(query)
                    .setParameter("idRelDirPac", (int) (Math.random() * 1000000))
                    .setParameter("idDireccion", idDireccion)
                    .setParameter("idPaciente", idPaciente)
                    .executeUpdate();


            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("❌ Error al insertar relación dirección-paciente: " + e.getMessage());
            return false;
        }
    }


    public void cerrar() {
        sessionFactory.close();
    }
}
