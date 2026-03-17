package okio;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0010"}, d2 = {"Lokio/RealBufferedSink$outputStream$1;", "Ljava/io/OutputStream;", "", "close", "()V", "flush", "", "toString", "()Ljava/lang/String;", "", "p0", "", "p1", "p2", "write", "([BII)V", "(I)V"}, k = 1, mv = {1, 4, 1})
public final class RealBufferedSink$outputStream$1 extends OutputStream {
    final /* synthetic */ RealBufferedSink ColorUtilsCompanion;

    @Override // java.io.OutputStream
    public final void write(int p0) throws IOException {
        if (this.ColorUtilsCompanion.ColorUtils) {
            throw new IOException("closed");
        }
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.FlutterError((int) ((byte) p0));
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] p0, int p1, int p2) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ColorUtilsCompanion.ColorUtils) {
            throw new IOException("closed");
        }
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.ColorUtils(p0, p1, p2);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        if (this.ColorUtilsCompanion.ColorUtils) {
            return;
        }
        this.ColorUtilsCompanion.flush();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.ColorUtilsCompanion.close();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ColorUtilsCompanion);
        sb.append(".outputStream()");
        return sb.toString();
    }
}
