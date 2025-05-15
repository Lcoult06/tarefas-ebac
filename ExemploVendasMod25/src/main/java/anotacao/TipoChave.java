package anotacao;

import java.lang.annotation.*;

/**
 * @author leonardo.coutinho
 */
@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface TipoChave {

    String value();
}
