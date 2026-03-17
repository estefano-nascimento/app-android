package br.com.xpinc.financecomponenents.retry;

import android.view.View;
import br.com.xpinc.financecomponenents.retry.RetryErrorView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RetryErrorView$Companion$$ExternalSyntheticLambda0 implements View.OnClickListener {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function0 ColorUtils;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RetryErrorView.Companion.ColorUtils(this.ColorUtils, view);
        int i4 = FlutterError + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
