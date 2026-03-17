package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.FrameWriter;
import io.grpc.okhttp.internal.framed.Header;
import io.grpc.okhttp.internal.framed.Settings;
import java.io.IOException;
import java.util.List;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
abstract class ForwardingFrameWriter implements FrameWriter {
    private final FrameWriter IsEnabledMessage;

    public ForwardingFrameWriter(FrameWriter frameWriter) {
        this.IsEnabledMessage = (FrameWriter) Preconditions.checkNotNull(frameWriter, "delegate");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.IsEnabledMessage.close();
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtilsCompanion() throws IOException {
        this.IsEnabledMessage.ColorUtilsCompanion();
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void ColorUtilsCompanion(Settings settings) throws IOException {
        this.IsEnabledMessage.ColorUtilsCompanion(settings);
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtils() throws IOException {
        this.IsEnabledMessage.ColorUtils();
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtils(boolean z, boolean z2, int i, int i2, List<Header> list) throws IOException {
        this.IsEnabledMessage.ColorUtils(z, z2, i, i2, list);
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void ColorUtilsCompanion(boolean z, int i, List<Header> list) throws IOException {
        this.IsEnabledMessage.ColorUtilsCompanion(z, i, list);
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void ColorUtils(int i, List<Header> list) throws IOException {
        this.IsEnabledMessage.ColorUtils(i, list);
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void FlutterError(int i, ErrorCode errorCode) throws IOException {
        this.IsEnabledMessage.FlutterError(i, errorCode);
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final int IsEnabledMessageCompanion() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void IsEnabledMessage(boolean z, int i, Buffer buffer, int i2) throws IOException {
        this.IsEnabledMessage.IsEnabledMessage(z, i, buffer, i2);
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void IsEnabledMessageCompanion(Settings settings) throws IOException {
        this.IsEnabledMessage.IsEnabledMessageCompanion(settings);
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void IsEnabledMessage(boolean z, int i, int i2) throws IOException {
        this.IsEnabledMessage.IsEnabledMessage(z, i, i2);
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void IsEnabledMessage(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        this.IsEnabledMessage.IsEnabledMessage(i, errorCode, bArr);
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtils(int i, long j) throws IOException {
        this.IsEnabledMessage.ColorUtils(i, j);
    }
}
