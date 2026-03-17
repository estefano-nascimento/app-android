package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaXpLabelValueBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final SomaTextView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private ViewSomaXpLabelValueBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static ViewSomaXpLabelValueBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.IPostMessageServiceStub;
            z = true;
        } else {
            i = R.layout.IPostMessageServiceStub;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        ViewSomaXpLabelValueBinding viewSomaXpLabelValueBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = IsEnabledMessage + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return viewSomaXpLabelValueBindingIsEnabledMessage;
        }
        throw null;
    }

    private static ViewSomaXpLabelValueBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i3 = R.id.ITrustedWebActivityCallback_Parcel;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
        if (somaTextView != null) {
            int i4 = ColorUtils + 99;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            i3 = R.id.INotificationSideChannel;
            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
            if (somaTextView2 != null) {
                ViewSomaXpLabelValueBinding viewSomaXpLabelValueBinding = new ViewSomaXpLabelValueBinding((ConstraintLayout) view, somaTextView, somaTextView2);
                int i5 = IsEnabledMessage + 107;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return viewSomaXpLabelValueBinding;
                }
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    private ConstraintLayout FlutterError() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.FlutterError;
            int i4 = 23 / 0;
        } else {
            constraintLayout = this.FlutterError;
        }
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
