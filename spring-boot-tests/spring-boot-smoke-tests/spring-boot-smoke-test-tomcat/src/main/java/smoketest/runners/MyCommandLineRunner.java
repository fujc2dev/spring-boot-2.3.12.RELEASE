package smoketest.runners;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 功能描述
 *
 * @author fujc-dev@qq.com
 * @date: 2023年11月06日 15:48
 */
@Component
public class MyCommandLineRunner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		System.out.println(String.join(",", args));
	}
}
