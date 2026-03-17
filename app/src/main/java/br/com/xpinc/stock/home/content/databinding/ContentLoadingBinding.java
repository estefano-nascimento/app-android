package br.com.xpinc.stock.home.content.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.content.R;
import com.xpinc.soma.cards.somacardimage.SomaCardImageSM;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentLoadingBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final View ColorUtils;
    public final SomaCardImageSM ColorUtilsCompanion;
    public final SomaCardImageSM FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final SomaCardImageSM IsEnabledMessageCompanion;
    private final LinearLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = ToggleMessageCompanion + 29;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutIsEnabledMessage;
    }

    private ContentLoadingBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaCardImageSM somaCardImageSM, SomaCardImageSM somaCardImageSM2, SomaCardImageSM somaCardImageSM3, View view) {
        this.WakelockPlusApiCompanion = linearLayout;
        this.IsEnabledMessage = linearLayout2;
        this.ColorUtilsCompanion = somaCardImageSM;
        this.FlutterError = somaCardImageSM2;
        this.IsEnabledMessageCompanion = somaCardImageSM3;
        this.ColorUtils = view;
    }

    public static ContentLoadingBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i3 = R.id.IsEnabledMessage;
            SomaCardImageSM somaCardImageSM = (SomaCardImageSM) ViewBindings.findChildViewById(view, i3);
            if (somaCardImageSM != null) {
                i3 = R.id.ToggleMessage;
                SomaCardImageSM somaCardImageSM2 = (SomaCardImageSM) ViewBindings.findChildViewById(view, i3);
                if (somaCardImageSM2 != null) {
                    int i4 = ToggleMessageCompanion + 125;
                    Messages_gKt = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.WakelockPlusApiCompanion;
                    SomaCardImageSM somaCardImageSM3 = (SomaCardImageSM) ViewBindings.findChildViewById(view, i3);
                    if (somaCardImageSM3 != null) {
                        int i6 = Messages_gKt + 83;
                        ToggleMessageCompanion = i6 % 128;
                        int i7 = i6 % 2;
                        i3 = R.id.Messages_gKt;
                        View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
                        if (viewFindChildViewById != null) {
                            return new ContentLoadingBinding(linearLayout, linearLayout, somaCardImageSM, somaCardImageSM2, somaCardImageSM3, viewFindChildViewById);
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        LinearLayout linearLayout = this.WakelockPlusApiCompanion;
        int i4 = i3 + 29;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return linearLayout;
    }
}
