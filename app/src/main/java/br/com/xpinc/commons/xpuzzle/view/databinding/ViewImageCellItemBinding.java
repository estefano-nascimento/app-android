package br.com.xpinc.commons.xpuzzle.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.commons.xpuzzle.view.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class ViewImageCellItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final AppCompatImageView ColorUtils;
    public final SomaTextView FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private ViewImageCellItemBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, AppCompatImageView appCompatImageView, SomaTextView somaTextView2) {
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = appCompatImageView;
        this.FlutterError = somaTextView2;
    }

    public static ViewImageCellItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        WakelockPlusApiCompanion = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup, true) : layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewImageCellItemBinding viewImageCellItemBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i3 = ColorUtilsCompanion + 67;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return viewImageCellItemBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewImageCellItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessageCompanion;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            i4 = R.id.ColorUtils;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i4);
            if (appCompatImageView != null) {
                i4 = R.id.CoroutineDebuggingKt;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView2 != null) {
                    ViewImageCellItemBinding viewImageCellItemBinding = new ViewImageCellItemBinding((ConstraintLayout) view, somaTextView, appCompatImageView, somaTextView2);
                    int i5 = ColorUtilsCompanion + 113;
                    WakelockPlusApiCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return viewImageCellItemBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return constraintLayout;
    }
}
