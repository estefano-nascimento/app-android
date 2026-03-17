package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.ThreadLocalEventLoop;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0003\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082\b\u001aU\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u0002H\u000f0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00122%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0019\u001a\u0012\u0010\u001a\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\r0\u0005H\u0000\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"REUSABLE_CLAIMED", "Lkotlinx/coroutines/internal/Symbol;", "UNDEFINED", "executeUnconfined", "", "Lkotlinx/coroutines/internal/DispatchedContinuation;", "contState", "", "mode", "", "doYield", "block", "Lkotlin/Function0;", "", "resumeCancellableWith", "T", "Lkotlin/coroutines/Continuation;", "result", "Lkotlin/Result;", "onCancellation", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "yieldUndispatched", "kotlinx-coroutines-core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DispatchedContinuationKt {
    private static final Symbol IsEnabledMessageCompanion = new Symbol("UNDEFINED");
    public static final Symbol FlutterError = new Symbol("REUSABLE_CLAIMED");

    /* JADX WARN: Removed duplicated region for block: B:156:0x00a3 A[Catch: all -> 0x00c5, DONT_GENERATE, TryCatch #0 {all -> 0x00c5, blocks: (B:139:0x0044, B:141:0x0054, B:143:0x005a, B:145:0x0065, B:146:0x006c, B:157:0x00a6, B:160:0x00ab, B:163:0x00b4, B:147:0x007e, B:149:0x008e, B:154:0x009d, B:156:0x00a3, B:166:0x00bb, B:169:0x00c4, B:168:0x00c1, B:152:0x0094), top: B:184:0x0044, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> void ColorUtilsCompanion(kotlin.coroutines.Continuation<? super T> r9, java.lang.Object r10, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r11) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.DispatchedContinuationKt.ColorUtilsCompanion(kotlin.coroutines.Continuation, java.lang.Object, kotlin.jvm.functions.Function1):void");
    }

    public static final boolean IsEnabledMessageCompanion(DispatchedContinuation<? super Unit> dispatchedContinuation) {
        DispatchedTask<?> dispatchedTaskRemoveFirstOrNull;
        Unit unit = Unit.INSTANCE;
        DebugKt.IsEnabledMessage();
        ThreadLocalEventLoop threadLocalEventLoop = ThreadLocalEventLoop.INSTANCE;
        EventLoop eventLoopIsEnabledMessage = ThreadLocalEventLoop.IsEnabledMessage();
        ArrayDeque<DispatchedTask<?>> arrayDeque = eventLoopIsEnabledMessage.ColorUtilsCompanion;
        if (!(arrayDeque != null ? arrayDeque.isEmpty() : true)) {
            if (eventLoopIsEnabledMessage.IsEnabledMessage >= 4294967296L) {
                dispatchedContinuation.IsEnabledMessage = unit;
                dispatchedContinuation.IsEnabledMessageCompanion = 1;
                DispatchedContinuation<? super Unit> dispatchedContinuation2 = dispatchedContinuation;
                ArrayDeque<DispatchedTask<?>> arrayDeque2 = eventLoopIsEnabledMessage.ColorUtilsCompanion;
                if (arrayDeque2 == null) {
                    arrayDeque2 = new ArrayDeque<>();
                    eventLoopIsEnabledMessage.ColorUtilsCompanion = arrayDeque2;
                }
                arrayDeque2.addLast(dispatchedContinuation2);
                return true;
            }
            DispatchedContinuation<? super Unit> dispatchedContinuation3 = dispatchedContinuation;
            eventLoopIsEnabledMessage.IsEnabledMessage += 4294967296L;
            try {
                dispatchedContinuation.run();
                while (true) {
                    ArrayDeque<DispatchedTask<?>> arrayDeque3 = eventLoopIsEnabledMessage.ColorUtilsCompanion;
                    if (arrayDeque3 != null && (dispatchedTaskRemoveFirstOrNull = arrayDeque3.removeFirstOrNull()) != null) {
                        dispatchedTaskRemoveFirstOrNull.run();
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return false;
    }
}
