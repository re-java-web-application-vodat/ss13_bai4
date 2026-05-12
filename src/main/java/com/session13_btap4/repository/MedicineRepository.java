package com.session13_btap4.repository;

import com.session13_btap4.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findExpiredMedicines() {

        Session session = sessionFactory.openSession();

        try {

            String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

            Query<Medicine> query = session.createQuery(hql, Medicine.class);

            query.setParameter("currentDate", LocalDate.now());

            return query.getResultList();

        } finally {
            session.close();
        }
    }
}
