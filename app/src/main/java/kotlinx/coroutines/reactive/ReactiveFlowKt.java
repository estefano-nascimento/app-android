package kotlinx.coroutines.reactive;

import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.sequences.SequencesKt;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"T", "Lorg/reactivestreams/Publisher;", "Lkotlin/coroutines/CoroutineContext;", "p0", "ColorUtils", "(Lorg/reactivestreams/Publisher;)Lorg/reactivestreams/Publisher;", "", "Lkotlinx/coroutines/reactive/ContextInjector;", "IsEnabledMessage", "[Lkotlinx/coroutines/reactive/ContextInjector;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ReactiveFlowKt {
    private static final ContextInjector[] IsEnabledMessage = (ContextInjector[]) SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(ContextInjector.class, ContextInjector.class.getClassLoader()).iterator())).toArray(new ContextInjector[0]);

    public static final <T> Publisher<T> ColorUtils(Publisher<T> publisher) {
        for (ContextInjector contextInjector : IsEnabledMessage) {
            publisher = contextInjector.IsEnabledMessageCompanion();
        }
        return publisher;
    }
}
