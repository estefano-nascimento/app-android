package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCardAlertSmErrorBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    public final ImageView ColorUtils;
    public final LinearLayoutCompat ColorUtilsCompanion;
    private final LinearLayoutCompat FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayoutCompat linearLayoutCompatColorUtils = ColorUtils();
        int i4 = ToggleMessage + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutCompatColorUtils;
    }

    private ViewSomaXpCardAlertSmErrorBinding(LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2, ImageView imageView, SomaTextView somaTextView) {
        this.FlutterError = linearLayoutCompat;
        this.ColorUtilsCompanion = linearLayoutCompat2;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = somaTextView;
    }

    public static ViewSomaXpCardAlertSmErrorBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsCallbackDefault, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpCardAlertSmErrorBinding viewSomaXpCardAlertSmErrorBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = IsEnabledMessageCompanion + 51;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpCardAlertSmErrorBindingIsEnabledMessage;
    }

    private static ViewSomaXpCardAlertSmErrorBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
        int i2 = R.id.Messages_gKt;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = IsEnabledMessageCompanion + 89;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            i2 = R.id.IEngagementSignalsCallbackStub;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                ViewSomaXpCardAlertSmErrorBinding viewSomaXpCardAlertSmErrorBinding = new ViewSomaXpCardAlertSmErrorBinding(linearLayoutCompat, linearLayoutCompat, imageView, somaTextView);
                int i4 = ToggleMessage + 55;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return viewSomaXpCardAlertSmErrorBinding;
                }
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private LinearLayoutCompat ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
