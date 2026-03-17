package br.com.xpinc.mobile.commons.configuration.domain;

import io.reactivex.functions.Function;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ConfigurationInteractorImpl$$ExternalSyntheticLambda0 implements Function {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ Class ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtils = ConfigurationInteractorImpl.ColorUtils(this.ColorUtilsCompanion, obj);
        int i4 = ColorUtils + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return listColorUtils;
    }
}
