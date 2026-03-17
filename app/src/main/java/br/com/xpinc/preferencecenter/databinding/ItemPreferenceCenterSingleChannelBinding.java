package br.com.xpinc.preferencecenter.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemPreferenceCenterSingleChannelBinding extends ViewDataBinding {
    public final SomaTextView ColorUtils;
    public final SomaCheckBox FlutterError;
    public final SomaTextView IsEnabledMessage;

    protected ItemPreferenceCenterSingleChannelBinding(Object obj, View view, SomaCheckBox somaCheckBox, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.FlutterError = somaCheckBox;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }
}
