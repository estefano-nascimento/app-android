package br.com.xpinc.stock.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.dynamic.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewImageRiskBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ImageView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 71;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 69 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private ViewImageRiskBinding(ConstraintLayout constraintLayout, ImageView imageView, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.FlutterError = somaTextView;
    }

    public static ViewImageRiskBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ViewImageRiskBinding viewImageRiskBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout._BOUNDARY, viewGroup, false));
        int i4 = ColorUtils + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewImageRiskBindingColorUtilsCompanion;
    }

    private static ViewImageRiskBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.IsEnabledMessage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
            if (imageView != null) {
                int i4 = ColorUtils + 79;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                i3 = R.id.Messages_gKt;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    return new ViewImageRiskBinding((ConstraintLayout) view, imageView, somaTextView);
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return constraintLayout;
    }
}
