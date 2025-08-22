package in.companyname.repo;

import org.springframework.data.repository.CrudRepository;

import in.companyname.entity.Book;

public interface IBookRepository extends CrudRepository<Book, Integer>{

}
