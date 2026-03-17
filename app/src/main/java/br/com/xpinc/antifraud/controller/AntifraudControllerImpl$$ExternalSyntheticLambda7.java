package br.com.xpinc.antifraud.controller;

import br.com.xpinc.antifraud.PreTransactionAntifraudResult;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class AntifraudControllerImpl$$ExternalSyntheticLambda7 implements Function {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            AntifraudControllerImpl.FlutterError(this.ColorUtils, obj);
            throw null;
        }
        PreTransactionAntifraudResult preTransactionAntifraudResultFlutterError = AntifraudControllerImpl.FlutterError(this.ColorUtils, obj);
        int i3 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return preTransactionAntifraudResultFlutterError;
        }
        throw null;
    }
}
