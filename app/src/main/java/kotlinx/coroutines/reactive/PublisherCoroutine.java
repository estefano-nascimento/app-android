package kotlinx.coroutines.reactive;

import com.appsflyer.AppsFlyerProperties;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectClause2Impl;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u0005B5\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\u0010\rJ\b\u0010 \u001a\u00020\u0003H\u0016J\u0012\u0010!\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0016J\u0017\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010$\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010%J\u001a\u0010&\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020\u0011H\u0002J\u001e\u0010(\u001a\u00020)2\u0014\u0010*\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00030+H\u0016J\u0018\u0010,\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u0011H\u0014J\u0015\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003H\u0014¢\u0006\u0002\u0010/J\u001e\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001012\b\u00103\u001a\u0004\u0018\u000101H\u0002J\u001e\u00104\u001a\u00020\u00032\n\u00105\u001a\u0006\u0012\u0002\b\u0003062\b\u00102\u001a\u0004\u0018\u000101H\u0002J\u0010\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u000209H\u0016J\u0019\u0010:\u001a\u00020\u00032\u0006\u00102\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010;J\u001a\u0010<\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020\u0011H\u0002J&\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u00102\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\b\u0010A\u001a\u00020\u0003H\u0002R\t\u0010\u000e\u001a\u00020\u000fX\u0082\u0004R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u001b8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0088\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006B"}, d2 = {"Lkotlinx/coroutines/reactive/PublisherCoroutine;", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lorg/reactivestreams/Subscription;", "parentContext", "Lkotlin/coroutines/CoroutineContext;", "subscriber", "Lorg/reactivestreams/Subscriber;", "exceptionOnCancelHandler", "Lkotlin/Function2;", "", "(Lkotlin/coroutines/CoroutineContext;Lorg/reactivestreams/Subscriber;Lkotlin/jvm/functions/Function2;)V", "_nRequested", "Lkotlinx/atomicfu/AtomicLong;", "cancelled", "", AppsFlyerProperties.CHANNEL, "Lkotlinx/coroutines/channels/SendChannel;", "getChannel", "()Lkotlinx/coroutines/channels/SendChannel;", "isClosedForSend", "()Z", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "onSend", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend$annotations", "()V", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "cancel", "close", "cause", "doLockedNext", "elem", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "doLockedSignalCompleted", "handled", "invokeOnClose", "", "handler", "Lkotlin/Function1;", "onCancelled", "onCompleted", "value", "(Lkotlin/Unit;)V", "processResultSelectSend", "", "element", "selectResult", "registerSelectForSend", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "request", "n", "", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signalCompleted", "trySend", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "unlockAndCheckCompleted", "kotlinx-coroutines-reactive"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PublisherCoroutine<T> extends AbstractCoroutine<Unit> implements ProducerScope<T>, Subscription {
    private static final AtomicLongFieldUpdater IsEnabledMessageCompanion = AtomicLongFieldUpdater.newUpdater(PublisherCoroutine.class, "_nRequested");
    private final Mutex ColorUtilsCompanion;
    private final Function2<Throwable, CoroutineContext, Unit> IsEnabledMessage;
    private final Subscriber<T> WakelockPlusApi;

    @Volatile
    private volatile long _nRequested;
    private volatile boolean cancelled;

    public static final /* synthetic */ void ColorUtils(PublisherCoroutine publisherCoroutine, SelectInstance selectInstance, Object obj) {
        if (!publisherCoroutine.ColorUtilsCompanion.ColorUtilsCompanion(null)) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(publisherCoroutine, null, null, new PublisherCoroutine$registerSelectForSend$1(publisherCoroutine, selectInstance, null), 3, null);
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
        IsEnabledMessage((Throwable) null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublisherCoroutine(CoroutineContext coroutineContext, Subscriber<T> subscriber, Function2<? super Throwable, ? super CoroutineContext, Unit> function2) {
        super(coroutineContext, false, true);
        this.WakelockPlusApi = subscriber;
        this.IsEnabledMessage = function2;
        this.ColorUtilsCompanion = MutexKt.ColorUtilsCompanion(true);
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
        PublisherCoroutine$onSend$1 publisherCoroutine$onSend$1 = PublisherCoroutine$onSend$1.FlutterError;
        Intrinsics.checkNotNull(publisherCoroutine$onSend$1, "");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(publisherCoroutine$onSend$1, 3);
        PublisherCoroutine$onSend$2 publisherCoroutine$onSend$2 = PublisherCoroutine$onSend$2.IsEnabledMessage;
        Intrinsics.checkNotNull(publisherCoroutine$onSend$2, "");
        return new SelectClause2Impl(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(publisherCoroutine$onSend$2, 3), null, 8, null);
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
            boolean r0 = r6 instanceof kotlinx.coroutines.reactive.PublisherCoroutine$send$1
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.reactive.PublisherCoroutine$send$1 r0 = (kotlinx.coroutines.reactive.PublisherCoroutine$send$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.ColorUtils
            int r6 = r6 + r2
            r0.ColorUtils = r6
            goto L19
        L14:
            kotlinx.coroutines.reactive.PublisherCoroutine$send$1 r0 = new kotlinx.coroutines.reactive.PublisherCoroutine$send$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.FlutterError
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.IsEnabledMessageCompanion
            java.lang.Object r0 = r0.ColorUtilsCompanion
            kotlinx.coroutines.reactive.PublisherCoroutine r0 = (kotlinx.coroutines.reactive.PublisherCoroutine) r0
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
            r0.ColorUtilsCompanion = r4
            r0.IsEnabledMessageCompanion = r5
            r0.ColorUtils = r3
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
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.reactive.PublisherCoroutine.IsEnabledMessage(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Throwable WakelockPlusApi(T t) {
        if (t == null) {
            ArtificialStackFrames();
            throw new NullPointerException("Attempted to emit `null` inside a reactive publisher");
        }
        if (!isActive()) {
            ArtificialStackFrames();
            return getCancellationException();
        }
        try {
            this.WakelockPlusApi.onNext(t);
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
                long j = atomicLongFieldUpdater.get(this);
                if (j < 0 || j == Long.MAX_VALUE) {
                    break;
                }
                long j2 = j - 1;
                if (atomicLongFieldUpdater.compareAndSet(this, j, j2)) {
                    if (j2 == 0) {
                        return null;
                    }
                }
            }
            ArtificialStackFrames();
            return null;
        } catch (Throwable th) {
            this.cancelled = true;
            boolean zColorUtilsCompanion = ColorUtilsCompanion(th);
            ArtificialStackFrames();
            if (zColorUtilsCompanion) {
                return th;
            }
            this.IsEnabledMessage.invoke(th, getColorUtilsCompanion());
            return getCancellationException();
        }
    }

    private final void ArtificialStackFrames() {
        this.ColorUtilsCompanion.ColorUtils(null);
        if (isCompleted() && this.ColorUtilsCompanion.ColorUtilsCompanion(null)) {
            ColorUtils(Y_(), ToggleMessageCompanion());
        }
    }

    private final void ColorUtils(Throwable th, boolean z) {
        Mutex mutex;
        try {
            AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
            if (atomicLongFieldUpdater.get(this) != -2) {
                atomicLongFieldUpdater.set(this, -2L);
                if (!this.cancelled) {
                    if (th == null) {
                        try {
                            this.WakelockPlusApi.onComplete();
                        } catch (Throwable th2) {
                            CoroutineExceptionHandlerKt.ColorUtils(getColorUtilsCompanion(), th2);
                        }
                    } else {
                        try {
                            this.WakelockPlusApi.onError(th);
                        } catch (Throwable th3) {
                            if (th3 != th) {
                                ExceptionsKt.addSuppressed(th, th3);
                            }
                            CoroutineExceptionHandlerKt.ColorUtils(getColorUtilsCompanion(), th);
                        }
                    }
                    mutex = this.ColorUtilsCompanion;
                    mutex.ColorUtils(null);
                }
                if (th != null && !z) {
                    this.IsEnabledMessage.invoke(th, getColorUtilsCompanion());
                }
            }
            mutex = this.ColorUtilsCompanion;
            mutex.ColorUtils(null);
        } catch (Throwable th4) {
            this.ColorUtilsCompanion.ColorUtils(null);
            throw th4;
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long n) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        long j2;
        if (n <= 0) {
            StringBuilder sb = new StringBuilder("non-positive subscription request ");
            sb.append(n);
            IsEnabledMessage((Throwable) new IllegalArgumentException(sb.toString()));
            return;
        }
        do {
            atomicLongFieldUpdater = IsEnabledMessageCompanion;
            j = atomicLongFieldUpdater.get(this);
            if (j < 0) {
                return;
            }
            j2 = j + n;
            if (j2 < 0 || n == Long.MAX_VALUE) {
                j2 = Long.MAX_VALUE;
            }
            if (j == j2) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, j2));
        if (j == 0) {
            ArtificialStackFrames();
        }
    }

    private final void IsEnabledMessage(Throwable th, boolean z) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        do {
            atomicLongFieldUpdater = IsEnabledMessageCompanion;
            j = atomicLongFieldUpdater.get(this);
            if (j == -2) {
                return;
            }
            if (j < 0) {
                throw new IllegalStateException("Check failed.".toString());
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, -1L));
        if (j != 0) {
            if (this.ColorUtilsCompanion.ColorUtilsCompanion(null)) {
                ColorUtils(th, z);
                return;
            }
            return;
        }
        ColorUtils(th, z);
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final void FlutterError(Throwable th, boolean z) {
        IsEnabledMessage(th, z);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public final void cancel() {
        this.cancelled = true;
        super.cancel((CancellationException) null);
    }

    public static final /* synthetic */ Object IsEnabledMessage(PublisherCoroutine publisherCoroutine, Object obj, Object obj2) throws Throwable {
        Throwable thWakelockPlusApi = publisherCoroutine.WakelockPlusApi(obj);
        if (thWakelockPlusApi == null) {
            return publisherCoroutine;
        }
        throw thWakelockPlusApi;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final /* synthetic */ void ColorUtilsCompanion(Function1 function1) {
        throw new UnsupportedOperationException("PublisherCoroutine doesn't support invokeOnClose");
    }
}
