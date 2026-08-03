package uk.laykon.jade.autoreg;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


//!Defines the "template" of each command
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface JCommand {
    String[] value();
    String description() default "";
    String usage() default "";
    String permission() default "";
    String permissionMessage() default "";
    String[] aliases() default {};
    CommandSource source() default CommandSource.ANY;
}
