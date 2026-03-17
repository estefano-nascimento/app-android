package br.com.xp.shared.extensions;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda3 implements Consumer {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ActivityExtensionsKt.$r8$lambda$S2pgzyWHV4udXSzIcqTAdv0zuog(this.ColorUtilsCompanion, obj);
        int i4 = ColorUtils + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
