package smoketest.runners;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * 功能描述
 *
 * @author fujc-dev@qq.com
 * @date: 2023年11月06日 15:48
 */
@Component
public class MyApplicationRunner implements ApplicationRunner {

	@Override
	public void run(ApplicationArguments args) throws Exception {
		// ApplicationArguments 将传进来的参数进行相对于的分类解析
		// args.getNonOptionArgs() 拿到没有加--的[k2=v2]
		System.out.println(args.getNonOptionArgs());
		// 拿到所有的参数
		for (String sourceArg : args.getSourceArgs()) {
			System.out.println(sourceArg);
		}
		// 只能拿到有横线的
		System.out.println(args.getOptionNames());
		System.out.println(args.getOptionValues("k1"));
	}
}
