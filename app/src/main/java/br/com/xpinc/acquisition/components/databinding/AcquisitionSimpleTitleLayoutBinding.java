package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionSimpleTitleLayoutBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    public final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final AppCompatImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private AcquisitionSimpleTitleLayoutBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView, ConstraintLayout constraintLayout2) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = constraintLayout2;
    }

    public static AcquisitionSimpleTitleLayoutBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        AcquisitionSimpleTitleLayoutBinding acquisitionSimpleTitleLayoutBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = IsEnabledMessage + 123;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionSimpleTitleLayoutBindingIsEnabledMessage;
        }
        throw null;
    }

    private static AcquisitionSimpleTitleLayoutBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCompanioncodec2;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i4);
        if (appCompatImageView != null) {
            int i5 = ToggleMessage + 103;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.ICustomTabsCallback;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                i4 = R.id.ICustomTabsCallbackDefault;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i4);
                if (constraintLayout != null) {
                    return new AcquisitionSimpleTitleLayoutBinding((ConstraintLayout) view, appCompatImageView, somaTextView, constraintLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.FlutterError;
        int i4 = i2 + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        obj.hashCode();
        throw null;
    }
}
