package br.com.xpinc.soma.riskgenius.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.riskgenius.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaRiskGeniusSubtitleItemBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ImageView IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ToggleMessageCompanion + 53;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private SomaRiskGeniusSubtitleItemBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, ImageView imageView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.FlutterError = somaTextView;
        this.IsEnabledMessage = imageView;
        this.ColorUtilsCompanion = somaTextView2;
        this.ColorUtils = somaTextView3;
    }

    public static SomaRiskGeniusSubtitleItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaRiskGeniusSubtitleItemBinding somaRiskGeniusSubtitleItemBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = ToggleMessageCompanion + 81;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return somaRiskGeniusSubtitleItemBindingColorUtilsCompanion;
    }

    private static SomaRiskGeniusSubtitleItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.ITrustedWebActivityCallback_Parcel;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
            if (somaTextView != null) {
                i3 = R.id.INotificationSideChannel;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
                if (imageView != null) {
                    int i4 = ToggleMessage + 49;
                    ToggleMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        i3 = R.id.INotificationSideChannelDefault;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                        if (somaTextView2 != null) {
                            i3 = R.id.ITrustedWebActivityServiceStub;
                            SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                            if (somaTextView3 != null) {
                                return new SomaRiskGeniusSubtitleItemBinding((ConstraintLayout) view, somaTextView, imageView, somaTextView2, somaTextView3);
                            }
                        }
                    } else {
                        throw null;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
