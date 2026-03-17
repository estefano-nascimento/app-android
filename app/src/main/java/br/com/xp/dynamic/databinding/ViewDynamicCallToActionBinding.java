package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import com.xpinc.soma.cards.SomaCardButtonShortcut;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicCallToActionBinding extends ViewDataBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final SomaCardButtonShortcut FlutterError;

    protected ViewDynamicCallToActionBinding(Object obj, View view, SomaCardButtonShortcut somaCardButtonShortcut) {
        super(obj, view, 0);
        this.FlutterError = somaCardButtonShortcut;
    }

    public static ViewDynamicCallToActionBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(layoutInflater, DataBindingUtil.getDefaultComponent());
            obj.hashCode();
            throw null;
        }
        ViewDynamicCallToActionBinding viewDynamicCallToActionBindingColorUtils = ColorUtils(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i3 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return viewDynamicCallToActionBindingColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static ViewDynamicCallToActionBinding ColorUtils(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ViewDynamicCallToActionBinding viewDynamicCallToActionBinding = (ViewDynamicCallToActionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, null, false, obj);
        int i4 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicCallToActionBinding;
        }
        obj2.hashCode();
        throw null;
    }
}
