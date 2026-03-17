package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR$\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lkotlinx/coroutines/internal/ThreadState;", "", "Lkotlin/coroutines/CoroutineContext;", "p0", "", "p1", "<init>", "(Lkotlin/coroutines/CoroutineContext;I)V", "FlutterError", "Lkotlin/coroutines/CoroutineContext;", "IsEnabledMessageCompanion", "", "Lkotlinx/coroutines/ThreadContextElement;", "IsEnabledMessage", "[Lkotlinx/coroutines/ThreadContextElement;", "I", "ColorUtils", "[Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ThreadState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Object[] FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final CoroutineContext IsEnabledMessageCompanion;
    final ThreadContextElement<Object>[] IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int ColorUtils;

    public ThreadState(CoroutineContext coroutineContext, int i) {
        this.IsEnabledMessageCompanion = coroutineContext;
        this.FlutterError = new Object[i];
        this.IsEnabledMessage = new ThreadContextElement[i];
    }
}
