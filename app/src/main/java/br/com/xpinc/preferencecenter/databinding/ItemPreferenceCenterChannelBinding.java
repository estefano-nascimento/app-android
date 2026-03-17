package br.com.xpinc.preferencecenter.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemPreferenceCenterChannelBinding extends ViewDataBinding {
    public final SomaCheckBox ColorUtils;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ItemPreferenceCenterChannelBinding(Object obj, View view, SomaCheckBox somaCheckBox, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.ColorUtils = somaCheckBox;
        this.IsEnabledMessageCompanion = somaTextView;
    }
}
