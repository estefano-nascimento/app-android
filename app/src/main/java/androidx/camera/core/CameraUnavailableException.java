package androidx.camera.core;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class CameraUnavailableException extends Exception {
    private final int IsEnabledMessage;

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Reason {
    }

    public CameraUnavailableException(int i, Throwable th) {
        super(th);
        this.IsEnabledMessage = i;
    }
}
