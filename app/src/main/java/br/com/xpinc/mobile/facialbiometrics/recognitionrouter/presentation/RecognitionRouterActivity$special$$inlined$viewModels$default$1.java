package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation;

import androidx.view.ComponentActivity;
import androidx.view.ViewModelProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelProvider$Factory;", "ColorUtilsCompanion", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {2, 0, 0}, xi = 48)
public final class RecognitionRouterActivity$special$$inlined$viewModels$default$1 extends Lambda implements Function0<ViewModelProvider.Factory> {
    private static int $ColorUtils = 1;
    private static int $FlutterError;
    final /* synthetic */ ComponentActivity $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ ViewModelProvider.Factory invoke() {
        int i = 2 % 2;
        int i2 = $ColorUtils + 77;
        $FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewModelProvider.Factory factoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = $ColorUtils + 73;
        $FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return factoryColorUtilsCompanion;
    }

    public final ViewModelProvider.Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = $ColorUtils + 3;
        $FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$IsEnabledMessageCompanion.getDefaultViewModelProviderFactory();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "");
            return defaultViewModelProviderFactory;
        }
        ViewModelProvider.Factory defaultViewModelProviderFactory2 = this.$IsEnabledMessageCompanion.getDefaultViewModelProviderFactory();
        Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory2, "");
        int i3 = 80 / 0;
        return defaultViewModelProviderFactory2;
    }
}
