package smoketest.initializers;

import java.io.IOException;
import org.springframework.boot.context.TypeExcludeFilter;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.type.classreading.MetadataReader;
import org.springframework.core.type.classreading.MetadataReaderFactory;

/**
 * 扫描之前、应用程序初始化之前。扫描是Spring容器创建之后，调用refresh()方法之后才执行的
 *
 * @author fujc-dev@qq.com
 * @date: 2023年11月09日 13:46
 */
public class MyTypeExcludeFilterApplicationContextInitializer implements ApplicationContextInitializer {

	@Override
	public void initialize(ConfigurableApplicationContext applicationContext) {
		applicationContext.getBeanFactory().registerSingleton("typeExcludeFilter1", new TypeExcludeFilter() {
			@Override
			public boolean match(MetadataReader metadataReader, MetadataReaderFactory metadataReaderFactory) throws IOException {
				return metadataReader.getClassMetadata().getClassName().equals("smoketest.services.MyService1");
			}
		});
	}
}
