package smoketest.listeners;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringApplicationRunListener;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

/**
 * 功能描述
 *
 * @author fujc-dev@qq.com
 * @date: 2023年11月06日 11:07
 */

public class MySpringApplicationRunListenerImpl implements SpringApplicationRunListener {


	private final SpringApplication application;
	private final String[] args;

	public MySpringApplicationRunListenerImpl(SpringApplication sa, String[] args) {
		this.application = sa;
		this.args = args;
	}

	//刚执行run方法时
	@Override
	public void starting() {
		System.out.println("starting");
	}

	//环境建立好时候
	@Override
	public void environmentPrepared(ConfigurableEnvironment environment) {
		System.out.println("environmentPrepared");
	}
	//上下文建立好的时候
	@Override
	public void contextPrepared(ConfigurableApplicationContext context) {
		System.out.println("contextPrepared");
	}
	//上下文载入配置时候
	@Override
	public void contextLoaded(ConfigurableApplicationContext context) {
		System.out.println("contextLoaded");
	}

	@Override
	public void started(ConfigurableApplicationContext context) {
		System.out.println("started");
	}

	@Override
	public void running(ConfigurableApplicationContext context) {
		System.out.println("running");
	}

	@Override
	public void failed(ConfigurableApplicationContext context, Throwable exception) {
		System.out.println("failed");
	}
}
