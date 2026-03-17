package io.grpc;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class StatusException extends Exception {
    public final Status ColorUtils;
    public final Metadata FlutterError;
    private final boolean IsEnabledMessageCompanion;

    public StatusException(Status status) {
        this(status, (byte) 0);
    }

    private StatusException(Status status, byte b) {
        this(status, (Metadata) null);
    }

    private StatusException(Status status, @Nullable Metadata metadata) {
        super(Status.ColorUtilsCompanion(status), status.ICustomTabsCallback);
        this.ColorUtils = status;
        this.FlutterError = null;
        this.IsEnabledMessageCompanion = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        Throwable thFillInStackTrace;
        synchronized (this) {
            thFillInStackTrace = this.IsEnabledMessageCompanion ? super.fillInStackTrace() : this;
        }
        return thFillInStackTrace;
    }
}
