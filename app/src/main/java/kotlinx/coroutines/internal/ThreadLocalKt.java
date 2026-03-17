package kotlinx.coroutines.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0003j\b\u0012\u0004\u0012\u00028\u0000`\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006*\u001e\b\u0000\u0010\u0007\u001a\u0004\b\u0000\u0010\u0000\"\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0003"}, d2 = {"T", "Lkotlinx/coroutines/internal/Symbol;", "p0", "Ljava/lang/ThreadLocal;", "Lkotlinx/coroutines/internal/IsEnabledMessage;", "IsEnabledMessageCompanion", "()Ljava/lang/ThreadLocal;", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ThreadLocalKt {
    public static final <T> ThreadLocal<T> IsEnabledMessageCompanion() {
        return new ThreadLocal<>();
    }
}
