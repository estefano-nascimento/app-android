package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionFeedbackLayoutBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;
    public final SomaTextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final ImageView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 23 / 0;
        } else {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = WakelockPlusApi + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private AcquisitionFeedbackLayoutBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.IsEnabledMessageCompanion = imageView2;
        this.ColorUtils = somaTextView;
    }

    public static AcquisitionFeedbackLayoutBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        FlutterError = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false) : layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        return ColorUtils(viewInflate);
    }

    private static AcquisitionFeedbackLayoutBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i3 = R.id.Messages_gKt;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
        if (imageView != null) {
            i3 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i3);
            if (imageView2 != null) {
                int i4 = FlutterError + 47;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                i3 = R.id.ICustomTabsCallback;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    AcquisitionFeedbackLayoutBinding acquisitionFeedbackLayoutBinding = new AcquisitionFeedbackLayoutBinding((ConstraintLayout) view, imageView, imageView2, somaTextView);
                    int i6 = FlutterError + 19;
                    WakelockPlusApi = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 5 / 0;
                    }
                    return acquisitionFeedbackLayoutBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 61;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
