package com.sitch.crudApp;

import com.sitch.crudApp.Repository.ProductDao;
import com.sitch.crudApp.entity.Product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class CrudAppApplication {

	public static void main(String[] args) {

		SpringApplication.run(CrudAppApplication.class, args);
	}
	@Bean
	public CommandLineRunner commandLineRunner(ProductDao dao){
		return runner->{
			updateData(dao);
		};
	}
	public void saveData(ProductDao dao){
		Product obj1 = new Product("Spear" , 350) ;
		dao.save(obj1);
		System.out.println("Save complete");
	}
	public void deleteData(ProductDao dao){
		int id = 2 ;
		dao.delete(id);
		System.out.println("Delete complete");
	}
	public void getData(ProductDao dao){
		int id = 1 ;
		Product product = dao.get(id) ;
		System.out.println(product);
	}
	public void getAllData(ProductDao dao){
		List<Product> data = dao.getAll() ;
		for(Product product : data){
			System.out.println(product);
		}
	}
	public void updateData(ProductDao dao){
		int id = 1 ;
		Product myProduct = dao.get(id) ;
		myProduct.setName("helmet");
		myProduct.setPrice(3450);
		dao.update(myProduct);
		System.out.println("update complete");
	}


}
