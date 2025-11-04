import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentDao dao;

    @Override
    @Transactional
    public void enrollStudent(Student s) {
        dao.create(s);
        // maybe some extra operations
    }

    @Override
    @Transactional
    public void updateDepartment(Long id, String dept) {
        Student s = dao.find(id);
        if (s != null) {
            s.setDepartment(dept);
            dao.update(s);
        }
    }

    @Override
    @Transactional(noRollbackFor = IllegalArgumentException.class) 
    public void deleteStudent(Long id) {
        dao.delete(id);
    }
}
