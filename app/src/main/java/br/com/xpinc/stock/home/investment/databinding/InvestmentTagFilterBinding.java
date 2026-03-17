package br.com.xpinc.stock.home.investment.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.investment.R;
import com.xpinc.soma.tagfilter.SomaTagFilterV2;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentTagFilterBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayoutCompat ColorUtilsCompanion;
    public final SomaTagFilterV2 IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        LinearLayoutCompat linearLayoutCompatIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutCompatIsEnabledMessage;
    }

    private InvestmentTagFilterBinding(LinearLayoutCompat linearLayoutCompat, SomaTagFilterV2 somaTagFilterV2) {
        this.ColorUtilsCompanion = linearLayoutCompat;
        this.IsEnabledMessageCompanion = somaTagFilterV2;
    }

    public static InvestmentTagFilterBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(layoutInflater);
        }
        ColorUtilsCompanion(layoutInflater);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static InvestmentTagFilterBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        InvestmentTagFilterBinding investmentTagFilterBindingFlutterError = FlutterError(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.IsEnabledMessage : R.layout.IsEnabledMessage, (ViewGroup) null, false));
        int i3 = ColorUtils + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return investmentTagFilterBindingFlutterError;
    }

    private static InvestmentTagFilterBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = R.id.CoroutineDebuggingKt;
            SomaTagFilterV2 somaTagFilterV2 = (SomaTagFilterV2) ViewBindings.findChildViewById(view, i3);
            if (somaTagFilterV2 != null) {
                InvestmentTagFilterBinding investmentTagFilterBinding = new InvestmentTagFilterBinding((LinearLayoutCompat) view, somaTagFilterV2);
                int i4 = IsEnabledMessage + 99;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return investmentTagFilterBinding;
                }
                obj.hashCode();
                throw null;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final LinearLayoutCompat IsEnabledMessage() {
        LinearLayoutCompat linearLayoutCompat;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            linearLayoutCompat = this.ColorUtilsCompanion;
            int i4 = 37 / 0;
        } else {
            linearLayoutCompat = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return linearLayoutCompat;
    }
}
