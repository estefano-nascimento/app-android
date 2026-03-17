package kotlinx.coroutines.rx2;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@"}, d2 = {"", "T", "Lkotlinx/coroutines/channels/ProducerScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "RxConvert.kt", FlutterError = "kotlinx.coroutines.rx2.RxConvertKt$asFlow$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {95}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class RxConvertKt$asFlow$1<T> extends SuspendLambda implements Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> {
    int ColorUtils;
    private /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ ObservableSource<T> IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.IsEnabledMessage;
            final AtomicReference atomicReference = new AtomicReference();
            this.IsEnabledMessageCompanion.subscribe(new Observer<T>() { // from class: kotlinx.coroutines.rx2.RxConvertKt$asFlow$1$observer$1
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    producerScope.ColorUtilsCompanion((Throwable) null);
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, null, p0)) {
                        return;
                    }
                    p0.dispose();
                }

                @Override // io.reactivex.Observer
                public final void onNext(T p0) {
                    try {
                        ChannelsKt.IsEnabledMessage(producerScope, p0);
                    } catch (InterruptedException unused) {
                    }
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    producerScope.ColorUtilsCompanion(p0);
                }
            });
            this.ColorUtils = 1;
            if (ProduceKt.IsEnabledMessage(producerScope, new Function0<Unit>() { // from class: kotlinx.coroutines.rx2.RxConvertKt$asFlow$1.1
                public final void IsEnabledMessageCompanion() {
                    Disposable andSet = atomicReference.getAndSet(Disposables.ColorUtilsCompanion());
                    if (andSet != null) {
                        andSet.dispose();
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessageCompanion();
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((RxConvertKt$asFlow$1) create((ProducerScope) obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RxConvertKt$asFlow$1 rxConvertKt$asFlow$1 = new RxConvertKt$asFlow$1(this.IsEnabledMessageCompanion, continuation);
        rxConvertKt$asFlow$1.IsEnabledMessage = obj;
        return rxConvertKt$asFlow$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RxConvertKt$asFlow$1(ObservableSource<T> observableSource, Continuation<? super RxConvertKt$asFlow$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = observableSource;
    }
}
