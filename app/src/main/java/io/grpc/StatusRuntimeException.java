package io.grpc;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class StatusRuntimeException extends RuntimeException {
    public final Metadata ColorUtils;
    public final Status ColorUtilsCompanion;
    private final boolean IsEnabledMessageCompanion;

    public StatusRuntimeException(Status status) {
        this(status, null);
    }

    public StatusRuntimeException(Status status, @Nullable Metadata metadata) {
        this(status, metadata, true);
    }

    StatusRuntimeException(Status status, @Nullable Metadata metadata, boolean z) {
        super(Status.ColorUtilsCompanion(status), status.ICustomTabsCallback);
        this.ColorUtilsCompanion = status;
        this.ColorUtils = metadata;
        this.IsEnabledMessageCompanion = z;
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
