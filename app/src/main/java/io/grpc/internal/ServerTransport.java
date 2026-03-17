package io.grpc.internal;

import io.grpc.InternalChannelz;
import io.grpc.InternalInstrumented;
import io.grpc.Status;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes10.dex */
public interface ServerTransport extends InternalInstrumented<InternalChannelz.SocketStats> {
    void FlutterError(Status status);

    ScheduledExecutorService IsEnabledMessage();

    void Q_();
}
