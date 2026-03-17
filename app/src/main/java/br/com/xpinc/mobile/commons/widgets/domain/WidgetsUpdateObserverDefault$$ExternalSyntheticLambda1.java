package br.com.xpinc.mobile.commons.widgets.domain;

import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WidgetsUpdateObserverDefault$$ExternalSyntheticLambda1 implements Predicate {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = WidgetsUpdateObserverDefault.ColorUtilsCompanion(this.ColorUtilsCompanion, obj);
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return zColorUtilsCompanion;
    }
}
