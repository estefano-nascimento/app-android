package br.com.xpinc.mobile.commons.widgets.domain;

import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WidgetsUpdateObserverDefault$$ExternalSyntheticLambda5 implements Predicate {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        if (i3 == 0) {
            return WidgetsUpdateObserverDefault.ColorUtils(function1, obj);
        }
        WidgetsUpdateObserverDefault.ColorUtils(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
