package io.grpc.internal;

import io.grpc.Attributes;
import io.grpc.Compressor;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.Status;
import java.io.InputStream;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes5.dex */
public class NoopClientStream implements ClientStream {
    public static final NoopClientStream ColorUtils = new NoopClientStream();

    @Override // io.grpc.internal.Stream
    public final void ColorUtils() {
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(int i) {
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(boolean z) {
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(int i) {
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(String str) {
    }

    @Override // io.grpc.internal.Stream
    public final boolean ColorUtilsCompanion() {
        return false;
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(int i) {
    }

    @Override // io.grpc.internal.ClientStream
    public void FlutterError(ClientStreamListener clientStreamListener) {
    }

    @Override // io.grpc.internal.Stream
    public final void FlutterError(InputStream inputStream) {
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(boolean z) {
    }

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessage() {
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(@Nonnull Deadline deadline) {
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(DecompressorRegistry decompressorRegistry) {
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(Status status) {
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessageCompanion() {
    }

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessageCompanion(Compressor compressor) {
    }

    @Override // io.grpc.internal.ClientStream
    public final Attributes FlutterError() {
        return Attributes.FlutterError;
    }

    @Override // io.grpc.internal.ClientStream
    public void ColorUtils(InsightBuilder insightBuilder) {
        insightBuilder.FlutterError.add("noop");
    }
}
