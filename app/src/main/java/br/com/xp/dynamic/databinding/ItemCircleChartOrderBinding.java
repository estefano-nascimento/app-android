package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.XPCircularProgress;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemCircleChartOrderBinding implements ViewBinding {
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final Guideline ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final XPCircularProgress FlutterError;
    public final TextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    private final ConstraintLayout ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final View WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ItemCircleChartOrderBinding(ConstraintLayout constraintLayout, XPCircularProgress xPCircularProgress, ConstraintLayout constraintLayout2, Guideline guideline, ImageView imageView, TextView textView, TextView textView2, TextView textView3, View view) {
        this.ToggleMessage = constraintLayout;
        this.FlutterError = xPCircularProgress;
        this.ColorUtilsCompanion = constraintLayout2;
        this.ColorUtils = guideline;
        this.IsEnabledMessageCompanion = imageView;
        this.IsEnabledMessage = textView;
        this.Messages_gKt = textView2;
        this.ToggleMessageCompanion = textView3;
        this.WakelockPlusApi = view;
    }

    public static ItemCircleChartOrderBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ItemCircleChartOrderBinding itemCircleChartOrderBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 5;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 3 / 0;
        }
        return itemCircleChartOrderBindingColorUtilsCompanion;
    }

    private static ItemCircleChartOrderBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 117;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.FlutterError;
            z = true;
        } else {
            i = R.layout.FlutterError;
            z = false;
        }
        return ColorUtils(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    private static ItemCircleChartOrderBinding ColorUtils(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessageCompanion;
        XPCircularProgress xPCircularProgress = (XPCircularProgress) ViewBindings.findChildViewById(view, i2);
        if (xPCircularProgress != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i2 = R.id.ICustomTabsServiceDefault;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
            if (guideline != null) {
                int i3 = WakelockPlusApiCompanioncodec2 + 9;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.IPostMessageService;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    i2 = R.id.MediaBrowserCompatMediaBrowserImplBase3;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView != null) {
                        int i5 = WakelockPlusApiCompanion + 89;
                        WakelockPlusApiCompanioncodec2 = i5 % 128;
                        Object obj = null;
                        if (i5 % 2 == 0) {
                            throw null;
                        }
                        i2 = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView2 != null) {
                            int i6 = WakelockPlusApiCompanion + 77;
                            WakelockPlusApiCompanioncodec2 = i6 % 128;
                            if (i6 % 2 == 0) {
                                obj.hashCode();
                                throw null;
                            }
                            i2 = R.id.MediaBrowserCompatSubscriptionCallback;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.MediaMetadataCompat))) != null) {
                                ItemCircleChartOrderBinding itemCircleChartOrderBinding = new ItemCircleChartOrderBinding(constraintLayout, xPCircularProgress, constraintLayout, guideline, imageView, textView, textView2, textView3, viewFindChildViewById);
                                int i7 = WakelockPlusApiCompanioncodec2 + 17;
                                WakelockPlusApiCompanion = i7 % 128;
                                if (i7 % 2 == 0) {
                                    return itemCircleChartOrderBinding;
                                }
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
