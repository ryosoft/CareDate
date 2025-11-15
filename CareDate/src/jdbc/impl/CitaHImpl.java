package jdbc.impl;

import model.Cita;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class CitaHImpl extends Conexion<Cita> implements CitaH {

    private static CitaHImpl instancia;
    private SessionFactory sessionFactory;



    public CitaHImpl() {

        sessionFactory = new org.hibernate.cfg.Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Cita.class)
                .buildSessionFactory();
    }

    public static CitaHImpl getInstance() {
        if (instancia == null) {
            instancia = new CitaHImpl();
        }
        return instancia;
    }

    @Override
    public boolean agendarCita(Cita cita) {
        Session session = sessionFactory.getCurrentSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            session.save(cita);

            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("❌ Error al agendar cita: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminarCita(int idCita) {
        Session session = sessionFactory.getCurrentSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();


            Cita cita = session.get(Cita.class, idCita);

            if (cita != null) {

                session.delete(cita);
                transaction.commit();
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("❌ Error al eliminar cita: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Cita> obtenerCitasPorPaciente(int idPaciente) {
        Session session = sessionFactory.getCurrentSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();


            List<Cita> citas = session.createQuery("from Cita where idPaciente = :idPaciente", Cita.class)
                    .setParameter("idPaciente", idPaciente)
                    .getResultList();


            transaction.commit();
            return citas;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("❌ Error al obtener citas: " + e.getMessage());
            return null;
        }
    }

    public List<Cita> findByClinica(int idClinica) {
        Session session = sessionFactory.getCurrentSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();


            List<Cita> citas = session.createQuery("from Cita where idClinica = :idClinica", Cita.class)
                    .setParameter("idClinica", idClinica)
                    .getResultList();


            transaction.commit();
            return citas;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("❌ Error al buscar citas por clínica: " + e.getMessage());
            return null;
        }
    }

    public void cerrar() {
        sessionFactory.close();
    }
}
