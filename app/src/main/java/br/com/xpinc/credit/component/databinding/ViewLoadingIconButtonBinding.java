package br.com.xpinc.credit.component.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.buttons.SomaIconButton;
import com.xpinc.soma.progress.SomaProgressView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewLoadingIconButtonBinding extends ViewDataBinding {
    public final SomaIconButton ColorUtilsCompanion;
    public final SomaProgressView IsEnabledMessage;

    protected ViewLoadingIconButtonBinding(Object obj, View view, SomaIconButton somaIconButton, SomaProgressView somaProgressView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaIconButton;
        this.IsEnabledMessage = somaProgressView;
    }
}
