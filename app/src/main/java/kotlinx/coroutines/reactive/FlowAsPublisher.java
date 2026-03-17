package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J!\u0010\u0007\u001a\u00020\u00062\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lkotlinx/coroutines/reactive/FlowAsPublisher;", "", "T", "Lorg/reactivestreams/Publisher;", "Lorg/reactivestreams/Subscriber;", "p0", "", "subscribe", "(Lorg/reactivestreams/Subscriber;)V", "Lkotlin/coroutines/CoroutineContext;", "ColorUtils", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/flow/Flow;", "ColorUtilsCompanion", "Lkotlinx/coroutines/flow/Flow;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FlowAsPublisher<T> implements Publisher<T> {
    private final CoroutineContext ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Flow<T> IsEnabledMessageCompanion;

    @Override // org.reactivestreams.Publisher
    public final void subscribe(Subscriber<? super T> p0) {
        p0.onSubscribe(new FlowSubscription(this.IsEnabledMessageCompanion, p0, this.ColorUtils));
    }
}
