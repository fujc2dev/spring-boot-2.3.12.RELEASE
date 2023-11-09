package smoketest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import smoketest.services.MyService;

/**
 * 功能描述
 *
 * @author fujc-dev@qq.com
 * @date: 2023年11月09日 13:52
 */
@Controller
public class MyController {

	@Autowired
	private MyService service;

	@RequestMapping("/test")
	@ResponseBody
	public String test() {
		return service.test();
	}
}
