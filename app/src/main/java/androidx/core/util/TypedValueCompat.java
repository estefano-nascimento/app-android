package androidx.core.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class TypedValueCompat {

    @Retention(RetentionPolicy.SOURCE)
    public @interface ComplexDimensionUnit {
    }

    public static int IsEnabledMessage(int i) {
        return i & 15;
    }

    private TypedValueCompat() {
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api34Impl {
        private Api34Impl() {
        }
    }
}
