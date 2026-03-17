package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SomaServiceShortcutBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    public final AppCompatImageView ColorUtils;
    public final CardView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView WakelockPlusApi;

    protected SomaServiceShortcutBinding(Object obj, View view, CardView cardView, ConstraintLayout constraintLayout, SomaTextView somaTextView, AppCompatImageView appCompatImageView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = cardView;
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = appCompatImageView;
        this.IsEnabledMessage = somaTextView2;
        this.WakelockPlusApi = somaTextView3;
    }

    public static SomaServiceShortcutBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaServiceShortcutBinding somaServiceShortcutBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = Messages_gKt + 107;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return somaServiceShortcutBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Deprecated
    private static SomaServiceShortcutBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaServiceShortcutBinding somaServiceShortcutBinding = (SomaServiceShortcutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IPostMessageServiceStubProxy, viewGroup, true, obj);
        int i4 = Messages_gKt + 11;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaServiceShortcutBinding;
    }
}
