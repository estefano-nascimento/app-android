package br.com.xpinc.mobile.soma.list.presentation;

import br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class SomaXpListView$$ExternalSyntheticLambda1 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ SomaXpListView ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = SomaXpListView.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (SomaXpListItemVO.Item) obj);
        int i4 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }
}
