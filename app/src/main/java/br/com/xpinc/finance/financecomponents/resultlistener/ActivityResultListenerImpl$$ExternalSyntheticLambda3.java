package br.com.xpinc.finance.financecomponents.resultlistener;

import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ActivityResultListenerImpl$$ExternalSyntheticLambda3 implements Predicate {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = ActivityResultListenerImpl.IsEnabledMessage(this.IsEnabledMessage, obj);
        int i4 = FlutterError + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }
}
