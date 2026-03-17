package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.assetcard.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaAssetCardBodyItemViewBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    public final SomaTextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final LinearLayoutCompat IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 41;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private SomaAssetCardBodyItemViewBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView, LinearLayoutCompat linearLayoutCompat, SomaTextView somaTextView2) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = appCompatImageView;
        this.FlutterError = somaTextView;
        this.IsEnabledMessageCompanion = linearLayoutCompat;
        this.ColorUtils = somaTextView2;
    }

    public static SomaAssetCardBodyItemViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SomaAssetCardBodyItemViewBinding somaAssetCardBodyItemViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = WakelockPlusApi + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
        return somaAssetCardBodyItemViewBindingColorUtilsCompanion;
    }

    private static SomaAssetCardBodyItemViewBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IEngagementSignalsCallback;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i4);
        if (appCompatImageView != null) {
            int i5 = Messages_gKt + 35;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i4 = R.id.IEngagementSignalsCallbackDefault;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                int i6 = Messages_gKt + 85;
                WakelockPlusApi = i6 % 128;
                int i7 = i6 % 2;
                i4 = R.id.ICustomTabsServiceStub;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i4);
                if (linearLayoutCompat != null) {
                    i4 = R.id.IEngagementSignalsCallbackStub;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                    if (somaTextView2 != null) {
                        SomaAssetCardBodyItemViewBinding somaAssetCardBodyItemViewBinding = new SomaAssetCardBodyItemViewBinding((ConstraintLayout) view, appCompatImageView, somaTextView, linearLayoutCompat, somaTextView2);
                        int i8 = WakelockPlusApi + 95;
                        Messages_gKt = i8 % 128;
                        if (i8 % 2 != 0) {
                            int i9 = 27 / 0;
                        }
                        return somaAssetCardBodyItemViewBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        return constraintLayout;
    }
}
