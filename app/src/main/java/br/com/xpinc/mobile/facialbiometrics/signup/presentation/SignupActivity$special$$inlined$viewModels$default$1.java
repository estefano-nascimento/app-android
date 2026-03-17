package br.com.xpinc.mobile.facialbiometrics.signup.presentation;

import androidx.view.ComponentActivity;
import androidx.view.ViewModelProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelProvider$Factory;", "FlutterError", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {2, 0, 0}, xi = 48)
public final class SignupActivity$special$$inlined$viewModels$default$1 extends Lambda implements Function0<ViewModelProvider.Factory> {
    private static int $ColorUtilsCompanion = 1;
    private static int $IsEnabledMessage;
    final /* synthetic */ ComponentActivity $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ ViewModelProvider.Factory invoke() {
        int i = 2 % 2;
        int i2 = $ColorUtilsCompanion + 71;
        $IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewModelProvider.Factory factoryFlutterError = FlutterError();
        int i4 = $IsEnabledMessage + 35;
        $ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
        return factoryFlutterError;
    }

    public final ViewModelProvider.Factory FlutterError() {
        int i = 2 % 2;
        int i2 = $ColorUtilsCompanion + 45;
        $IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewModelProvider.Factory defaultViewModelProviderFactory = this.$IsEnabledMessageCompanion.getDefaultViewModelProviderFactory();
        Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "");
        int i4 = $ColorUtilsCompanion + 109;
        $IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return defaultViewModelProviderFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
