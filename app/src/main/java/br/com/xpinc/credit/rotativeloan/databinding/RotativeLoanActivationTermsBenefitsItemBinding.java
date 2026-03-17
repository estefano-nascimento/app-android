package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationTermsBenefitsItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final AppCompatImageView ColorUtils;
    private final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private RotativeLoanActivationTermsBenefitsItemBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, AppCompatImageView appCompatImageView) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = appCompatImageView;
    }

    public static RotativeLoanActivationTermsBenefitsItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(layoutInflater);
        }
        IsEnabledMessageCompanion(layoutInflater);
        throw null;
    }

    private static RotativeLoanActivationTermsBenefitsItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, (ViewGroup) null, false));
    }

    private static RotativeLoanActivationTermsBenefitsItemBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtils;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            int i5 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                i4 = R.id.IPostMessageService_Parcel;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i4);
                if (appCompatImageView != null) {
                    return new RotativeLoanActivationTermsBenefitsItemBinding((ConstraintLayout) view, somaTextView, appCompatImageView);
                }
            } else {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }
}
