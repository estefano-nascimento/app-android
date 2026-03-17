package io.ktor.utils.io.core;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0005"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "Ljava/nio/ByteBuffer;", FirebaseAnalytics.Param.DESTINATION, "", "readFully", "(Lio/ktor/utils/io/core/Buffer;Ljava/nio/ByteBuffer;)V", "source", "writeFully"}, k = 2, mv = {1, 4, 1})
public final class BufferPrimitivesJvmKt {
    /* JADX WARN: Type inference failed for: r6v1, types: [T, kotlin.Unit] */
    public static final void readFully(Buffer buffer, final ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        final int iRemaining = byteBuffer.remaining();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= iRemaining) {
            MemoryJvmKt.m1611copyTojqM8g04(memory, byteBuffer, readPosition);
            objectRef.element = Unit.INSTANCE;
            buffer.discardExact(iRemaining);
            T t = objectRef.element;
            return;
        }
        final String str = "buffer content";
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesJvmKt$readFully$$inlined$readExact$1
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(iRemaining);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static final void writeFully(Buffer buffer, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        int iRemaining = byteBuffer.remaining();
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit >= iRemaining) {
            MemoryJvmKt.m1614copyTorDIWIdE(byteBuffer, memory, writePosition);
            buffer.commitWritten(iRemaining);
            return;
        }
        throw new InsufficientSpaceException("buffer content", iRemaining, limit);
    }
}
