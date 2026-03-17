package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aW\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0086@ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\t\u0010\n\u001a]\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00042\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u000b2'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000e\u001aQ\u0010\u0011\u001a\u00020\u0010*\u00020\u00042\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u000b2'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"T", "Lkotlin/coroutines/CoroutineContext;", "p0", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "p1", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineStart;", "p2", "Lkotlinx/coroutines/Deferred;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Deferred;", "", "Lkotlinx/coroutines/Job;", "ColorUtilsCompanion", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class BuildersKt__Builders_commonKt {
    public static /* synthetic */ Job ColorUtilsCompanion$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return BuildersKt.ColorUtilsCompanion(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static final Job ColorUtilsCompanion(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        LazyStandaloneCoroutine standaloneCoroutine;
        CoroutineContext coroutineContextFlutterError = CoroutineContextKt.FlutterError(coroutineScope, coroutineContext);
        if (coroutineStart == CoroutineStart.LAZY) {
            standaloneCoroutine = new LazyStandaloneCoroutine(coroutineContextFlutterError, function2);
        } else {
            standaloneCoroutine = new StandaloneCoroutine(coroutineContextFlutterError, true);
        }
        standaloneCoroutine.IsEnabledMessage(coroutineStart, standaloneCoroutine, (Function2<? super StandaloneCoroutine, ? super Continuation<? super T>, ? extends Object>) function2);
        return standaloneCoroutine;
    }

    public static /* synthetic */ Deferred IsEnabledMessageCompanion$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return BuildersKt.IsEnabledMessageCompanion(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static final <T> Deferred<T> IsEnabledMessageCompanion(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) {
        LazyDeferredCoroutine deferredCoroutine;
        CoroutineContext coroutineContextFlutterError = CoroutineContextKt.FlutterError(coroutineScope, coroutineContext);
        if (coroutineStart == CoroutineStart.LAZY) {
            deferredCoroutine = new LazyDeferredCoroutine(coroutineContextFlutterError, function2);
        } else {
            deferredCoroutine = new DeferredCoroutine(coroutineContextFlutterError, true);
        }
        deferredCoroutine.IsEnabledMessage(coroutineStart, deferredCoroutine, (Function2<? super DeferredCoroutine, ? super Continuation<? super T>, ? extends Object>) function2);
        return deferredCoroutine;
    }

    public static final <T> Object IsEnabledMessageCompanion(CoroutineContext coroutineContext, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
        Object obj;
        Object objColorUtilsCompanion;
        CoroutineContext flutterError = continuation.getContext();
        CoroutineContext coroutineContextIsEnabledMessageCompanion = CoroutineContextKt.IsEnabledMessageCompanion(flutterError, coroutineContext);
        JobKt.FlutterError(coroutineContextIsEnabledMessageCompanion);
        if (coroutineContextIsEnabledMessageCompanion == flutterError) {
            ScopeCoroutine scopeCoroutine = new ScopeCoroutine(coroutineContextIsEnabledMessageCompanion, continuation);
            objColorUtilsCompanion = UndispatchedKt.IsEnabledMessage(scopeCoroutine, scopeCoroutine, function2);
        } else if (Intrinsics.areEqual(coroutineContextIsEnabledMessageCompanion.get(ContinuationInterceptor.INSTANCE), flutterError.get(ContinuationInterceptor.INSTANCE))) {
            UndispatchedCoroutine undispatchedCoroutine = new UndispatchedCoroutine(coroutineContextIsEnabledMessageCompanion, continuation);
            CoroutineContext flutterError2 = undispatchedCoroutine.getContext();
            Object objColorUtilsCompanion2 = ThreadContextKt.ColorUtilsCompanion(flutterError2, null);
            try {
                Object objIsEnabledMessage = UndispatchedKt.IsEnabledMessage(undispatchedCoroutine, undispatchedCoroutine, function2);
                ThreadContextKt.IsEnabledMessageCompanion(flutterError2, objColorUtilsCompanion2);
                objColorUtilsCompanion = objIsEnabledMessage;
            } catch (Throwable th) {
                ThreadContextKt.IsEnabledMessageCompanion(flutterError2, objColorUtilsCompanion2);
                throw th;
            }
        } else {
            DispatchedCoroutine dispatchedCoroutine = new DispatchedCoroutine(coroutineContextIsEnabledMessageCompanion, continuation);
            CancellableKt.ColorUtilsCompanion(function2, dispatchedCoroutine, dispatchedCoroutine);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = DispatchedCoroutine.ColorUtilsCompanion;
            while (true) {
                int i = atomicIntegerFieldUpdater.get(dispatchedCoroutine);
                if (i != 0) {
                    if (i == 2) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport.ColorUtils;
                        while (true) {
                            obj = atomicReferenceFieldUpdater.get(dispatchedCoroutine);
                            if (!(obj instanceof OpDescriptor)) {
                                break;
                            }
                            ((OpDescriptor) obj).IsEnabledMessageCompanion(dispatchedCoroutine);
                        }
                        objColorUtilsCompanion = JobSupportKt.ColorUtilsCompanion(obj);
                        if (objColorUtilsCompanion instanceof CompletedExceptionally) {
                            throw ((CompletedExceptionally) objColorUtilsCompanion).FlutterError;
                        }
                    } else {
                        throw new IllegalStateException("Already suspended".toString());
                    }
                } else if (DispatchedCoroutine.ColorUtilsCompanion.compareAndSet(dispatchedCoroutine, 0, 1)) {
                    objColorUtilsCompanion = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    break;
                }
            }
        }
        if (objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objColorUtilsCompanion;
    }
}
