package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/reactive/ContextInjector;", "", "T", "Lorg/reactivestreams/Publisher;", "p0", "Lkotlin/coroutines/CoroutineContext;", "p1", "IsEnabledMessageCompanion", "()Lorg/reactivestreams/Publisher;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ContextInjector {
    <T> Publisher<T> IsEnabledMessageCompanion();
}
