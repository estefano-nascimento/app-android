package br.com.xpinc.preferencecenter.core.bindingadapters;

import androidx.databinding.BindingAdapter;
import com.xpinc.soma.buttons.SomaLoadingButton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/preferencecenter/core/bindingadapters/PreferenceCenterBindingAdapter;", "", "<init>", "()V", "Lcom/xpinc/soma/buttons/SomaLoadingButton;", "p0", "", "p1", "", "ColorUtils", "(Lcom/xpinc/soma/buttons/SomaLoadingButton;Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterBindingAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    public static final PreferenceCenterBindingAdapter INSTANCE = new PreferenceCenterBindingAdapter();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    private PreferenceCenterBindingAdapter() {
    }

    @BindingAdapter({"isButtonLoading"})
    @JvmStatic
    public static final void ColorUtils(SomaLoadingButton p0, boolean p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setLoading(p1);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setLoading(p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    static {
        int i = ColorUtilsCompanion + 77;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
