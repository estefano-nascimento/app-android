package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemFeedbackViewBinding extends ViewDataBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ItemFeedbackViewBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static ItemFeedbackViewBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ItemFeedbackViewBinding itemFeedbackViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = IsEnabledMessage + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return itemFeedbackViewBindingColorUtilsCompanion;
    }

    @Deprecated
    private static ItemFeedbackViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, Object obj) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ICustomTabsServiceDefault;
            z = true;
        } else {
            i = R.layout.ICustomTabsServiceDefault;
            z = false;
        }
        ItemFeedbackViewBinding itemFeedbackViewBinding = (ItemFeedbackViewBinding) ViewDataBinding.inflateInternal(layoutInflater, i, null, z, obj);
        int i4 = ColorUtils + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return itemFeedbackViewBinding;
    }
}
