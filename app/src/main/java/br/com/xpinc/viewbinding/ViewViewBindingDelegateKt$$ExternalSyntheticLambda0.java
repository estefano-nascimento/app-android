package br.com.xpinc.viewbinding;

import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ViewViewBindingDelegateKt$$ExternalSyntheticLambda0 implements Function0 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ ViewGroup ColorUtils;
    public final /* synthetic */ Function3 FlutterError;
    public final /* synthetic */ boolean IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewBinding viewBindingColorUtilsCompanion = ViewViewBindingDelegateKt.ColorUtilsCompanion(this.FlutterError, this.ColorUtils, this.IsEnabledMessage);
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
