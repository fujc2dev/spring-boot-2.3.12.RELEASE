/*
 * Copyright 2012-2019 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package smoketest;

import java.io.IOException;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.TypeExcludeFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.core.type.classreading.MetadataReader;
import org.springframework.core.type.classreading.MetadataReaderFactory;

@SpringBootApplication
public class SampleTomcatApplication {

	private static Log logger = LogFactory.getLog(SampleTomcatApplication.class);

	@Bean
	protected ServletContextListener listener() {
		return new ServletContextListener() {

			@Override
			public void contextInitialized(ServletContextEvent sce) {
				logger.info("ServletContext initialized");
			}

			@Override
			public void contextDestroyed(ServletContextEvent sce) {
				logger.info("ServletContext destroyed");
			}

		};
	}

	/**
	 * 这里我们注入了一个 TypeExcludeFilter的Bean，按理来说。我们的MyController在注入MyService的时候会报错。
	 * 但是，在实际运行的时候，其实没有生效。为什么？
	 * 这里有一个Spring在解析的时候的先后顺序。
	 * 我们都知道Spring的refresh()时，后置处理器在加载Configuration时，处理是有先后顺序的。
	 * 可以从过查看：ConfigurationClassPostProcessor
	 * @return
	 */
	@Bean
	public TypeExcludeFilter typeExcludeFilter() {
		return new TypeExcludeFilter() {
			@Override
			public boolean match(MetadataReader metadataReader, MetadataReaderFactory metadataReaderFactory) throws IOException {
				return metadataReader.getClassMetadata().getClassName().equals("smoketest.services.MyService");
			}
		};
	}

	public static void main(String[] args) {
		SpringApplication.run(SampleTomcatApplication.class, args);

	}

	/**
	 * 问题：
	 * 我在环境变量设置的server.port 在哪里生效的？
	 * springboot加载环境变量
	 * application.properties在哪里生效的？
	 * ConfigFileApplicationListener
	 */

	/**
	 * SpringBoot中的常用条件注解有:
	 * 1.ConditionalOnBean: 是否存在某个某类或某个名字的Bean
	 * 2.ConditionalOnMissingBean: 是否缺失某个某类或某个名字的Bean
	 * 3.ConditionalOnSingleCandidate: 是否符合指定类型的Bean只有一个
	 * 4.ConditionalOnClass: 是否存在某个类
	 * 5.ConditionalOnMissingClass: 是否缺失某个类
	 * 6.ConditionalOnExpression: 指定的表达式返回的是true还是false，SpringEL表达式
	 * 7.ConditionalOnJava: 判断Java版本
	 * 8.ConditionalOnWebApplication: 当前应用是不是一个Web应用
	 * 9.ConditionalOnNotWebApplication: 当前应用不是一个Web应用
	 * 10.ConditionalOnProperty: Environment中是否存在某个属性
	 */

}
