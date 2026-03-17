package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellCardView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class FeedbackActivityBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final SomaButton ColorUtils;
    public final NestedScrollView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;
    public final SomaToolbar Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final ConstraintLayout ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApi;
    public final SomaCellCardView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private FeedbackActivityBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, NestedScrollView nestedScrollView, AppCompatImageView appCompatImageView, RecyclerView recyclerView, SomaButton somaButton, SomaCellCardView somaCellCardView, ConstraintLayout constraintLayout2, SomaTextView somaTextView2, SomaToolbar somaToolbar) {
        this.WakelockPlusApi = constraintLayout;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = nestedScrollView;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessageCompanion = recyclerView;
        this.ColorUtils = somaButton;
        this.WakelockPlusApiCompanion = somaCellCardView;
        this.ToggleMessageCompanion = constraintLayout2;
        this.ToggleMessage = somaTextView2;
        this.Messages_gKt = somaToolbar;
    }

    public static FeedbackActivityBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FeedbackActivityBinding feedbackActivityBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i4 = WakelockPlusApiCompanioncodec2 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return feedbackActivityBindingIsEnabledMessage;
    }

    private static FeedbackActivityBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        FeedbackActivityBinding feedbackActivityBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2 % 2 != 0 ? layoutInflater.inflate(R.layout.WakelockPlusApiCodec, (ViewGroup) null, true) : layoutInflater.inflate(R.layout.WakelockPlusApiCodec, (ViewGroup) null, false));
        int i3 = WakelockPlusApiCompanioncodec2 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 53 / 0;
        }
        return feedbackActivityBindingIsEnabledMessageCompanion;
    }

    private static FeedbackActivityBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id._BOUNDARY;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
        if (somaTextView != null) {
            i2 = R.id.ICustomTabsServiceDefault;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i2);
            if (nestedScrollView != null) {
                i2 = R.id.IEngagementSignalsCallback_Parcel;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
                if (appCompatImageView != null) {
                    i2 = R.id.MediaBrowserCompat;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                    if (recyclerView != null) {
                        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
                        WakelockPlusApiCompanioncodec2 = i3 % 128;
                        int i4 = i3 % 2;
                        i2 = R.id.MediaBrowserCompatItemCallbackItemCallbackApi23;
                        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
                        if (somaButton != null) {
                            int i5 = WakelockPlusApiCompanioncodec2 + 41;
                            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                            Object obj = null;
                            if (i5 % 2 != 0) {
                                throw null;
                            }
                            i2 = R.id.MediaBrowserCompatMediaBrowserImplApi212;
                            SomaCellCardView somaCellCardView = (SomaCellCardView) ViewBindings.findChildViewById(view, i2);
                            if (somaCellCardView != null) {
                                int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
                                WakelockPlusApiCompanioncodec2 = i6 % 128;
                                if (i6 % 2 == 0) {
                                    obj.hashCode();
                                    throw null;
                                }
                                i2 = R.id.MediaBrowserCompatMediaBrowserImplApi217;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                                if (constraintLayout != null) {
                                    i2 = R.id.MediaBrowserCompatMediaItem1;
                                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                    if (somaTextView2 != null) {
                                        int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
                                        WakelockPlusApiCompanioncodec2 = i7 % 128;
                                        int i8 = i7 % 2;
                                        i2 = R.id.RatingCompatStyle;
                                        SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                                        if (somaToolbar != null) {
                                            return new FeedbackActivityBinding((ConstraintLayout) view, somaTextView, nestedScrollView, appCompatImageView, recyclerView, somaButton, somaCellCardView, constraintLayout, somaTextView2, somaToolbar);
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

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApi;
        int i5 = i3 + 109;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
