package br.com.xpinc.stock.trading.faq.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.trading.faq.R;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityStockTradingFaqBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final ScrollView ArtificialStackFrames;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final View FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaToolbar WakelockPlusApiCodec;
    public final SomaTextView WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ScrollView scrollViewIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return scrollViewIsEnabledMessage;
        }
        throw null;
    }

    private ActivityStockTradingFaqBinding(ScrollView scrollView, View view, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5, SomaTextView somaTextView6, SomaTextView somaTextView7, SomaTextView somaTextView8, SomaTextView somaTextView9, SomaTextView somaTextView10, SomaToolbar somaToolbar) {
        this.ArtificialStackFrames = scrollView;
        this.FlutterError = view;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.ColorUtils = somaTextView3;
        this.IsEnabledMessage = somaTextView4;
        this.Messages_gKt = somaTextView5;
        this.WakelockPlusApiCompanion = somaTextView6;
        this.ToggleMessageCompanion = somaTextView7;
        this.WakelockPlusApi = somaTextView8;
        this.ToggleMessage = somaTextView9;
        this.WakelockPlusApiCompanioncodec2 = somaTextView10;
        this.WakelockPlusApiCodec = somaToolbar;
    }

    public static ActivityStockTradingFaqBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockTradingFaqBinding activityStockTradingFaqBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 28 / 0;
        }
        return activityStockTradingFaqBindingIsEnabledMessageCompanion;
    }

    private static ActivityStockTradingFaqBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockTradingFaqBinding activityStockTradingFaqBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.FlutterError, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return activityStockTradingFaqBindingColorUtils;
    }

    private static ActivityStockTradingFaqBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessage;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.FlutterError;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                i2 = R.id.IsEnabledMessageCompanion;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView2 != null) {
                    int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                    int i6 = i5 % 2;
                    i2 = R.id.ColorUtils;
                    SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView3 != null) {
                        i2 = R.id.ColorUtilsCompanion;
                        SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView4 != null) {
                            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
                            WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
                            Object obj = null;
                            if (i7 % 2 == 0) {
                                obj.hashCode();
                                throw null;
                            }
                            i2 = R.id.ToggleMessageCompanion;
                            SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                            if (somaTextView5 != null) {
                                int i8 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
                                WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
                                if (i8 % 2 != 0) {
                                    obj.hashCode();
                                    throw null;
                                }
                                i2 = R.id.WakelockPlusApi;
                                SomaTextView somaTextView6 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                if (somaTextView6 != null) {
                                    i2 = R.id.WakelockPlusApiCompanion;
                                    SomaTextView somaTextView7 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                    if (somaTextView7 != null) {
                                        int i9 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
                                        WakelockPlusApiCompanionExternalSyntheticLambda1 = i9 % 128;
                                        if (i9 % 2 == 0) {
                                            obj.hashCode();
                                            throw null;
                                        }
                                        i2 = R.id.Messages_gKt;
                                        SomaTextView somaTextView8 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                        if (somaTextView8 != null) {
                                            i2 = R.id.ToggleMessage;
                                            SomaTextView somaTextView9 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                            if (somaTextView9 != null) {
                                                i2 = R.id.ArtificialStackFrames;
                                                SomaTextView somaTextView10 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                                if (somaTextView10 != null) {
                                                    i2 = R.id.WakelockPlusApiCodec;
                                                    SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                                                    if (somaToolbar != null) {
                                                        ActivityStockTradingFaqBinding activityStockTradingFaqBinding = new ActivityStockTradingFaqBinding((ScrollView) view, viewFindChildViewById, somaTextView, somaTextView2, somaTextView3, somaTextView4, somaTextView5, somaTextView6, somaTextView7, somaTextView8, somaTextView9, somaTextView10, somaToolbar);
                                                        int i10 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
                                                        WakelockPlusApiCompanionExternalSyntheticLambda1 = i10 % 128;
                                                        int i11 = i10 % 2;
                                                        return activityStockTradingFaqBinding;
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ScrollView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ArtificialStackFrames;
        }
        throw null;
    }
}
