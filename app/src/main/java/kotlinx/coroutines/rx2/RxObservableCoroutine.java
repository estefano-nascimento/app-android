package kotlinx.coroutines.rx2;

import com.appsflyer.AppsFlyerProperties;
import io.reactivex.ObservableEmitter;
import io.reactivex.exceptions.UndeliverableException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectClause2Impl;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0005B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\u0010\nJ\u0012\u0010\u001c\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010!J\u001a\u0010\"\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010#\u001a\u00020\u0012H\u0002J\u001e\u0010$\u001a\u00020%2\u0014\u0010&\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u00040'H\u0016J\u0018\u0010(\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0012H\u0014J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004H\u0014¢\u0006\u0002\u0010+J\u001e\u0010,\u001a\u0004\u0018\u00010\u00022\b\u0010-\u001a\u0004\u0018\u00010\u00022\b\u0010.\u001a\u0004\u0018\u00010\u0002H\u0002J\u001e\u0010/\u001a\u00020\u00042\n\u00100\u001a\u0006\u0012\u0002\b\u0003012\b\u0010-\u001a\u0004\u0018\u00010\u0002H\u0002J\u0019\u00102\u001a\u00020\u00042\u0006\u0010-\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u00103J\u001a\u00104\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010#\u001a\u00020\u0012H\u0002J&\u00105\u001a\b\u0012\u0004\u0012\u00020\u0004062\u0006\u0010-\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b7\u00108J\b\u00109\u001a\u00020\u0004H\u0002R\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u00178VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006:"}, d2 = {"Lkotlinx/coroutines/rx2/RxObservableCoroutine;", "T", "", "Lkotlinx/coroutines/AbstractCoroutine;", "", "Lkotlinx/coroutines/channels/ProducerScope;", "parentContext", "Lkotlin/coroutines/CoroutineContext;", "subscriber", "Lio/reactivex/ObservableEmitter;", "(Lkotlin/coroutines/CoroutineContext;Lio/reactivex/ObservableEmitter;)V", "_signal", "Lkotlinx/atomicfu/AtomicInt;", AppsFlyerProperties.CHANNEL, "Lkotlinx/coroutines/channels/SendChannel;", "getChannel", "()Lkotlinx/coroutines/channels/SendChannel;", "isClosedForSend", "", "()Z", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "onSend", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend$annotations", "()V", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "close", "cause", "", "doLockedNext", "elem", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "doLockedSignalCompleted", "handled", "invokeOnClose", "", "handler", "Lkotlin/Function1;", "onCancelled", "onCompleted", "value", "(Lkotlin/Unit;)V", "processResultSelectSend", "element", "selectResult", "registerSelectForSend", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signalCompleted", "trySend", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "unlockAndCheckCompleted", "kotlinx-coroutines-rx2"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class RxObservableCoroutine<T> extends AbstractCoroutine<Unit> implements ProducerScope<T> {
    private static final AtomicIntegerFieldUpdater IsEnabledMessage = AtomicIntegerFieldUpdater.newUpdater(RxObservableCoroutine.class, "_signal");
    private final Mutex ColorUtilsCompanion;
    private final ObservableEmitter<T> IsEnabledMessageCompanion;

    @Volatile
    private volatile int _signal;

    public static final /* synthetic */ void FlutterError(RxObservableCoroutine rxObservableCoroutine, SelectInstance selectInstance, Object obj) {
        if (!rxObservableCoroutine.ColorUtilsCompanion.ColorUtilsCompanion(null)) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(rxObservableCoroutine, null, null, new RxObservableCoroutine$registerSelectForSend$1(rxObservableCoroutine, selectInstance, null), 3, null);
        } else {
            selectInstance.IsEnabledMessage(Unit.INSTANCE);
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public final boolean IsEnabledMessage(T t) {
        return ProducerScope.DefaultImpls.IsEnabledMessageCompanion(this, t);
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final /* synthetic */ void a_(Unit unit) {
        if (IsEnabledMessage.compareAndSet(this, 0, -1) && this.ColorUtilsCompanion.ColorUtilsCompanion(null)) {
            IsEnabledMessageCompanion((Throwable) null, false);
        }
    }

    public RxObservableCoroutine(CoroutineContext coroutineContext, ObservableEmitter<T> observableEmitter) {
        super(coroutineContext, false, true);
        this.IsEnabledMessageCompanion = observableEmitter;
        this.ColorUtilsCompanion = MutexKt.IsEnabledMessageCompanion();
    }

    @Override // kotlinx.coroutines.channels.ProducerScope
    public final SendChannel<T> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean W_() {
        return !isActive();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean ColorUtilsCompanion(Throwable th) {
        return IsEnabledMessage(th);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final SelectClause2<T, SendChannel<T>> IsEnabledMessage() {
        RxObservableCoroutine$onSend$1 rxObservableCoroutine$onSend$1 = RxObservableCoroutine$onSend$1.FlutterError;
        Intrinsics.checkNotNull(rxObservableCoroutine$onSend$1, "");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(rxObservableCoroutine$onSend$1, 3);
        RxObservableCoroutine$onSend$2 rxObservableCoroutine$onSend$2 = RxObservableCoroutine$onSend$2.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(rxObservableCoroutine$onSend$2, "");
        return new SelectClause2Impl(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(rxObservableCoroutine$onSend$2, 3), null, 8, null);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final Object ColorUtilsCompanion(T t) {
        if (!this.ColorUtilsCompanion.ColorUtilsCompanion(null)) {
            ChannelResult.Companion companion = ChannelResult.INSTANCE;
            return ChannelResult.Companion.ColorUtilsCompanion();
        }
        Throwable thWakelockPlusApi = WakelockPlusApi((Object) t);
        if (thWakelockPlusApi == null) {
            ChannelResult.Companion companion2 = ChannelResult.INSTANCE;
            return ChannelResult.Companion.ColorUtils(Unit.INSTANCE);
        }
        ChannelResult.Companion companion3 = ChannelResult.INSTANCE;
        return ChannelResult.Companion.ColorUtils(thWakelockPlusApi);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // kotlinx.coroutines.channels.SendChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.rx2.RxObservableCoroutine$send$1
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.rx2.RxObservableCoroutine$send$1 r0 = (kotlinx.coroutines.rx2.RxObservableCoroutine$send$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.ColorUtilsCompanion
            int r6 = r6 + r2
            r0.ColorUtilsCompanion = r6
            goto L19
        L14:
            kotlinx.coroutines.rx2.RxObservableCoroutine$send$1 r0 = new kotlinx.coroutines.rx2.RxObservableCoroutine$send$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.IsEnabledMessage
            java.lang.Object r0 = r0.ColorUtils
            kotlinx.coroutines.rx2.RxObservableCoroutine r0 = (kotlinx.coroutines.rx2.RxObservableCoroutine) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.Mutex r6 = r4.ColorUtilsCompanion
            r0.ColorUtils = r4
            r0.IsEnabledMessage = r5
            r0.ColorUtilsCompanion = r3
            java.lang.Object r6 = kotlinx.coroutines.sync.Mutex.DefaultImpls.IsEnabledMessage(r6, r0)
            if (r6 != r1) goto L4a
            return r1
        L4a:
            r0 = r4
        L4b:
            java.lang.Throwable r5 = r0.WakelockPlusApi(r5)
            if (r5 != 0) goto L54
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L54:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxObservableCoroutine.IsEnabledMessage(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Throwable WakelockPlusApi(T t) {
        if (!isActive()) {
            IsEnabledMessageCompanion(Y_(), ToggleMessageCompanion());
            return getCancellationException();
        }
        try {
            this.IsEnabledMessageCompanion.onNext(t);
            ArtificialStackFrames();
            return null;
        } catch (Throwable th) {
            UndeliverableException undeliverableException = new UndeliverableException(th);
            boolean zColorUtilsCompanion = ColorUtilsCompanion((Throwable) undeliverableException);
            ArtificialStackFrames();
            if (zColorUtilsCompanion) {
                return undeliverableException;
            }
            RxCancellableKt.ColorUtils(undeliverableException, getColorUtilsCompanion());
            return getCancellationException();
        }
    }

    private final void ArtificialStackFrames() {
        this.ColorUtilsCompanion.ColorUtils(null);
        if (isActive() || !this.ColorUtilsCompanion.ColorUtilsCompanion(null)) {
            return;
        }
        IsEnabledMessageCompanion(Y_(), ToggleMessageCompanion());
    }

    private final void IsEnabledMessageCompanion(Throwable th, boolean z) {
        Throwable thColorUtilsCompanion;
        Mutex mutex;
        try {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = IsEnabledMessage;
            if (atomicIntegerFieldUpdater.get(this) == -2) {
                mutex = this.ColorUtilsCompanion;
            } else {
                atomicIntegerFieldUpdater.set(this, -2);
                if (th != null) {
                    thColorUtilsCompanion = !DebugKt.ColorUtilsCompanion() ? th : StackTraceRecoveryKt.ColorUtilsCompanion(th);
                } else {
                    thColorUtilsCompanion = null;
                }
                if (thColorUtilsCompanion == null) {
                    try {
                        this.IsEnabledMessageCompanion.onComplete();
                    } catch (Exception e) {
                        RxCancellableKt.ColorUtils(e, getColorUtilsCompanion());
                    }
                } else if ((thColorUtilsCompanion instanceof UndeliverableException) && !z) {
                    RxCancellableKt.ColorUtils(th, getColorUtilsCompanion());
                } else if (thColorUtilsCompanion != getCancellationException() || !this.IsEnabledMessageCompanion.isDisposed()) {
                    try {
                        this.IsEnabledMessageCompanion.onError(th);
                    } catch (Exception e2) {
                        ExceptionsKt.addSuppressed(th, e2);
                        RxCancellableKt.ColorUtils(th, getColorUtilsCompanion());
                    }
                }
                mutex = this.ColorUtilsCompanion;
            }
            mutex.ColorUtils(null);
        } catch (Throwable th2) {
            this.ColorUtilsCompanion.ColorUtils(null);
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final void FlutterError(Throwable th, boolean z) {
        if (IsEnabledMessage.compareAndSet(this, 0, -1) && this.ColorUtilsCompanion.ColorUtilsCompanion(null)) {
            IsEnabledMessageCompanion(th, z);
        }
    }

    public static final /* synthetic */ Object ColorUtils(RxObservableCoroutine rxObservableCoroutine, Object obj, Object obj2) throws Throwable {
        Intrinsics.checkNotNull(obj, "");
        Throwable thWakelockPlusApi = rxObservableCoroutine.WakelockPlusApi(obj);
        if (thWakelockPlusApi == null) {
            return rxObservableCoroutine;
        }
        throw thWakelockPlusApi;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final /* synthetic */ void ColorUtilsCompanion(Function1 function1) {
        throw new UnsupportedOperationException("RxObservableCoroutine doesn't support invokeOnClose");
    }
}
