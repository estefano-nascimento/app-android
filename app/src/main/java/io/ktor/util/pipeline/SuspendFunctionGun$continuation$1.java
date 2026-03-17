package io.ktor.util.pipeline;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u0017\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0010\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0011\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168WX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/util/pipeline/SuspendFunctionGun$continuation$1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lio/ktor/util/CoroutineStackFrame;", "Ljava/lang/StackTraceElement;", "Lio/ktor/util/FlutterError;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "peekContinuation", "()Lkotlin/coroutines/Continuation;", "", "list", "peekContinuationFromList", "(Ljava/util/List;)Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getContext$annotations", "()V", "context"}, k = 1, mv = {1, 4, 1})
public final class SuspendFunctionGun$continuation$1 implements Continuation<Unit>, CoroutineStackFrame {
    final /* synthetic */ SuspendFunctionGun this$0;

    public static /* synthetic */ void getContext$annotations() {
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    /* JADX INFO: renamed from: getStackTraceElement */
    public final StackTraceElement getColorUtils() {
        return null;
    }

    SuspendFunctionGun$continuation$1(SuspendFunctionGun suspendFunctionGun) {
        this.this$0 = suspendFunctionGun;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    /* JADX INFO: renamed from: getCallerFrame */
    public final CoroutineStackFrame getIsEnabledMessage() {
        Continuation<?> continuationPeekContinuation = peekContinuation();
        if (!(continuationPeekContinuation instanceof CoroutineStackFrame)) {
            continuationPeekContinuation = null;
        }
        return (CoroutineStackFrame) continuationPeekContinuation;
    }

    private final Continuation<?> peekContinuation() {
        Object obj;
        if (this.this$0.lastPeekedIndex < 0 || (obj = this.this$0.rootContinuation) == null) {
            return null;
        }
        if (obj instanceof Continuation) {
            r1.lastPeekedIndex--;
            int unused = this.this$0.lastPeekedIndex;
            return (Continuation) obj;
        }
        if (!(obj instanceof ArrayList)) {
            return null;
        }
        if (((ArrayList) obj).isEmpty()) {
            return StackWalkingFailedFrame.INSTANCE;
        }
        return peekContinuationFromList((List) obj);
    }

    private final Continuation<?> peekContinuationFromList(List<? extends Continuation<?>> list) {
        try {
            int i = this.this$0.lastPeekedIndex;
            Continuation<?> continuation = (Continuation) CollectionsKt.getOrNull(list, i);
            if (continuation != null) {
                this.this$0.lastPeekedIndex = i - 1;
                return continuation;
            }
            return StackWalkingFailedFrame.INSTANCE;
        } catch (Throwable unused) {
            return StackWalkingFailedFrame.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext */
    public final CoroutineContext getColorUtilsCompanion() {
        Object obj = this.this$0.rootContinuation;
        if (obj == null) {
            throw new IllegalStateException("Not started");
        }
        if (obj instanceof Continuation) {
            return ((Continuation) obj).getColorUtilsCompanion();
        }
        if (obj instanceof List) {
            return ((Continuation) CollectionsKt.last((List) obj)).getColorUtilsCompanion();
        }
        throw new IllegalStateException("Unexpected rootContinuation value");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object result) {
        if (!Result.m1878isFailureimpl(result)) {
            this.this$0.loop(false);
            return;
        }
        SuspendFunctionGun suspendFunctionGun = this.this$0;
        Result.Companion companion = Result.INSTANCE;
        Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(result);
        Intrinsics.checkNotNull(thM1875exceptionOrNullimpl);
        suspendFunctionGun.resumeRootWith(Result.m1872constructorimpl(ResultKt.createFailure(thM1875exceptionOrNullimpl)));
    }
}
