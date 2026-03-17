package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.domain.model.ItemToRemove;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WidgetsUpdateObserverDefault$$ExternalSyntheticLambda3 implements Function {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            WidgetsUpdateObserverDefault.FlutterError(this.ColorUtilsCompanion, obj);
            throw null;
        }
        ItemToRemove itemToRemoveFlutterError = WidgetsUpdateObserverDefault.FlutterError(this.ColorUtilsCompanion, obj);
        int i3 = ColorUtils + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return itemToRemoveFlutterError;
        }
        obj2.hashCode();
        throw null;
    }
}
