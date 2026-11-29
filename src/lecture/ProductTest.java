package lecture;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
//import static org.junit.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;

public class ProductTest {
	
	@Test // annotation indicates this is a test method to be run
	@DisplayName(value ="stock test")
	void inStockTest() {
	Product product = new Product(100, 5.26f);
	assertTrue(product.inStock());
	}
	
	@Test
	@ParameterizedTest
	@ValueSource(ints = {0 , 1})
	void outOfStockTest() {
	Product product = new Product(0, 5.26f);
	assertFalse(product.inStock());
	}
	


}
