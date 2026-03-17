package br.com.xpinc.mobile.soma.info;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class SomaXpInfoViewItem$$ExternalSyntheticLambda1 implements View.OnClickListener {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function0 IsEnabledMessageCompanion;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaXpInfoViewItem.ColorUtils(this.IsEnabledMessageCompanion, view);
        int i4 = ColorUtils + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
    }
}
