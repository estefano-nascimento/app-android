package br.com.xpinc.riskgenius.extension;

import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final /* synthetic */ class NetworkExtKt$sam$i$io_reactivex_functions_Function$0 implements Function {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objInvoke = this.ColorUtils.invoke(obj);
        int i4 = FlutterError + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvoke;
    }
}
