package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class FinanceCardTextDefaultSwipeOptionBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final LinearLayout ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayoutColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FinanceCardTextDefaultSwipeOptionBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaTextView somaTextView) {
        this.ColorUtils = linearLayout;
        this.ColorUtilsCompanion = linearLayout2;
        this.FlutterError = somaTextView;
    }

    public static FinanceCardTextDefaultSwipeOptionBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = (LinearLayout) view;
        int i4 = R.id.IMediaControllerCallbackStub;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            FinanceCardTextDefaultSwipeOptionBinding financeCardTextDefaultSwipeOptionBinding = new FinanceCardTextDefaultSwipeOptionBinding(linearLayout, linearLayout, somaTextView);
            int i5 = IsEnabledMessageCompanion + 125;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 56 / 0;
            }
            return financeCardTextDefaultSwipeOptionBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.ColorUtils;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 48 / 0;
        }
        return linearLayout;
    }
}
