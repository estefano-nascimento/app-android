package br.com.xpinc.treasury.main.presentation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class TreasuryMainViewModel$$ExternalSyntheticLambda1 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ boolean ColorUtils;
    public final /* synthetic */ TreasuryMainViewModel ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            TreasuryMainViewModel.ColorUtilsCompanion(this.ColorUtils, this.ColorUtilsCompanion, (Boolean) obj);
            throw null;
        }
        Unit unitColorUtilsCompanion = TreasuryMainViewModel.ColorUtilsCompanion(this.ColorUtils, this.ColorUtilsCompanion, (Boolean) obj);
        int i3 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }
}
