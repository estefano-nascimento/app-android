package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\n\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0018\u0010\u0005\u001a\u00020\b*\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f\"\u0018\u0010\u000e\u001a\u00020\b*\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\f"}, d2 = {"T", "Lkotlinx/coroutines/DispatchedTask;", "", "p0", "", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/DispatchedTask;I)V", "Lkotlin/coroutines/Continuation;", "", "p1", "ColorUtils", "(Lkotlinx/coroutines/DispatchedTask;Lkotlin/coroutines/Continuation;Z)V", "(I)Z", "IsEnabledMessage", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DispatchedTaskKt {
    public static final boolean ColorUtils(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean IsEnabledMessage(int i) {
        return i == 2;
    }

    /* JADX WARN: Finally extract failed */
    public static final <T> void IsEnabledMessageCompanion(DispatchedTask<? super T> dispatchedTask, int i) {
        DispatchedTask<?> dispatchedTaskRemoveFirstOrNull;
        if (DebugKt.IsEnabledMessage() && i == -1) {
            throw new AssertionError();
        }
        Continuation<? super T> continuationIsEnabledMessageCompanion = dispatchedTask.IsEnabledMessageCompanion();
        boolean z = i == 4;
        if (!z && (continuationIsEnabledMessageCompanion instanceof DispatchedContinuation)) {
            boolean z2 = i == 1 || i == 2;
            int i2 = dispatchedTask.IsEnabledMessageCompanion;
            if (z2 == (i2 == 1 || i2 == 2)) {
                CoroutineDispatcher coroutineDispatcher = ((DispatchedContinuation) continuationIsEnabledMessageCompanion).WakelockPlusApi;
                CoroutineContext colorUtilsCompanion = continuationIsEnabledMessageCompanion.get$context();
                if (coroutineDispatcher.isDispatchNeeded(colorUtilsCompanion)) {
                    coroutineDispatcher.dispatch(colorUtilsCompanion, dispatchedTask);
                    return;
                }
                ThreadLocalEventLoop threadLocalEventLoop = ThreadLocalEventLoop.INSTANCE;
                EventLoop eventLoopIsEnabledMessage = ThreadLocalEventLoop.IsEnabledMessage();
                if (eventLoopIsEnabledMessage.IsEnabledMessage >= EventLoop.ColorUtilsCompanion(true)) {
                    ArrayDeque<DispatchedTask<?>> arrayDeque = eventLoopIsEnabledMessage.ColorUtilsCompanion;
                    if (arrayDeque == null) {
                        arrayDeque = new ArrayDeque<>();
                        eventLoopIsEnabledMessage.ColorUtilsCompanion = arrayDeque;
                    }
                    arrayDeque.addLast(dispatchedTask);
                    return;
                }
                eventLoopIsEnabledMessage.IsEnabledMessage += EventLoop.ColorUtilsCompanion(true);
                try {
                    ColorUtils(dispatchedTask, dispatchedTask.IsEnabledMessageCompanion(), true);
                    while (true) {
                        ArrayDeque<DispatchedTask<?>> arrayDeque2 = eventLoopIsEnabledMessage.ColorUtilsCompanion;
                        if (arrayDeque2 != null && (dispatchedTaskRemoveFirstOrNull = arrayDeque2.removeFirstOrNull()) != null) {
                            dispatchedTaskRemoveFirstOrNull.run();
                        }
                    }
                } catch (Throwable th) {
                    try {
                        dispatchedTask.IsEnabledMessage(th, null);
                    } finally {
                        eventLoopIsEnabledMessage.FlutterError(true);
                    }
                }
                return;
            }
        }
        ColorUtils(dispatchedTask, continuationIsEnabledMessageCompanion, z);
    }

    private static <T> void ColorUtils(DispatchedTask<? super T> dispatchedTask, Continuation<? super T> continuation, boolean z) {
        Object objColorUtils;
        boolean zArtificialStackFrames;
        Object objMessages_gKt = dispatchedTask.Messages_gKt();
        Throwable thColorUtilsCompanion = dispatchedTask.ColorUtilsCompanion(objMessages_gKt);
        if (thColorUtilsCompanion != null) {
            Result.Companion companion = Result.INSTANCE;
            objColorUtils = ResultKt.createFailure(thColorUtilsCompanion);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objColorUtils = dispatchedTask.ColorUtils(objMessages_gKt);
        }
        Object objM1872constructorimpl = Result.m1872constructorimpl(objColorUtils);
        if (z) {
            Intrinsics.checkNotNull(continuation, "");
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
            Continuation<T> continuation2 = dispatchedContinuation.IsEnabledMessageCompanion;
            Object obj = dispatchedContinuation.ColorUtils;
            CoroutineContext colorUtilsCompanion = continuation2.get$context();
            Object objColorUtilsCompanion = ThreadContextKt.ColorUtilsCompanion(colorUtilsCompanion, obj);
            UndispatchedCoroutine<?> undispatchedCoroutineIsEnabledMessage = objColorUtilsCompanion != ThreadContextKt.FlutterError ? CoroutineContextKt.IsEnabledMessage(continuation2, colorUtilsCompanion, objColorUtilsCompanion) : null;
            try {
                dispatchedContinuation.IsEnabledMessageCompanion.resumeWith(objM1872constructorimpl);
                Unit unit = Unit.INSTANCE;
                if (undispatchedCoroutineIsEnabledMessage != null) {
                    if (!zArtificialStackFrames) {
                        return;
                    }
                }
                return;
            } finally {
                if (undispatchedCoroutineIsEnabledMessage == null || undispatchedCoroutineIsEnabledMessage.ArtificialStackFrames()) {
                    ThreadContextKt.IsEnabledMessageCompanion(colorUtilsCompanion, objColorUtilsCompanion);
                }
            }
        }
        continuation.resumeWith(objM1872constructorimpl);
    }
}
