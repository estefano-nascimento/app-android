package br.com.xpinc.preferencecenter.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemPreferenceCenterBellBinding extends ViewDataBinding {
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaCheckBox IsEnabledMessageCompanion;

    protected ItemPreferenceCenterBellBinding(Object obj, View view, SomaCheckBox somaCheckBox, SomaTextView somaTextView, ImageView imageView, ConstraintLayout constraintLayout, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaCheckBox;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = imageView;
        this.FlutterError = constraintLayout;
        this.ColorUtils = somaTextView2;
    }
}
