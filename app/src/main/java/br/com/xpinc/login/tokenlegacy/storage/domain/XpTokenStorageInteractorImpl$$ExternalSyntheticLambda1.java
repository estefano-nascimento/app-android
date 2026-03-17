package br.com.xpinc.login.tokenlegacy.storage.domain;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenStorageInteractorImpl$$ExternalSyntheticLambda1 implements Function {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = XpTokenStorageInteractorImpl.IsEnabledMessage(this.ColorUtilsCompanion, obj);
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }
}
