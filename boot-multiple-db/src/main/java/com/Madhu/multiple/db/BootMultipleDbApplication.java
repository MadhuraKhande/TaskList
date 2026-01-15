package com.Madhu.multiple.db;

import com.Madhu.multiple.db.mongo.data.Department;
import com.Madhu.multiple.db.mongo.repository.DepartmentRepo;
import com.Madhu.multiple.db.mysql.entity.User;
import com.Madhu.multiple.db.mysql.repository.UserRepo;
import com.Madhu.multiple.db.postgres.entity.College;
import com.Madhu.multiple.db.postgres.repository.CollegeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BootMultipleDbApplication implements CommandLineRunner

{
	@Autowired
	private UserRepo userRepo;
	@Autowired
	private CollegeRepo collageRepo;
	@Autowired
	private DepartmentRepo departmentRepo;

	public static void main(String[] args) {
		SpringApplication.run(BootMultipleDbApplication.class, args);}

		@Override
		public void run(String...args) throws Exception{

			User admin=User.builder()
					.email("khandeMina2001@gmail.com")
					.password("2001")
					.username("Mina")
					.build();
			User save = userRepo.save(admin);
			System.out.println("User is created" + save.getId());

			College college=College.builder()
					.collegeName("DYPatil")
					.collageAddress("Pune")
					.collageEmail("DYPatil@gmail.com")
					.collagePhone("344565")
					.build();
			College save1 =collageRepo.save(college);
			System.out.println("Collage is Created " + save1.getId());

			Department department =Department.builder()
					.name("IT")
					.build();
			Department save2 = departmentRepo.save(department);
			System.out.println("Department is created "+save2.getId());

			Department department1 =Department.builder()
					.name("Electrical")
					.build();
			Department save3 = departmentRepo.save(department1);
			System.out.println("Department is created "+save3.getId());


		}


}
