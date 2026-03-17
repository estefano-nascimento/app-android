package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewActionCellBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;
    public final AppCompatImageView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = WakelockPlusApi + 83;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ViewActionCellBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = appCompatImageView;
        this.IsEnabledMessageCompanion = appCompatImageView2;
        this.IsEnabledMessage = somaTextView;
    }

    public static ViewActionCellBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
        if (appCompatImageView != null) {
            i2 = R.id.ArtificialStackFrames;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
            if (appCompatImageView2 != null) {
                int i3 = ColorUtils + 35;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.IPostMessageServiceStubProxy;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    ViewActionCellBinding viewActionCellBinding = new ViewActionCellBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, somaTextView);
                    int i5 = WakelockPlusApi + 81;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        return viewActionCellBinding;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return constraintLayout;
    }
}
