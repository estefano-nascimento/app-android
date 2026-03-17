package io.ktor.utils.io;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.core.ByteOrder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.IoBuffer;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u0000 j2\u00020\u0001:\u0001jJ\u0013\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ;\u0010\u000f\u001a\u00020\u00022&\u0010\u000e\u001a\"\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\f\u0012\u0004\u0012\u00020\u00070\nj\u0002`\rH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H¦@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00152\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0002\b\u0018H'¢\u0006\u0004\b\u0019\u0010\u001aJB\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00152'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0002\b\u0018H§@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0010JA\u0010%\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00112\b\b\u0002\u0010!\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011H¦@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J1\u0010(\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0016H¦@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010,\u001a\u00020&2\u0006\u0010+\u001a\u00020*H¦@ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001b\u0010,\u001a\u00020&2\u0006\u0010+\u001a\u00020\u000bH¦@ø\u0001\u0000¢\u0006\u0004\b,\u0010.J+\u0010,\u001a\u00020&2\u0006\u0010+\u001a\u00020/2\u0006\u0010!\u001a\u00020&2\u0006\u00100\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b,\u00101J-\u0010,\u001a\u00020&2\b\b\u0002\u0010\"\u001a\u00020&2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0016H&¢\u0006\u0004\b,\u00103J\u0013\u00104\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b4\u0010\u0004J\u0013\u00106\u001a\u000205H¦@ø\u0001\u0000¢\u0006\u0004\b6\u0010\u0004J\u0013\u00108\u001a\u000207H¦@ø\u0001\u0000¢\u0006\u0004\b8\u0010\u0004J\u0013\u0010:\u001a\u000209H¦@ø\u0001\u0000¢\u0006\u0004\b:\u0010\u0004J#\u0010<\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010;\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u001b\u0010<\u001a\u00020&2\u0006\u0010+\u001a\u00020\u000bH¦@ø\u0001\u0000¢\u0006\u0004\b<\u0010.J+\u0010<\u001a\u00020\u00022\u0006\u0010+\u001a\u00020/2\u0006\u0010!\u001a\u00020&2\u0006\u00100\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b<\u00101J\u0013\u0010>\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b>\u0010\u0004J\u0013\u0010?\u001a\u00020\u0011H¦@ø\u0001\u0000¢\u0006\u0004\b?\u0010\u0004J#\u0010C\u001a\u00020B2\u0006\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ#\u0010F\u001a\u00020B2\u0006\u0010E\u001a\u00020\u00112\u0006\u0010A\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ(\u0010I\u001a\u00020\u00022\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00020\u0016¢\u0006\u0002\b\u0018H'¢\u0006\u0004\bI\u0010JJ\u0013\u0010L\u001a\u00020KH¦@ø\u0001\u0000¢\u0006\u0004\bL\u0010\u0004J<\u0010N\u001a\u00020\u00022'\u0010'\u001a#\b\u0001\u0012\u0004\u0012\u00020M\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0002\b\u0018H§@ø\u0001\u0000¢\u0006\u0004\bN\u0010\u0010J\u001d\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010E\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ1\u0010V\u001a\u00020\u0007\"\f\b\u0000\u0010T*\u00060Rj\u0002`S2\u0006\u0010U\u001a\u00028\u00002\u0006\u0010E\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020&8'X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020\u00078'X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0014\u0010]\u001a\u00020\u00078'X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010\\R\"\u0010e\u001a\u00020^8'@'X§\u000e¢\u0006\u0012\u0012\u0004\bc\u0010d\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001a\u0010i\u001a\u00020\u00118'X§\u0004¢\u0006\f\u0012\u0004\bh\u0010d\u001a\u0004\bf\u0010g\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "", "awaitContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function2;", "Ljava/nio/ByteBuffer;", "Lkotlin/ParameterName;", "Lio/ktor/utils/io/ConsumeEachBufferVisitor;", "visitor", "consumeEachBufferRange", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "max", "discard", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function1;", "Lio/ktor/utils/io/LookAheadSession;", "Lkotlin/ExtensionFunctionType;", "lookAhead", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lio/ktor/utils/io/LookAheadSuspendSession;", "Lkotlin/coroutines/Continuation;", "lookAheadSuspend", "Lio/ktor/utils/io/bits/Memory;", FirebaseAnalytics.Param.DESTINATION, "destinationOffset", "offset", "min", "peekTo-vHUFkk8", "(Ljava/nio/ByteBuffer;JJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "peekTo", "", "consumer", "read", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/IoBuffer;", "dst", "readAvailable", "(Lio/ktor/utils/io/core/IoBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "length", "([BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "block", "(ILkotlin/jvm/functions/Function1;)I", "readBoolean", "", "readByte", "", "readDouble", "", "readFloat", "n", "readFully", "(Lio/ktor/utils/io/core/IoBuffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readInt", "readLong", ContentDisposition.Parameters.Size, "headerSizeHint", "Lio/ktor/utils/io/core/ByteReadPacket;", "readPacket", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "limit", "readRemaining", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ReadSession;", "readSession", "(Lkotlin/jvm/functions/Function1;)V", "", "readShort", "Lio/ktor/utils/io/SuspendableReadSession;", "readSuspendableSession", "", "readUTF8Line", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "A", "out", "readUTF8LineTo", "(Ljava/lang/Appendable;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvailableForRead", "()I", "availableForRead", "isClosedForRead", "()Z", "isClosedForWrite", "Lio/ktor/utils/io/core/ByteOrder;", "getReadByteOrder", "()Lio/ktor/utils/io/core/ByteOrder;", "setReadByteOrder", "(Lio/ktor/utils/io/core/ByteOrder;)V", "getReadByteOrder$annotations", "()V", "readByteOrder", "getTotalBytesRead", "()J", "getTotalBytesRead$annotations", "totalBytesRead", "Companion"}, k = 1, mv = {1, 4, 1})
public interface ByteReadChannel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    Object awaitContent(Continuation<? super Unit> continuation);

    boolean cancel(Throwable cause);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ Object consumeEachBufferRange(Function2<? super ByteBuffer, ? super Boolean, Boolean> function2, Continuation<? super Unit> continuation);

    Object discard(long j, Continuation<? super Long> continuation);

    int getAvailableForRead();

    ByteOrder getReadByteOrder();

    long getTotalBytesRead();

    boolean isClosedForRead();

    boolean isClosedForWrite();

    @Deprecated(message = "Use read { } instead.")
    <R> R lookAhead(Function1<? super LookAheadSession, ? extends R> visitor);

    @Deprecated(message = "Use read { } instead.")
    <R> Object lookAheadSuspend(Function2<? super LookAheadSuspendSession, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation);

    /* JADX INFO: renamed from: peekTo-vHUFkk8 */
    Object mo1581peekTovHUFkk8(ByteBuffer byteBuffer, long j, long j2, long j3, long j4, Continuation<? super Long> continuation);

    Object read(int i, Function1<? super ByteBuffer, Unit> function1, Continuation<? super Unit> continuation);

    int readAvailable(int min, Function1<? super ByteBuffer, Unit> block);

    Object readAvailable(IoBuffer ioBuffer, Continuation<? super Integer> continuation);

    Object readAvailable(ByteBuffer byteBuffer, Continuation<? super Integer> continuation);

    Object readAvailable(byte[] bArr, int i, int i2, Continuation<? super Integer> continuation);

    Object readBoolean(Continuation<? super Boolean> continuation);

    Object readByte(Continuation<? super Byte> continuation);

    Object readDouble(Continuation<? super Double> continuation);

    Object readFloat(Continuation<? super Float> continuation);

    Object readFully(IoBuffer ioBuffer, int i, Continuation<? super Unit> continuation);

    Object readFully(ByteBuffer byteBuffer, Continuation<? super Integer> continuation);

    Object readFully(byte[] bArr, int i, int i2, Continuation<? super Unit> continuation);

    Object readInt(Continuation<? super Integer> continuation);

    Object readLong(Continuation<? super Long> continuation);

    Object readPacket(int i, int i2, Continuation<? super ByteReadPacket> continuation);

    Object readRemaining(long j, int i, Continuation<? super ByteReadPacket> continuation);

    @Deprecated(message = "Use read { } instead.")
    void readSession(Function1<? super ReadSession, Unit> consumer);

    Object readShort(Continuation<? super Short> continuation);

    @Deprecated(message = "Use read { } instead.")
    Object readSuspendableSession(Function2<? super SuspendableReadSession, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation);

    Object readUTF8Line(int i, Continuation<? super String> continuation);

    <A extends Appendable> Object readUTF8LineTo(A a, int i, Continuation<? super Boolean> continuation);

    void setReadByteOrder(ByteOrder byteOrder);

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class DefaultImpls {
        @Deprecated(level = DeprecationLevel.ERROR, message = "Setting byte order is no longer supported. Read/write in big endian and use reverseByteOrder() extensions.")
        public static /* synthetic */ void getReadByteOrder$annotations() {
        }

        @Deprecated(message = "Don't use byte count")
        public static /* synthetic */ void getTotalBytesRead$annotations() {
        }

        public static /* synthetic */ int readAvailable$default(ByteReadChannel byteReadChannel, int i, Function1 function1, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readAvailable");
            }
            if ((i2 & 1) != 0) {
                i = 1;
            }
            return byteReadChannel.readAvailable(i, (Function1<? super ByteBuffer, Unit>) function1);
        }

        /* JADX WARN: Path cross not found for [B:108:0x0104, B:111:0x010c], limit reached: 69 */
        /* JADX WARN: Path cross not found for [B:111:0x010c, B:108:0x0104], limit reached: 69 */
        /* JADX WARN: Removed duplicated region for block: B:100:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:104:0x00ee A[Catch: all -> 0x016c, TryCatch #2 {all -> 0x016c, blocks: (B:102:0x00c8, B:104:0x00ee, B:106:0x00fa, B:108:0x0104, B:112:0x010d, B:105:0x00f4), top: B:139:0x00c8 }] */
        /* JADX WARN: Removed duplicated region for block: B:105:0x00f4 A[Catch: all -> 0x016c, TryCatch #2 {all -> 0x016c, blocks: (B:102:0x00c8, B:104:0x00ee, B:106:0x00fa, B:108:0x0104, B:112:0x010d, B:105:0x00f4), top: B:139:0x00c8 }] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x0104 A[Catch: all -> 0x016c, TryCatch #2 {all -> 0x016c, blocks: (B:102:0x00c8, B:104:0x00ee, B:106:0x00fa, B:108:0x0104, B:112:0x010d, B:105:0x00f4), top: B:139:0x00c8 }] */
        /* JADX WARN: Removed duplicated region for block: B:114:0x0145 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0146  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x0187 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0018  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x00b5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:97:0x00b6  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x0146 -> B:135:0x0151). Please report as a decompilation issue!!! */
        @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static /* synthetic */ java.lang.Object consumeEachBufferRange(io.ktor.utils.io.ByteReadChannel r18, kotlin.jvm.functions.Function2<? super java.nio.ByteBuffer, ? super java.lang.Boolean, java.lang.Boolean> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 393
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannel.DefaultImpls.consumeEachBufferRange(io.ktor.utils.io.ByteReadChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static /* synthetic */ Object read$default(ByteReadChannel byteReadChannel, int i, Function1 function1, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: read");
            }
            if ((i2 & 1) != 0) {
                i = 1;
            }
            return byteReadChannel.read(i, function1, continuation);
        }

        /* JADX INFO: renamed from: peekTo-vHUFkk8$default */
        public static /* synthetic */ Object m1584peekTovHUFkk8$default(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, long j, long j2, long j3, long j4, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return byteReadChannel.mo1581peekTovHUFkk8(byteBuffer, j, j2, j3, j4, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: peekTo");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/ByteReadChannel;", "Empty$delegate", "Lkotlin/Lazy;", "getEmpty", "()Lio/ktor/utils/io/ByteReadChannel;", "Empty"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* JADX INFO: renamed from: Empty$delegate, reason: from kotlin metadata */
        private static final Lazy Empty = LazyKt.lazy(new Function0<ByteChannel>() { // from class: io.ktor.utils.io.ByteReadChannel$Companion$Empty$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ByteChannel invoke() {
                ByteChannel byteChannelByteChannel$default = ByteChannelKt.ByteChannel$default(false, 1, null);
                ByteWriteChannelKt.close(byteChannelByteChannel$default);
                return byteChannelByteChannel$default;
            }
        });

        private Companion() {
        }

        public final ByteReadChannel getEmpty() {
            return (ByteReadChannel) Empty.getValue();
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannel$consumeEachBufferRange$1 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2&\u0010\u0005\u001a\"\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0002\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0097@¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlin/Function2;", "Ljava/nio/ByteBuffer;", "Lkotlin/ParameterName;", "", "Lio/ktor/utils/io/ConsumeEachBufferVisitor;", "visitor", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "consumeEachBufferRange", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "consumeEachBufferRange", ColorUtilsCompanion = "ByteReadChannelJVM.kt", FlutterError = "io.ktor.utils.io.ByteReadChannel$DefaultImpls", IsEnabledMessage = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2}, IsEnabledMessageCompanion = {376, 389, 392}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0"}, ToggleMessageCompanion = {"visitor", "$this$consumeEachBufferRange$iv", "continueFlag$iv", "lastChunkReported$iv", "$this$read$iv$iv", "visitor", "$this$consumeEachBufferRange$iv", "continueFlag$iv", "lastChunkReported$iv", "$this$read$iv$iv", "buffer$iv$iv", "bytesRead$iv$iv", "cause$iv$iv"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.consumeEachBufferRange(null, null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }
}
