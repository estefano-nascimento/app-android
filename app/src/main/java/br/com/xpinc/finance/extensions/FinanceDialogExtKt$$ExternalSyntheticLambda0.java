package br.com.xpinc.finance.extensions;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FinanceDialogExtKt$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ Function0 IsEnabledMessageCompanion;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 109;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        FinanceDialogExtKt.ColorUtils(this.IsEnabledMessageCompanion);
        if (i4 != 0) {
            int i5 = 90 / 0;
        }
    }
}
