package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cells.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaXpBulletBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private final ConstraintLayout ColorUtils;
    public final LinkText ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            constraintLayoutColorUtils = ColorUtils();
            int i3 = 42 / 0;
        } else {
            constraintLayoutColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessageCompanion + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ViewSomaXpBulletBinding(ConstraintLayout constraintLayout, ImageView imageView, LinkText linkText, SomaTextView somaTextView) {
        this.ColorUtils = constraintLayout;
        this.FlutterError = imageView;
        this.ColorUtilsCompanion = linkText;
        this.IsEnabledMessage = somaTextView;
    }

    public static ViewSomaXpBulletBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewSomaXpBulletBinding viewSomaXpBulletBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.FlutterError, viewGroup, false));
        int i4 = IsEnabledMessageCompanion + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return viewSomaXpBulletBindingColorUtils;
        }
        throw null;
    }

    private static ViewSomaXpBulletBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i3 = R.id.IsEnabledMessage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
        if (imageView != null) {
            i3 = R.id.Messages_gKt;
            LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i3);
            if (linkText != null) {
                int i4 = IsEnabledMessageCompanion + 61;
                ToggleMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                i3 = R.id.WakelockPlusApiCompanioncodec2;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    ViewSomaXpBulletBinding viewSomaXpBulletBinding = new ViewSomaXpBulletBinding((ConstraintLayout) view, imageView, linkText, somaTextView);
                    int i5 = IsEnabledMessageCompanion + 29;
                    ToggleMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        return viewSomaXpBulletBinding;
                    }
                    obj.hashCode();
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final ConstraintLayout ColorUtils() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.ColorUtils;
            int i4 = 96 / 0;
        } else {
            constraintLayout = this.ColorUtils;
        }
        int i5 = i2 + 21;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
