package br.com.xpinc.commons.biometric.utils;

import android.content.DialogInterface;
import br.com.xpinc.commons.biometric.utils.callback.BiometricCallback;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BiometricCompat$$ExternalSyntheticLambda10 implements DialogInterface.OnClickListener {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ BiometricCallback FlutterError;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        BiometricCompat.FlutterError(this.FlutterError);
        int i5 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }
}
