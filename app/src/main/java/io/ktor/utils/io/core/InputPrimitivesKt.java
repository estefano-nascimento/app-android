package io.ktor.utils.io.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.io.EOFException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\t*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\u000b\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\r*\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u000f\u001aM\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0011*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\t2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0082\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a6\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0011*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\t2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00028\u00000\u001aH\u0082\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u001f*\u00020\u0000¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\u001f*\u00020\u0000H\u0002¢\u0006\u0004\b\"\u0010!\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/core/Input;", "", "readDouble", "(Lio/ktor/utils/io/core/Input;)D", "readDoubleFallback", "", "readFloat", "(Lio/ktor/utils/io/core/Input;)F", "readFloatFallback", "", "readInt", "(Lio/ktor/utils/io/core/Input;)I", "readIntFallback", "", "readLong", "(Lio/ktor/utils/io/core/Input;)J", "readLongFallback", CoreConstants.Wrapper.Type.REACT_NATIVE, ContentDisposition.Parameters.Size, "Lkotlin/Function2;", "Lio/ktor/utils/io/bits/Memory;", "main", "Lkotlin/Function0;", "fallback", "readPrimitive", "(Lio/ktor/utils/io/core/Input;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lio/ktor/utils/io/core/Buffer;", "read", "readPrimitiveFallback", "(Lio/ktor/utils/io/core/Input;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "readShort", "(Lio/ktor/utils/io/core/Input;)S", "readShortFallback"}, k = 2, mv = {1, 4, 1})
public final class InputPrimitivesKt {
    private static final <R> R readPrimitive(Input input, int i, Function2<? super Memory, ? super Integer, ? extends R> function2, Function0<? extends R> function0) {
        if (input instanceof AbstractInput) {
            AbstractInput abstractInput = (AbstractInput) input;
            if (abstractInput.getHeadEndExclusive() - abstractInput.getHeadPosition() > i) {
                int headPosition = abstractInput.getHeadPosition();
                abstractInput.setHeadPosition(i + headPosition);
                return function2.invoke(Memory.m1592boximpl(abstractInput.m1739getHeadMemorySK3TCg8()), Integer.valueOf(headPosition));
            }
        }
        return function0.invoke();
    }

    private static final <R> R readPrimitiveFallback(Input input, int i, Function1<? super Buffer, ? extends R> function1) throws EOFException {
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, i);
        if (chunkBufferM1863prepareReadFirstHead == null) {
            StringsKt.prematureEndOfStream(i);
            throw new KotlinNothingValueException();
        }
        R rInvoke = function1.invoke(chunkBufferM1863prepareReadFirstHead);
        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
        return rInvoke;
    }

    public static final short readShort(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        if (input instanceof AbstractInput) {
            AbstractInput abstractInput = (AbstractInput) input;
            if (abstractInput.getHeadEndExclusive() - abstractInput.getHeadPosition() > 2) {
                int headPosition = abstractInput.getHeadPosition();
                abstractInput.setHeadPosition(headPosition + 2);
                return abstractInput.m1739getHeadMemorySK3TCg8().getShort(headPosition);
            }
        }
        return readShortFallback(input);
    }

    private static final short readShortFallback(Input input) throws EOFException {
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 2);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            short s = BufferPrimitivesKt.readShort(chunkBufferM1863prepareReadFirstHead);
            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            return s;
        }
        StringsKt.prematureEndOfStream(2);
        throw new KotlinNothingValueException();
    }

    public static final int readInt(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        if (input instanceof AbstractInput) {
            AbstractInput abstractInput = (AbstractInput) input;
            if (abstractInput.getHeadEndExclusive() - abstractInput.getHeadPosition() > 4) {
                int headPosition = abstractInput.getHeadPosition();
                abstractInput.setHeadPosition(headPosition + 4);
                return abstractInput.m1739getHeadMemorySK3TCg8().getInt(headPosition);
            }
        }
        return readIntFallback(input);
    }

    private static final int readIntFallback(Input input) throws EOFException {
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 4);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i = BufferPrimitivesKt.readInt(chunkBufferM1863prepareReadFirstHead);
            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            return i;
        }
        StringsKt.prematureEndOfStream(4);
        throw new KotlinNothingValueException();
    }

    public static final long readLong(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        if (input instanceof AbstractInput) {
            AbstractInput abstractInput = (AbstractInput) input;
            if (abstractInput.getHeadEndExclusive() - abstractInput.getHeadPosition() > 8) {
                int headPosition = abstractInput.getHeadPosition();
                abstractInput.setHeadPosition(headPosition + 8);
                return abstractInput.m1739getHeadMemorySK3TCg8().getLong(headPosition);
            }
        }
        return readLongFallback(input);
    }

    private static final long readLongFallback(Input input) throws EOFException {
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 8);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            long j = BufferPrimitivesKt.readLong(chunkBufferM1863prepareReadFirstHead);
            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            return j;
        }
        StringsKt.prematureEndOfStream(8);
        throw new KotlinNothingValueException();
    }

    public static final float readFloat(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        if (input instanceof AbstractInput) {
            AbstractInput abstractInput = (AbstractInput) input;
            if (abstractInput.getHeadEndExclusive() - abstractInput.getHeadPosition() > 4) {
                int headPosition = abstractInput.getHeadPosition();
                abstractInput.setHeadPosition(headPosition + 4);
                return abstractInput.m1739getHeadMemorySK3TCg8().getFloat(headPosition);
            }
        }
        return readFloatFallback(input);
    }

    public static final float readFloatFallback(Input input) throws EOFException {
        Intrinsics.checkNotNullParameter(input, "");
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 4);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            float f = BufferPrimitivesKt.readFloat(chunkBufferM1863prepareReadFirstHead);
            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            return f;
        }
        StringsKt.prematureEndOfStream(4);
        throw new KotlinNothingValueException();
    }

    public static final double readDouble(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        if (input instanceof AbstractInput) {
            AbstractInput abstractInput = (AbstractInput) input;
            if (abstractInput.getHeadEndExclusive() - abstractInput.getHeadPosition() > 8) {
                int headPosition = abstractInput.getHeadPosition();
                abstractInput.setHeadPosition(headPosition + 8);
                return abstractInput.m1739getHeadMemorySK3TCg8().getDouble(headPosition);
            }
        }
        return readDoubleFallback(input);
    }

    public static final double readDoubleFallback(Input input) throws EOFException {
        Intrinsics.checkNotNullParameter(input, "");
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 8);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            double d = BufferPrimitivesKt.readDouble(chunkBufferM1863prepareReadFirstHead);
            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            return d;
        }
        StringsKt.prematureEndOfStream(8);
        throw new KotlinNothingValueException();
    }
}
