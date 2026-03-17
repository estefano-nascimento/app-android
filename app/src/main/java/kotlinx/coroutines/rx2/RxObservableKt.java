package kotlinx.coroutines.rx2;

import io.reactivex.ObservableEmitter;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RxObservableKt {
    public static /* synthetic */ void IsEnabledMessageCompanion(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Function2 function2, ObservableEmitter observableEmitter) {
        RxObservableCoroutine rxObservableCoroutine = new RxObservableCoroutine(CoroutineContextKt.FlutterError(coroutineScope, coroutineContext), observableEmitter);
        observableEmitter.setCancellable(new RxCancellable(rxObservableCoroutine));
        rxObservableCoroutine.IsEnabledMessage(CoroutineStart.DEFAULT, rxObservableCoroutine, (Function2<? super RxObservableCoroutine, ? super Continuation<? super T>, ? extends Object>) function2);
    }
}
