package io.grpc.okhttp.internal.framed;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public interface FrameReader extends Closeable {

    public interface Handler {
        void ColorUtils(int i, int i2, int i3, boolean z);

        void ColorUtils(int i, long j);

        void ColorUtilsCompanion(int i, int i2, List<Header> list) throws IOException;

        void ColorUtilsCompanion(boolean z, int i, List<Header> list);

        void ColorUtilsCompanion(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException;

        void FlutterError(int i, ErrorCode errorCode);

        void FlutterError(int i, ErrorCode errorCode, ByteString byteString);

        void FlutterError(Settings settings);

        void IsEnabledMessageCompanion(boolean z, int i, int i2);
    }

    void ColorUtils() throws IOException;

    boolean ColorUtilsCompanion(Handler handler) throws IOException;
}
