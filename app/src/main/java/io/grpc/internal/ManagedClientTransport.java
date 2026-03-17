package io.grpc.internal;

import io.grpc.Status;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface ManagedClientTransport extends ClientTransport {

    public interface Listener {
        void ColorUtils();

        void FlutterError();

        void IsEnabledMessageCompanion(Status status);

        void IsEnabledMessageCompanion(boolean z);
    }

    void FlutterError(Status status);

    void IsEnabledMessage(Status status);

    @CheckReturnValue
    @Nullable
    Runnable IsEnabledMessageCompanion(Listener listener);
}
