package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class FeedbackViewComponentBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 51;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private FeedbackViewComponentBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static FeedbackViewComponentBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsCallbackDefault, viewGroup, false);
        viewGroup.addView(viewInflate);
        FeedbackViewComponentBinding feedbackViewComponentBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = FlutterError + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return feedbackViewComponentBindingIsEnabledMessageCompanion;
    }

    private static FeedbackViewComponentBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.INotificationSideChannel_Parcel;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i4);
        if (appCompatImageView != null) {
            int i5 = WakelockPlusApiCompanion + 103;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                i4 = R.id.IMediaControllerCallbackStub;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView != null) {
                    i4 = R.id.IMediaControllerCallbackStubProxy;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                    if (somaTextView2 != null) {
                        return new FeedbackViewComponentBinding((ConstraintLayout) view, appCompatImageView, somaTextView, somaTextView2);
                    }
                }
            } else {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i4 = i3 + 37;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
