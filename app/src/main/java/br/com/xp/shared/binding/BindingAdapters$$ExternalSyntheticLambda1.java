package br.com.xp.shared.binding;

import android.view.ViewTreeObserver;
import android.widget.EditText;
import androidx.view.MutableLiveData;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class BindingAdapters$$ExternalSyntheticLambda1 implements ViewTreeObserver.OnGlobalLayoutListener {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ MutableLiveData ColorUtilsCompanion;
    public final /* synthetic */ EditText IsEnabledMessageCompanion;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BindingAdapters.$r8$lambda$aVbQ4kXUyrI7kK2BL7LtSrb7_9I(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        int i4 = ColorUtils + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
    }

    public /* synthetic */ BindingAdapters$$ExternalSyntheticLambda1(EditText editText, MutableLiveData mutableLiveData) {
        this.IsEnabledMessageCompanion = editText;
        this.ColorUtilsCompanion = mutableLiveData;
    }
}
