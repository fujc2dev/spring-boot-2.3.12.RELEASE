/*
 * Copyright 2012-2020 the original author or authors.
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

package org.springframework.boot.autoconfigure;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.beans.factory.support.BeanNameGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.context.TypeExcludeFilter;
import org.springframework.context.annotation.AnnotationBeanNameGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScan.Filter;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import org.springframework.core.annotation.AliasFor;
import org.springframework.data.repository.Repository;

/**
 * Indicates a {@link Configuration configuration} class that declares one or more {@link Bean @Bean} methods and also triggers {@link EnableAutoConfiguration auto-configuration} and {@link ComponentScan component scanning}. This is a convenience annotation that is equivalent to declaring {@code @Configuration}, {@code @EnableAutoConfiguration} and {@code @ComponentScan}.
 *
 * @author Phillip Webb
 * @author Stephane Nicoll
 * @author Andy Wilkinson
 * @since 1.2.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Inherited
// SpringBootApplication ==> Configuration ==> Component
// 表示它是一个Spring的Configuration
@SpringBootConfiguration
// EnableAutoConfiguration 会导入AutoConfigurationImportSelector类
// 因为EnableAutoConfiguration有一个@Import注解 它会执行AutoConfigurationImportSelector的selectImports方法
@EnableAutoConfiguration
// Spring扫描Bean
@ComponentScan(excludeFilters = {
		// 我的理解是,SpringBoot帮我们开发者定义了一个TypeExcludeFilter,
		// 配置到了ComponentScan里面。
		// 我们开发者,以后可以不需要在SpringBoot的启动类上自己再加ComponentScan的排除,
		// 只需要继承TypeExcludeFilter,实现一些自己的match逻辑,
		// 在自己的TypeExcludeFilter类上加一个@Component（或其他方式）,
		// Spring容器扫描的时候,发现SpringBoot配置了TypeExcludeFilter,
		// 然后将与他关联的子类一起搞出来依次循环便利匹配。
		@Filter(type = FilterType.CUSTOM, classes = TypeExcludeFilter.class),
		// SpringBoot 自动
		// 排除配置到spring.factories里面配置的配置类标记了@Configuration
		// 检查当前扫描的类是不是 “SpringBoot 自动配置类”
		// （即是否在META-INF/spring.factories的EnableAutoConfiguration列表里），
		// 如果是，就返回true（排除这个类），避免被@ComponentScan重复扫描。
		// 哦,我大概明白了,Sprinboot 已经使用@Import扫描了spring.factories.
		// 将jar包里面的 spring.factories中配置的类都拿出来了,
		// 这个时候ConfigurationClassPostProcessor 已经创建了这些Bean了,
		// 如果再用@Configuration注解在再去扫描,就没必要了.
		// 所以,当扫描Bean的时候,检测一下如果这个bean标记了@Configuration并且出现在了spring.factories就跳过.
		@Filter(type = FilterType.CUSTOM, classes = AutoConfigurationExcludeFilter.class)
})
public @interface SpringBootApplication {

	/**
	 * Exclude specific auto-configuration classes such that they will never be applied.
	 *
	 * @return the classes to exclude
	 */
	@AliasFor(annotation = EnableAutoConfiguration.class)
	Class<?>[] exclude() default {};

	/**
	 * Exclude specific auto-configuration class names such that they will never be applied.
	 *
	 * @return the class names to exclude
	 * @since 1.3.0
	 */
	@AliasFor(annotation = EnableAutoConfiguration.class)
	String[] excludeName() default {};

	/**
	 * Base packages to scan for annotated components. Use {@link #scanBasePackageClasses} for a type-safe alternative to String-based package names.
	 * <p>
	 * <strong>Note:</strong> this setting is an alias for
	 * {@link ComponentScan @ComponentScan} only. It has no effect on {@code @Entity} scanning or Spring Data {@link Repository} scanning. For those you should add {@link org.springframework.boot.autoconfigure.domain.EntityScan @EntityScan} and {@code @Enable...Repositories} annotations.
	 *
	 * @return base packages to scan
	 * @since 1.3.0
	 */
	@AliasFor(annotation = ComponentScan.class, attribute = "basePackages")
	String[] scanBasePackages() default {};

	/**
	 * Type-safe alternative to {@link #scanBasePackages} for specifying the packages to scan for annotated components. The package of each class specified will be scanned.
	 * <p>
	 * Consider creating a special no-op marker class or interface in each package that serves no purpose other than being referenced by this attribute.
	 * <p>
	 * <strong>Note:</strong> this setting is an alias for
	 * {@link ComponentScan @ComponentScan} only. It has no effect on {@code @Entity} scanning or Spring Data {@link Repository} scanning. For those you should add {@link org.springframework.boot.autoconfigure.domain.EntityScan @EntityScan} and {@code @Enable...Repositories} annotations.
	 *
	 * @return base packages to scan
	 * @since 1.3.0
	 */
	@AliasFor(annotation = ComponentScan.class, attribute = "basePackageClasses")
	Class<?>[] scanBasePackageClasses() default {};

	/**
	 * The {@link BeanNameGenerator} class to be used for naming detected components within the Spring container.
	 * <p>
	 * The default value of the {@link BeanNameGenerator} interface itself indicates that the scanner used to process this {@code @SpringBootApplication} annotation should use its inherited bean name generator, e.g. the default {@link AnnotationBeanNameGenerator} or any custom instance supplied to the application context at bootstrap time.
	 *
	 * @return {@link BeanNameGenerator} to use
	 * @see SpringApplication#setBeanNameGenerator(BeanNameGenerator)
	 * @since 2.3.0
	 */
	@AliasFor(annotation = ComponentScan.class, attribute = "nameGenerator")
	Class<? extends BeanNameGenerator> nameGenerator() default BeanNameGenerator.class;

	/**
	 * Specify whether {@link Bean @Bean} methods should get proxied in order to enforce bean lifecycle behavior, e.g. to return shared singleton bean instances even in case of direct {@code @Bean} method calls in user code. This feature requires method interception, implemented through a runtime-generated CGLIB subclass which comes with limitations such as the configuration class and its methods not being allowed to declare {@code final}.
	 * <p>
	 * The default is {@code true}, allowing for 'inter-bean references' within the configuration class as well as for external calls to this configuration's {@code @Bean} methods, e.g. from another configuration class. If this is not needed since each of this particular configuration's {@code @Bean} methods is self-contained and designed as a plain factory method for container use, switch this flag to {@code false} in order to avoid CGLIB subclass processing.
	 * <p>
	 * Turning off bean method interception effectively processes {@code @Bean} methods individually like when declared on non-{@code @Configuration} classes, a.k.a. "@Bean Lite Mode" (see {@link Bean @Bean's javadoc}). It is therefore behaviorally equivalent to removing the {@code @Configuration} stereotype.
	 *
	 * @return whether to proxy {@code @Bean} methods
	 * @since 2.2
	 */
	@AliasFor(annotation = Configuration.class)
	boolean proxyBeanMethods() default true;

}
