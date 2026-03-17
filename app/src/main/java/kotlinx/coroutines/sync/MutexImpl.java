package kotlinx.coroutines.sync;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.CancelledContinuation;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.NotCompleted;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectInstanceInternal;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0002*+B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u001b\u0010\u001e\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u001b\u0010 \u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u001e\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\"\u001a\u0004\u0018\u00010\nH\u0014J\u001e\u0010#\u001a\u00020\u00192\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010'\u001a\u00020(2\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010)\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R(\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00020\t8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eRk\u0010\u000f\u001a_\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0010j\u0002`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001cX\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006,"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl;", "Lkotlinx/coroutines/sync/SemaphoreImpl;", "Lkotlinx/coroutines/sync/Mutex;", "locked", "", "(Z)V", "isLocked", "()Z", "onLock", "Lkotlinx/coroutines/selects/SelectClause2;", "", "getOnLock$annotations", "()V", "getOnLock", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSelectCancellationUnlockConstructor", "Lkotlin/Function3;", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/ParameterName;", "name", "select", "param", "internalResult", "Lkotlin/Function1;", "", "", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "owner", "Lkotlinx/atomicfu/AtomicRef;", "holdsLock", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockSuspend", "onLockProcessResult", "result", "onLockRegFunction", "toString", "", "tryLock", "tryLockImpl", "", "unlock", "CancellableContinuationWithOwner", "SelectInstanceWithOwner", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class MutexImpl extends SemaphoreImpl implements Mutex {
    private static final AtomicReferenceFieldUpdater ColorUtilsCompanion = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "owner");
    private final Function3<SelectInstance<?>, Object, Object, Function1<Throwable, Unit>> IsEnabledMessage;

    @Volatile
    private volatile Object owner;

    /* JADX WARN: Multi-variable type inference failed */
    public MutexImpl(boolean z) {
        super(1, z ? 1 : 0);
        this.owner = z ? null : MutexKt.ColorUtils;
        this.IsEnabledMessage = new Function3<SelectInstance<?>, Object, Object, Function1<? super Throwable, ? extends Unit>>() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Function1<Throwable, Unit> invoke(SelectInstance<?> selectInstance, final Object obj, Object obj2) {
                final MutexImpl mutexImpl = this.IsEnabledMessageCompanion;
                return new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1.1
                    public final void ColorUtilsCompanion(Throwable th) {
                        mutexImpl.ColorUtils(obj);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Throwable th) {
                        ColorUtilsCompanion(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
            }

            {
                super(3);
            }
        };
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final boolean ColorUtilsCompanion(Object obj) {
        int iIsEnabledMessage = IsEnabledMessage(obj);
        if (iIsEnabledMessage == 0) {
            return true;
        }
        if (iIsEnabledMessage == 1) {
            return false;
        }
        if (iIsEnabledMessage == 2) {
            StringBuilder sb = new StringBuilder("This mutex is already locked by the specified owner: ");
            sb.append(obj);
            throw new IllegalStateException(sb.toString().toString());
        }
        throw new IllegalStateException("unexpected".toString());
    }

    private final int IsEnabledMessage(Object obj) {
        while (!IsEnabledMessageCompanion()) {
            if (obj == null) {
                return 1;
            }
            if (IsEnabledMessageCompanion(obj)) {
                return 2;
            }
            if (IsEnabledMessage() == 0) {
                return 1;
            }
        }
        if (DebugKt.IsEnabledMessage() && ColorUtilsCompanion.get(this) != MutexKt.ColorUtils) {
            throw new AssertionError();
        }
        ColorUtilsCompanion.set(this, obj);
        return 0;
    }

    protected final void ColorUtilsCompanion(SelectInstance<?> selectInstance, Object obj) {
        if (obj == null || !IsEnabledMessageCompanion(obj)) {
            Intrinsics.checkNotNull(selectInstance, "");
            ColorUtilsCompanion((SelectInstance<?>) new SelectInstanceWithOwner((SelectInstanceInternal) selectInstance, obj));
        } else {
            selectInstance.IsEnabledMessage(MutexKt.ColorUtilsCompanion);
        }
    }

    protected final Object FlutterError(Object obj, Object obj2) {
        if (!Intrinsics.areEqual(obj2, MutexKt.ColorUtilsCompanion)) {
            return this;
        }
        StringBuilder sb = new StringBuilder("This mutex is already locked by the specified owner: ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString().toString());
    }

    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\u0012\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0001J\u0011\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0007H\u0097\u0001J\t\u0010\u0017\u001a\u00020\u0002H\u0097\u0001J2\u0010\u0018\u001a\u00020\u00022'\u0010\u0019\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00020\u001aj\u0002`\u001dH\u0096\u0001J\u001d\u0010\u0018\u001a\u00020\u00022\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010 \u001a\u00020!H\u0096\u0001J:\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00022#\u0010$\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010%J\u001f\u0010&\u001a\u00020\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0096\u0001ø\u0001\u0000¢\u0006\u0002\u0010)J$\u0010*\u001a\u0004\u0018\u00010\u00072\u0006\u0010#\u001a\u00020\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0007H\u0097\u0001¢\u0006\u0002\u0010,JF\u0010*\u001a\u0004\u0018\u00010\u00072\u0006\u0010#\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\u00072#\u0010$\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u0004\u0018\u00010\u00072\u0006\u0010/\u001a\u00020\u0014H\u0097\u0001J\u001a\u00100\u001a\u00020\u0002*\u0002012\u0006\u0010#\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0002\u00102J\u0015\u00103\u001a\u00020\u0002*\u0002012\u0006\u0010/\u001a\u00020\u0014H\u0097\u0001R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\nX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u000eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0012\u0010\u0011\u001a\u00020\u000eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$CancellableContinuationWithOwner;", "Lkotlinx/coroutines/CancellableContinuation;", "", "Lkotlinx/coroutines/Waiter;", "cont", "Lkotlinx/coroutines/CancellableContinuationImpl;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Lkotlinx/coroutines/CancellableContinuationImpl;Ljava/lang/Object;)V", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "isActive", "", "()Z", "isCancelled", "isCompleted", "cancel", "cause", "", "completeResume", "token", "initCancellability", "invokeOnCancellation", "handler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "segment", "Lkotlinx/coroutines/internal/Segment;", FirebaseAnalytics.Param.INDEX, "", "resume", "value", "onCancellation", "(Lkotlin/Unit;Lkotlin/jvm/functions/Function1;)V", "resumeWith", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "tryResume", "idempotent", "(Lkotlin/Unit;Ljava/lang/Object;)Ljava/lang/Object;", "(Lkotlin/Unit;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tryResumeWithException", Constants.EXCEPTION, "resumeUndispatched", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/Unit;)V", "resumeUndispatchedWithException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class CancellableContinuationWithOwner implements CancellableContinuation<Unit>, Waiter {
        public final Object FlutterError;
        public final CancellableContinuationImpl<Unit> IsEnabledMessageCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        public CancellableContinuationWithOwner(CancellableContinuationImpl<? super Unit> cancellableContinuationImpl, Object obj) {
            this.IsEnabledMessageCompanion = cancellableContinuationImpl;
            this.FlutterError = obj;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final /* synthetic */ void FlutterError(Unit unit, Function1 function1) {
            Unit unit2 = unit;
            MutexImpl mutexImpl = MutexImpl.this;
            if (DebugKt.IsEnabledMessage() && MutexImpl.ColorUtilsCompanion.get(mutexImpl) != MutexKt.ColorUtils) {
                throw new AssertionError();
            }
            MutexImpl.ColorUtilsCompanion.set(MutexImpl.this, this.FlutterError);
            CancellableContinuationImpl<Unit> cancellableContinuationImpl = this.IsEnabledMessageCompanion;
            final MutexImpl mutexImpl2 = MutexImpl.this;
            cancellableContinuationImpl.IsEnabledMessageCompanion(unit2, cancellableContinuationImpl.IsEnabledMessageCompanion, new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$resume$2
                public final void FlutterError(Throwable th) {
                    mutexImpl2.ColorUtils(this.FlutterError);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Throwable th) {
                    FlutterError(th);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final /* bridge */ /* synthetic */ void IsEnabledMessage(CoroutineDispatcher coroutineDispatcher, Unit unit) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(coroutineDispatcher, unit);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final /* synthetic */ Object IsEnabledMessageCompanion(Unit unit, Object obj, Function1 function1) {
            Unit unit2 = unit;
            MutexImpl mutexImpl = MutexImpl.this;
            if (DebugKt.IsEnabledMessage() && MutexImpl.ColorUtilsCompanion.get(mutexImpl) != MutexKt.ColorUtils) {
                throw new AssertionError();
            }
            CancellableContinuationImpl<Unit> cancellableContinuationImpl = this.IsEnabledMessageCompanion;
            final MutexImpl mutexImpl2 = MutexImpl.this;
            Symbol symbolColorUtils = cancellableContinuationImpl.ColorUtils(unit2, null, new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$tryResume$token$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Throwable th) {
                    IsEnabledMessageCompanion(th);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Throwable th) {
                    Object obj2;
                    MutexImpl mutexImpl3 = mutexImpl2;
                    MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner = this;
                    if (DebugKt.IsEnabledMessage() && (obj2 = MutexImpl.ColorUtilsCompanion.get(mutexImpl3)) != MutexKt.ColorUtils && obj2 != cancellableContinuationWithOwner.FlutterError) {
                        throw new AssertionError();
                    }
                    MutexImpl.ColorUtilsCompanion.set(mutexImpl2, this.FlutterError);
                    mutexImpl2.ColorUtils(this.FlutterError);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
            if (symbolColorUtils != null) {
                MutexImpl mutexImpl3 = MutexImpl.this;
                if (DebugKt.IsEnabledMessage() && MutexImpl.ColorUtilsCompanion.get(mutexImpl3) != MutexKt.ColorUtils) {
                    throw new AssertionError();
                }
                MutexImpl.ColorUtilsCompanion.set(MutexImpl.this, this.FlutterError);
            }
            return symbolColorUtils;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final void IsEnabledMessage(Object obj) {
            CancellableContinuationImpl<Unit> cancellableContinuationImpl = this.IsEnabledMessageCompanion;
            if (DebugKt.IsEnabledMessage() && obj != CancellableContinuationImplKt.ColorUtilsCompanion) {
                throw new AssertionError();
            }
            cancellableContinuationImpl.FlutterError(cancellableContinuationImpl.IsEnabledMessageCompanion);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final boolean ColorUtilsCompanion() {
            return CancellableContinuationImpl.IsEnabledMessage.get(this.IsEnabledMessageCompanion) instanceof NotCompleted;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final boolean ColorUtils() {
            return CancellableContinuationImpl.IsEnabledMessage.get(this.IsEnabledMessageCompanion) instanceof CancelledContinuation;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final boolean FlutterError() {
            return !(CancellableContinuationImpl.IsEnabledMessage.get(this.IsEnabledMessageCompanion) instanceof NotCompleted);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final Object IsEnabledMessage(Throwable th) {
            return this.IsEnabledMessageCompanion.ColorUtils(new CompletedExceptionally(th), null, null);
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object result) {
            this.IsEnabledMessageCompanion.resumeWith(result);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final void ColorUtils(CoroutineDispatcher coroutineDispatcher, Throwable th) {
            this.IsEnabledMessageCompanion.ColorUtils(coroutineDispatcher, th);
        }

        @Override // kotlinx.coroutines.Waiter
        public final void IsEnabledMessageCompanion(Segment<?> segment, int i) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(segment, i);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final void FlutterError(Function1<? super Throwable, Unit> function1) {
            this.IsEnabledMessageCompanion.FlutterError(function1);
        }

        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public final CoroutineContext getColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion.getColorUtilsCompanion();
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final boolean IsEnabledMessageCompanion(Throwable th) {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(th);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000e\u001a\u00020\t2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u0005\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\u00158\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$SelectInstanceWithOwner;", "Q", "Lkotlinx/coroutines/selects/SelectInstanceInternal;", "p0", "", "p1", "<init>", "(Lkotlinx/coroutines/sync/MutexImpl;Lkotlinx/coroutines/selects/SelectInstanceInternal;Ljava/lang/Object;)V", "Lkotlinx/coroutines/DisposableHandle;", "", "FlutterError", "(Lkotlinx/coroutines/DisposableHandle;)V", "Lkotlinx/coroutines/internal/Segment;", "", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/internal/Segment;I)V", "IsEnabledMessage", "(Ljava/lang/Object;)V", "", "ColorUtilsCompanion", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lkotlin/coroutines/CoroutineContext;", "ColorUtils", "()Lkotlin/coroutines/CoroutineContext;", "Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstanceInternal;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class SelectInstanceWithOwner<Q> implements SelectInstanceInternal<Q> {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public final Object ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public final SelectInstanceInternal<Q> ColorUtilsCompanion;

        public SelectInstanceWithOwner(SelectInstanceInternal<Q> selectInstanceInternal, Object obj) {
            this.ColorUtilsCompanion = selectInstanceInternal;
            this.ColorUtils = obj;
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public final boolean ColorUtilsCompanion(Object p0, Object p1) {
            MutexImpl mutexImpl = MutexImpl.this;
            if (DebugKt.IsEnabledMessage() && MutexImpl.ColorUtilsCompanion.get(mutexImpl) != MutexKt.ColorUtils) {
                throw new AssertionError();
            }
            boolean zColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(p0, p1);
            MutexImpl mutexImpl2 = MutexImpl.this;
            if (zColorUtilsCompanion) {
                MutexImpl.ColorUtilsCompanion.set(mutexImpl2, this.ColorUtils);
            }
            return zColorUtilsCompanion;
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public final void IsEnabledMessage(Object p0) {
            MutexImpl mutexImpl = MutexImpl.this;
            if (DebugKt.IsEnabledMessage() && MutexImpl.ColorUtilsCompanion.get(mutexImpl) != MutexKt.ColorUtils) {
                throw new AssertionError();
            }
            MutexImpl.ColorUtilsCompanion.set(MutexImpl.this, this.ColorUtils);
            this.ColorUtilsCompanion.IsEnabledMessage(p0);
        }

        @Override // kotlinx.coroutines.Waiter
        public final void IsEnabledMessageCompanion(Segment<?> p0, int p1) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0, p1);
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        /* JADX INFO: renamed from: ColorUtils */
        public final CoroutineContext getIsEnabledMessage() {
            return this.ColorUtilsCompanion.getIsEnabledMessage();
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public final void FlutterError(DisposableHandle p0) {
            this.ColorUtilsCompanion.FlutterError(p0);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(DebugStringsKt.IsEnabledMessage(this));
        sb.append("[isLocked=");
        sb.append(IsEnabledMessage() == 0);
        sb.append(",owner=");
        sb.append(ColorUtilsCompanion.get(this));
        sb.append(']');
        return sb.toString();
    }

    private final Object ColorUtilsCompanion(Object obj, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImplColorUtils = CancellableContinuationKt.ColorUtils(IntrinsicsKt.intercepted(continuation));
        try {
            FlutterError((CancellableContinuation<? super Unit>) new CancellableContinuationWithOwner(cancellableContinuationImplColorUtils, obj));
            Object objToggleMessageCompanion = cancellableContinuationImplColorUtils.ToggleMessageCompanion();
            if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objToggleMessageCompanion : Unit.INSTANCE;
        } catch (Throwable th) {
            cancellableContinuationImplColorUtils.ToggleMessage();
            throw th;
        }
    }

    private boolean IsEnabledMessageCompanion(Object obj) {
        Object obj2;
        do {
            if (!(IsEnabledMessage() == 0)) {
                return false;
            }
            obj2 = ColorUtilsCompanion.get(this);
        } while (obj2 == MutexKt.ColorUtils);
        return obj2 == obj;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final Object ColorUtils(Object obj, Continuation<? super Unit> continuation) {
        Object objColorUtilsCompanion;
        return (ColorUtilsCompanion((Object) null) || (objColorUtilsCompanion = ColorUtilsCompanion((Object) null, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objColorUtilsCompanion;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final void ColorUtils(Object obj) {
        while (IsEnabledMessage() == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtilsCompanion;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 != MutexKt.ColorUtils) {
                if (obj2 != obj && obj != null) {
                    StringBuilder sb = new StringBuilder("This mutex is locked by ");
                    sb.append(obj2);
                    sb.append(", but ");
                    sb.append(obj);
                    sb.append(" is expected");
                    throw new IllegalStateException(sb.toString().toString());
                }
                if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, obj2, MutexKt.ColorUtils)) {
                    ColorUtils();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }
}
