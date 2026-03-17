package br.com.xpinc.stock.home.footerlinks.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.footerlinks.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FooterLinksLoadingBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout ColorUtils;
    public final LinearLayout FlutterError;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutColorUtils;
        }
        throw null;
    }

    private FooterLinksLoadingBinding(LinearLayout linearLayout, LinearLayout linearLayout2, View view) {
        this.ColorUtils = linearLayout;
        this.FlutterError = linearLayout2;
        this.IsEnabledMessageCompanion = view;
    }

    public static FooterLinksLoadingBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = (LinearLayout) view;
        int i4 = R.id.ToggleMessage;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            FooterLinksLoadingBinding footerLinksLoadingBinding = new FooterLinksLoadingBinding(linearLayout, linearLayout, viewFindChildViewById);
            int i5 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return footerLinksLoadingBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
