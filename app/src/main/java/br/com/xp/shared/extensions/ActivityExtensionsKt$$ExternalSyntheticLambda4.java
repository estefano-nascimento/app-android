package br.com.xp.shared.extensions;

import android.app.Activity;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda4 implements Action {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function0 FlutterError;
    public final /* synthetic */ Activity IsEnabledMessage;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityExtensionsKt.$r8$lambda$pdTAirn63ZWY3nGTCTnKmT5_Yzk(this.IsEnabledMessage, this.FlutterError);
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public /* synthetic */ ActivityExtensionsKt$$ExternalSyntheticLambda4(Activity activity, Function0 function0) {
        this.IsEnabledMessage = activity;
        this.FlutterError = function0;
    }
}
