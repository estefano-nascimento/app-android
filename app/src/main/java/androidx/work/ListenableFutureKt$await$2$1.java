package androidx.work;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
public final class ListenableFutureKt$await$2$1 implements Runnable {
    final /* synthetic */ ListenableFuture<R> ColorUtils;
    final /* synthetic */ CancellableContinuation<R> FlutterError;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation continuation = this.FlutterError;
            Object obj = this.ColorUtils.get();
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m1872constructorimpl(obj));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            if (th instanceof CancellationException) {
                this.FlutterError.IsEnabledMessageCompanion(cause);
                return;
            }
            Continuation continuation2 = this.FlutterError;
            Result.Companion companion2 = Result.INSTANCE;
            continuation2.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(cause)));
        }
    }
}
