package br.com.xpinc.mobile.commons.rasp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.commons.rasp.R;
import br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockViewModel;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityRaspBlockBinding extends ViewDataBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final LinkText IsEnabledMessageCompanion;

    @Bindable
    protected RaspBlockViewModel ToggleMessage;
    public final ImageView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    public abstract void FlutterError(RaspBlockViewModel raspBlockViewModel);

    protected ActivityRaspBlockBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2, LinkText linkText, SomaTextView somaTextView3, SomaTextView somaTextView4, View view2, ImageView imageView, SomaTextView somaTextView5) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
        this.IsEnabledMessageCompanion = linkText;
        this.FlutterError = somaTextView3;
        this.ColorUtils = somaTextView4;
        this.WakelockPlusApiCompanion = view2;
        this.ToggleMessageCompanion = imageView;
        this.WakelockPlusApi = somaTextView5;
    }

    public static ActivityRaspBlockBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ActivityRaspBlockBinding activityRaspBlockBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanioncodec2 + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return activityRaspBlockBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static ActivityRaspBlockBinding IsEnabledMessage(LayoutInflater layoutInflater, Object obj) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 115;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ColorUtilsCompanion;
            z = true;
        } else {
            i = R.layout.ColorUtilsCompanion;
            z = false;
        }
        return (ActivityRaspBlockBinding) ViewDataBinding.inflateInternal(layoutInflater, i, null, z, obj);
    }
}
