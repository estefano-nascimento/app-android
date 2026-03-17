package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.infoview.SomaInfoView;

/* JADX INFO: loaded from: classes8.dex */
public final class FeedbackStateLayoutBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    public final SomaXpFeedbackMessageView ColorUtils;
    private final LinearLayoutCompat ColorUtilsCompanion;
    public final SomaInfoView IsEnabledMessage;
    public final SomaLoadingButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayoutCompat linearLayoutCompatFlutterError = FlutterError();
        int i4 = FlutterError + 95;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutCompatFlutterError;
    }

    private FeedbackStateLayoutBinding(LinearLayoutCompat linearLayoutCompat, SomaLoadingButton somaLoadingButton, SomaXpFeedbackMessageView somaXpFeedbackMessageView, SomaInfoView somaInfoView) {
        this.ColorUtilsCompanion = linearLayoutCompat;
        this.IsEnabledMessageCompanion = somaLoadingButton;
        this.ColorUtils = somaXpFeedbackMessageView;
        this.IsEnabledMessage = somaInfoView;
    }

    public static FeedbackStateLayoutBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessageCompanion;
        SomaLoadingButton somaLoadingButton = (SomaLoadingButton) ViewBindings.findChildViewById(view, i4);
        if (somaLoadingButton != null) {
            i4 = R.id._CREATION;
            SomaXpFeedbackMessageView somaXpFeedbackMessageView = (SomaXpFeedbackMessageView) ViewBindings.findChildViewById(view, i4);
            if (somaXpFeedbackMessageView != null) {
                int i5 = FlutterError + 41;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                i4 = R.id.ICustomTabsServiceDefault;
                SomaInfoView somaInfoView = (SomaInfoView) ViewBindings.findChildViewById(view, i4);
                if (somaInfoView != null) {
                    FeedbackStateLayoutBinding feedbackStateLayoutBinding = new FeedbackStateLayoutBinding((LinearLayoutCompat) view, somaLoadingButton, somaXpFeedbackMessageView, somaInfoView);
                    int i7 = FlutterError + 115;
                    ToggleMessage = i7 % 128;
                    int i8 = i7 % 2;
                    return feedbackStateLayoutBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayoutCompat FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 125;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        LinearLayoutCompat linearLayoutCompat = this.ColorUtilsCompanion;
        int i5 = i2 + 95;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return linearLayoutCompat;
    }
}
