package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCardAlertSmNormalBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    public final LinkText ColorUtils;
    private final LinearLayoutCompat ColorUtilsCompanion;
    public final LinearLayoutCompat FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private ViewSomaXpCardAlertSmNormalBinding(LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView, LinkText linkText, LinearLayoutCompat linearLayoutCompat2, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = linearLayoutCompat;
        this.IsEnabledMessage = appCompatImageView;
        this.ColorUtils = linkText;
        this.FlutterError = linearLayoutCompat2;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static ViewSomaXpCardAlertSmNormalBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        Messages_gKt = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout._CREATION, viewGroup, true) : layoutInflater.inflate(R.layout._CREATION, viewGroup, false);
        viewGroup.addView(viewInflate);
        return IsEnabledMessageCompanion(viewInflate);
    }

    private static ViewSomaXpCardAlertSmNormalBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.WakelockPlusApi;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
            if (appCompatImageView != null) {
                i3 = R.id.ICustomTabsService;
                LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i3);
                if (linkText != null) {
                    int i4 = Messages_gKt + 3;
                    ToggleMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
                        i3 = R.id.ITrustedWebActivityCallbackDefault;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                        if (somaTextView != null) {
                            return new ViewSomaXpCardAlertSmNormalBinding(linearLayoutCompat, appCompatImageView, linkText, linearLayoutCompat, somaTextView);
                        }
                    } else {
                        throw null;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    private LinearLayoutCompat FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }
}
