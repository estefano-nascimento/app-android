package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import com.xpinc.soma.cells.SomaCellItemView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BankContactDeletableItemViewBinding extends ViewDataBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final SomaCellItemView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;

    protected BankContactDeletableItemViewBinding(Object obj, View view, AppCompatImageView appCompatImageView, SomaCellItemView somaCellItemView) {
        super(obj, view, 0);
        this.FlutterError = appCompatImageView;
        this.ColorUtilsCompanion = somaCellItemView;
    }

    public static BankContactDeletableItemViewBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        BankContactDeletableItemViewBinding bankContactDeletableItemViewBindingIsEnabledMessageCompanion = i2 % 2 != 0 ? IsEnabledMessageCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent()) : IsEnabledMessageCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i3 = ColorUtils + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return bankContactDeletableItemViewBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static BankContactDeletableItemViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BankContactDeletableItemViewBinding bankContactDeletableItemViewBinding = (BankContactDeletableItemViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessageCompanion, viewGroup, false, obj);
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bankContactDeletableItemViewBinding;
        }
        throw null;
    }
}
