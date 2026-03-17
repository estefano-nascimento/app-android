package br.com.xpinc.stock.trading.order.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.trading.order.R;
import br.com.xpinc.stock.widget.statuschip.StatusChipView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderCardBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaTextView ColorUtils;
    public final CardView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final CardView ToggleMessageCompanion;
    public final StatusChipView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    private final LinearLayoutCompat WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayoutCompat linearLayoutCompatIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = WakelockPlusApiCodec + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutCompatIsEnabledMessageCompanion;
    }

    private StockTradingOrderCardBinding(LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView, SomaTextView somaTextView, CardView cardView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView2, CardView cardView2, SomaTextView somaTextView3, SomaTextView somaTextView4, StatusChipView statusChipView, SomaTextView somaTextView5) {
        this.WakelockPlusApiCompanioncodec2 = linearLayoutCompat;
        this.IsEnabledMessage = appCompatImageView;
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = cardView;
        this.IsEnabledMessageCompanion = appCompatImageView2;
        this.ColorUtils = somaTextView2;
        this.ToggleMessageCompanion = cardView2;
        this.WakelockPlusApiCompanion = somaTextView3;
        this.Messages_gKt = somaTextView4;
        this.WakelockPlusApi = statusChipView;
        this.ToggleMessage = somaTextView5;
    }

    public static StockTradingOrderCardBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false) : layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        return ColorUtilsCompanion(viewInflate);
    }

    private static StockTradingOrderCardBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i3 = R.id.IsEnabledMessage;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
        if (appCompatImageView != null) {
            i3 = R.id.IsEnabledMessageCompanion;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
            if (somaTextView != null) {
                i3 = R.id.FlutterError;
                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i3);
                if (cardView != null) {
                    int i4 = WakelockPlusApiCodec + 107;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
                    if (i4 % 2 != 0) {
                        throw null;
                    }
                    i3 = R.id.ToggleMessageCompanion;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
                    if (appCompatImageView2 != null) {
                        i3 = R.id.ICustomTabsCallbackStubProxy;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                        if (somaTextView2 != null) {
                            i3 = R.id.IEngagementSignalsCallback;
                            CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i3);
                            if (cardView2 != null) {
                                i3 = R.id.ICustomTabsServiceStubProxy;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                                if (somaTextView3 != null) {
                                    i3 = R.id.IPostMessageService;
                                    SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                                    if (somaTextView4 != null) {
                                        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
                                        WakelockPlusApiCodec = i5 % 128;
                                        int i6 = i5 % 2;
                                        i3 = R.id.IEngagementSignalsCallbackStubProxy;
                                        StatusChipView statusChipView = (StatusChipView) ViewBindings.findChildViewById(view, i3);
                                        if (statusChipView != null) {
                                            i3 = R.id.IEngagementSignalsCallbackStub;
                                            SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                                            if (somaTextView5 != null) {
                                                return new StockTradingOrderCardBinding((LinearLayoutCompat) view, appCompatImageView, somaTextView, cardView, appCompatImageView2, somaTextView2, cardView2, somaTextView3, somaTextView4, statusChipView, somaTextView5);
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    private LinearLayoutCompat IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        LinearLayoutCompat linearLayoutCompat = this.WakelockPlusApiCompanioncodec2;
        int i5 = i2 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return linearLayoutCompat;
    }
}
