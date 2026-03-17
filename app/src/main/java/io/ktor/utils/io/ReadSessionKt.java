package io.ktor.utils.io;

import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.Buffer;
import io.ktor.utils.io.core.ExperimentalIoApi;
import io.ktor.utils.io.core.IoBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aP\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00032-\u0010\r\u001a)\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\t\u0012\u00070\f¢\u0006\u0002\b\u000b\u0012\t\u0012\u00070\f¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\u00030\tH\u0087Hø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0000H\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0014\u001a!\u0010\u0017\u001a\u0004\u0018\u00010\u0001*\u00020\u00102\u0006\u0010\b\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/core/Buffer;", "buffer", "", "bytesRead", "", "completeReadingFromBuffer", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/core/Buffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "desiredSize", "Lkotlin/Function3;", "Lio/ktor/utils/io/bits/Memory;", "Lkotlin/ParameterName;", "", "block", "read", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/SuspendableReadSession;", "readSessionFor", "(Lio/ktor/utils/io/ByteReadChannel;)Lio/ktor/utils/io/SuspendableReadSession;", "requestBuffer", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "requestBufferFallback", "requestBufferSuspend", "(Lio/ktor/utils/io/SuspendableReadSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class ReadSessionKt {
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @io.ktor.utils.io.core.ExperimentalIoApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object read(io.ktor.utils.io.ByteReadChannel r7, int r8, kotlin.jvm.functions.Function3<? super io.ktor.utils.io.bits.Memory, ? super java.lang.Long, ? super java.lang.Long, java.lang.Integer> r9, kotlin.coroutines.Continuation<? super java.lang.Integer> r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof io.ktor.utils.io.ReadSessionKt.C06281
            if (r0 == 0) goto L14
            r0 = r10
            io.ktor.utils.io.ReadSessionKt$read$1 r0 = (io.ktor.utils.io.ReadSessionKt.C06281) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 + r2
            r0.label = r10
            goto L19
        L14:
            io.ktor.utils.io.ReadSessionKt$read$1 r0 = new io.ktor.utils.io.ReadSessionKt$read$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L5a
            if (r2 == r5) goto L4d
            if (r2 == r4) goto L3d
            if (r2 == r3) goto L34
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$0
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lc3
        L3d:
            int r7 = r0.I$0
            java.lang.Object r8 = r0.L$1
            io.ktor.utils.io.core.Buffer r8 = (io.ktor.utils.io.core.Buffer) r8
            java.lang.Object r9 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r9 = (io.ktor.utils.io.ByteReadChannel) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L4b
            goto Laa
        L4b:
            r7 = move-exception
            goto Laf
        L4d:
            java.lang.Object r7 = r0.L$1
            r9 = r7
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
            java.lang.Object r7 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r7 = (io.ktor.utils.io.ByteReadChannel) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6a
        L5a:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.L$0 = r7
            r0.L$1 = r9
            r0.label = r5
            java.lang.Object r10 = requestBuffer(r7, r8, r0)
            if (r10 != r1) goto L6a
            return r1
        L6a:
            io.ktor.utils.io.core.Buffer r10 = (io.ktor.utils.io.core.Buffer) r10
            if (r10 != 0) goto L74
            io.ktor.utils.io.core.Buffer$Companion r8 = io.ktor.utils.io.core.Buffer.INSTANCE
            io.ktor.utils.io.core.Buffer r10 = r8.getEmpty()
        L74:
            java.nio.ByteBuffer r8 = r10.getMemory()     // Catch: java.lang.Throwable -> Lb1
            io.ktor.utils.io.bits.Memory r8 = io.ktor.utils.io.bits.Memory.m1592boximpl(r8)     // Catch: java.lang.Throwable -> Lb1
            int r2 = r10.getReadPosition()     // Catch: java.lang.Throwable -> Lb1
            long r5 = (long) r2     // Catch: java.lang.Throwable -> Lb1
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)     // Catch: java.lang.Throwable -> Lb1
            int r5 = r10.getWritePosition()     // Catch: java.lang.Throwable -> Lb1
            long r5 = (long) r5     // Catch: java.lang.Throwable -> Lb1
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r8 = r9.invoke(r8, r2, r5)     // Catch: java.lang.Throwable -> Lb1
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> Lb1
            int r8 = r8.intValue()     // Catch: java.lang.Throwable -> Lb1
            r0.L$0 = r7     // Catch: java.lang.Throwable -> Lb1
            r0.L$1 = r10     // Catch: java.lang.Throwable -> Lb1
            r0.I$0 = r8     // Catch: java.lang.Throwable -> Lb1
            r0.label = r4     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r9 = completeReadingFromBuffer(r7, r10, r8, r0)     // Catch: java.lang.Throwable -> Lb1
            if (r9 != r1) goto La7
            return r1
        La7:
            r9 = r7
            r7 = r8
            r8 = r10
        Laa:
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)     // Catch: java.lang.Throwable -> L4b
            return r7
        Laf:
            r10 = r8
            goto Lb4
        Lb1:
            r8 = move-exception
            r9 = r7
            r7 = r8
        Lb4:
            r0.L$0 = r7
            r8 = 0
            r0.L$1 = r8
            r0.label = r3
            r8 = 0
            java.lang.Object r8 = completeReadingFromBuffer(r9, r10, r8, r0)
            if (r8 != r1) goto Lc3
            return r1
        Lc3:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ReadSessionKt.read(io.ktor.utils.io.ByteReadChannel, int, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @ExperimentalIoApi
    private static final Object read$$forInline(ByteReadChannel byteReadChannel, int i, Function3 function3, Continuation continuation) {
        InlineMarker.mark(0);
        Object objRequestBuffer = requestBuffer(byteReadChannel, i, continuation);
        InlineMarker.mark(1);
        Buffer empty = (Buffer) objRequestBuffer;
        if (empty == null) {
            empty = Buffer.INSTANCE.getEmpty();
        }
        try {
            int iIntValue = ((Number) function3.invoke(Memory.m1592boximpl(empty.getMemory()), Long.valueOf(empty.getReadPosition()), Long.valueOf(empty.getWritePosition()))).intValue();
            InlineMarker.mark(0);
            completeReadingFromBuffer(byteReadChannel, empty, iIntValue, continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Integer.valueOf(iIntValue);
        } catch (Throwable th) {
            InlineMarker.mark(0);
            completeReadingFromBuffer(byteReadChannel, empty, 0, continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            throw th;
        }
    }

    public static /* synthetic */ Object read$default(ByteReadChannel byteReadChannel, int i, Function3 function3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        InlineMarker.mark(0);
        Object objRequestBuffer = requestBuffer(byteReadChannel, i, continuation);
        InlineMarker.mark(1);
        Buffer empty = (Buffer) objRequestBuffer;
        if (empty == null) {
            empty = Buffer.INSTANCE.getEmpty();
        }
        try {
            int iIntValue = ((Number) function3.invoke(Memory.m1592boximpl(empty.getMemory()), Long.valueOf(empty.getReadPosition()), Long.valueOf(empty.getWritePosition()))).intValue();
            InlineMarker.mark(0);
            completeReadingFromBuffer(byteReadChannel, empty, iIntValue, continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Integer.valueOf(iIntValue);
        } catch (Throwable th) {
            InlineMarker.mark(0);
            completeReadingFromBuffer(byteReadChannel, empty, 0, continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            throw th;
        }
    }

    public static final Object requestBuffer(ByteReadChannel byteReadChannel, int i, Continuation<? super Buffer> continuation) {
        SuspendableReadSession suspendableReadSessionStartReadSession;
        if (byteReadChannel instanceof SuspendableReadSession) {
            suspendableReadSessionStartReadSession = (SuspendableReadSession) byteReadChannel;
        } else {
            suspendableReadSessionStartReadSession = byteReadChannel instanceof HasReadSession ? ((HasReadSession) byteReadChannel).startReadSession() : null;
        }
        if (suspendableReadSessionStartReadSession != null) {
            IoBuffer ioBufferRequest = suspendableReadSessionStartReadSession.request(RangesKt.coerceAtMost(i, 8));
            return ioBufferRequest != null ? ioBufferRequest : requestBufferSuspend(suspendableReadSessionStartReadSession, i, continuation);
        }
        return requestBufferFallback(byteReadChannel, i, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object completeReadingFromBuffer(io.ktor.utils.io.ByteReadChannel r4, io.ktor.utils.io.core.Buffer r5, int r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.utils.io.ReadSessionKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            io.ktor.utils.io.ReadSessionKt$completeReadingFromBuffer$1 r0 = (io.ktor.utils.io.ReadSessionKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 + r2
            r0.label = r7
            goto L19
        L14:
            io.ktor.utils.io.ReadSessionKt$completeReadingFromBuffer$1 r0 = new io.ktor.utils.io.ReadSessionKt$completeReadingFromBuffer$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L74
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            if (r6 < 0) goto L77
            boolean r7 = r4 instanceof io.ktor.utils.io.HasReadSession
            if (r7 == 0) goto L43
            r2 = r4
            io.ktor.utils.io.HasReadSession r2 = (io.ktor.utils.io.HasReadSession) r2
            io.ktor.utils.io.SuspendableReadSession r2 = r2.startReadSession()
            goto L44
        L43:
            r2 = 0
        L44:
            if (r2 == 0) goto L53
            r2.discard(r6)
            if (r7 == 0) goto L50
            io.ktor.utils.io.HasReadSession r4 = (io.ktor.utils.io.HasReadSession) r4
            r4.endReadSession()
        L50:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L53:
            boolean r7 = r5 instanceof io.ktor.utils.io.core.internal.ChunkBuffer
            if (r7 == 0) goto L74
            io.ktor.utils.io.core.internal.ChunkBuffer$Companion r7 = io.ktor.utils.io.core.internal.ChunkBuffer.INSTANCE
            io.ktor.utils.io.core.internal.ChunkBuffer r7 = r7.getEmpty()
            if (r5 == r7) goto L74
            io.ktor.utils.io.core.internal.ChunkBuffer r5 = (io.ktor.utils.io.core.internal.ChunkBuffer) r5
            io.ktor.utils.io.core.internal.ChunkBuffer$Companion r7 = io.ktor.utils.io.core.internal.ChunkBuffer.INSTANCE
            io.ktor.utils.io.pool.ObjectPool r7 = r7.getPool()
            r5.release(r7)
            long r5 = (long) r6
            r0.label = r3
            java.lang.Object r4 = r4.discard(r5, r0)
            if (r4 != r1) goto L74
            return r1
        L74:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L77:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "bytesRead shouldn't be negative: "
            r4.<init>(r5)
            r4.append(r6)
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ReadSessionKt.completeReadingFromBuffer(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.core.Buffer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ java.lang.Object requestBufferSuspend(io.ktor.utils.io.SuspendableReadSession r4, int r5, kotlin.coroutines.Continuation<? super io.ktor.utils.io.core.Buffer> r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.ReadSessionKt.C06301
            if (r0 == 0) goto L14
            r0 = r6
            io.ktor.utils.io.ReadSessionKt$requestBufferSuspend$1 r0 = (io.ktor.utils.io.ReadSessionKt.C06301) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 + r2
            r0.label = r6
            goto L19
        L14:
            io.ktor.utils.io.ReadSessionKt$requestBufferSuspend$1 r0 = new io.ktor.utils.io.ReadSessionKt$requestBufferSuspend$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.SuspendableReadSession r4 = (io.ktor.utils.io.SuspendableReadSession) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.await(r5, r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            io.ktor.utils.io.core.IoBuffer r4 = r4.request(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ReadSessionKt.requestBufferSuspend(io.ktor.utils.io.SuspendableReadSession, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ java.lang.Object requestBufferFallback(io.ktor.utils.io.ByteReadChannel r15, int r16, kotlin.coroutines.Continuation<? super io.ktor.utils.io.core.internal.ChunkBuffer> r17) {
        /*
            r0 = r17
            boolean r1 = r0 instanceof io.ktor.utils.io.ReadSessionKt.C06291
            if (r1 == 0) goto L16
            r1 = r0
            io.ktor.utils.io.ReadSessionKt$requestBufferFallback$1 r1 = (io.ktor.utils.io.ReadSessionKt.C06291) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 + r3
            r1.label = r0
            goto L1b
        L16:
            io.ktor.utils.io.ReadSessionKt$requestBufferFallback$1 r1 = new io.ktor.utils.io.ReadSessionKt$requestBufferFallback$1
            r1.<init>(r0)
        L1b:
            r12 = r1
            java.lang.Object r0 = r12.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r12.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r1 = r12.L$0
            io.ktor.utils.io.core.internal.ChunkBuffer r1 = (io.ktor.utils.io.core.internal.ChunkBuffer) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto L74
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            kotlin.ResultKt.throwOnFailure(r0)
            io.ktor.utils.io.core.internal.ChunkBuffer$Companion r0 = io.ktor.utils.io.core.internal.ChunkBuffer.INSTANCE
            io.ktor.utils.io.pool.ObjectPool r0 = r0.getPool()
            java.lang.Object r0 = r0.borrow()
            io.ktor.utils.io.core.internal.ChunkBuffer r0 = (io.ktor.utils.io.core.internal.ChunkBuffer) r0
            java.nio.ByteBuffer r4 = r0.getMemory()
            int r2 = r0.getWritePosition()
            long r5 = (long) r2
            r2 = r16
            long r8 = (long) r2
            r2 = r0
            io.ktor.utils.io.core.Buffer r2 = (io.ktor.utils.io.core.Buffer) r2
            int r7 = r2.getLimit()
            int r2 = r2.getWritePosition()
            int r7 = r7 - r2
            long r10 = (long) r7
            r12.L$0 = r0
            r12.label = r3
            r13 = 0
            r2 = r15
            r3 = r4
            r4 = r5
            r6 = r13
            java.lang.Object r2 = r2.mo1581peekTovHUFkk8(r3, r4, r6, r8, r10, r12)
            if (r2 != r1) goto L72
            return r1
        L72:
            r1 = r0
            r0 = r2
        L74:
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            int r0 = (int) r2
            r1.commitWritten(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ReadSessionKt.requestBufferFallback(io.ktor.utils.io.ByteReadChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final SuspendableReadSession readSessionFor(ByteReadChannel byteReadChannel) {
        if (byteReadChannel instanceof HasReadSession) {
            return ((HasReadSession) byteReadChannel).startReadSession();
        }
        return null;
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ReadSessionKt$completeReadingFromBuffer$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0080@¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/core/Buffer;", "buffer", "", "bytesRead", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "completeReadingFromBuffer", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/core/Buffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "completeReadingFromBuffer", ColorUtilsCompanion = "ReadSession.kt", FlutterError = "io.ktor.utils.io.ReadSessionKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {118}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadSessionKt.completeReadingFromBuffer(null, null, 0, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ReadSessionKt$read$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0087H"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "desiredSize", "Lkotlin/Function3;", "Lio/ktor/utils/io/bits/Memory;", "Lkotlin/ParameterName;", "name", "source", "", "start", "endExclusive", "block", "Lkotlin/coroutines/Continuation;", "continuation", "", "read"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "read", ColorUtilsCompanion = "ReadSession.kt", FlutterError = "io.ktor.utils.io.ReadSessionKt", IsEnabledMessage = {0, 0, 1, 1, 1, 2}, IsEnabledMessageCompanion = {24, 28, 31}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1", "I$0", "L$0"}, ToggleMessageCompanion = {"$this$read", "block", "$this$read", "buffer", "bytesRead", "cause"})
    public static final class C06281 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadSessionKt.read(null, 0, null, this);
        }

        public C06281(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ReadSessionKt$requestBufferFallback$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "desiredSize", "Lkotlin/coroutines/Continuation;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "continuation", "", "requestBufferFallback", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "requestBufferFallback", ColorUtilsCompanion = "ReadSession.kt", FlutterError = "io.ktor.utils.io.ReadSessionKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {131}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"chunk"})
    static final class C06291 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadSessionKt.requestBufferFallback(null, 0, this);
        }

        C06291(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ReadSessionKt$requestBufferSuspend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0082@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/utils/io/SuspendableReadSession;", "", "desiredSize", "Lkotlin/coroutines/Continuation;", "Lio/ktor/utils/io/core/Buffer;", "continuation", "", "requestBufferSuspend", "(Lio/ktor/utils/io/SuspendableReadSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "requestBufferSuspend", ColorUtilsCompanion = "ReadSession.kt", FlutterError = "io.ktor.utils.io.ReadSessionKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {124}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$requestBufferSuspend"})
    static final class C06301 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadSessionKt.requestBufferSuspend(null, 0, this);
        }

        C06301(Continuation continuation) {
            super(continuation);
        }
    }
}
