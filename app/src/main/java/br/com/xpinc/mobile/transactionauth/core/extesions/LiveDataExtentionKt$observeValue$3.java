package br.com.xpinc.mobile.transactionauth.core.extesions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class LiveDataExtentionKt$observeValue$3<T> implements Function1<T, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    final /* synthetic */ Function1<T, Unit> ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ColorUtilsCompanion(obj);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private void ColorUtilsCompanion(T t) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.invoke(t);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtils.invoke(t);
        int i3 = FlutterError + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}
