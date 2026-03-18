package kr.dbas.psychologyvrsocket.controller;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@RequestMapping("/")
@Controller
public class BaseController {

	/**
	 * Common ModelAndView
	 */
	public ModelAndView getModelAndView(HttpServletRequest request) {
		ModelAndView mav = new ModelAndView();
		
		HttpSession session = request.getSession();
		mav.addObject("userId", session.getAttribute("userId"));
		mav.addObject("sessionId", session.getAttribute("sessionId"));
		
		return mav;
	}
	
	public static Map<String, Object> getParameterMap(HttpServletRequest request) {
		Map<String, Object> map = new HashMap<String, Object>();
		Enumeration param = request.getParameterNames();
		while(param.hasMoreElements()) {
			String name = param.nextElement().toString();
			String value = request.getParameter(name);
			map.put(name, value);
		}
					
        System.out.println("ParamMap : " + map);
        
		return map;
	}
	

}
