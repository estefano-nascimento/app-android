package br.com.xpinc.mobile.soma.error.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.error.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewSomaXpErrorBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ImageView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewSomaXpErrorBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2, View view) {
        this.Messages_gKt = constraintLayout;
        this.ColorUtilsCompanion = constraintLayout2;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = somaTextView;
        this.FlutterError = somaTextView2;
        this.IsEnabledMessageCompanion = view;
    }

    public static ViewSomaXpErrorBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpErrorBinding viewSomaXpErrorBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = WakelockPlusApiCompanion + 1;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpErrorBindingIsEnabledMessage;
    }

    private static ViewSomaXpErrorBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i4 = R.id.IsEnabledMessage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            int i5 = ToggleMessageCompanion + 83;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                i4 = R.id.FlutterError;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView != null) {
                    i4 = R.id.IsEnabledMessageCompanion;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                    if (somaTextView2 != null) {
                        int i6 = WakelockPlusApiCompanion + 69;
                        ToggleMessageCompanion = i6 % 128;
                        int i7 = i6 % 2;
                        i4 = R.id.ColorUtilsCompanion;
                        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
                        if (viewFindChildViewById != null) {
                            return new ViewSomaXpErrorBinding(constraintLayout, constraintLayout, imageView, somaTextView, somaTextView2, viewFindChildViewById);
                        }
                    }
                }
            } else {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.Messages_gKt;
        int i5 = i3 + 105;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
