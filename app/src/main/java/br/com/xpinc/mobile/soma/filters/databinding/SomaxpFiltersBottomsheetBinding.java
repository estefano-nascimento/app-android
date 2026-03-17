package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.filters.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpFiltersBottomsheetBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    public final RecyclerView ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final ImageButton IsEnabledMessage;
    public final SomaLoadingButton IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessage;
    private final LinearLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        LinearLayout linearLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            linearLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 6 / 0;
        } else {
            linearLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = WakelockPlusApi + 43;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayoutIsEnabledMessage;
        }
        throw null;
    }

    private SomaxpFiltersBottomsheetBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaLoadingButton somaLoadingButton, TextView textView, ImageButton imageButton, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.ToggleMessageCompanion = linearLayout;
        this.FlutterError = linearLayout2;
        this.IsEnabledMessageCompanion = somaLoadingButton;
        this.ColorUtilsCompanion = textView;
        this.IsEnabledMessage = imageButton;
        this.ColorUtils = recyclerView;
        this.ToggleMessage = somaTextView;
    }

    public static SomaxpFiltersBottomsheetBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = WakelockPlusApi + 11;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return somaxpFiltersBottomsheetBindingIsEnabledMessageCompanion;
    }

    private static SomaxpFiltersBottomsheetBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ToggleMessageCompanion, (ViewGroup) null, false));
        int i4 = WakelockPlusApi + 35;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return somaxpFiltersBottomsheetBindingColorUtils;
        }
        throw null;
    }

    private static SomaxpFiltersBottomsheetBinding ColorUtils(View view) {
        int i = 2 % 2;
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.IsEnabledMessageCompanion;
        SomaLoadingButton somaLoadingButton = (SomaLoadingButton) ViewBindings.findChildViewById(view, i2);
        if (somaLoadingButton != null) {
            int i3 = WakelockPlusApi + 55;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ColorUtilsCompanion;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                int i5 = Messages_gKt + 77;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    i2 = R.id.IsEnabledMessage;
                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i2);
                    if (imageButton != null) {
                        i2 = R.id.Messages_gKt;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                        if (recyclerView != null) {
                            i2 = R.id.ICustomTabsService;
                            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                            if (somaTextView != null) {
                                return new SomaxpFiltersBottomsheetBinding(linearLayout, linearLayout, somaLoadingButton, textView, imageButton, recyclerView, somaTextView);
                            }
                        }
                    }
                } else {
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 101;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.ToggleMessageCompanion;
        int i5 = i2 + 107;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return linearLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
