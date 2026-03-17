package br.com.xpinc.mobile.filters.category;

import com.xpinc.soma.tooltip.SomaTooltip;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class SomaXpCategoryFilterView$$ExternalSyntheticLambda9 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ float FlutterError;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ float IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = SomaXpCategoryFilterView.ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError, this.IsEnabledMessageCompanion, (SomaTooltip) obj);
        int i4 = ColorUtilsCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
