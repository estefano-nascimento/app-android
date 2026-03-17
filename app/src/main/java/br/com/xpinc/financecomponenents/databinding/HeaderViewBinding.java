package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class HeaderViewBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final LinearLayout ColorUtils;
    public final SomaTextView IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        LinearLayout linearLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 6 / 0;
        } else {
            linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private HeaderViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtils = linearLayout2;
        this.IsEnabledMessage = somaTextView;
    }

    public static HeaderViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsCallback_Parcel, viewGroup, false);
        viewGroup.addView(viewInflate);
        HeaderViewBinding headerViewBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return headerViewBindingIsEnabledMessage;
    }

    private static HeaderViewBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i3 = R.id.IMediaControllerCallback;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
            if (somaTextView != null) {
                HeaderViewBinding headerViewBinding = new HeaderViewBinding(linearLayout, linearLayout, somaTextView);
                int i4 = FlutterError + 27;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return headerViewBinding;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
