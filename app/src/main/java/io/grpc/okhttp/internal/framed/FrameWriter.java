package io.grpc.okhttp.internal.framed;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
public interface FrameWriter extends Closeable {
    void ColorUtils() throws IOException;

    void ColorUtils(int i, long j) throws IOException;

    void ColorUtils(int i, List<Header> list) throws IOException;

    void ColorUtils(boolean z, boolean z2, int i, int i2, List<Header> list) throws IOException;

    void ColorUtilsCompanion() throws IOException;

    void ColorUtilsCompanion(Settings settings) throws IOException;

    void ColorUtilsCompanion(boolean z, int i, List<Header> list) throws IOException;

    void FlutterError(int i, ErrorCode errorCode) throws IOException;

    void IsEnabledMessage(int i, ErrorCode errorCode, byte[] bArr) throws IOException;

    void IsEnabledMessage(boolean z, int i, int i2) throws IOException;

    void IsEnabledMessage(boolean z, int i, Buffer buffer, int i2) throws IOException;

    int IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(Settings settings) throws IOException;
}
