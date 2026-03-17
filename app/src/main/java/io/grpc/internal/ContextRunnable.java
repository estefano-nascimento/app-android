package io.grpc.internal;

import io.grpc.Context;

/* JADX INFO: loaded from: classes5.dex */
abstract class ContextRunnable implements Runnable {
    private final Context IsEnabledMessageCompanion;

    public abstract void IsEnabledMessage();

    protected ContextRunnable(Context context) {
        this.IsEnabledMessageCompanion = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context contextFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        try {
            IsEnabledMessage();
        } finally {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(contextFlutterError);
        }
    }
}
