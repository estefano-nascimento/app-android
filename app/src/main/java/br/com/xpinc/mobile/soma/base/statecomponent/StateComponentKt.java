package br.com.xpinc.mobile.soma.base.statecomponent;

import android.view.View;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/View;", "", "IsEnabledMessageCompanion", "(Landroid/view/View;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StateComponentKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            boolean z = view instanceof StateComponent;
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        if (!(view instanceof StateComponent)) {
            return;
        }
        ((StateComponent) view).setCurrentState(StateComponent.State.Skeleton.INSTANCE);
        int i3 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}
