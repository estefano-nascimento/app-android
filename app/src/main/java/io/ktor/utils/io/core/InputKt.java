package io.ktor.utils.io.core;

import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0017\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\t\u001a+\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\nH\u0087\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u0018\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u001d\u001a/\u0010\u0018\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u001e2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u001f\u001a/\u0010\u0018\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0016\u001a\u00020 2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010!\u001a/\u0010\u0018\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\"2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010#\u001a/\u0010\u0018\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0016\u001a\u00020$2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010%\u001a/\u0010\u0018\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0016\u001a\u00020&2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010'\u001a%\u0010(\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010)\u001a/\u0010(\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010*\u001a/\u0010(\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u001e2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010+\u001a/\u0010(\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0016\u001a\u00020 2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010,\u001a/\u0010(\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\"2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010-\u001a/\u0010(\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0016\u001a\u00020$2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010.\u001a/\u0010(\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0016\u001a\u00020&2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010/\u001a+\u00102\u001a\u00020\u0006*\u00020\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010\nH\u0087\bø\u0001\u0000¢\u0006\u0004\b2\u0010\u000e\u001a5\u00104\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u00103\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00040\nH\u0087\bø\u0001\u0000¢\u0006\u0004\b4\u00105\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lio/ktor/utils/io/core/Input;", "", "discard", "(Lio/ktor/utils/io/core/Input;)J", "", "n", "", "discardExact", "(Lio/ktor/utils/io/core/Input;I)V", "(Lio/ktor/utils/io/core/Input;J)V", "Lkotlin/Function1;", "", "block", "forEach", "(Lio/ktor/utils/io/core/Input;Lkotlin/jvm/functions/Function1;)V", "", "peekCharUtf8", "(Lio/ktor/utils/io/core/Input;)C", "first", "peekCharUtf8Impl", "(Lio/ktor/utils/io/core/Input;I)C", "Lio/ktor/utils/io/core/IoBuffer;", "dst", ContentDisposition.Parameters.Size, "readAvailable", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/IoBuffer;I)I", "", "offset", "length", "(Lio/ktor/utils/io/core/Input;[BII)I", "", "(Lio/ktor/utils/io/core/Input;[DII)I", "", "(Lio/ktor/utils/io/core/Input;[FII)I", "", "(Lio/ktor/utils/io/core/Input;[III)I", "", "(Lio/ktor/utils/io/core/Input;[JII)I", "", "(Lio/ktor/utils/io/core/Input;[SII)I", "readFully", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/IoBuffer;I)V", "(Lio/ktor/utils/io/core/Input;[BII)V", "(Lio/ktor/utils/io/core/Input;[DII)V", "(Lio/ktor/utils/io/core/Input;[FII)V", "(Lio/ktor/utils/io/core/Input;[III)V", "(Lio/ktor/utils/io/core/Input;[JII)V", "(Lio/ktor/utils/io/core/Input;[SII)V", "Lio/ktor/utils/io/core/Buffer;", "", "takeWhile", "initialSize", "takeWhileSize", "(Lio/ktor/utils/io/core/Input;ILkotlin/jvm/functions/Function1;)V"}, k = 2, mv = {1, 4, 1})
public final class InputKt {
    public static final long discard(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return input.discard(Long.MAX_VALUE);
    }

    public static final void discardExact(Input input, long j) {
        Intrinsics.checkNotNullParameter(input, "");
        long jDiscard = input.discard(j);
        if (jDiscard == j) {
            return;
        }
        StringBuilder sb = new StringBuilder("Only ");
        sb.append(jDiscard);
        sb.append(" bytes were discarded of ");
        sb.append(j);
        sb.append(" requested");
        throw new IllegalStateException(sb.toString());
    }

    public static final void discardExact(Input input, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        discardExact(input, i);
    }

    @DangerousInternalIoApi
    public static final void takeWhile(Input input, Function1<? super Buffer, Boolean> function1) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    if (!function1.invoke(chunkBufferM1863prepareReadFirstHead).booleanValue()) {
                        z = true;
                        break;
                    }
                    z = false;
                    try {
                        ChunkBuffer chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        if (chunkBufferPrepareReadNextHead == null) {
                            break;
                        } else {
                            chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        }
                    } catch (Throwable th) {
                        th = th;
                        InlineMarker.finallyStart(1);
                        if (z) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        }
                        InlineMarker.finallyEnd(1);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                }
            }
            InlineMarker.finallyStart(1);
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ void takeWhileSize$default(Input input, int i, Function1 function1, int i2, Object obj) throws Throwable {
        boolean z;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        if ((i2 & 1) != 0) {
            i = 1;
        }
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, i);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i) {
                        try {
                            i = ((Number) function1.invoke(chunkBufferM1863prepareReadFirstHead)).intValue();
                            InlineMarker.finallyStart(1);
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition();
                            InlineMarker.finallyEnd(1);
                        } finally {
                        }
                    }
                    z = false;
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            InlineMarker.finallyStart(1);
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            InlineMarker.finallyEnd(1);
                            throw th;
                        }
                    } else if (writePosition >= i) {
                        ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer3.getCapacity() - chunkBuffer3.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        break;
                    }
                    if (i <= 0) {
                        z = true;
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                }
            }
            InlineMarker.finallyStart(1);
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
            InlineMarker.finallyEnd(1);
        }
    }

    @DangerousInternalIoApi
    public static final void takeWhileSize(Input input, int i, Function1<? super Buffer, Integer> function1) throws Throwable {
        boolean z;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, i);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i) {
                        try {
                            i = function1.invoke(chunkBufferM1863prepareReadFirstHead).intValue();
                            InlineMarker.finallyStart(1);
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition();
                            InlineMarker.finallyEnd(1);
                        } finally {
                        }
                    }
                    z = false;
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            InlineMarker.finallyStart(1);
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            InlineMarker.finallyEnd(1);
                            throw th;
                        }
                    } else if (writePosition >= i) {
                        ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer3.getCapacity() - chunkBuffer3.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        break;
                    }
                    if (i <= 0) {
                        z = true;
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                }
            }
            InlineMarker.finallyStart(1);
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
            InlineMarker.finallyEnd(1);
        }
    }

    @ExperimentalIoApi
    public static final char peekCharUtf8(Input input) throws EOFException {
        Intrinsics.checkNotNullParameter(input, "");
        int iTryPeek = input.tryPeek();
        if ((iTryPeek & 128) == 0) {
            return (char) iTryPeek;
        }
        if (iTryPeek == -1) {
            throw new EOFException("Failed to peek a char: end of input");
        }
        return peekCharUtf8Impl(input, iTryPeek);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final char peekCharUtf8Impl(io.ktor.utils.io.core.Input r16, int r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.InputKt.peekCharUtf8Impl(io.ktor.utils.io.core.Input, int):char");
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int readAvailable(Input input, IoBuffer ioBuffer, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return InputArraysKt.readAvailable(input, ioBuffer, i);
    }

    public static /* synthetic */ int readAvailable$default(Input input, IoBuffer ioBuffer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            IoBuffer ioBuffer2 = ioBuffer;
            i = ioBuffer2.getLimit() - ioBuffer2.getWritePosition();
        }
        return readAvailable(input, ioBuffer, i);
    }

    public static /* synthetic */ int readAvailable$default(Input input, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        return readAvailable(input, bArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int readAvailable(Input input, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        return InputArraysKt.readAvailable(input, bArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        return readAvailable(input, sArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int readAvailable(Input input, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        return InputArraysKt.readAvailable(input, sArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        return readAvailable(input, iArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int readAvailable(Input input, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        return InputArraysKt.readAvailable(input, iArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        return readAvailable(input, jArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int readAvailable(Input input, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        return InputArraysKt.readAvailable(input, jArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        return readAvailable(input, fArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int readAvailable(Input input, float[] fArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        return InputArraysKt.readAvailable(input, fArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        return readAvailable(input, dArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int readAvailable(Input input, double[] dArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        return InputArraysKt.readAvailable(input, dArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void readFully(Input input, IoBuffer ioBuffer, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        InputArraysKt.readFully(input, ioBuffer, i);
    }

    public static /* synthetic */ void readFully$default(Input input, IoBuffer ioBuffer, int i, int i2, Object obj) throws Throwable {
        if ((i2 & 2) != 0) {
            IoBuffer ioBuffer2 = ioBuffer;
            i = ioBuffer2.getLimit() - ioBuffer2.getWritePosition();
        }
        readFully(input, ioBuffer, i);
    }

    public static /* synthetic */ void readFully$default(Input input, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        readFully(input, bArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void readFully(Input input, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        InputArraysKt.readFully(input, bArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, short[] sArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        readFully(input, sArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void readFully(Input input, short[] sArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        InputArraysKt.readFully(input, sArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, int[] iArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        readFully(input, iArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void readFully(Input input, int[] iArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        InputArraysKt.readFully(input, iArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, long[] jArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        readFully(input, jArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void readFully(Input input, long[] jArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        InputArraysKt.readFully(input, jArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, float[] fArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        readFully(input, fArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void readFully(Input input, float[] fArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        InputArraysKt.readFully(input, fArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, double[] dArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        readFully(input, dArr, i, i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void readFully(Input input, double[] dArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        InputArraysKt.readFully(input, dArr, i, i2);
    }

    @ExperimentalIoApi
    public static final void forEach(Input input, Function1<? super Byte, Unit> function1) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            do {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    ByteBuffer memory = chunkBuffer.getMemory();
                    int readPosition = chunkBuffer.getReadPosition();
                    int writePosition = chunkBuffer.getWritePosition();
                    for (int i = readPosition; i < writePosition; i++) {
                        function1.invoke(Byte.valueOf(memory.get(i)));
                    }
                    chunkBuffer.discardExact(writePosition - readPosition);
                } catch (Throwable th) {
                    th = th;
                    z = true;
                }
                try {
                    chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                    InlineMarker.finallyStart(1);
                    if (z) {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                    }
                    InlineMarker.finallyEnd(1);
                    throw th;
                }
            } while (chunkBufferM1863prepareReadFirstHead != null);
            InlineMarker.finallyStart(1);
            InlineMarker.finallyEnd(1);
        }
    }
}
