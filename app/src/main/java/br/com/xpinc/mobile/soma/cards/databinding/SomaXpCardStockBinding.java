package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardStockBinding implements ViewBinding {
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final LinearLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final CardView Messages_gKt;
    private final ConstraintLayout ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SomaXpCardStockBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaTextView somaTextView, ImageView imageView, LinearLayout linearLayout, AppCompatImageView appCompatImageView, CardView cardView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.ToggleMessage = constraintLayout;
        this.FlutterError = constraintLayout2;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = linearLayout;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.Messages_gKt = cardView;
        this.WakelockPlusApi = somaTextView2;
        this.ToggleMessageCompanion = somaTextView3;
    }

    public static SomaXpCardStockBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaXpCardStockBinding somaXpCardStockBindingColorUtils = ColorUtils(viewInflate);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return somaXpCardStockBindingColorUtils;
        }
        throw null;
    }

    private static SomaXpCardStockBinding ColorUtils(View view) {
        int i = 2 % 2;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i2 = R.id.INotificationSideChannel_Parcel;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
        if (somaTextView != null) {
            i2 = R.id.AudioAttributesImplApi21Parcelizer;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                i2 = R.id.AudioAttributesImplApi26Parcelizer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout != null) {
                    i2 = R.id.IconCompatParcelizer;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
                    if (appCompatImageView != null) {
                        i2 = R.id.AudioAttributesImplBaseParcelizer;
                        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i2);
                        if (cardView != null) {
                            int i4 = WakelockPlusApiCompanion + 119;
                            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                            int i5 = i4 % 2;
                            i2 = R.id.MediaBrowserCompatConnectionCallback;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                            if (somaTextView2 != null) {
                                i2 = R.id.MediaBrowserCompatCallbackHandler;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                if (somaTextView3 != null) {
                                    SomaXpCardStockBinding somaXpCardStockBinding = new SomaXpCardStockBinding(constraintLayout, constraintLayout, somaTextView, imageView, linearLayout, appCompatImageView, cardView, somaTextView2, somaTextView3);
                                    int i6 = WakelockPlusApiCompanion + 87;
                                    WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
                                    if (i6 % 2 != 0) {
                                        return somaXpCardStockBinding;
                                    }
                                    throw null;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        throw null;
    }
}
