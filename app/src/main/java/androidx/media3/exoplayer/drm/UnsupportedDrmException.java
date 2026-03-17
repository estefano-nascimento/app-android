package androidx.media3.exoplayer.drm;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class UnsupportedDrmException extends Exception {
    public final int ColorUtilsCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Reason {
    }

    public UnsupportedDrmException() {
        this.ColorUtilsCompanion = 1;
    }

    public UnsupportedDrmException(int i, Exception exc) {
        super(exc);
        this.ColorUtilsCompanion = i;
    }
}
