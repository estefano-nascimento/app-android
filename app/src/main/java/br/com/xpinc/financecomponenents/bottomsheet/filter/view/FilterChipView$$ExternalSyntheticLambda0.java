package br.com.xpinc.financecomponenents.bottomsheet.filter.view;

import androidx.fragment.app.FragmentManager;
import br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterChipModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FilterChipView$$ExternalSyntheticLambda0 implements Function0 {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    public final /* synthetic */ FragmentManager ColorUtils;
    public final /* synthetic */ FilterChipModel ColorUtilsCompanion;
    public final /* synthetic */ FilterChip IsEnabledMessage;
    public final /* synthetic */ FilterChipView IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FilterChipView filterChipView = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return FilterChipView.ColorUtilsCompanion(filterChipView, this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion);
        }
        int i4 = 10 / 0;
        return FilterChipView.ColorUtilsCompanion(filterChipView, this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion);
    }
}
