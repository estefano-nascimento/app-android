package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemViewErrorBinding extends ViewDataBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final SomaTextView IsEnabledMessage;

    protected ItemViewErrorBinding(Object obj, View view, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.FlutterError = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static ItemViewErrorBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        DataBindingComponent defaultComponent;
        int i = 2 % 2;
        boolean z = true;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            defaultComponent = DataBindingUtil.getDefaultComponent();
        } else {
            defaultComponent = DataBindingUtil.getDefaultComponent();
            z = false;
        }
        ItemViewErrorBinding itemViewErrorBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, z, defaultComponent);
        int i3 = ColorUtils + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return itemViewErrorBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static ItemViewErrorBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        ItemViewErrorBinding itemViewErrorBinding = (ItemViewErrorBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 != 0 ? R.layout.IPostMessageService : R.layout.IPostMessageService, viewGroup, false, obj);
        int i3 = ColorUtils + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return itemViewErrorBinding;
    }
}
