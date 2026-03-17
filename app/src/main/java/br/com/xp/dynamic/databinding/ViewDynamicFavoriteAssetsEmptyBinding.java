package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicFavoriteAssetsEmptyBinding extends ViewDataBinding {
    public final SomaButton ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ViewDynamicFavoriteAssetsEmptyBinding(Object obj, View view, SomaButton somaButton, SomaTextView somaTextView, ImageView imageView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.ColorUtils = somaButton;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = somaTextView2;
    }
}
