package io.ktor.utils.io.core;

import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a#\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a8\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\f\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\r\u001aB\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "Ljava/nio/ByteBuffer;", "dst", "", "length", "readAvailable", "(Lio/ktor/utils/io/core/Buffer;Ljava/nio/ByteBuffer;I)I", "Lkotlin/Function1;", "", "block", "readDirect", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/jvm/functions/Function1;)I", "readFully", "(Lio/ktor/utils/io/core/Buffer;Ljava/nio/ByteBuffer;I)V", ContentDisposition.Parameters.Size, "writeDirect", "(Lio/ktor/utils/io/core/Buffer;ILkotlin/jvm/functions/Function1;)I"}, k = 2, mv = {1, 4, 1})
public final class IoBufferJVMKt {
    public static /* synthetic */ int readAvailable$default(Buffer buffer, ByteBuffer byteBuffer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = byteBuffer.remaining();
        }
        return readAvailable(buffer, byteBuffer, i);
    }

    public static /* synthetic */ int writeDirect$default(Buffer buffer, int i, Function1 function1, int i2, Object obj) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, writePosition, limit);
        function1.invoke(byteBufferM1603sliceSK3TCg8);
        if (byteBufferM1603sliceSK3TCg8.limit() != limit) {
            throw new IllegalStateException("Buffer's limit change is not allowed".toString());
        }
        int iPosition = byteBufferM1603sliceSK3TCg8.position();
        buffer.commitWritten(iPosition);
        return iPosition;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [T, kotlin.Unit] */
    public static final void readFully(Buffer buffer, final ByteBuffer byteBuffer, final int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i) {
            int iLimit = byteBuffer.limit();
            try {
                byteBuffer.limit(byteBuffer.position() + i);
                MemoryJvmKt.m1611copyTojqM8g04(memory, byteBuffer, readPosition);
                byteBuffer.limit(iLimit);
                objectRef.element = Unit.INSTANCE;
                buffer.discardExact(i);
                T t = objectRef.element;
                return;
            } catch (Throwable th) {
                byteBuffer.limit(iLimit);
                throw th;
            }
        }
        final String str = "buffer content";
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.IoBufferJVMKt$readFully$$inlined$readExact$1
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(i);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static final int readAvailable(Buffer buffer, ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (buffer.getWritePosition() <= buffer.getReadPosition()) {
            return -1;
        }
        int iMin = Math.min(buffer.getWritePosition() - buffer.getReadPosition(), i);
        readFully(buffer, byteBuffer, iMin);
        return iMin;
    }

    public static final int readDirect(Buffer buffer, Function1<? super ByteBuffer, Unit> function1) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition() - readPosition;
        ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, readPosition, writePosition);
        function1.invoke(byteBufferM1603sliceSK3TCg8);
        if (byteBufferM1603sliceSK3TCg8.limit() != writePosition) {
            throw new IllegalStateException("Buffer's limit change is not allowed".toString());
        }
        int iPosition = byteBufferM1603sliceSK3TCg8.position();
        buffer.discardExact(iPosition);
        return iPosition;
    }

    public static final int writeDirect(Buffer buffer, int i, Function1<? super ByteBuffer, Unit> function1) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, writePosition, limit);
        function1.invoke(byteBufferM1603sliceSK3TCg8);
        if (byteBufferM1603sliceSK3TCg8.limit() != limit) {
            throw new IllegalStateException("Buffer's limit change is not allowed".toString());
        }
        int iPosition = byteBufferM1603sliceSK3TCg8.position();
        buffer.commitWritten(iPosition);
        return iPosition;
    }
}
