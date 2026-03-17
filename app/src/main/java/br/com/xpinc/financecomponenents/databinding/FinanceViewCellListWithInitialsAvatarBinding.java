package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceViewCellListWithInitialsAvatarBinding extends ViewDataBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final ImageView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    protected FinanceViewCellListWithInitialsAvatarBinding(Object obj, View view, View view2, ImageView imageView, ImageView imageView2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = view2;
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = imageView2;
        this.FlutterError = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static FinanceViewCellListWithInitialsAvatarBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FinanceViewCellListWithInitialsAvatarBinding financeViewCellListWithInitialsAvatarBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessageCompanion + 29;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return financeViewCellListWithInitialsAvatarBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static FinanceViewCellListWithInitialsAvatarBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FinanceViewCellListWithInitialsAvatarBinding financeViewCellListWithInitialsAvatarBinding = (FinanceViewCellListWithInitialsAvatarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ICustomTabsCallbackDefault, viewGroup, true, obj);
        int i4 = ToggleMessageCompanion + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return financeViewCellListWithInitialsAvatarBinding;
        }
        throw null;
    }
}
