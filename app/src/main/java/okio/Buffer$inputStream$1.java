package okio;

import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004J'\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lokio/Buffer$inputStream$1;", "Ljava/io/InputStream;", "", "available", "()I", "", "close", "()V", "read", "", "p0", "p1", "p2", "([BII)I", "", "toString", "()Ljava/lang/String;"}, k = 1, mv = {1, 4, 1})
public final class Buffer$inputStream$1 extends InputStream {
    final /* synthetic */ Buffer ColorUtils;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public Buffer$inputStream$1(Buffer buffer) {
        this.ColorUtils = buffer;
    }

    @Override // java.io.InputStream
    public final int read(byte[] p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this.ColorUtils.FlutterError(p0, p1, p2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ColorUtils);
        sb.append(".inputStream()");
        return sb.toString();
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) Math.min(this.ColorUtils.size, 2147483647L);
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.ColorUtils.size > 0) {
            return this.ColorUtils.Messages_gKt() & 255;
        }
        return -1;
    }
}
