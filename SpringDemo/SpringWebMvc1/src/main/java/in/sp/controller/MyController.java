package in.sp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyController 
{
 // @RequestMapping("/helloPage")
 // @RequestMapping(value = "/helloPag",method=RequestMethod.GET)
	@GetMapping("/helloPage")
  public ModelAndView myhellopage() 
  {
		System.out.println("myhello method() is executed");
		ModelAndView mav=new ModelAndView("hello");
		//mav.setViewName("hello.jsp");
		return mav;
		
  }
}
