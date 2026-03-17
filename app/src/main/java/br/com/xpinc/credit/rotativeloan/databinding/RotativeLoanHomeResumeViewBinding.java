package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.google.android.material.card.MaterialCardView;
import com.xpinc.soma.buttons.SomaIconButton;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanHomeResumeViewBinding implements ViewBinding {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final ConstraintLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final ConstraintLayout Messages_gKt;
    public final SomaIconButton ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final LinkText WakelockPlusApiCodec;
    public final ConstraintLayout WakelockPlusApiCompanion;
    private final MaterialCardView WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private RotativeLoanHomeResumeViewBinding(MaterialCardView materialCardView, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2, ImageView imageView, SomaTextView somaTextView3, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, SomaIconButton somaIconButton, SomaTextView somaTextView4, SomaTextView somaTextView5, LinkText linkText) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = materialCardView;
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = somaTextView3;
        this.WakelockPlusApiCompanion = constraintLayout2;
        this.Messages_gKt = constraintLayout3;
        this.ToggleMessage = somaIconButton;
        this.WakelockPlusApi = somaTextView4;
        this.ToggleMessageCompanion = somaTextView5;
        this.WakelockPlusApiCodec = linkText;
    }

    public static RotativeLoanHomeResumeViewBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.ArtificialStackFrames;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
        if (constraintLayout != null) {
            int i3 = ArtificialStackFrames + 53;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            i2 = R.id._BOUNDARY;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                i2 = R.id._CREATION;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView2 != null) {
                    int i4 = ArtificialStackFrames + 5;
                    WakelockPlusApiCompanioncodec2 = i4 % 128;
                    int i5 = i4 % 2;
                    i2 = R.id.ICustomTabsCallbackStub;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        int i6 = ArtificialStackFrames + 67;
                        WakelockPlusApiCompanioncodec2 = i6 % 128;
                        if (i6 % 2 == 0) {
                            obj.hashCode();
                            throw null;
                        }
                        i2 = R.id.ICustomTabsCallbackStubProxy;
                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView3 != null) {
                            i2 = R.id.IEngagementSignalsCallback;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                            if (constraintLayout2 != null) {
                                i2 = R.id.ITrustedWebActivityCallbackStubProxy;
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                                if (constraintLayout3 != null) {
                                    i2 = R.id.ITrustedWebActivityCallbackStub;
                                    SomaIconButton somaIconButton = (SomaIconButton) ViewBindings.findChildViewById(view, i2);
                                    if (somaIconButton != null) {
                                        i2 = R.id.ITrustedWebActivityServiceStub;
                                        SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                        if (somaTextView4 != null) {
                                            i2 = R.id.INotificationSideChannel;
                                            SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                            if (somaTextView5 != null) {
                                                i2 = R.id.INotificationSideChannelDefault;
                                                LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i2);
                                                if (linkText != null) {
                                                    return new RotativeLoanHomeResumeViewBinding((MaterialCardView) view, constraintLayout, somaTextView, somaTextView2, imageView, somaTextView3, constraintLayout2, constraintLayout3, somaIconButton, somaTextView4, somaTextView5, linkText);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private MaterialCardView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        MaterialCardView materialCardView = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i3 + 101;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return materialCardView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
