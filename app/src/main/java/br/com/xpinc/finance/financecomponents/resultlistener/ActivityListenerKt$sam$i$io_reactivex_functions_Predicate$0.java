package br.com.xpinc.finance.financecomponents.resultlistener;

import io.reactivex.functions.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final /* synthetic */ class ActivityListenerKt$sam$i$io_reactivex_functions_Predicate$0 implements Predicate {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Predicate
    public final /* synthetic */ boolean test(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) this.IsEnabledMessageCompanion.invoke(obj)).booleanValue();
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }
}
