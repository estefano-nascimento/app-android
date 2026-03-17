package br.com.xpinc.stock.home.automatedwallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.automatedwallet.R;
import com.xpinc.soma.cards.SomaCardService;

/* JADX INFO: loaded from: classes3.dex */
public final class AutomatedWalletItemBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final SomaCardService FlutterError;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private AutomatedWalletItemBinding(ConstraintLayout constraintLayout, SomaCardService somaCardService) {
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = somaCardService;
    }

    public static AutomatedWalletItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletItemBinding automatedWalletItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false));
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return automatedWalletItemBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AutomatedWalletItemBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessage;
        SomaCardService somaCardService = (SomaCardService) ViewBindings.findChildViewById(view, i4);
        if (somaCardService != null) {
            AutomatedWalletItemBinding automatedWalletItemBinding = new AutomatedWalletItemBinding((ConstraintLayout) view, somaCardService);
            int i5 = ColorUtils + 91;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return automatedWalletItemBinding;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            constraintLayout = this.IsEnabledMessage;
            int i4 = 59 / 0;
        } else {
            constraintLayout = this.IsEnabledMessage;
        }
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
