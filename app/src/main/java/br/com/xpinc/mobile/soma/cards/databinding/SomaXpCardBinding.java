package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cards.R;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardBody;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPIconView;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardBinding implements ViewBinding {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaXpCardButtons ColorUtils;
    public final SomaXPIconView ColorUtilsCompanion;
    public final CardView FlutterError;
    public final SomaXPCardBody IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final View ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaXPCardHeaderView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    private final CardView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaXPIconView WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        CardView cardViewIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return cardViewIsEnabledMessage;
    }

    private SomaXpCardBinding(CardView cardView, SomaXPIconView somaXPIconView, SomaTextView somaTextView, SomaXPCardBody somaXPCardBody, SomaXpCardButtons somaXpCardButtons, CardView cardView2, SomaXPCardHeaderView somaXPCardHeaderView, SomaTextView somaTextView2, View view, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaXPIconView somaXPIconView2) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = cardView;
        this.ColorUtilsCompanion = somaXPIconView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.IsEnabledMessage = somaXPCardBody;
        this.ColorUtils = somaXpCardButtons;
        this.FlutterError = cardView2;
        this.WakelockPlusApi = somaXPCardHeaderView;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.ToggleMessage = view;
        this.Messages_gKt = somaTextView3;
        this.ToggleMessageCompanion = somaTextView4;
        this.WakelockPlusApiCompanioncodec2 = somaXPIconView2;
    }

    public static SomaXpCardBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaXpCardBinding somaXpCardBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return somaXpCardBindingIsEnabledMessage;
        }
        throw null;
    }

    private static SomaXpCardBinding IsEnabledMessage(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
        SomaXPIconView somaXPIconView = (SomaXPIconView) ViewBindings.findChildViewById(view, i2);
        if (somaXPIconView != null) {
            i2 = R.id.CoroutineDebuggingKt;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
                ArtificialStackFrames = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    i2 = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
                    SomaXPCardBody somaXPCardBody = (SomaXPCardBody) ViewBindings.findChildViewById(view, i2);
                    if (somaXPCardBody != null) {
                        i2 = R.id.MediaBrowserCompatItemCallback;
                        SomaXpCardButtons somaXpCardButtons = (SomaXpCardButtons) ViewBindings.findChildViewById(view, i2);
                        if (somaXpCardButtons != null) {
                            CardView cardView = (CardView) view;
                            i2 = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
                            SomaXPCardHeaderView somaXPCardHeaderView = (SomaXPCardHeaderView) ViewBindings.findChildViewById(view, i2);
                            if (somaXPCardHeaderView != null) {
                                i2 = R.id.MediaBrowserCompatCustomActionResultReceiver;
                                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                if (somaTextView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.MediaBrowserCompatMediaBrowserImplApi21))) != null) {
                                    int i4 = ArtificialStackFrames + 67;
                                    WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                                    if (i4 % 2 == 0) {
                                        i2 = R.id.MediaBrowserCompatMediaBrowserImpl;
                                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                        if (somaTextView3 != null) {
                                            i2 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
                                            SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                            if (somaTextView4 != null) {
                                                int i5 = ArtificialStackFrames + 111;
                                                WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
                                                if (i5 % 2 == 0) {
                                                    i2 = R.id.MediaBrowserCompatItemReceiver;
                                                    SomaXPIconView somaXPIconView2 = (SomaXPIconView) ViewBindings.findChildViewById(view, i2);
                                                    if (somaXPIconView2 != null) {
                                                        SomaXpCardBinding somaXpCardBinding = new SomaXpCardBinding(cardView, somaXPIconView, somaTextView, somaXPCardBody, somaXpCardButtons, cardView, somaXPCardHeaderView, somaTextView2, viewFindChildViewById, somaTextView3, somaTextView4, somaXPIconView2);
                                                        int i6 = ArtificialStackFrames + 31;
                                                        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
                                                        int i7 = i6 % 2;
                                                        return somaXpCardBinding;
                                                    }
                                                } else {
                                                    obj.hashCode();
                                                    throw null;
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
                    }
                } else {
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private CardView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        CardView cardView = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i3 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return cardView;
    }
}
