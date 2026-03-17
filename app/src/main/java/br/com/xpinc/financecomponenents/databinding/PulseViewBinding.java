package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PulseViewBinding extends ViewDataBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final LottieAnimationView ColorUtilsCompanion;
    public final ImageView IsEnabledMessageCompanion;

    protected PulseViewBinding(Object obj, View view, ImageView imageView, LottieAnimationView lottieAnimationView) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtilsCompanion = lottieAnimationView;
    }

    public static PulseViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PulseViewBinding pulseViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = FlutterError + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return pulseViewBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static PulseViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i;
        boolean z2;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ITrustedWebActivityCallback;
            z2 = false;
        } else {
            i = R.layout.ITrustedWebActivityCallback;
            z2 = true;
        }
        PulseViewBinding pulseViewBinding = (PulseViewBinding) ViewDataBinding.inflateInternal(layoutInflater, i, viewGroup, z2, obj);
        int i4 = ColorUtils + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return pulseViewBinding;
        }
        throw null;
    }
}
