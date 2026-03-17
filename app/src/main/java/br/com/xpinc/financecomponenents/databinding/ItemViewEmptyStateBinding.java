package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemViewEmptyStateBinding extends ViewDataBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final SomaTextView ColorUtils;
    public final AppCompatImageView FlutterError;

    protected ItemViewEmptyStateBinding(Object obj, View view, AppCompatImageView appCompatImageView, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.FlutterError = appCompatImageView;
        this.ColorUtils = somaTextView;
    }

    public static ItemViewEmptyStateBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ItemViewEmptyStateBinding itemViewEmptyStateBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return itemViewEmptyStateBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static ItemViewEmptyStateBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        ItemViewEmptyStateBinding itemViewEmptyStateBinding = (ItemViewEmptyStateBinding) (i2 % 2 != 0 ? ViewDataBinding.inflateInternal(layoutInflater, R.layout.IPostMessageServiceDefault, viewGroup, true, obj) : ViewDataBinding.inflateInternal(layoutInflater, R.layout.IPostMessageServiceDefault, viewGroup, false, obj));
        int i3 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 47 / 0;
        }
        return itemViewEmptyStateBinding;
    }
}
