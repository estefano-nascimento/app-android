package com.xpinc.soma.donutchart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.donutchart.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaDonutCellErrorViewBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;

    private SomaDonutCellErrorViewBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaTextView somaTextView, ImageView imageView) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = constraintLayout2;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = imageView;
    }

    public static SomaDonutCellErrorViewBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i = R.id.IsEnabledMessageCompanion;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
        if (somaTextView != null) {
            i = R.id.WakelockPlusApiCompanioncodec2;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (imageView != null) {
                return new SomaDonutCellErrorViewBinding(constraintLayout, constraintLayout, somaTextView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessage;
    }
}
