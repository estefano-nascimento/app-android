package br.com.xpinc.stock.home.investment.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.home.investment.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentFragmentBinding implements ViewBinding {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaXpFeedbackMessageView ColorUtils;
    public final LinearLayoutCompat ColorUtilsCompanion;
    public final SomaXpFeedbackMessageView FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final RecyclerView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final InvestmentLoadingStateBinding ToggleMessageCompanion;
    public final LinkText WakelockPlusApi;
    public final ImageView WakelockPlusApiCompanion;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private InvestmentFragmentBinding(ConstraintLayout constraintLayout, SomaXpFeedbackMessageView somaXpFeedbackMessageView, FrameLayout frameLayout, ConstraintLayout constraintLayout2, LinearLayoutCompat linearLayoutCompat, SomaXpFeedbackMessageView somaXpFeedbackMessageView2, SomaTextView somaTextView, InvestmentLoadingStateBinding investmentLoadingStateBinding, ImageView imageView, LinkText linkText, RecyclerView recyclerView) {
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        this.FlutterError = somaXpFeedbackMessageView;
        this.IsEnabledMessage = frameLayout;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.ColorUtilsCompanion = linearLayoutCompat;
        this.ColorUtils = somaXpFeedbackMessageView2;
        this.ToggleMessage = somaTextView;
        this.ToggleMessageCompanion = investmentLoadingStateBinding;
        this.WakelockPlusApiCompanion = imageView;
        this.WakelockPlusApi = linkText;
        this.Messages_gKt = recyclerView;
    }

    public static InvestmentFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        ArtificialStackFrames = i2 % 128;
        return ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.IsEnabledMessageCompanion : R.layout.IsEnabledMessageCompanion, viewGroup, false));
    }

    private static InvestmentFragmentBinding ColorUtilsCompanion(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.IsEnabledMessageCompanion;
            SomaXpFeedbackMessageView somaXpFeedbackMessageView = (SomaXpFeedbackMessageView) ViewBindings.findChildViewById(view, i3);
            if (somaXpFeedbackMessageView != null) {
                i3 = R.id.FlutterError;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i3);
                if (frameLayout != null) {
                    int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
                    ArtificialStackFrames = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.ColorUtilsCompanion;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i3);
                    if (constraintLayout != null) {
                        int i6 = ArtificialStackFrames + 3;
                        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
                        if (i6 % 2 == 0) {
                            i3 = R.id.ToggleMessage;
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i3);
                            if (linearLayoutCompat != null) {
                                i3 = R.id.WakelockPlusApiCompanion;
                                SomaXpFeedbackMessageView somaXpFeedbackMessageView2 = (SomaXpFeedbackMessageView) ViewBindings.findChildViewById(view, i3);
                                if (somaXpFeedbackMessageView2 != null) {
                                    i3 = R.id.WakelockPlusApi;
                                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                                    if (somaTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id.Messages_gKt))) != null) {
                                        InvestmentLoadingStateBinding investmentLoadingStateBindingColorUtils = InvestmentLoadingStateBinding.ColorUtils(viewFindChildViewById);
                                        i3 = R.id.ArtificialStackFrames;
                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
                                        if (imageView != null) {
                                            i3 = R.id.WakelockPlusApiCompanioncodec2;
                                            LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i3);
                                            if (linkText != null) {
                                                i3 = R.id.ICustomTabsCallbackDefault;
                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i3);
                                                if (recyclerView != null) {
                                                    return new InvestmentFragmentBinding((ConstraintLayout) view, somaXpFeedbackMessageView, frameLayout, constraintLayout, linearLayoutCompat, somaXpFeedbackMessageView2, somaTextView, investmentLoadingStateBindingColorUtils, imageView, linkText, recyclerView);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            obj.hashCode();
                            throw null;
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
