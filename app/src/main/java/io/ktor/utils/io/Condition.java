package io.ktor.utils.io;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0007H\u0086Hø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ#\u0010\b\u001a\u00020\u00072\u000e\b\u0004\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0086Hø\u0001\u0000¢\u0006\u0004\b\b\u0010\u000bJ\r\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/Condition;", "", "Lkotlin/Function0;", "", "predicate", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "block", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "check", "()Z", "signal", "()V", "", "toString", "()Ljava/lang/String;", "Lkotlin/coroutines/Continuation;", "cond", "Lkotlin/coroutines/Continuation;", "Lkotlin/jvm/functions/Function0;", "getPredicate", "()Lkotlin/jvm/functions/Function0;", "Companion"}, k = 1, mv = {1, 4, 1})
public final class Condition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicReferenceFieldUpdater<Condition, Continuation<Unit>> updater;
    private volatile Continuation<? super Unit> cond;
    private final Function0<Boolean> predicate;

    public Condition(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.predicate = function0;
    }

    public final boolean check() {
        return this.predicate.invoke().booleanValue();
    }

    public final void signal() {
        Continuation<? super Unit> continuation = this.cond;
        if (continuation != null && this.predicate.invoke().booleanValue() && AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(updater, this, continuation, null)) {
            Continuation continuationIntercepted = IntrinsicsKt.intercepted(continuation);
            Unit unit = Unit.INSTANCE;
            Result.Companion companion = Result.INSTANCE;
            continuationIntercepted.resumeWith(Result.m1872constructorimpl(unit));
        }
    }

    private final Object await$$forInline(Function0 function0, Continuation continuation) {
        Object coroutine_suspended;
        if (getPredicate().invoke().booleanValue()) {
            return Unit.INSTANCE;
        }
        InlineMarker.mark(0);
        if (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(updater, this, null, continuation)) {
            throw new IllegalStateException();
        }
        if (getPredicate().invoke().booleanValue() && AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(updater, this, continuation, null)) {
            coroutine_suspended = Unit.INSTANCE;
        } else {
            function0.invoke();
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return coroutine_suspended;
    }

    public final Object await(Function0<Unit> function0, Continuation<? super Unit> continuation) {
        Object coroutine_suspended;
        if (getPredicate().invoke().booleanValue()) {
            return Unit.INSTANCE;
        }
        if (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(updater, this, null, continuation)) {
            throw new IllegalStateException();
        }
        if (getPredicate().invoke().booleanValue() && AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(updater, this, continuation, null)) {
            coroutine_suspended = Unit.INSTANCE;
        } else {
            function0.invoke();
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }

    private final Object await$$forInline(Continuation continuation) {
        if (getPredicate().invoke().booleanValue()) {
            return Unit.INSTANCE;
        }
        InlineMarker.mark(0);
        if (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(updater, this, null, continuation)) {
            throw new IllegalStateException();
        }
        Object coroutine_suspended = (getPredicate().invoke().booleanValue() && AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(updater, this, continuation, null)) ? Unit.INSTANCE : IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return coroutine_suspended;
    }

    public final Object await(Continuation<? super Unit> continuation) {
        if (getPredicate().invoke().booleanValue()) {
            return Unit.INSTANCE;
        }
        if (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(updater, this, null, continuation)) {
            throw new IllegalStateException();
        }
        Object coroutine_suspended = (getPredicate().invoke().booleanValue() && AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(updater, this, continuation, null)) ? Unit.INSTANCE : IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Condition(cond=");
        sb.append(this.cond);
        sb.append(')');
        return sb.toString();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u0012\u0004\b\n\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/Condition$Companion;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "Lio/ktor/utils/io/Condition;", "Lkotlin/coroutines/Continuation;", "", "updater", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "getUpdater$annotations"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private static /* synthetic */ void getUpdater$annotations() {
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        AtomicReferenceFieldUpdater<Condition, Continuation<Unit>> atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(Condition.class, Continuation.class, "cond");
        if (atomicReferenceFieldUpdaterNewUpdater == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.util.concurrent.atomic.AtomicReferenceFieldUpdater<io.ktor.utils.io.Condition, kotlin.coroutines.Continuation<kotlin.Unit>?>");
        }
        updater = atomicReferenceFieldUpdaterNewUpdater;
    }

    public final Function0<Boolean> getPredicate() {
        return this.predicate;
    }
}
