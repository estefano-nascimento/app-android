package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.xpviewcomponents.wave.XPWaveView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes9.dex */
public final class UnlockViewBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final ImageView ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final LottieAnimationView FlutterError;
    public final TextView IsEnabledMessage;
    public final ProgressBar IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;
    public final XPWaveView ToggleMessage;
    public final View WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 23;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private UnlockViewBinding(ConstraintLayout constraintLayout, TextView textView, AppCompatImageView appCompatImageView, ImageView imageView, LottieAnimationView lottieAnimationView, ProgressBar progressBar, View view, XPWaveView xPWaveView) {
        this.Messages_gKt = constraintLayout;
        this.IsEnabledMessage = textView;
        this.ColorUtilsCompanion = appCompatImageView;
        this.ColorUtils = imageView;
        this.FlutterError = lottieAnimationView;
        this.IsEnabledMessageCompanion = progressBar;
        this.WakelockPlusApiCompanion = view;
        this.ToggleMessage = xPWaveView;
    }

    public static UnlockViewBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        WakelockPlusApi = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.IEngagementSignalsCallback_Parcel, viewGroup, false) : layoutInflater.inflate(R.layout.IEngagementSignalsCallback_Parcel, viewGroup, false);
        viewGroup.addView(viewInflate);
        return ColorUtilsCompanion(viewInflate);
    }

    private static UnlockViewBinding ColorUtilsCompanion(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id._BOUNDARY;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.ICustomTabsCallbackDefault;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
            if (appCompatImageView != null) {
                i2 = R.id.IEngagementSignalsCallback_Parcel;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    int i3 = ToggleMessageCompanion + 39;
                    WakelockPlusApi = i3 % 128;
                    Object obj = null;
                    if (i3 % 2 == 0) {
                        obj.hashCode();
                        throw null;
                    }
                    i2 = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i2);
                    if (lottieAnimationView != null) {
                        int i4 = WakelockPlusApi + 83;
                        ToggleMessageCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        i2 = R.id.MediaBrowserCompatMediaBrowserImplApi214;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                        if (progressBar != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.IMediaSessionStub))) != null) {
                            int i6 = ToggleMessageCompanion + 5;
                            WakelockPlusApi = i6 % 128;
                            int i7 = i6 % 2;
                            i2 = R.id.MediaControllerCompatMediaControllerImplApi21;
                            XPWaveView xPWaveView = (XPWaveView) ViewBindings.findChildViewById(view, i2);
                            if (xPWaveView != null) {
                                UnlockViewBinding unlockViewBinding = new UnlockViewBinding((ConstraintLayout) view, textView, appCompatImageView, imageView, lottieAnimationView, progressBar, viewFindChildViewById, xPWaveView);
                                int i8 = WakelockPlusApi + 125;
                                ToggleMessageCompanion = i8 % 128;
                                if (i8 % 2 == 0) {
                                    return unlockViewBinding;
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

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.Messages_gKt;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return constraintLayout;
    }
}
