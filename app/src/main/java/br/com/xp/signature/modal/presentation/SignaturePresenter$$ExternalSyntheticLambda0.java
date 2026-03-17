package br.com.xp.signature.modal.presentation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class SignaturePresenter$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ SignaturePresenter IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitM433$r8$lambda$EQUhgJPGMpVk7dgoS9JJPrIIs4 = SignaturePresenter.m433$r8$lambda$EQUhgJPGMpVk7dgoS9JJPrIIs4(this.IsEnabledMessage, (Integer) obj);
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unitM433$r8$lambda$EQUhgJPGMpVk7dgoS9JJPrIIs4;
        }
        throw null;
    }
}
