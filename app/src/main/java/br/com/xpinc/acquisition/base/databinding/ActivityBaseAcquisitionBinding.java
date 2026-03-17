package br.com.xpinc.acquisition.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.base.R;
import br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView;
import com.xpinc.soma.toolbar.SomaProgressBar;

/* JADX INFO: loaded from: classes7.dex */
public final class ActivityBaseAcquisitionBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    public final FragmentContainerView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final ExpandableToolbarView IsEnabledMessage;
    public final SomaProgressBar IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ActivityBaseAcquisitionBinding(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView, ExpandableToolbarView expandableToolbarView, SomaProgressBar somaProgressBar) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = fragmentContainerView;
        this.IsEnabledMessage = expandableToolbarView;
        this.IsEnabledMessageCompanion = somaProgressBar;
    }

    public static ActivityBaseAcquisitionBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ActivityBaseAcquisitionBinding activityBaseAcquisitionBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = ColorUtils + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return activityBaseAcquisitionBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ActivityBaseAcquisitionBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ActivityBaseAcquisitionBinding activityBaseAcquisitionBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ColorUtils, (ViewGroup) null, false));
        int i4 = ColorUtils + 39;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return activityBaseAcquisitionBindingColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static ActivityBaseAcquisitionBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessageCompanion;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(view, i2);
        if (fragmentContainerView != null) {
            int i3 = ColorUtils + 109;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ToggleMessage;
            ExpandableToolbarView expandableToolbarView = (ExpandableToolbarView) ViewBindings.findChildViewById(view, i2);
            if (expandableToolbarView != null) {
                int i5 = Messages_gKt + 47;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
                i2 = R.id.WakelockPlusApiCodec;
                SomaProgressBar somaProgressBar = (SomaProgressBar) ViewBindings.findChildViewById(view, i2);
                if (somaProgressBar != null) {
                    return new ActivityBaseAcquisitionBinding((ConstraintLayout) view, fragmentContainerView, expandableToolbarView, somaProgressBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
