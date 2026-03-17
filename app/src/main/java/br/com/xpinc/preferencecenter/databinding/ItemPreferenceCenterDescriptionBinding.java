package br.com.xpinc.preferencecenter.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemPreferenceCenterDescriptionBinding extends ViewDataBinding {
    public final SomaTextView IsEnabledMessage;

    protected ItemPreferenceCenterDescriptionBinding(Object obj, View view, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaTextView;
    }
}
