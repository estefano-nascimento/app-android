package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.toolbar.SomaProgressBar;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyActivityBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final SomaProgressBar ColorUtilsCompanion;
    public final SomaToolbar IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i4 = ColorUtils + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SurveyActivityBinding(LinearLayout linearLayout, SomaToolbar somaToolbar, SomaProgressBar somaProgressBar) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.IsEnabledMessage = somaToolbar;
        this.ColorUtilsCompanion = somaProgressBar;
    }

    public static SurveyActivityBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SurveyActivityBinding surveyActivityBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = ColorUtils + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
        return surveyActivityBindingColorUtils;
    }

    private static SurveyActivityBinding ColorUtils(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 103;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            i = R.layout.ToggleMessageCompanion;
            z = true;
        } else {
            i = R.layout.ToggleMessageCompanion;
            z = false;
        }
        SurveyActivityBinding surveyActivityBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = FlutterError + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return surveyActivityBindingColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static SurveyActivityBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.INotificationSideChannelStubProxy;
            SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i3);
            if (somaToolbar != null) {
                i3 = R.id.RemoteActionCompatParcelizer;
                SomaProgressBar somaProgressBar = (SomaProgressBar) ViewBindings.findChildViewById(view, i3);
                if (somaProgressBar != null) {
                    SurveyActivityBinding surveyActivityBinding = new SurveyActivityBinding((LinearLayout) view, somaToolbar, somaProgressBar);
                    int i4 = FlutterError + 69;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return surveyActivityBinding;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return linearLayout;
    }
}
