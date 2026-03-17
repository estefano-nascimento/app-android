package br.com.xpinc.mobile.transactionauth.core.extesions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class LiveDataExtentionKt$observeValue$2<T> implements Function1<T, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ Function1<T, Unit> ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(obj);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        return unit;
    }

    private void FlutterError(T t) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.invoke(t);
        } else {
            this.ColorUtils.invoke(t);
            throw null;
        }
    }
}
