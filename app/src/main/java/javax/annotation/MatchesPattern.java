package javax.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.annotation.meta.TypeQualifier;
import javax.annotation.meta.TypeQualifierValidator;

/* JADX INFO: loaded from: classes2.dex */
@TypeQualifier
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface MatchesPattern {

    /* JADX INFO: loaded from: classes11.dex */
    public static class Checker implements TypeQualifierValidator<MatchesPattern> {
    }
}
