package androidx.media3.exoplayer;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class ExoTimeoutException extends RuntimeException {
    public final int FlutterError;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TimeoutOperation {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExoTimeoutException(int i) {
        String str;
        if (i == 1) {
            str = "Player release timed out.";
        } else if (i != 2) {
            str = i != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        } else {
            str = "Setting foreground mode timed out.";
        }
        super(str);
        this.FlutterError = i;
    }
}
