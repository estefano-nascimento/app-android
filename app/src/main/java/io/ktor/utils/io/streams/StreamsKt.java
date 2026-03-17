package io.ktor.utils.io.streams;

import android.support.v4.media.session.PlaybackStateCompat;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.InputArraysKt;
import io.ktor.utils.io.core.Output;
import io.ktor.utils.io.core.PacketJVMKt;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000b\u001a#\u0010\u0010\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0013\u001a\u00020\u0012*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a*\u0010\u0019\u001a\u00020\u0016*\u00020\u00052\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u0019\u001a\u00020\u0016*\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\u001d*\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\""}, d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "Ljava/io/InputStream;", "inputStream", "(Lio/ktor/utils/io/core/ByteReadPacket;)Ljava/io/InputStream;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "Ljava/io/OutputStream;", "outputStream", "(Lio/ktor/utils/io/core/BytePacketBuilder;)Ljava/io/OutputStream;", "", "n", "readPacketAtLeast", "(Ljava/io/InputStream;J)Lio/ktor/utils/io/core/ByteReadPacket;", "readPacketAtMost", "readPacketExact", "min", "max", "readPacketImpl", "(Ljava/io/InputStream;JJ)Lio/ktor/utils/io/core/ByteReadPacket;", "Ljava/io/Reader;", "readerUTF8", "(Lio/ktor/utils/io/core/ByteReadPacket;)Ljava/io/Reader;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builder", "writePacket", "(Ljava/io/OutputStream;Lkotlin/jvm/functions/Function1;)V", "packet", "(Ljava/io/OutputStream;Lio/ktor/utils/io/core/ByteReadPacket;)V", "Ljava/io/Writer;", "writerUTF8", "(Lio/ktor/utils/io/core/BytePacketBuilder;)Ljava/io/Writer;", "", "SkipBuffer", "[C"}, k = 2, mv = {1, 4, 1})
public final class StreamsKt {
    private static final char[] SkipBuffer = new char[8192];

    public static final void writePacket(OutputStream outputStream, ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(outputStream, "");
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        long remaining = byteReadPacket.getRemaining();
        if (remaining == 0) {
            return;
        }
        byte[] bArr = new byte[(int) RangesKt.coerceAtMost(remaining, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM)];
        while (!byteReadPacket.isEmpty()) {
            try {
                outputStream.write(bArr, 0, InputArraysKt.readAvailable$default((Input) byteReadPacket, bArr, 0, 0, 6, (Object) null));
            } finally {
                byteReadPacket.release();
            }
        }
    }

    public static final ByteReadPacket readPacketExact(InputStream inputStream, long j) {
        Intrinsics.checkNotNullParameter(inputStream, "");
        return readPacketImpl(inputStream, j, j);
    }

    public static final ByteReadPacket readPacketAtLeast(InputStream inputStream, long j) {
        Intrinsics.checkNotNullParameter(inputStream, "");
        return readPacketImpl(inputStream, j, Long.MAX_VALUE);
    }

    public static final ByteReadPacket readPacketAtMost(InputStream inputStream, long j) {
        Intrinsics.checkNotNullParameter(inputStream, "");
        return readPacketImpl(inputStream, 1L, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        return r9.build();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.ktor.utils.io.core.ByteReadPacket readPacketImpl(java.io.InputStream r16, long r17, long r19) {
        /*
            r0 = r17
            r2 = r19
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 < 0) goto L93
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 > 0) goto L71
            r7 = 4096(0x1000, double:2.0237E-320)
            long r7 = kotlin.ranges.RangesKt.coerceAtMost(r2, r7)
            int r7 = (int) r7
            byte[] r8 = new byte[r7]
            r9 = 1
            r10 = 0
            r11 = 0
            io.ktor.utils.io.core.BytePacketBuilder r9 = io.ktor.utils.io.core.PacketJVMKt.BytePacketBuilder$default(r11, r9, r10)
        L1e:
            int r10 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r10 < 0) goto L2b
            if (r10 != 0) goto L26
            if (r6 == 0) goto L2b
        L26:
            io.ktor.utils.io.core.ByteReadPacket r0 = r9.build()
            return r0
        L2b:
            long r12 = r2 - r4
            r14 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r12 = java.lang.Math.min(r12, r14)     // Catch: java.lang.Throwable -> L6c
            int r10 = (int) r12     // Catch: java.lang.Throwable -> L6c
            int r10 = java.lang.Math.min(r10, r7)     // Catch: java.lang.Throwable -> L6c
            r12 = r16
            int r10 = r12.read(r8, r11, r10)     // Catch: java.lang.Throwable -> L6c
            r13 = -1
            if (r10 == r13) goto L4b
            long r13 = (long) r10     // Catch: java.lang.Throwable -> L6c
            long r4 = r4 + r13
            r13 = r9
            io.ktor.utils.io.core.Output r13 = (io.ktor.utils.io.core.Output) r13     // Catch: java.lang.Throwable -> L6c
            io.ktor.utils.io.core.OutputKt.writeFully(r13, r8, r11, r10)     // Catch: java.lang.Throwable -> L6c
            goto L1e
        L4b:
            java.io.EOFException r2 = new java.io.EOFException     // Catch: java.lang.Throwable -> L6c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r3.<init>()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r6 = "Premature end of stream: was read "
            r3.append(r6)     // Catch: java.lang.Throwable -> L6c
            r3.append(r4)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r4 = " bytes of "
            r3.append(r4)     // Catch: java.lang.Throwable -> L6c
            r3.append(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L6c
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.Throwable r2 = (java.lang.Throwable) r2     // Catch: java.lang.Throwable -> L6c
            throw r2     // Catch: java.lang.Throwable -> L6c
        L6c:
            r0 = move-exception
            r9.release()
            throw r0
        L71:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "min shouldn't be greater than max: "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = " > "
            r4.append(r0)
            r4.append(r2)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r4.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        L93:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "min shouldn't be negative"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.streams.StreamsKt.readPacketImpl(java.io.InputStream, long, long):io.ktor.utils.io.core.ByteReadPacket");
    }

    public static final InputStream inputStream(final ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        return new InputStream() { // from class: io.ktor.utils.io.streams.StreamsKt.inputStream.1
            @Override // java.io.InputStream
            public final int available() {
                return (int) Math.min(byteReadPacket.getRemaining(), 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                byteReadPacket.release();
            }

            @Override // java.io.InputStream
            public final int read() {
                if (byteReadPacket.isEmpty()) {
                    return -1;
                }
                return byteReadPacket.readByte() & 255;
            }
        };
    }

    public static final Reader readerUTF8(final ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        return new Reader() { // from class: io.ktor.utils.io.streams.StreamsKt.readerUTF8.1
            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                byteReadPacket.release();
            }

            @Override // java.io.Reader
            public final long skip(long n) {
                int i;
                char[] cArr = StreamsKt.SkipBuffer;
                int length = cArr.length;
                long j = 0;
                while (j < n && (i = read(cArr, 0, (int) Math.min(length, n - j))) != -1) {
                    j += (long) i;
                }
                return j;
            }

            @Override // java.io.Reader
            public final int read(char[] cbuf, int off, int len) {
                Intrinsics.checkNotNullParameter(cbuf, "");
                return byteReadPacket.readAvailableCharacters$ktor_io(cbuf, off, len);
            }
        };
    }

    public static final OutputStream outputStream(final BytePacketBuilder bytePacketBuilder) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        return new OutputStream() { // from class: io.ktor.utils.io.streams.StreamsKt.outputStream.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.OutputStream
            public final void write(int b) {
                bytePacketBuilder.writeByte((byte) b);
            }

            @Override // java.io.OutputStream
            public final void write(byte[] b, int off, int len) {
                Intrinsics.checkNotNullParameter(b, "");
                io.ktor.utils.io.core.OutputKt.writeFully((Output) bytePacketBuilder, b, off, len);
            }
        };
    }

    public static final Writer writerUTF8(final BytePacketBuilder bytePacketBuilder) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        return new Writer() { // from class: io.ktor.utils.io.streams.StreamsKt.writerUTF8.1
            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.Writer, java.io.Flushable
            public final void flush() {
            }

            @Override // java.io.Writer
            public final void write(char[] cbuf, int off, int len) {
                Intrinsics.checkNotNullParameter(cbuf, "");
                bytePacketBuilder.append(cbuf, off, len + off);
            }
        };
    }

    public static final void writePacket(OutputStream outputStream, Function1<? super BytePacketBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(outputStream, "");
        Intrinsics.checkNotNullParameter(function1, "");
        BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
        try {
            function1.invoke(BytePacketBuilder);
            writePacket(outputStream, BytePacketBuilder.build());
        } catch (Throwable th) {
            BytePacketBuilder.release();
            throw th;
        }
    }
}
