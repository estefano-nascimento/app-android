package br.com.xpinc.finance.financecomponents.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.finance.financecomponents.components.R;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceBetweenAccountsCardViewSkeletonBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final View ColorUtils;
    public final SomaBadgeNotification ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final View ToggleMessageCompanion;
    private final LinearLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FinanceBetweenAccountsCardViewSkeletonBinding(LinearLayout linearLayout, View view, SomaBadgeNotification somaBadgeNotification, View view2, View view3, SomaTextView somaTextView, View view4) {
        this.WakelockPlusApiCompanion = linearLayout;
        this.IsEnabledMessage = view;
        this.ColorUtilsCompanion = somaBadgeNotification;
        this.ColorUtils = view2;
        this.FlutterError = view3;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ToggleMessageCompanion = view4;
    }

    public static FinanceBetweenAccountsCardViewSkeletonBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.ColorUtils, viewGroup, true) : layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        FinanceBetweenAccountsCardViewSkeletonBinding financeBetweenAccountsCardViewSkeletonBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i3 = WakelockPlusApi + 101;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return financeBetweenAccountsCardViewSkeletonBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static FinanceBetweenAccountsCardViewSkeletonBinding IsEnabledMessageCompanion(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ViewBindings.findChildViewById(view, R.id.IsEnabledMessage);
            obj.hashCode();
            throw null;
        }
        int i3 = R.id.IsEnabledMessage;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i3);
        if (viewFindChildViewById2 != null) {
            i3 = R.id.FlutterError;
            SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) ViewBindings.findChildViewById(view, i3);
            if (somaBadgeNotification != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id.ColorUtils))) != null) {
                int i4 = WakelockPlusApi + 75;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                i3 = R.id.Messages_gKt;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i3);
                if (viewFindChildViewById3 != null) {
                    int i6 = ToggleMessage + 65;
                    WakelockPlusApi = i6 % 128;
                    if (i6 % 2 == 0) {
                        obj.hashCode();
                        throw null;
                    }
                    i3 = R.id.ToggleMessage;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                    if (somaTextView != null) {
                        int i7 = ToggleMessage + 41;
                        WakelockPlusApi = i7 % 128;
                        if (i7 % 2 == 0) {
                            ViewBindings.findChildViewById(view, R.id.WakelockPlusApiCompanion);
                            throw null;
                        }
                        i3 = R.id.WakelockPlusApiCompanion;
                        View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i3);
                        if (viewFindChildViewById4 != null) {
                            return new FinanceBetweenAccountsCardViewSkeletonBinding((LinearLayout) view, viewFindChildViewById2, somaBadgeNotification, viewFindChildViewById, viewFindChildViewById3, somaTextView, viewFindChildViewById4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.WakelockPlusApiCompanion;
        int i5 = i3 + 57;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
