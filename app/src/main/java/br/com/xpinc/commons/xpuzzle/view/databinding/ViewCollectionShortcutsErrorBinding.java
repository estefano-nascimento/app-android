package br.com.xpinc.commons.xpuzzle.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.commons.xpuzzle.view.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class ViewCollectionShortcutsErrorBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ViewCollectionShortcutsErrorBinding(ConstraintLayout constraintLayout, ImageView imageView, SomaTextView somaTextView) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = somaTextView;
    }

    public static ViewCollectionShortcutsErrorBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewCollectionShortcutsErrorBinding viewCollectionShortcutsErrorBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return viewCollectionShortcutsErrorBindingColorUtilsCompanion;
    }

    private static ViewCollectionShortcutsErrorBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ColorUtilsCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ArtificialStackFrames;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                ViewCollectionShortcutsErrorBinding viewCollectionShortcutsErrorBinding = new ViewCollectionShortcutsErrorBinding((ConstraintLayout) view, imageView, somaTextView);
                int i5 = IsEnabledMessage + 75;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return viewCollectionShortcutsErrorBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
