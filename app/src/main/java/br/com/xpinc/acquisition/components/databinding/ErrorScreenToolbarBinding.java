package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class ErrorScreenToolbarBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    public final SomaTextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final ImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = Messages_gKt + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ErrorScreenToolbarBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = imageView;
        this.IsEnabledMessageCompanion = imageView2;
        this.ColorUtils = somaTextView;
    }

    public static ErrorScreenToolbarBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCodec, viewGroup, false);
        viewGroup.addView(viewInflate);
        ErrorScreenToolbarBinding errorScreenToolbarBindingColorUtils = ColorUtils(viewInflate);
        int i4 = Messages_gKt + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return errorScreenToolbarBindingColorUtils;
    }

    private static ErrorScreenToolbarBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.FlutterError;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
            if (imageView != null) {
                i3 = R.id.WakelockPlusApiCompanioncodec2;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i3);
                if (imageView2 != null) {
                    int i4 = IsEnabledMessage + 45;
                    Messages_gKt = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id._BOUNDARY;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                    if (somaTextView != null) {
                        ErrorScreenToolbarBinding errorScreenToolbarBinding = new ErrorScreenToolbarBinding((ConstraintLayout) view, imageView, imageView2, somaTextView);
                        int i6 = Messages_gKt + 93;
                        IsEnabledMessage = i6 % 128;
                        if (i6 % 2 == 0) {
                            return errorScreenToolbarBinding;
                        }
                        throw null;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 43;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
