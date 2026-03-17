package javax.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.annotation.meta.TypeQualifierValidator;

/* JADX INFO: loaded from: classes2.dex */
@Syntax
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface RegEx {

    /* JADX INFO: loaded from: classes11.dex */
    public static class Checker implements TypeQualifierValidator<RegEx> {
    }
}
