package Spring_JPA.First;

import Spring_JPA.First.model.Student;
import Spring_JPA.First.repo.repo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class FirstApplication {

	public static void main(String[] args) {
		ApplicationContext app = SpringApplication.run(FirstApplication.class, args);
		Student s1 = app.getBean(Student.class);
		Student s2 = app.getBean(Student.class);
		Student s3 = app.getBean(Student.class);

		repo r = app.getBean(repo.class);

		s1.setSid(1);
		s1.setName("Arun");
		s1.setMarks(99);

		s2.setSid(2);
		s2.setName("Varun");
		s2.setMarks(98);

		s3.setSid(3);
		s3.setName("Karun");
		s3.setMarks(90);

		r.save(s1);
		r.save(s2);
		r.save(s3);

		List<Student> s = r.findAll();
		for(Student stu : s) {
			System.out.println(stu.getSid()+" : "+stu.getName());
		}

		System.out.println(r.findById(2));
	}

}
