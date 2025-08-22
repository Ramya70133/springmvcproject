package  com.pack3;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class CustomerController {
	
	@RequestMapping("/addCustomer")
	public String addCustomer(@ModelAttribute ("cm1") Customer cm) {
		
		return "update" ;
		
	}

}