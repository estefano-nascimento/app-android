package br.com.xpinc.commons.shared.binding;

import android.view.ViewTreeObserver;
import android.widget.EditText;
import androidx.view.MutableLiveData;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BindingAdapters$$ExternalSyntheticLambda1 implements ViewTreeObserver.OnGlobalLayoutListener {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ EditText ColorUtilsCompanion;
    public final /* synthetic */ MutableLiveData IsEnabledMessage;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            BindingAdapters.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage);
            int i3 = 40 / 0;
        } else {
            BindingAdapters.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage);
        }
        int i4 = ColorUtils + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
