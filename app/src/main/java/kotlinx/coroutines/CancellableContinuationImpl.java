package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001b\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0012\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0012H\u0002J\u0018\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103J;\u0010.\u001a\u00020/2'\u00100\u001a#\u0012\u0015\u0012\u0013\u0018\u000103¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/04j\u0002`72\b\u00102\u001a\u0004\u0018\u000103H\u0002J\u0017\u00108\u001a\u00020/2\f\u00109\u001a\b\u0012\u0004\u0012\u00020/0:H\u0082\bJ1\u0010;\u001a\u00020/2!\u0010<\u001a\u001d\u0012\u0013\u0012\u001103¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/042\u0006\u00102\u001a\u000203J\u001e\u0010=\u001a\u00020/2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030?2\b\u00102\u001a\u0004\u0018\u000103H\u0002J\u0012\u0010@\u001a\u00020\u001d2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u001f\u0010A\u001a\u00020/2\b\u0010B\u001a\u0004\u0018\u00010\u00122\u0006\u00102\u001a\u000203H\u0010¢\u0006\u0002\bCJ\u0010\u0010D\u001a\u00020\u001d2\u0006\u00102\u001a\u000203H\u0002J\u0010\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020\u0012H\u0016J\r\u0010G\u001a\u00020/H\u0000¢\u0006\u0002\bHJ\b\u0010I\u001a\u00020/H\u0002J\u0010\u0010J\u001a\u00020/2\u0006\u0010K\u001a\u00020\nH\u0002J\u0010\u0010L\u001a\u0002032\u0006\u0010M\u001a\u00020NH\u0016J\u0019\u0010O\u001a\u0004\u0018\u0001032\b\u0010$\u001a\u0004\u0018\u00010\u0012H\u0010¢\u0006\u0002\bPJ\n\u0010Q\u001a\u0004\u0018\u00010\u0012H\u0001J\u0010\u0010R\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0016J\u001f\u0010U\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010$\u001a\u0004\u0018\u00010\u0012H\u0010¢\u0006\u0004\bV\u0010WJ\b\u0010X\u001a\u00020/H\u0016J\n\u0010Y\u001a\u0004\u0018\u00010\u0010H\u0002J1\u0010Z\u001a\u00020/2'\u00100\u001a#\u0012\u0015\u0012\u0013\u0018\u000103¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/04j\u0002`7H\u0016J\u001c\u0010Z\u001a\u00020/2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030?2\u0006\u0010[\u001a\u00020\nH\u0016J\u0010\u0010\\\u001a\u00020/2\u0006\u00100\u001a\u00020\u0012H\u0002J\b\u0010]\u001a\u00020\u001dH\u0002J1\u0010^\u001a\u0002012'\u00100\u001a#\u0012\u0015\u0012\u0013\u0018\u000103¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/04j\u0002`7H\u0002J\u001a\u0010_\u001a\u00020/2\u0006\u00100\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010`\u001a\u00020(H\u0014J\u0015\u0010a\u001a\u00020/2\u0006\u00102\u001a\u000203H\u0000¢\u0006\u0002\bbJ\r\u0010c\u001a\u00020/H\u0000¢\u0006\u0002\bdJ\b\u0010e\u001a\u00020\u001dH\u0001J:\u0010f\u001a\u00020/2\u0006\u0010g\u001a\u00028\u00002#\u0010<\u001a\u001f\u0012\u0013\u0012\u001103¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u000104H\u0016¢\u0006\u0002\u0010hJA\u0010i\u001a\u00020/2\b\u0010-\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\n2%\b\u0002\u0010<\u001a\u001f\u0012\u0013\u0012\u001103¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u000104H\u0002J\u001e\u0010j\u001a\u00020/2\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00000lH\u0016ø\u0001\u0000¢\u0006\u0002\u0010mJS\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010$\u001a\u00020o2\b\u0010-\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\n2#\u0010<\u001a\u001f\u0012\u0013\u0012\u001103¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u0001042\b\u0010p\u001a\u0004\u0018\u00010\u0012H\u0002J\u000f\u0010q\u001a\u0004\u0018\u00010\u0012H\u0010¢\u0006\u0002\brJ\b\u0010s\u001a\u00020(H\u0016J\b\u0010t\u001a\u00020\u001dH\u0002J!\u0010t\u001a\u0004\u0018\u00010\u00122\u0006\u0010g\u001a\u00028\u00002\b\u0010p\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010uJF\u0010t\u001a\u0004\u0018\u00010\u00122\u0006\u0010g\u001a\u00028\u00002\b\u0010p\u001a\u0004\u0018\u00010\u00122#\u0010<\u001a\u001f\u0012\u0013\u0012\u001103¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u000104H\u0016¢\u0006\u0002\u0010vJC\u0010w\u001a\u0004\u0018\u00010x2\b\u0010-\u001a\u0004\u0018\u00010\u00122\b\u0010p\u001a\u0004\u0018\u00010\u00122#\u0010<\u001a\u001f\u0012\u0013\u0012\u001103¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u000104H\u0002J\u0012\u0010y\u001a\u0004\u0018\u00010\u00122\u0006\u0010z\u001a\u000203H\u0016J\b\u0010{\u001a\u00020\u001dH\u0002J\u0019\u0010|\u001a\u00020/*\u00020}2\u0006\u0010g\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010~J\u0014\u0010\u007f\u001a\u00020/*\u00020}2\u0006\u0010z\u001a\u000203H\u0016R\t\u0010\f\u001a\u00020\rX\u0082\u0004R\u0011\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004R\u0011\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000fX\u0082\u0004R\u001c\u0010\u0013\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0016\u0010!\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0080\u0001"}, d2 = {"Lkotlinx/coroutines/CancellableContinuationImpl;", "T", "Lkotlinx/coroutines/DispatchedTask;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/Waiter;", "delegate", "Lkotlin/coroutines/Continuation;", "resumeMode", "", "(Lkotlin/coroutines/Continuation;I)V", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicInt;", "_parentHandle", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/DisposableHandle;", "_state", "", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "isActive", "", "()Z", "isCancelled", "isCompleted", "parentHandle", "getParentHandle", "()Lkotlinx/coroutines/DisposableHandle;", "state", "getState$kotlinx_coroutines_core", "()Ljava/lang/Object;", "stateDebugRepresentation", "", "getStateDebugRepresentation", "()Ljava/lang/String;", "alreadyResumedError", "", "proposedUpdate", "callCancelHandler", "", "handler", "Lkotlinx/coroutines/CancelHandler;", "cause", "", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "callCancelHandlerSafely", "block", "Lkotlin/Function0;", "callOnCancellation", "onCancellation", "callSegmentOnCancellation", "segment", "Lkotlinx/coroutines/internal/Segment;", "cancel", "cancelCompletedResult", "takenState", "cancelCompletedResult$kotlinx_coroutines_core", "cancelLater", "completeResume", "token", "detachChild", "detachChild$kotlinx_coroutines_core", "detachChildIfNonResuable", "dispatchResume", "mode", "getContinuationCancellationCause", "parent", "Lkotlinx/coroutines/Job;", "getExceptionalResult", "getExceptionalResult$kotlinx_coroutines_core", "getResult", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "initCancellability", "installParentHandle", "invokeOnCancellation", FirebaseAnalytics.Param.INDEX, "invokeOnCancellationImpl", "isReusable", "makeCancelHandler", "multipleHandlersError", "nameString", "parentCancelled", "parentCancelled$kotlinx_coroutines_core", "releaseClaimedReusableContinuation", "releaseClaimedReusableContinuation$kotlinx_coroutines_core", "resetStateReusable", "resume", "value", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "resumeImpl", "resumeWith", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "resumedState", "Lkotlinx/coroutines/NotCompleted;", "idempotent", "takeState", "takeState$kotlinx_coroutines_core", "toString", "tryResume", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tryResumeImpl", "Lkotlinx/coroutines/internal/Symbol;", "tryResumeWithException", Constants.EXCEPTION, "trySuspend", "resumeUndispatched", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class CancellableContinuationImpl<T> extends DispatchedTask<T> implements CancellableContinuation<T>, CoroutineStackFrame, Waiter {
    private final CoroutineContext FlutterError;
    private final Continuation<T> ToggleMessageCompanion;

    @Volatile
    private volatile int _decisionAndIndex;

    @Volatile
    private volatile Object _parentHandle;

    @Volatile
    private volatile Object _state;
    static final AtomicIntegerFieldUpdater IsEnabledMessageCompanion = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl.class, "_decisionAndIndex");
    public static final AtomicReferenceFieldUpdater IsEnabledMessage = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_state");
    static final AtomicReferenceFieldUpdater ColorUtils = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_parentHandle");

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    /* JADX INFO: renamed from: getStackTraceElement */
    public StackTraceElement getColorUtils() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CancellableContinuationImpl(Continuation<? super T> continuation, int i) {
        super(i);
        this.ToggleMessageCompanion = continuation;
        if (DebugKt.IsEnabledMessage() && i == -1) {
            throw new AssertionError();
        }
        this.FlutterError = continuation.getColorUtilsCompanion();
        this._decisionAndIndex = 536870911;
        this._state = Active.INSTANCE;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final boolean ColorUtilsCompanion() {
        return IsEnabledMessage.get(this) instanceof NotCompleted;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final boolean FlutterError() {
        return !(IsEnabledMessage.get(this) instanceof NotCompleted);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final boolean ColorUtils() {
        return IsEnabledMessage.get(this) instanceof CancelledContinuation;
    }

    public final void WakelockPlusApi() {
        DisposableHandle disposableHandleWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (disposableHandleWakelockPlusApiCompanionExternalSyntheticLambda1 != null && (!(IsEnabledMessage.get(this) instanceof NotCompleted))) {
            disposableHandleWakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
            ColorUtils.set(this, NonDisposableHandle.INSTANCE);
        }
    }

    private final boolean WakelockPlusApiCodec() {
        if (DispatchedTaskKt.IsEnabledMessage(this.IsEnabledMessageCompanion)) {
            Continuation<T> continuation = this.ToggleMessageCompanion;
            Intrinsics.checkNotNull(continuation, "");
            if (DispatchedContinuation.FlutterError.get((DispatchedContinuation) continuation) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    /* JADX INFO: renamed from: getCallerFrame */
    public CoroutineStackFrame getIsEnabledMessage() {
        Continuation<T> continuation = this.ToggleMessageCompanion;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Object Messages_gKt() {
        return IsEnabledMessage.get(this);
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final void ColorUtils(Object obj, Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessage;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof NotCompleted) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof CompletedExceptionally) {
                return;
            }
            if (obj2 instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj2;
                if (!(!(completedContinuation.ColorUtilsCompanion != null))) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(IsEnabledMessage, this, obj2, CompletedContinuation.FlutterError(completedContinuation, null, null, null, null, th, 15))) {
                    CancelHandler cancelHandler = completedContinuation.FlutterError;
                    if (cancelHandler != null) {
                        IsEnabledMessageCompanion(cancelHandler, th);
                    }
                    Function1<Throwable, Unit> function1 = completedContinuation.IsEnabledMessage;
                    if (function1 != null) {
                        ColorUtilsCompanion(function1, th);
                        return;
                    }
                    return;
                }
            } else if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(IsEnabledMessage, this, obj2, new CompletedContinuation(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final boolean IsEnabledMessageCompanion(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessage;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof NotCompleted)) {
                return false;
            }
        } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(IsEnabledMessage, this, obj, new CancelledContinuation(this, th, (obj instanceof CancelHandler) || (obj instanceof Segment))));
        NotCompleted notCompleted = (NotCompleted) obj;
        if (notCompleted instanceof CancelHandler) {
            IsEnabledMessageCompanion((CancelHandler) obj, th);
        } else if (notCompleted instanceof Segment) {
            IsEnabledMessageCompanion((Segment<?>) obj);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        FlutterError(this.IsEnabledMessageCompanion);
        return true;
    }

    private void IsEnabledMessageCompanion(CancelHandler cancelHandler, Throwable th) {
        try {
            cancelHandler.ColorUtilsCompanion(th);
        } catch (Throwable th2) {
            CoroutineContext flutterError = getColorUtilsCompanion();
            StringBuilder sb = new StringBuilder("Exception in invokeOnCancellation handler for ");
            sb.append(this);
            CoroutineExceptionHandlerKt.ColorUtils(flutterError, new CompletionHandlerException(sb.toString(), th2));
        }
    }

    private final void IsEnabledMessageCompanion(Segment<?> segment) {
        int i = IsEnabledMessageCompanion.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            segment.FlutterError(i, getColorUtilsCompanion());
        } catch (Throwable th) {
            CoroutineContext flutterError = getColorUtilsCompanion();
            StringBuilder sb = new StringBuilder("Exception in invokeOnCancellation handler for ");
            sb.append(this);
            CoroutineExceptionHandlerKt.ColorUtils(flutterError, new CompletionHandlerException(sb.toString(), th));
        }
    }

    private void ColorUtilsCompanion(Function1<? super Throwable, Unit> function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            CoroutineContext flutterError = getColorUtilsCompanion();
            StringBuilder sb = new StringBuilder("Exception in resume onCancellation handler for ");
            sb.append(this);
            CoroutineExceptionHandlerKt.ColorUtils(flutterError, new CompletionHandlerException(sb.toString(), th2));
        }
    }

    public Throwable FlutterError(Job job) {
        return job.getCancellationException();
    }

    private final boolean ArtificialStackFrames() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = IsEnabledMessageCompanion;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!IsEnabledMessageCompanion.compareAndSet(this, i, (536870911 & i) + 536870912));
        return true;
    }

    public final Object ToggleMessageCompanion() {
        Job job;
        boolean zWakelockPlusApiCodec = WakelockPlusApiCodec();
        if (ArtificialStackFrames()) {
            if (((DisposableHandle) ColorUtils.get(this)) == null) {
                WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
            if (zWakelockPlusApiCodec) {
                ToggleMessage();
            }
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (zWakelockPlusApiCodec) {
            ToggleMessage();
        }
        Object obj = IsEnabledMessage.get(this);
        if (!(obj instanceof CompletedExceptionally)) {
            if (!DispatchedTaskKt.ColorUtils(this.IsEnabledMessageCompanion) || (job = (Job) getColorUtilsCompanion().get(Job.FlutterError)) == null || job.isActive()) {
                return obj instanceof CompletedContinuation ? ((CompletedContinuation) obj).ColorUtils : obj;
            }
            CancellationException cancellationException = job.getCancellationException();
            ColorUtils(obj, cancellationException);
            if (!DebugKt.ColorUtilsCompanion()) {
                throw cancellationException;
            }
            CancellableContinuationImpl<T> cancellableContinuationImpl = this;
            if (cancellableContinuationImpl instanceof CoroutineStackFrame) {
                throw StackTraceRecoveryKt.ColorUtilsCompanion(cancellationException, cancellableContinuationImpl);
            }
            throw cancellationException;
        }
        Throwable th = ((CompletedExceptionally) obj).FlutterError;
        if (!DebugKt.ColorUtilsCompanion()) {
            throw th;
        }
        CancellableContinuationImpl<T> cancellableContinuationImpl2 = this;
        if (cancellableContinuationImpl2 instanceof CoroutineStackFrame) {
            throw StackTraceRecoveryKt.ColorUtilsCompanion(th, cancellableContinuationImpl2);
        }
        throw th;
    }

    private final DisposableHandle WakelockPlusApiCompanionExternalSyntheticLambda1() {
        Job job = (Job) getColorUtilsCompanion().get(Job.FlutterError);
        if (job == null) {
            return null;
        }
        DisposableHandle disposableHandleIsEnabledMessage = Job.DefaultImpls.IsEnabledMessage(job, true, false, new ChildContinuation(this), 2);
        AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(ColorUtils, this, null, disposableHandleIsEnabledMessage);
        return disposableHandleIsEnabledMessage;
    }

    public final void ToggleMessage() {
        Throwable thColorUtilsCompanion;
        Continuation<T> continuation = this.ToggleMessageCompanion;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        if (dispatchedContinuation == null || (thColorUtilsCompanion = dispatchedContinuation.ColorUtilsCompanion((CancellableContinuation<?>) this)) == null) {
            return;
        }
        IsEnabledMessage();
        IsEnabledMessageCompanion(thColorUtilsCompanion);
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object result) {
        IsEnabledMessageCompanion(CompletionStateKt.ColorUtilsCompanion(result, this), this.IsEnabledMessageCompanion, (Function1<? super Throwable, Unit>) null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final void FlutterError(T t, Function1<? super Throwable, Unit> function1) {
        IsEnabledMessageCompanion(t, this.IsEnabledMessageCompanion, function1);
    }

    @Override // kotlinx.coroutines.Waiter
    public final void IsEnabledMessageCompanion(Segment<?> segment, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = IsEnabledMessageCompanion;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        FlutterError(segment);
    }

    public final void FlutterError(Object obj) {
        if (DebugKt.IsEnabledMessage() && !(obj instanceof CancelHandler) && !(obj instanceof Segment)) {
            throw new AssertionError();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessage;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof Active) {
                if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(IsEnabledMessage, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof CancelHandler) || (obj2 instanceof Segment)) {
                IsEnabledMessageCompanion(obj, obj2);
            } else {
                boolean z = obj2 instanceof CompletedExceptionally;
                if (z) {
                    CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj2;
                    if (!CompletedExceptionally.IsEnabledMessageCompanion.compareAndSet(completedExceptionally, 0, 1)) {
                        IsEnabledMessageCompanion(obj, obj2);
                    }
                    if (obj2 instanceof CancelledContinuation) {
                        if (!z) {
                            completedExceptionally = null;
                        }
                        Throwable th = completedExceptionally != null ? completedExceptionally.FlutterError : null;
                        if (obj instanceof CancelHandler) {
                            IsEnabledMessageCompanion((CancelHandler) obj, th);
                            return;
                        } else {
                            Intrinsics.checkNotNull(obj, "");
                            IsEnabledMessageCompanion((Segment<?>) obj);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj2;
                    if (completedContinuation.FlutterError != null) {
                        IsEnabledMessageCompanion(obj, obj2);
                    }
                    if (obj instanceof Segment) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "");
                    CancelHandler cancelHandler = (CancelHandler) obj;
                    if (completedContinuation.ColorUtilsCompanion != null) {
                        IsEnabledMessageCompanion(cancelHandler, completedContinuation.ColorUtilsCompanion);
                        return;
                    } else {
                        if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(IsEnabledMessage, this, obj2, CompletedContinuation.FlutterError(completedContinuation, null, cancelHandler, null, null, null, 29))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof Segment) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "");
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(IsEnabledMessage, this, obj2, new CompletedContinuation(obj2, (CancelHandler) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private static void IsEnabledMessageCompanion(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder("It's prohibited to register multiple handlers, tried to register ");
        sb.append(obj);
        sb.append(", already has ");
        sb.append(obj2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static CancelHandler ColorUtilsCompanion(Function1<? super Throwable, Unit> function1) {
        return new InvokeOnCancel(function1);
    }

    public final void FlutterError(int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = IsEnabledMessageCompanion;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 == 1) {
                    DispatchedTaskKt.IsEnabledMessageCompanion(this, i);
                    return;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!IsEnabledMessageCompanion.compareAndSet(this, i2, (536870911 & i2) + 1073741824));
    }

    private static Object IsEnabledMessage(NotCompleted notCompleted, Object obj, int i, Function1<? super Throwable, Unit> function1, Object obj2) {
        if (obj instanceof CompletedExceptionally) {
            if (DebugKt.IsEnabledMessage() && obj2 != null) {
                throw new AssertionError();
            }
            if (!DebugKt.IsEnabledMessage() || function1 == null) {
                return obj;
            }
            throw new AssertionError();
        }
        if (!DispatchedTaskKt.ColorUtils(i) && obj2 == null) {
            return obj;
        }
        if (function1 == null && !(notCompleted instanceof CancelHandler) && obj2 == null) {
            return obj;
        }
        return new CompletedContinuation(obj, notCompleted instanceof CancelHandler ? (CancelHandler) notCompleted : null, function1, obj2, null, 16, null);
    }

    public final void IsEnabledMessageCompanion(Object obj, int i, Function1<? super Throwable, Unit> function1) {
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessage;
        do {
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof NotCompleted) {
            } else {
                if (obj2 instanceof CancelledContinuation) {
                    CancelledContinuation cancelledContinuation = (CancelledContinuation) obj2;
                    if (CancelledContinuation.ColorUtils.compareAndSet(cancelledContinuation, 0, 1)) {
                        if (function1 != null) {
                            ColorUtilsCompanion(function1, cancelledContinuation.FlutterError);
                            return;
                        }
                        return;
                    }
                }
                StringBuilder sb = new StringBuilder("Already resumed, but proposed with update ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
        } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(IsEnabledMessage, this, obj2, IsEnabledMessage((NotCompleted) obj2, obj, i, function1, null)));
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        FlutterError(i);
    }

    public final Symbol ColorUtils(Object obj, Object obj2, Function1<? super Throwable, Unit> function1) {
        Object obj3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessage;
        do {
            obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof NotCompleted) {
            } else {
                if (!(obj3 instanceof CompletedContinuation) || obj2 == null) {
                    return null;
                }
                CompletedContinuation completedContinuation = (CompletedContinuation) obj3;
                if (completedContinuation.IsEnabledMessageCompanion != obj2) {
                    return null;
                }
                if (!DebugKt.IsEnabledMessage() || Intrinsics.areEqual(completedContinuation.ColorUtils, obj)) {
                    return CancellableContinuationImplKt.ColorUtilsCompanion;
                }
                throw new AssertionError();
            }
        } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(IsEnabledMessage, this, obj3, IsEnabledMessage((NotCompleted) obj3, obj, this.IsEnabledMessageCompanion, function1, obj2)));
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        return CancellableContinuationImplKt.ColorUtilsCompanion;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        if (WakelockPlusApiCodec()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        DisposableHandle disposableHandle = (DisposableHandle) atomicReferenceFieldUpdater.get(this);
        if (disposableHandle != null) {
            disposableHandle.dispose();
            atomicReferenceFieldUpdater.set(this, NonDisposableHandle.INSTANCE);
        }
    }

    public final void IsEnabledMessage() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        DisposableHandle disposableHandle = (DisposableHandle) atomicReferenceFieldUpdater.get(this);
        if (disposableHandle == null) {
            return;
        }
        disposableHandle.dispose();
        atomicReferenceFieldUpdater.set(this, NonDisposableHandle.INSTANCE);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final Object IsEnabledMessageCompanion(T t, Object obj, Function1<? super Throwable, Unit> function1) {
        return ColorUtils(t, null, function1);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final Object IsEnabledMessage(Throwable th) {
        return ColorUtils(new CompletedExceptionally(th), null, null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final void IsEnabledMessage(Object obj) {
        if (DebugKt.IsEnabledMessage() && obj != CancellableContinuationImplKt.ColorUtilsCompanion) {
            throw new AssertionError();
        }
        FlutterError(this.IsEnabledMessageCompanion);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final void IsEnabledMessage(CoroutineDispatcher coroutineDispatcher, T t) {
        Continuation<T> continuation = this.ToggleMessageCompanion;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        IsEnabledMessageCompanion(t, (dispatchedContinuation != null ? dispatchedContinuation.WakelockPlusApi : null) == coroutineDispatcher ? 4 : this.IsEnabledMessageCompanion, (Function1<? super Throwable, Unit>) null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final void ColorUtils(CoroutineDispatcher coroutineDispatcher, Throwable th) {
        Continuation<T> continuation = this.ToggleMessageCompanion;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        IsEnabledMessageCompanion(new CompletedExceptionally(th), (dispatchedContinuation != null ? dispatchedContinuation.WakelockPlusApi : null) == coroutineDispatcher ? 4 : this.IsEnabledMessageCompanion, (Function1<? super Throwable, Unit>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.DispatchedTask
    public final <T> T ColorUtils(Object obj) {
        return obj instanceof CompletedContinuation ? (T) ((CompletedContinuation) obj).ColorUtils : obj;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Throwable ColorUtilsCompanion(Object obj) {
        Throwable thColorUtilsCompanion = super.ColorUtilsCompanion(obj);
        if (thColorUtilsCompanion == null) {
            return null;
        }
        Continuation<T> continuation = this.ToggleMessageCompanion;
        return (DebugKt.ColorUtilsCompanion() && (continuation instanceof CoroutineStackFrame)) ? StackTraceRecoveryKt.ColorUtilsCompanion(thColorUtilsCompanion, (CoroutineStackFrame) continuation) : thColorUtilsCompanion;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(WakelockPlusApiCompanion());
        sb.append('(');
        sb.append(DebugStringsKt.FlutterError((Continuation<?>) this.ToggleMessageCompanion));
        sb.append("){");
        Object obj = IsEnabledMessage.get(this);
        if (obj instanceof NotCompleted) {
            str = "Active";
        } else {
            str = obj instanceof CancelledContinuation ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(DebugStringsKt.IsEnabledMessage(this));
        return sb.toString();
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final void FlutterError(Function1<? super Throwable, Unit> function1) {
        FlutterError(function1 instanceof CancelHandler ? (CancelHandler) function1 : new InvokeOnCancel(function1));
    }

    public final void ColorUtilsCompanion(Throwable th) {
        if (WakelockPlusApiCodec()) {
            Continuation<T> continuation = this.ToggleMessageCompanion;
            Intrinsics.checkNotNull(continuation, "");
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = DispatchedContinuation.FlutterError;
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(dispatchedContinuation);
                if (Intrinsics.areEqual(obj, DispatchedContinuationKt.FlutterError)) {
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(DispatchedContinuation.FlutterError, dispatchedContinuation, DispatchedContinuationKt.FlutterError, th)) {
                        return;
                    }
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(DispatchedContinuation.FlutterError, dispatchedContinuation, obj, null)) {
                        break;
                    }
                }
            }
        }
        IsEnabledMessageCompanion(th);
        WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    protected String WakelockPlusApiCompanion() {
        return "CancellableContinuation";
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Continuation<T> IsEnabledMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public CoroutineContext getColorUtilsCompanion() {
        return this.FlutterError;
    }
}
