package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.comingsoon.ComingSoonViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityComingSoonBinding extends ViewDataBinding {
    public final SomaButton ColorUtils;
    public final SomaTextView ColorUtilsCompanion;

    @Bindable
    protected ComingSoonViewModel FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaToolbar Messages_gKt;

    public abstract void ColorUtils(ComingSoonViewModel comingSoonViewModel);

    protected ActivityComingSoonBinding(Object obj, View view, ImageView imageView, SomaButton somaButton, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar) {
        super(obj, view, 1);
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtils = somaButton;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.Messages_gKt = somaToolbar;
    }
}
