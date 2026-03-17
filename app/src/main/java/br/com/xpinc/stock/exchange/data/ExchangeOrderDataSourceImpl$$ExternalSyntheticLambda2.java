package br.com.xpinc.stock.exchange.data;

import android.content.Context;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda2 implements Function {
    private static int ColorUtils = 1;
    public static int FlutterError;
    private static int IsEnabledMessage;
    public static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    public static int IsEnabledMessageCompanion() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 9129043;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().heightPixels;
        FlutterError = i3;
        return i3;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        if (i3 != 0) {
            return ExchangeOrderDataSourceImpl.IsEnabledMessage(function1, obj);
        }
        ExchangeOrderDataSourceImpl.IsEnabledMessage(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public /* synthetic */ ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda2(Function1 function1) {
        this.ColorUtilsCompanion = function1;
    }
}
