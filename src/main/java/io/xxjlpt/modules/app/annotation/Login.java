/**
 * -----------------------------------
 * 学校交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.annotation;

import java.lang.annotation.*;

/**
 * app登录效验
 *
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Login {
}
