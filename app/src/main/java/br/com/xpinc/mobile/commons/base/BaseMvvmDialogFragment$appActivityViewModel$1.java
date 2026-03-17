package br.com.xpinc.mobile.commons.base;

import androidx.view.ViewModelProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseMvvmDialogFragment$appActivityViewModel$1 implements Function0<ViewModelProvider.Factory> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ BaseMvvmDialogFragment IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ ViewModelProvider.Factory invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewModelProvider.Factory FlutterError() {
        DaggerViewModelFactory vmFactory;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            vmFactory = this.IsEnabledMessageCompanion.ColorUtilsCompanion().getVmFactory();
            int i3 = 18 / 0;
        } else {
            vmFactory = this.IsEnabledMessageCompanion.ColorUtilsCompanion().getVmFactory();
        }
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return vmFactory;
    }
}
