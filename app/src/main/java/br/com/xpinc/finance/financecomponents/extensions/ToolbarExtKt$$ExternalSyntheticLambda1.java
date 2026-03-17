package br.com.xpinc.finance.financecomponents.extensions;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ToolbarExtKt$$ExternalSyntheticLambda1 implements View.OnClickListener {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ AppCompatActivity FlutterError;
    public final /* synthetic */ Function0 IsEnabledMessage;
    public final /* synthetic */ boolean IsEnabledMessageCompanion;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToolbarExtKt.ColorUtils(this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, view);
        int i4 = ColorUtilsCompanion + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
