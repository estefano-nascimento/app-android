package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.acquisition.components.R;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionDividerLayoutBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final FrameLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionDividerLayoutBinding(FrameLayout frameLayout) {
        this.ColorUtilsCompanion = frameLayout;
    }

    public static AcquisitionDividerLayoutBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false) : layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        AcquisitionDividerLayoutBinding acquisitionDividerLayoutBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i3 = IsEnabledMessageCompanion + 107;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return acquisitionDividerLayoutBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static AcquisitionDividerLayoutBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        AcquisitionDividerLayoutBinding acquisitionDividerLayoutBinding = new AcquisitionDividerLayoutBinding((FrameLayout) view);
        int i3 = IsEnabledMessageCompanion + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionDividerLayoutBinding;
    }

    public final FrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        FrameLayout frameLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return frameLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
