package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityRetryBinding extends ViewDataBinding {
    public final SomaButton ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaToolbar IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ActivityRetryBinding(Object obj, View view, ImageView imageView, SomaButton somaButton, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.FlutterError = imageView;
        this.ColorUtils = somaButton;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
        this.IsEnabledMessage = somaToolbar;
    }
}
