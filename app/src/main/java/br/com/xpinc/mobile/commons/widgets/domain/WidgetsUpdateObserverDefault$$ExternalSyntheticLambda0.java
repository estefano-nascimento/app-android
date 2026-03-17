package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.domain.model.WidgetNotifyState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WidgetsUpdateObserverDefault$$ExternalSyntheticLambda0 implements Function1 {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = WidgetsUpdateObserverDefault.IsEnabledMessageCompanion((WidgetNotifyState) obj);
        if (i3 != 0) {
            return Boolean.valueOf(zIsEnabledMessageCompanion);
        }
        Boolean.valueOf(zIsEnabledMessageCompanion);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
