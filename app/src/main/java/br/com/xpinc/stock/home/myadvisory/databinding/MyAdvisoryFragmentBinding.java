package br.com.xpinc.stock.home.myadvisory.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.myadvisory.R;
import com.xpinc.soma.cards.SomaCardText;

/* JADX INFO: loaded from: classes3.dex */
public final class MyAdvisoryFragmentBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FrameLayout FlutterError;
    public final SomaCardText IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FrameLayout frameLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return frameLayoutColorUtils;
        }
        throw null;
    }

    private MyAdvisoryFragmentBinding(FrameLayout frameLayout, SomaCardText somaCardText) {
        this.FlutterError = frameLayout;
        this.IsEnabledMessage = somaCardText;
    }

    public static MyAdvisoryFragmentBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(layoutInflater);
            throw null;
        }
        MyAdvisoryFragmentBinding myAdvisoryFragmentBindingFlutterError = FlutterError(layoutInflater);
        int i3 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return myAdvisoryFragmentBindingFlutterError;
        }
        throw null;
    }

    private static MyAdvisoryFragmentBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MyAdvisoryFragmentBinding myAdvisoryFragmentBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ColorUtils, (ViewGroup) null, false));
        int i4 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return myAdvisoryFragmentBindingColorUtilsCompanion;
    }

    private static MyAdvisoryFragmentBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtils;
        SomaCardText somaCardText = (SomaCardText) ViewBindings.findChildViewById(view, i4);
        if (somaCardText != null) {
            MyAdvisoryFragmentBinding myAdvisoryFragmentBinding = new MyAdvisoryFragmentBinding((FrameLayout) view, somaCardText);
            int i5 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return myAdvisoryFragmentBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final FrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FrameLayout frameLayout = this.FlutterError;
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return frameLayout;
    }
}
