package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.domain.model.ItemToRemove;
import br.com.xpinc.mobile.commons.widgets.domain.model.WidgetNotifyState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WidgetsUpdateObserverDefault$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ItemToRemove itemToRemoveColorUtils = WidgetsUpdateObserverDefault.ColorUtils((WidgetNotifyState) obj);
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return itemToRemoveColorUtils;
    }
}
