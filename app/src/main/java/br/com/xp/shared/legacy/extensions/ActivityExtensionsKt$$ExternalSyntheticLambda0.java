package br.com.xp.shared.legacy.extensions;

import android.app.Activity;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda0 implements Action {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function0 FlutterError;
    public final /* synthetic */ Activity IsEnabledMessage;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityExtensionsKt.m415$r8$lambda$d_PR97LYoG42Q87EmgttRhNpA(this.IsEnabledMessage, this.FlutterError);
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public /* synthetic */ ActivityExtensionsKt$$ExternalSyntheticLambda0(Activity activity, Function0 function0) {
        this.IsEnabledMessage = activity;
        this.FlutterError = function0;
    }
}
