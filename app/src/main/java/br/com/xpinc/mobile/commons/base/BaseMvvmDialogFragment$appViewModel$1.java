package br.com.xpinc.mobile.commons.base;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseMvvmDialogFragment$appViewModel$1 implements Function0<DaggerViewModelFactory> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ BaseMvvmDialogFragment ColorUtilsCompanion;

    private DaggerViewModelFactory FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DaggerViewModelFactory factory = this.ColorUtilsCompanion.getFactory();
        int i4 = IsEnabledMessage + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return factory;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ DaggerViewModelFactory invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return daggerViewModelFactoryFlutterError;
    }
}
