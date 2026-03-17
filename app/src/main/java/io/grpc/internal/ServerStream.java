package io.grpc.internal;

import io.grpc.Attributes;
import io.grpc.Decompressor;
import io.grpc.Metadata;
import io.grpc.Status;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ServerStream extends Stream {
    void ColorUtilsCompanion(Metadata metadata);

    Attributes FlutterError();

    void IsEnabledMessage(Status status);

    void IsEnabledMessage(Status status, Metadata metadata);

    @Nullable
    String IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(Decompressor decompressor);

    void IsEnabledMessageCompanion(ServerStreamListener serverStreamListener);

    StatsTraceContext P_();

    int ToggleMessage();
}
