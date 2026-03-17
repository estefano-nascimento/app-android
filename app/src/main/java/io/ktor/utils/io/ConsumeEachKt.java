package io.ktor.utils.io;

import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.Buffer;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a?\u0010\b\u001a\u00020\u0007*\u00020\u00002&\u0010\u0006\u001a\"\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0003\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0001j\u0002`\u0005H\u0086Hø\u0001\u0000¢\u0006\u0004\b\b\u0010\t*B\u0010\n\"\u001e\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0003\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u001e\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0003\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0001\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lkotlin/Function2;", "Ljava/nio/ByteBuffer;", "Lkotlin/ParameterName;", "", "Lio/ktor/utils/io/ConsumeEachBufferVisitor;", "visitor", "", "consumeEachBufferRange", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ConsumeEachBufferVisitor"}, k = 2, mv = {1, 4, 1})
public final class ConsumeEachKt {
    /* JADX WARN: Path cross not found for [B:38:0x0106, B:41:0x010e], limit reached: 70 */
    /* JADX WARN: Path cross not found for [B:41:0x010e, B:38:0x0106], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f0 A[Catch: all -> 0x016a, TryCatch #2 {all -> 0x016a, blocks: (B:32:0x00ca, B:34:0x00f0, B:36:0x00fc, B:38:0x0106, B:42:0x010f, B:35:0x00f6), top: B:69:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6 A[Catch: all -> 0x016a, TryCatch #2 {all -> 0x016a, blocks: (B:32:0x00ca, B:34:0x00f0, B:36:0x00fc, B:38:0x0106, B:42:0x010f, B:35:0x00f6), top: B:69:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0106 A[Catch: all -> 0x016a, TryCatch #2 {all -> 0x016a, blocks: (B:32:0x00ca, B:34:0x00f0, B:36:0x00fc, B:38:0x0106, B:42:0x010f, B:35:0x00f6), top: B:69:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0147 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0185 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0148 -> B:67:0x014e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object consumeEachBufferRange(io.ktor.utils.io.ByteReadChannel r18, kotlin.jvm.functions.Function2<? super java.nio.ByteBuffer, ? super java.lang.Boolean, java.lang.Boolean> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ConsumeEachKt.consumeEachBufferRange(io.ktor.utils.io.ByteReadChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Object consumeEachBufferRange$$forInline(ByteReadChannel byteReadChannel, Function2 function2, Continuation continuation) {
        ByteBuffer byteBufferM1609getEmptySK3TCg8;
        boolean zBooleanValue;
        do {
            InlineMarker.mark(0);
            Object objRequestBuffer = ReadSessionKt.requestBuffer(byteReadChannel, 1, continuation);
            InlineMarker.mark(1);
            Buffer empty = (Buffer) objRequestBuffer;
            if (empty == null) {
                empty = Buffer.INSTANCE.getEmpty();
            }
            try {
                ByteBuffer memory = empty.getMemory();
                long readPosition = empty.getReadPosition();
                long writePosition = empty.getWritePosition();
                if (writePosition > readPosition) {
                    byteBufferM1609getEmptySK3TCg8 = Memory.m1604sliceSK3TCg8(memory, readPosition, writePosition - readPosition);
                } else {
                    byteBufferM1609getEmptySK3TCg8 = Memory.INSTANCE.m1609getEmptySK3TCg8();
                }
                boolean z = byteBufferM1609getEmptySK3TCg8.remaining() == byteReadChannel.getAvailableForRead() && byteReadChannel.isClosedForWrite();
                zBooleanValue = ((Boolean) function2.invoke(byteBufferM1609getEmptySK3TCg8, Boolean.valueOf(z))).booleanValue();
                int iPosition = byteBufferM1609getEmptySK3TCg8.position();
                InlineMarker.mark(0);
                ReadSessionKt.completeReadingFromBuffer(byteReadChannel, empty, iPosition, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                if (z && byteReadChannel.isClosedForRead()) {
                    break;
                }
            } catch (Throwable th) {
                InlineMarker.mark(0);
                ReadSessionKt.completeReadingFromBuffer(byteReadChannel, empty, 0, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                throw th;
            }
        } while (zBooleanValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ConsumeEachKt$consumeEachBufferRange$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00002&\u0010\u0006\u001a\"\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0003\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0001j\u0002`\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086H¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lkotlin/Function2;", "Ljava/nio/ByteBuffer;", "Lkotlin/ParameterName;", "", "Lio/ktor/utils/io/ConsumeEachBufferVisitor;", "visitor", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "consumeEachBufferRange", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "consumeEachBufferRange", ColorUtilsCompanion = "ConsumeEach.kt", FlutterError = "io.ktor.utils.io.ConsumeEachKt", IsEnabledMessage = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2}, IsEnabledMessageCompanion = {46, 50, 53}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0"}, ToggleMessageCompanion = {"$this$consumeEachBufferRange", "visitor", "continueFlag", "lastChunkReported", "$this$read$iv", "$this$consumeEachBufferRange", "visitor", "continueFlag", "lastChunkReported", "$this$read$iv", "buffer$iv", "bytesRead$iv", "cause$iv"})
    public static final class AnonymousClass1 extends ContinuationImpl {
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
            return ConsumeEachKt.consumeEachBufferRange(null, null, this);
        }

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }
}
