import jakarta.persistence.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class StudentDao {
    @PersistenceContext
    private EntityManager em;

    public Student find(Long id) {
        return em.find(Student.class, id);
    }

    public Student create(Student student) {
        em.persist(student);
        return student;
    }

    public Student update(Student student) {
        return em.merge(student);
    }

    public void delete(Long id) {
        Student s = em.find(Student.class, id);
        if (s != null) {
            em.remove(s);
        }
    }
}
