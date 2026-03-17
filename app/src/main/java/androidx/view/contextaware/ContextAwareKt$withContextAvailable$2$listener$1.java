package androidx.view.contextaware;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/activity/contextaware/ContextAwareKt$withContextAvailable$2$listener$1;", "Landroidx/activity/contextaware/OnContextAvailableListener;", "Landroid/content/Context;", "p0", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;)V"}, k = 1, mv = {1, 8, 0}, xi = 176)
public final class ContextAwareKt$withContextAvailable$2$listener$1 implements OnContextAvailableListener {
    final /* synthetic */ CancellableContinuation<R> ColorUtils;
    final /* synthetic */ Function1<Context, R> IsEnabledMessageCompanion;

    @Override // androidx.view.contextaware.OnContextAvailableListener
    public final void IsEnabledMessageCompanion(Context p0) {
        Object objM1872constructorimpl;
        Intrinsics.checkNotNullParameter(p0, "");
        Continuation continuation = this.ColorUtils;
        Function1<Context, R> function1 = this.IsEnabledMessageCompanion;
        try {
            Result.Companion companion = Result.INSTANCE;
            ContextAwareKt$withContextAvailable$2$listener$1 contextAwareKt$withContextAvailable$2$listener$1 = this;
            objM1872constructorimpl = Result.m1872constructorimpl(function1.invoke(p0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        continuation.resumeWith(objM1872constructorimpl);
    }
}
