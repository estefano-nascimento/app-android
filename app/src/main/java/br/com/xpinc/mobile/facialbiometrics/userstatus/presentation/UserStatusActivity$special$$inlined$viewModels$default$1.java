package br.com.xpinc.mobile.facialbiometrics.userstatus.presentation;

import androidx.view.ComponentActivity;
import androidx.view.ViewModelProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelProvider$Factory;", "ColorUtils", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {2, 0, 0}, xi = 48)
public final class UserStatusActivity$special$$inlined$viewModels$default$1 extends Lambda implements Function0<ViewModelProvider.Factory> {
    private static int $ColorUtils = 1;
    private static int $ColorUtilsCompanion;
    final /* synthetic */ ComponentActivity $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ ViewModelProvider.Factory invoke() {
        int i = 2 % 2;
        int i2 = $ColorUtils + 75;
        $ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ViewModelProvider.Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = $ColorUtilsCompanion + 85;
        $ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$IsEnabledMessage.getDefaultViewModelProviderFactory();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "");
            return defaultViewModelProviderFactory;
        }
        Intrinsics.checkNotNullExpressionValue(this.$IsEnabledMessage.getDefaultViewModelProviderFactory(), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
