package br.com.xpinc.mobile.transactionauth.core.extesions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class LiveDataExtentionKt$observeValue$1<T> implements Function1<T, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ Function1<T, Unit> FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(obj);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private void FlutterError(T t) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.invoke(t);
        int i4 = ColorUtils + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
