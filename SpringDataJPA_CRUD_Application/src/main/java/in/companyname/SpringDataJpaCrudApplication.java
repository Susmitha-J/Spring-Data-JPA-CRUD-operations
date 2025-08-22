package in.companyname;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.companyname.entity.Book;
import in.companyname.repo.IBookRepository;

@SpringBootApplication
public class SpringDataJpaCrudApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cntxt = SpringApplication.run(SpringDataJpaCrudApplication.class, args);
		
		IBookRepository repo = cntxt.getBean(IBookRepository.class);
		
		System.out.println(repo.getClass().getName());
		
		Book b = new Book();
		b.setBookId(100);
		b.setBookName("testbook");
		b.setBookPrice(10.00);
		
		repo.save(b);
	}	
}
