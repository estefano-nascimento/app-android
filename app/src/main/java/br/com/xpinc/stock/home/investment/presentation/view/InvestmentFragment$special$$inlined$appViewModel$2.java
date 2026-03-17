package br.com.xpinc.stock.home.investment.presentation.view;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class InvestmentFragment$special$$inlined$appViewModel$2 implements Function0<DaggerViewModelFactory> {
    public static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public static int IsEnabledMessageCompanion;
    final /* synthetic */ BaseMvvmFragment FlutterError;

    private DaggerViewModelFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError.getFactory();
        }
        int i3 = 45 / 0;
        return this.FlutterError.getFactory();
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ DaggerViewModelFactory invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return daggerViewModelFactoryColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static int ColorUtilsCompanion() {
        int i = ColorUtils;
        int i2 = i % 7221154;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int i3 = (int) Runtime.getRuntime().totalMemory();
        IsEnabledMessageCompanion = i3;
        return i3;
    }

    public InvestmentFragment$special$$inlined$appViewModel$2(BaseMvvmFragment baseMvvmFragment) {
        this.FlutterError = baseMvvmFragment;
    }
}
