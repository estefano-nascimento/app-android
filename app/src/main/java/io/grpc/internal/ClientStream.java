package io.grpc.internal;

import io.grpc.Attributes;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.Status;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes5.dex */
public interface ClientStream extends Stream {
    void ColorUtils(InsightBuilder insightBuilder);

    void ColorUtilsCompanion(int i);

    void ColorUtilsCompanion(String str);

    Attributes FlutterError();

    void FlutterError(int i);

    void FlutterError(ClientStreamListener clientStreamListener);

    void FlutterError(boolean z);

    void IsEnabledMessage(@Nonnull Deadline deadline);

    void IsEnabledMessage(DecompressorRegistry decompressorRegistry);

    void IsEnabledMessage(Status status);

    void IsEnabledMessageCompanion();
}
