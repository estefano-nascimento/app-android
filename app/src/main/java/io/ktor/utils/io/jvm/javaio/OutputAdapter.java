package io.ktor.utils.io.jvm.javaio;

import com.appsflyer.AppsFlyerProperties;
import io.ktor.utils.io.ByteWriteChannel;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ)\u0010\u0011\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lio/ktor/utils/io/jvm/javaio/OutputAdapter;", "Ljava/io/OutputStream;", "Lkotlinx/coroutines/Job;", "parent", "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "<init>", "(Lkotlinx/coroutines/Job;Lio/ktor/utils/io/ByteWriteChannel;)V", "", "close", "()V", "flush", "", "b", "", "off", "len", "write", "([BII)V", "(I)V", "Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/utils/io/jvm/javaio/OutputAdapter$loop$1;", "loop", "Lio/ktor/utils/io/jvm/javaio/OutputAdapter$loop$1;", "single", "[B"}, k = 1, mv = {1, 4, 1})
final class OutputAdapter extends OutputStream {
    private final ByteWriteChannel channel;
    private final OutputAdapter$loop$1 loop;
    private byte[] single;

    public OutputAdapter(Job job, ByteWriteChannel byteWriteChannel) {
        Intrinsics.checkNotNullParameter(byteWriteChannel, "");
        this.channel = byteWriteChannel;
        BlockingKt.ensureParkingAllowed();
        this.loop = new OutputAdapter$loop$1(this, job, job);
    }

    @Override // java.io.OutputStream
    public final void write(int b) {
        synchronized (this) {
            byte[] bArr = this.single;
            if (bArr == null) {
                bArr = new byte[1];
                this.single = bArr;
            }
            bArr[0] = (byte) b;
            this.loop.submitAndAwait(bArr, 0, 1);
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] b, int off, int len) {
        synchronized (this) {
            OutputAdapter$loop$1 outputAdapter$loop$1 = this.loop;
            Intrinsics.checkNotNull(b);
            outputAdapter$loop$1.submitAndAwait(b, off, len);
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        synchronized (this) {
            this.loop.submitAndAwait(BlockingKt.FlushToken);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                this.loop.submitAndAwait(BlockingKt.CloseToken);
                this.loop.shutdown();
            } catch (Throwable th) {
                throw new IOException(th);
            }
        }
    }
}
