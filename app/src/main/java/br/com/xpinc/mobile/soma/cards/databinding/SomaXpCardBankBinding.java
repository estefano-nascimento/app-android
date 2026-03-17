package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class SomaXpCardBankBinding implements ViewBinding {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanioncodec2;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final View ToggleMessage;
    public final CardView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    private final CardView WakelockPlusApiCodec;
    public final SomaTextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private SomaXpCardBankBinding(CardView cardView, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaTextView somaTextView2, AppCompatImageView appCompatImageView2, SomaTextView somaTextView3, SomaTextView somaTextView4, CardView cardView2, View view, SomaTextView somaTextView5, SomaTextView somaTextView6) {
        this.WakelockPlusApiCodec = cardView;
        this.IsEnabledMessage = appCompatImageView;
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.FlutterError = appCompatImageView2;
        this.IsEnabledMessageCompanion = somaTextView3;
        this.WakelockPlusApi = somaTextView4;
        this.ToggleMessageCompanion = cardView2;
        this.ToggleMessage = view;
        this.WakelockPlusApiCompanion = somaTextView5;
        this.Messages_gKt = somaTextView6;
    }

    public static SomaXpCardBankBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, true) : layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaXpCardBankBinding somaXpCardBankBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i3 = WakelockPlusApiCompanioncodec2 + 63;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return somaXpCardBankBindingIsEnabledMessage;
    }

    private static SomaXpCardBankBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.FlutterError;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
        if (appCompatImageView != null) {
            i2 = R.id.ColorUtilsCompanion;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                i2 = R.id.ColorUtils;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView2 != null) {
                    int i3 = ArtificialStackFrames + 95;
                    WakelockPlusApiCompanioncodec2 = i3 % 128;
                    int i4 = i3 % 2;
                    i2 = R.id.ToggleMessage;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
                    if (appCompatImageView2 != null) {
                        i2 = R.id.ToggleMessageCompanion;
                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView3 != null) {
                            i2 = R.id.WakelockPlusApiCompanion;
                            SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                            if (somaTextView4 != null) {
                                CardView cardView = (CardView) view;
                                i2 = R.id.Messages_gKt;
                                View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
                                if (viewFindChildViewById != null) {
                                    int i5 = ArtificialStackFrames + 93;
                                    WakelockPlusApiCompanioncodec2 = i5 % 128;
                                    int i6 = i5 % 2;
                                    i2 = R.id.WakelockPlusApi;
                                    SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                    if (somaTextView5 != null) {
                                        i2 = R.id.ArtificialStackFrames;
                                        SomaTextView somaTextView6 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                        if (somaTextView6 != null) {
                                            SomaXpCardBankBinding somaXpCardBankBinding = new SomaXpCardBankBinding(cardView, appCompatImageView, somaTextView, somaTextView2, appCompatImageView2, somaTextView3, somaTextView4, cardView, viewFindChildViewById, somaTextView5, somaTextView6);
                                            int i7 = WakelockPlusApiCompanioncodec2 + 29;
                                            ArtificialStackFrames = i7 % 128;
                                            if (i7 % 2 == 0) {
                                                int i8 = 60 / 0;
                                            }
                                            return somaXpCardBankBinding;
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

    private CardView ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        CardView cardView = this.WakelockPlusApiCodec;
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        return cardView;
    }
}
