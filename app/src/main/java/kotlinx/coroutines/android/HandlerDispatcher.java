package kotlinx.coroutines.android;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\b"}, d2 = {"Lkotlinx/coroutines/android/HandlerDispatcher;", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "Lkotlinx/coroutines/Delay;", "<init>", "()V", "IsEnabledMessage", "()Lkotlinx/coroutines/android/HandlerDispatcher;", "ColorUtils", "Lkotlinx/coroutines/android/HandlerContext;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class HandlerDispatcher extends MainCoroutineDispatcher implements Delay {
    public abstract HandlerDispatcher IsEnabledMessage();

    private HandlerDispatcher() {
    }

    public DisposableHandle IsEnabledMessageCompanion(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return Delay.DefaultImpls.ColorUtilsCompanion(j, runnable, coroutineContext);
    }

    public /* synthetic */ HandlerDispatcher(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
