package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesTabLandingPageItemBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    public final LinkText IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i4 = Messages_gKt + 7;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return linearLayoutFlutterError;
    }

    private NewServicesTabLandingPageItemBinding(LinearLayout linearLayout, SomaTextView somaTextView, LinkText linkText, RecyclerView recyclerView, SomaTextView somaTextView2) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = linkText;
        this.FlutterError = recyclerView;
        this.ColorUtils = somaTextView2;
    }

    public static NewServicesTabLandingPageItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabLandingPageItemBinding newServicesTabLandingPageItemBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false));
        int i4 = ToggleMessageCompanion + 61;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return newServicesTabLandingPageItemBindingIsEnabledMessage;
        }
        throw null;
    }

    private static NewServicesTabLandingPageItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApiCodec;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
        if (somaTextView != null) {
            i2 = R.id.ICustomTabsCallbackStubProxy;
            LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i2);
            if (linkText != null) {
                int i3 = Messages_gKt + 79;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.IEngagementSignalsCallbackStubProxy;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                if (recyclerView != null) {
                    int i5 = ToggleMessageCompanion + 115;
                    Messages_gKt = i5 % 128;
                    int i6 = i5 % 2;
                    i2 = R.id.INotificationSideChannel;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView2 != null) {
                        NewServicesTabLandingPageItemBinding newServicesTabLandingPageItemBinding = new NewServicesTabLandingPageItemBinding((LinearLayout) view, somaTextView, linkText, recyclerView, somaTextView2);
                        int i7 = Messages_gKt + 31;
                        ToggleMessageCompanion = i7 % 128;
                        int i8 = i7 % 2;
                        return newServicesTabLandingPageItemBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
