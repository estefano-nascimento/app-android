package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.XPButton;
import br.com.xp.components.XPButtonBorderless;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemProductDetailBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final TextView ArtificialStackFrames;
    public final CardView ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final XPButtonBorderless IsEnabledMessage;
    public final XPButton IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final LinearLayout ToggleMessage;
    public final ConstraintLayout ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    public final TextView WakelockPlusApiCodec;
    public final RecyclerView WakelockPlusApiCompanion;
    private final CardView WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        CardView cardViewColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return cardViewColorUtilsCompanion;
    }

    private ItemProductDetailBinding(CardView cardView, XPButtonBorderless xPButtonBorderless, XPButton xPButton, LinearLayout linearLayout, CardView cardView2, ImageView imageView, ConstraintLayout constraintLayout, RecyclerView recyclerView, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.WakelockPlusApiCompanioncodec2 = cardView;
        this.IsEnabledMessage = xPButtonBorderless;
        this.IsEnabledMessageCompanion = xPButton;
        this.ColorUtilsCompanion = linearLayout;
        this.ColorUtils = cardView2;
        this.FlutterError = imageView;
        this.ToggleMessageCompanion = constraintLayout;
        this.WakelockPlusApiCompanion = recyclerView;
        this.ToggleMessage = linearLayout2;
        this.Messages_gKt = textView;
        this.WakelockPlusApi = textView2;
        this.ArtificialStackFrames = textView3;
        this.WakelockPlusApiCodec = textView4;
    }

    public static ItemProductDetailBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ItemProductDetailBinding itemProductDetailBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return itemProductDetailBindingIsEnabledMessage;
        }
        throw null;
    }

    private static ItemProductDetailBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ItemProductDetailBinding itemProductDetailBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ToggleMessage, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return itemProductDetailBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static ItemProductDetailBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessage;
        XPButtonBorderless xPButtonBorderless = (XPButtonBorderless) ViewBindings.findChildViewById(view, i4);
        if (xPButtonBorderless != null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.Messages_gKt;
            XPButton xPButton = (XPButton) ViewBindings.findChildViewById(view, i4);
            if (xPButton != null) {
                i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i4);
                if (linearLayout != null) {
                    int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
                    int i8 = i7 % 2;
                    CardView cardView = (CardView) view;
                    i4 = R.id.IEngagementSignalsCallback;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
                    if (imageView != null) {
                        i4 = R.id.ITrustedWebActivityServiceStubProxy;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i4);
                        if (constraintLayout != null) {
                            i4 = R.id.ITrustedWebActivityService_Parcel;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i4);
                            if (recyclerView != null) {
                                int i9 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
                                WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
                                int i10 = i9 % 2;
                                i4 = R.id.AudioAttributesCompatParcelizer;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i4);
                                if (linearLayout2 != null) {
                                    int i11 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
                                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i11 % 128;
                                    if (i11 % 2 != 0) {
                                        throw null;
                                    }
                                    i4 = R.id.MediaBrowserCompatMediaBrowserImplApi21;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
                                    if (textView != null) {
                                        i4 = R.id.MediaBrowserCompatMediaBrowserImplBase6;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
                                        if (textView2 != null) {
                                            i4 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i4);
                                            if (textView3 != null) {
                                                i4 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i4);
                                                if (textView4 != null) {
                                                    ItemProductDetailBinding itemProductDetailBinding = new ItemProductDetailBinding(cardView, xPButtonBorderless, xPButton, linearLayout, cardView, imageView, constraintLayout, recyclerView, linearLayout2, textView, textView2, textView3, textView4);
                                                    int i12 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
                                                    WakelockPlusApiCompanionExternalSyntheticLambda1 = i12 % 128;
                                                    int i13 = i12 % 2;
                                                    return itemProductDetailBinding;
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final CardView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        CardView cardView = this.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return cardView;
    }
}
