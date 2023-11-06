package smoketest.listeners;

import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;

/**
 *
 *
 * @author fujc-dev@qq.com
 * @date: 2023年11月06日 11:10
 */

public class MyApplicationListenerImpl implements ApplicationListener {

	@Override
	public void onApplicationEvent(ApplicationEvent event) {
		System.out.println(event);
	}
}
