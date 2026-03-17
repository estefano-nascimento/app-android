package br.com.xpinc.finance.financecomponents.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.finance.financecomponents.components.R;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceBetweenAccountsCardViewErrorBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final SomaTextView ColorUtils;
    private final ConstraintLayout FlutterError;
    public final SomaBadgeNotification IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private FinanceBetweenAccountsCardViewErrorBinding(ConstraintLayout constraintLayout, SomaBadgeNotification somaBadgeNotification, SomaTextView somaTextView) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = somaBadgeNotification;
        this.ColorUtils = somaTextView;
    }

    public static FinanceBetweenAccountsCardViewErrorBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, true) : layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        return ColorUtils(viewInflate);
    }

    private static FinanceBetweenAccountsCardViewErrorBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.FlutterError;
        SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) ViewBindings.findChildViewById(view, i4);
        if (somaBadgeNotification != null) {
            int i5 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i5 % 128;
            Object obj = null;
            if (i5 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            i4 = R.id.ToggleMessage;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                FinanceBetweenAccountsCardViewErrorBinding financeBetweenAccountsCardViewErrorBinding = new FinanceBetweenAccountsCardViewErrorBinding((ConstraintLayout) view, somaBadgeNotification, somaTextView);
                int i6 = ColorUtilsCompanion + 89;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    return financeBetweenAccountsCardViewErrorBinding;
                }
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return constraintLayout;
    }
}
