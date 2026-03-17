package io.ktor.utils.io.core;

import kotlin.Metadata;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0005\u001aA\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0005H\u0082\b¢\u0006\u0004\b\u0007\u0010\b\u001aI\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0005H\u0082\b¢\u0006\u0004\b\u0007\u0010\u000b\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0015\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0017\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00182\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0019\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u001a2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u001b\u001a0\u0010\u0012\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u001c2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0017\u001a0\u0010\u0012\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u001e2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0019\u001a0\u0010\u0012\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020 2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b!\u0010\u001b\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\"2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010#\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010$\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010%\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u00182\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010&\u001a-\u0010\u0012\u001a\u00020\u000f*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u001a2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010'\u001a0\u0010\u0012\u001a\u00020\u000f*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u001c2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b(\u0010%\u001a0\u0010\u0012\u001a\u00020\u000f*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u001e2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b)\u0010&\u001a0\u0010\u0012\u001a\u00020\u000f*\u00020\"2\u0006\u0010\u000e\u001a\u00020 2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b*\u0010'\u001a\u0019\u0010,\u001a\u00020+*\u00020\"2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b,\u0010-\u001a\u0011\u0010.\u001a\u00020+*\u00020\f¢\u0006\u0004\b.\u0010/\u001a\u0011\u0010.\u001a\u00020+*\u00020\"¢\u0006\u0004\b.\u00100\u001a\u0019\u00102\u001a\u000201*\u00020\"2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b2\u00103\u001a\u0011\u00104\u001a\u000201*\u00020\f¢\u0006\u0004\b4\u00105\u001a\u0011\u00104\u001a\u000201*\u00020\"¢\u0006\u0004\b4\u00106\u001a-\u00108\u001a\u000207*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u00109\u001a-\u00108\u001a\u000207*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u0010:\u001a-\u00108\u001a\u000207*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u0010;\u001a-\u00108\u001a\u000207*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00182\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u0010<\u001a-\u00108\u001a\u000207*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u001a2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u0010=\u001a0\u00108\u001a\u000207*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u001c2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b>\u0010;\u001a0\u00108\u001a\u000207*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u001e2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b?\u0010<\u001a0\u00108\u001a\u000207*\u00020\f2\u0006\u0010\u000e\u001a\u00020 2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b@\u0010=\u001a-\u00108\u001a\u000207*\u00020\"2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u0010A\u001a-\u00108\u001a\u000207*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u0010B\u001a-\u00108\u001a\u000207*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u0010C\u001a-\u00108\u001a\u000207*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u00182\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u0010D\u001a-\u00108\u001a\u000207*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u001a2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b8\u0010E\u001a0\u00108\u001a\u000207*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u001c2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\bF\u0010C\u001a0\u00108\u001a\u000207*\u00020\"2\u0006\u0010\u000e\u001a\u00020\u001e2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\bG\u0010D\u001a0\u00108\u001a\u000207*\u00020\"2\u0006\u0010\u000e\u001a\u00020 2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\bH\u0010E\u001a\u0019\u0010I\u001a\u00020\u000f*\u00020\"2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bI\u0010J\u001a\u0011\u0010K\u001a\u00020\u000f*\u00020\f¢\u0006\u0004\bK\u0010L\u001a\u0011\u0010K\u001a\u00020\u000f*\u00020\"¢\u0006\u0004\bK\u0010M\u001a\u0019\u0010O\u001a\u00020N*\u00020\"2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bO\u0010P\u001a\u0011\u0010Q\u001a\u00020N*\u00020\f¢\u0006\u0004\bQ\u0010R\u001a\u0011\u0010Q\u001a\u00020N*\u00020\"¢\u0006\u0004\bQ\u0010S\u001a\u0019\u0010U\u001a\u00020T*\u00020\"2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bU\u0010V\u001a\u0011\u0010W\u001a\u00020T*\u00020\f¢\u0006\u0004\bW\u0010X\u001a\u0011\u0010W\u001a\u00020T*\u00020\"¢\u0006\u0004\bW\u0010Y\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"", "T", "Lkotlin/Function0;", "read", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "reverse", "readPrimitiveTemplate", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/ByteOrder;", "byteOrder", "(Lio/ktor/utils/io/core/ByteOrder;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/Buffer;", "", "dst", "", "offset", "length", "readAvailableLittleEndian", "(Lio/ktor/utils/io/core/Buffer;[DII)I", "", "(Lio/ktor/utils/io/core/Buffer;[FII)I", "", "(Lio/ktor/utils/io/core/Buffer;[III)I", "", "(Lio/ktor/utils/io/core/Buffer;[JII)I", "", "(Lio/ktor/utils/io/core/Buffer;[SII)I", "Lkotlin/UIntArray;", "readAvailableLittleEndian-uM_xt_c", "Lkotlin/ULongArray;", "readAvailableLittleEndian-eOostTs", "Lkotlin/UShortArray;", "readAvailableLittleEndian-d1ESLyo", "Lio/ktor/utils/io/core/Input;", "(Lio/ktor/utils/io/core/Input;[DII)I", "(Lio/ktor/utils/io/core/Input;[FII)I", "(Lio/ktor/utils/io/core/Input;[III)I", "(Lio/ktor/utils/io/core/Input;[JII)I", "(Lio/ktor/utils/io/core/Input;[SII)I", "readAvailableLittleEndian-PIFet3Y", "readAvailableLittleEndian-r2sAqVg", "readAvailableLittleEndian-Lv-FXd8", "", "readDouble", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/ByteOrder;)D", "readDoubleLittleEndian", "(Lio/ktor/utils/io/core/Buffer;)D", "(Lio/ktor/utils/io/core/Input;)D", "", "readFloat", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/ByteOrder;)F", "readFloatLittleEndian", "(Lio/ktor/utils/io/core/Buffer;)F", "(Lio/ktor/utils/io/core/Input;)F", "", "readFullyLittleEndian", "(Lio/ktor/utils/io/core/Buffer;[DII)V", "(Lio/ktor/utils/io/core/Buffer;[FII)V", "(Lio/ktor/utils/io/core/Buffer;[III)V", "(Lio/ktor/utils/io/core/Buffer;[JII)V", "(Lio/ktor/utils/io/core/Buffer;[SII)V", "readFullyLittleEndian-uM_xt_c", "readFullyLittleEndian-eOostTs", "readFullyLittleEndian-d1ESLyo", "(Lio/ktor/utils/io/core/Input;[DII)V", "(Lio/ktor/utils/io/core/Input;[FII)V", "(Lio/ktor/utils/io/core/Input;[III)V", "(Lio/ktor/utils/io/core/Input;[JII)V", "(Lio/ktor/utils/io/core/Input;[SII)V", "readFullyLittleEndian-PIFet3Y", "readFullyLittleEndian-r2sAqVg", "readFullyLittleEndian-Lv-FXd8", "readInt", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/ByteOrder;)I", "readIntLittleEndian", "(Lio/ktor/utils/io/core/Buffer;)I", "(Lio/ktor/utils/io/core/Input;)I", "", "readLong", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/ByteOrder;)J", "readLongLittleEndian", "(Lio/ktor/utils/io/core/Buffer;)J", "(Lio/ktor/utils/io/core/Input;)J", "", "readShort", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/ByteOrder;)S", "readShortLittleEndian", "(Lio/ktor/utils/io/core/Buffer;)S", "(Lio/ktor/utils/io/core/Input;)S"}, k = 2, mv = {1, 4, 1})
public final class InputLittleEndianKt {
    public static final short readShortLittleEndian(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return Short.reverseBytes(InputPrimitivesKt.readShort(input));
    }

    public static final int readIntLittleEndian(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return Integer.reverseBytes(InputPrimitivesKt.readInt(input));
    }

    public static final long readLongLittleEndian(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return Long.reverseBytes(InputPrimitivesKt.readLong(input));
    }

    public static final float readFloatLittleEndian(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(InputPrimitivesKt.readFloat(input))));
    }

    public static final double readDoubleLittleEndian(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(InputPrimitivesKt.readDouble(input))));
    }

    public static final short readShortLittleEndian(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return Short.reverseBytes(BufferPrimitivesKt.readShort(buffer));
    }

    public static final int readIntLittleEndian(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return Integer.reverseBytes(BufferPrimitivesKt.readInt(buffer));
    }

    public static final long readLongLittleEndian(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return Long.reverseBytes(BufferPrimitivesKt.readLong(buffer));
    }

    public static final float readFloatLittleEndian(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(BufferPrimitivesKt.readFloat(buffer))));
    }

    public static final double readDoubleLittleEndian(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(BufferPrimitivesKt.readDouble(buffer))));
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-Lv-FXd8$default, reason: not valid java name */
    public static /* synthetic */ void m1802readFullyLittleEndianLvFXd8$default(Input input, short[] sArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        m1801readFullyLittleEndianLvFXd8(input, sArr, i, i2);
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-Lv-FXd8, reason: not valid java name */
    public static final void m1801readFullyLittleEndianLvFXd8(Input input, short[] sArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        readFullyLittleEndian(input, sArr, i, i2);
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Input input, short[] sArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        readFullyLittleEndian(input, sArr, i, i2);
    }

    public static final void readFullyLittleEndian(Input input, short[] sArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        InputArraysKt.readFully(input, sArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            sArr[i] = Short.reverseBytes(sArr[i]);
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-PIFet3Y$default, reason: not valid java name */
    public static /* synthetic */ void m1804readFullyLittleEndianPIFet3Y$default(Input input, int[] iArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        m1803readFullyLittleEndianPIFet3Y(input, iArr, i, i2);
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-PIFet3Y, reason: not valid java name */
    public static final void m1803readFullyLittleEndianPIFet3Y(Input input, int[] iArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        readFullyLittleEndian(input, iArr, i, i2);
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Input input, int[] iArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        readFullyLittleEndian(input, iArr, i, i2);
    }

    public static final void readFullyLittleEndian(Input input, int[] iArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        InputArraysKt.readFully(input, iArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            iArr[i] = Integer.reverseBytes(iArr[i]);
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-r2sAqVg$default, reason: not valid java name */
    public static /* synthetic */ void m1810readFullyLittleEndianr2sAqVg$default(Input input, long[] jArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        m1809readFullyLittleEndianr2sAqVg(input, jArr, i, i2);
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-r2sAqVg, reason: not valid java name */
    public static final void m1809readFullyLittleEndianr2sAqVg(Input input, long[] jArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        readFullyLittleEndian(input, jArr, i, i2);
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Input input, long[] jArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        readFullyLittleEndian(input, jArr, i, i2);
    }

    public static final void readFullyLittleEndian(Input input, long[] jArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        InputArraysKt.readFully(input, jArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            jArr[i] = Long.reverseBytes(jArr[i]);
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Input input, float[] fArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        readFullyLittleEndian(input, fArr, i, i2);
    }

    public static final void readFullyLittleEndian(Input input, float[] fArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        InputArraysKt.readFully(input, fArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            fArr[i] = Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(fArr[i])));
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Input input, double[] dArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        readFullyLittleEndian(input, dArr, i, i2);
    }

    public static final void readFullyLittleEndian(Input input, double[] dArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        InputArraysKt.readFully(input, dArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            dArr[i] = Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(dArr[i])));
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-Lv-FXd8$default, reason: not valid java name */
    public static /* synthetic */ int m1790readAvailableLittleEndianLvFXd8$default(Input input, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        return m1789readAvailableLittleEndianLvFXd8(input, sArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-Lv-FXd8, reason: not valid java name */
    public static final int m1789readAvailableLittleEndianLvFXd8(Input input, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        return readAvailableLittleEndian(input, sArr, i, i2);
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Input input, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        return readAvailableLittleEndian(input, sArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Input input, short[] sArr, int i, int i2) throws Throwable {
        int i3;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        int available = InputArraysKt.readAvailable(input, sArr, i, i2);
        if (available > 0 && i <= (i + available) - 1) {
            while (true) {
                sArr[i] = Short.reverseBytes(sArr[i]);
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-PIFet3Y$default, reason: not valid java name */
    public static /* synthetic */ int m1792readAvailableLittleEndianPIFet3Y$default(Input input, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        return m1791readAvailableLittleEndianPIFet3Y(input, iArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-PIFet3Y, reason: not valid java name */
    public static final int m1791readAvailableLittleEndianPIFet3Y(Input input, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        return readAvailableLittleEndian(input, iArr, i, i2);
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Input input, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        return readAvailableLittleEndian(input, iArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Input input, int[] iArr, int i, int i2) throws Throwable {
        int i3;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        int available = InputArraysKt.readAvailable(input, iArr, i, i2);
        if (available > 0 && i <= (i + available) - 1) {
            while (true) {
                iArr[i] = Integer.reverseBytes(iArr[i]);
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-r2sAqVg$default, reason: not valid java name */
    public static /* synthetic */ int m1798readAvailableLittleEndianr2sAqVg$default(Input input, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        return m1797readAvailableLittleEndianr2sAqVg(input, jArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-r2sAqVg, reason: not valid java name */
    public static final int m1797readAvailableLittleEndianr2sAqVg(Input input, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        return readAvailableLittleEndian(input, jArr, i, i2);
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Input input, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        return readAvailableLittleEndian(input, jArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Input input, long[] jArr, int i, int i2) throws Throwable {
        int i3;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        int available = InputArraysKt.readAvailable(input, jArr, i, i2);
        if (available > 0 && i <= (i + available) - 1) {
            while (true) {
                jArr[i] = Long.reverseBytes(jArr[i]);
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Input input, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        return readAvailableLittleEndian(input, fArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Input input, float[] fArr, int i, int i2) throws Throwable {
        int i3;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        int available = InputArraysKt.readAvailable(input, fArr, i, i2);
        if (available > 0 && i <= (i + available) - 1) {
            while (true) {
                fArr[i] = Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(fArr[i])));
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Input input, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        return readAvailableLittleEndian(input, dArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Input input, double[] dArr, int i, int i2) throws Throwable {
        int i3;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        int available = InputArraysKt.readAvailable(input, dArr, i, i2);
        if (available > 0 && i <= (i + available) - 1) {
            while (true) {
                dArr[i] = Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(dArr[i])));
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-d1ESLyo$default, reason: not valid java name */
    public static /* synthetic */ void m1806readFullyLittleEndiand1ESLyo$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        m1805readFullyLittleEndiand1ESLyo(buffer, sArr, i, i2);
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-d1ESLyo, reason: not valid java name */
    public static final void m1805readFullyLittleEndiand1ESLyo(Buffer buffer, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        readFullyLittleEndian(buffer, sArr, i, i2);
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        readFullyLittleEndian(buffer, sArr, i, i2);
    }

    public static final void readFullyLittleEndian(Buffer buffer, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        BufferPrimitivesKt.readFully(buffer, sArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            sArr[i] = Short.reverseBytes(sArr[i]);
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-uM_xt_c$default, reason: not valid java name */
    public static /* synthetic */ void m1812readFullyLittleEndianuM_xt_c$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        m1811readFullyLittleEndianuM_xt_c(buffer, iArr, i, i2);
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-uM_xt_c, reason: not valid java name */
    public static final void m1811readFullyLittleEndianuM_xt_c(Buffer buffer, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        readFullyLittleEndian(buffer, iArr, i, i2);
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        readFullyLittleEndian(buffer, iArr, i, i2);
    }

    public static final void readFullyLittleEndian(Buffer buffer, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        BufferPrimitivesKt.readFully(buffer, iArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            iArr[i] = Integer.reverseBytes(iArr[i]);
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-eOostTs$default, reason: not valid java name */
    public static /* synthetic */ void m1808readFullyLittleEndianeOostTs$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        m1807readFullyLittleEndianeOostTs(buffer, jArr, i, i2);
    }

    /* JADX INFO: renamed from: readFullyLittleEndian-eOostTs, reason: not valid java name */
    public static final void m1807readFullyLittleEndianeOostTs(Buffer buffer, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        readFullyLittleEndian(buffer, jArr, i, i2);
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        readFullyLittleEndian(buffer, jArr, i, i2);
    }

    public static final void readFullyLittleEndian(Buffer buffer, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        BufferPrimitivesKt.readFully(buffer, jArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            jArr[i] = Long.reverseBytes(jArr[i]);
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Buffer buffer, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        readFullyLittleEndian(buffer, fArr, i, i2);
    }

    public static final void readFullyLittleEndian(Buffer buffer, float[] fArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        BufferPrimitivesKt.readFully(buffer, fArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            fArr[i] = Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(fArr[i])));
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    public static /* synthetic */ void readFullyLittleEndian$default(Buffer buffer, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        readFullyLittleEndian(buffer, dArr, i, i2);
    }

    public static final void readFullyLittleEndian(Buffer buffer, double[] dArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        BufferPrimitivesKt.readFully(buffer, dArr, i, i2);
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            dArr[i] = Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(dArr[i])));
            if (i == i3) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-d1ESLyo$default, reason: not valid java name */
    public static /* synthetic */ int m1794readAvailableLittleEndiand1ESLyo$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        return m1793readAvailableLittleEndiand1ESLyo(buffer, sArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-d1ESLyo, reason: not valid java name */
    public static final int m1793readAvailableLittleEndiand1ESLyo(Buffer buffer, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        return readAvailableLittleEndian(buffer, sArr, i, i2);
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        return readAvailableLittleEndian(buffer, sArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Buffer buffer, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        int available = BufferPrimitivesKt.readAvailable(buffer, sArr, i, i2);
        int i3 = (i + available) - 1;
        if (i <= i3) {
            while (true) {
                sArr[i] = Short.reverseBytes(sArr[i]);
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-uM_xt_c$default, reason: not valid java name */
    public static /* synthetic */ int m1800readAvailableLittleEndianuM_xt_c$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        return m1799readAvailableLittleEndianuM_xt_c(buffer, iArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-uM_xt_c, reason: not valid java name */
    public static final int m1799readAvailableLittleEndianuM_xt_c(Buffer buffer, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        return readAvailableLittleEndian(buffer, iArr, i, i2);
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        return readAvailableLittleEndian(buffer, iArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Buffer buffer, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        int available = BufferPrimitivesKt.readAvailable(buffer, iArr, i, i2);
        int i3 = (i + available) - 1;
        if (i <= i3) {
            while (true) {
                iArr[i] = Integer.reverseBytes(iArr[i]);
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-eOostTs$default, reason: not valid java name */
    public static /* synthetic */ int m1796readAvailableLittleEndianeOostTs$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        return m1795readAvailableLittleEndianeOostTs(buffer, jArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailableLittleEndian-eOostTs, reason: not valid java name */
    public static final int m1795readAvailableLittleEndianeOostTs(Buffer buffer, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        return readAvailableLittleEndian(buffer, jArr, i, i2);
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        return readAvailableLittleEndian(buffer, jArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Buffer buffer, long[] jArr, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        int available = BufferPrimitivesKt.readAvailable(buffer, jArr, i, i2);
        if (available > 0 && i <= (i + available) - 1) {
            while (true) {
                jArr[i] = Long.reverseBytes(jArr[i]);
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Buffer buffer, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        return readAvailableLittleEndian(buffer, fArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Buffer buffer, float[] fArr, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        int available = BufferPrimitivesKt.readAvailable(buffer, fArr, i, i2);
        if (available > 0 && i <= (i + available) - 1) {
            while (true) {
                fArr[i] = Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(fArr[i])));
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    public static /* synthetic */ int readAvailableLittleEndian$default(Buffer buffer, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        return readAvailableLittleEndian(buffer, dArr, i, i2);
    }

    public static final int readAvailableLittleEndian(Buffer buffer, double[] dArr, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        int available = BufferPrimitivesKt.readAvailable(buffer, dArr, i, i2);
        if (available > 0 && i <= (i + available) - 1) {
            while (true) {
                dArr[i] = Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(dArr[i])));
                if (i == i3) {
                    break;
                }
                i++;
            }
        }
        return available;
    }

    private static final <T> T readPrimitiveTemplate(Function0<? extends T> function0, Function1<? super T, ? extends T> function1) {
        return function1.invoke(function0.invoke());
    }

    private static final <T> T readPrimitiveTemplate(ByteOrder byteOrder, Function0<? extends T> function0, Function1<? super T, ? extends T> function1) {
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] == 1) {
            return function0.invoke();
        }
        return function1.invoke(function0.invoke());
    }

    public static final short readShort(Input input, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] == 1) {
            return InputPrimitivesKt.readShort(input);
        }
        return Short.reverseBytes(InputPrimitivesKt.readShort(input));
    }

    public static final int readInt(Input input, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] == 1) {
            return InputPrimitivesKt.readInt(input);
        }
        return Integer.reverseBytes(InputPrimitivesKt.readInt(input));
    }

    public static final long readLong(Input input, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] == 1) {
            return InputPrimitivesKt.readLong(input);
        }
        return Long.reverseBytes(InputPrimitivesKt.readLong(input));
    }

    public static final float readFloat(Input input, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] == 1) {
            return InputPrimitivesKt.readFloat(input);
        }
        return Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(InputPrimitivesKt.readFloat(input))));
    }

    public static final double readDouble(Input input, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] == 1) {
            return InputPrimitivesKt.readDouble(input);
        }
        return Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(InputPrimitivesKt.readDouble(input))));
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ByteOrder.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[ByteOrder.BIG_ENDIAN.ordinal()] = 1;
        }
    }
}
