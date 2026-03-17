package io.grpc.internal;

import com.google.common.base.MoreObjects;
import io.grpc.Attributes;
import io.grpc.Compressor;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.Status;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
abstract class ForwardingClientStream implements ClientStream {
    protected abstract ClientStream ToggleMessage();

    ForwardingClientStream() {
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(int i) {
        ToggleMessage().ColorUtils(i);
    }

    @Override // io.grpc.internal.Stream
    public final void FlutterError(InputStream inputStream) {
        ToggleMessage().FlutterError(inputStream);
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils() {
        ToggleMessage().ColorUtils();
    }

    @Override // io.grpc.internal.Stream
    public final boolean ColorUtilsCompanion() {
        return ToggleMessage().ColorUtilsCompanion();
    }

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessage() {
        ToggleMessage().IsEnabledMessage();
    }

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessageCompanion(Compressor compressor) {
        ToggleMessage().IsEnabledMessageCompanion(compressor);
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(boolean z) {
        ToggleMessage().ColorUtils(z);
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(Status status) {
        ToggleMessage().IsEnabledMessage(status);
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessageCompanion() {
        ToggleMessage().IsEnabledMessageCompanion();
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(String str) {
        ToggleMessage().ColorUtilsCompanion(str);
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(boolean z) {
        ToggleMessage().FlutterError(z);
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(DecompressorRegistry decompressorRegistry) {
        ToggleMessage().IsEnabledMessage(decompressorRegistry);
    }

    @Override // io.grpc.internal.ClientStream
    public void FlutterError(ClientStreamListener clientStreamListener) {
        ToggleMessage().FlutterError(clientStreamListener);
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(int i) {
        ToggleMessage().FlutterError(i);
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(int i) {
        ToggleMessage().ColorUtilsCompanion(i);
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(Deadline deadline) {
        ToggleMessage().IsEnabledMessage(deadline);
    }

    @Override // io.grpc.internal.ClientStream
    public final Attributes FlutterError() {
        return ToggleMessage().FlutterError();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", ToggleMessage()).toString();
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtils(InsightBuilder insightBuilder) {
        ToggleMessage().ColorUtils(insightBuilder);
    }
}
