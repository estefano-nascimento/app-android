package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;
import com.robinhood.ticker.TickerView;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicPositionItemBinding implements ViewBinding {
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    public final TextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final View FlutterError;
    public final TickerView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final ViewFlipper Messages_gKt;
    public final View ToggleMessage;
    private final ConstraintLayout ToggleMessageCompanion;
    public final ViewFlipper WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private ViewDynamicPositionItemBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TickerView tickerView, View view, ViewFlipper viewFlipper, ViewFlipper viewFlipper2, View view2) {
        this.ToggleMessageCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtilsCompanion = imageView2;
        this.ColorUtils = textView;
        this.IsEnabledMessage = tickerView;
        this.FlutterError = view;
        this.WakelockPlusApi = viewFlipper;
        this.Messages_gKt = viewFlipper2;
        this.ToggleMessage = view2;
    }

    public static ViewDynamicPositionItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicPositionItemBinding viewDynamicPositionItemBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = WakelockPlusApiCompanion + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicPositionItemBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicPositionItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicPositionItemBinding viewDynamicPositionItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.ITrustedWebActivityCallback, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanion + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicPositionItemBindingFlutterError;
        }
        throw null;
    }

    private static ViewDynamicPositionItemBinding FlutterError(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IPostMessageService_Parcel;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            i4 = R.id.IPostMessageServiceStub;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i4);
            if (imageView2 != null) {
                i4 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
                if (textView != null) {
                    i4 = R.id.MediaBrowserCompatItemReceiver;
                    TickerView tickerView = (TickerView) ViewBindings.findChildViewById(view, i4);
                    if (tickerView != null) {
                        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
                        WakelockPlusApiCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        i4 = R.id.MediaDescriptionCompatBuilder;
                        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
                        if (viewFindChildViewById2 != null) {
                            i4 = R.id.RatingCompatApi19Impl;
                            ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i4);
                            if (viewFlipper != null) {
                                i4 = R.id.RatingCompat;
                                ViewFlipper viewFlipper2 = (ViewFlipper) ViewBindings.findChildViewById(view, i4);
                                if (viewFlipper2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i4 = R.id.RatingCompat1))) != null) {
                                    ViewDynamicPositionItemBinding viewDynamicPositionItemBinding = new ViewDynamicPositionItemBinding((ConstraintLayout) view, imageView, imageView2, textView, tickerView, viewFindChildViewById2, viewFlipper, viewFlipper2, viewFindChildViewById);
                                    int i7 = WakelockPlusApiCompanion + 13;
                                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
                                    int i8 = i7 % 2;
                                    return viewDynamicPositionItemBinding;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        int i4 = i3 + 117;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
