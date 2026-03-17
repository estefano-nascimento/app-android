package br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeSummaryFooterButtonMapper_Factory implements Factory<FixedIncomeSummaryFooterButtonMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final FixedIncomeSummaryFooterButtonMapper_Factory FlutterError = new FixedIncomeSummaryFooterButtonMapper_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static FixedIncomeSummaryFooterButtonMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        FixedIncomeSummaryFooterButtonMapper fixedIncomeSummaryFooterButtonMapper = new FixedIncomeSummaryFooterButtonMapper();
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeSummaryFooterButtonMapper;
    }
}
