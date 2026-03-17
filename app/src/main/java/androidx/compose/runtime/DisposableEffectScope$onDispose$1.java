package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/DisposableEffectScope$onDispose$1;", "Landroidx/compose/runtime/DisposableEffectResult;", "", "dispose", "()V"}, k = 1, mv = {1, 8, 0}, xi = 176)
public final class DisposableEffectScope$onDispose$1 implements DisposableEffectResult {
    final /* synthetic */ Function0<Unit> ColorUtils;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.ColorUtils.invoke();
    }
}
