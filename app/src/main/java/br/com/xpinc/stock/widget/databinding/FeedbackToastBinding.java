package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class FeedbackToastBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    public final LinkText ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = Messages_gKt + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutFlutterError;
        }
        throw null;
    }

    private FeedbackToastBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout2, SomaTextView somaTextView, AppCompatImageView appCompatImageView2, LinkText linkText, SomaTextView somaTextView2) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessage = constraintLayout2;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = appCompatImageView2;
        this.ColorUtils = linkText;
        this.ToggleMessageCompanion = somaTextView2;
    }

    public static FeedbackToastBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout._BOUNDARY, viewGroup, true) : layoutInflater.inflate(R.layout._BOUNDARY, viewGroup, false);
        viewGroup.addView(viewInflate);
        return ColorUtils(viewInflate);
    }

    private static FeedbackToastBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.ArtificialStackFrames;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
        if (appCompatImageView != null) {
            int i3 = WakelockPlusApi + 7;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i2 = R.id.CoroutineDebuggingKt;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                int i5 = WakelockPlusApi + 39;
                Messages_gKt = i5 % 128;
                if (i5 % 2 == 0) {
                    i2 = R.id.IEngagementSignalsCallbackStub;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
                    if (appCompatImageView2 != null) {
                        i2 = R.id.AudioAttributesImplBaseParcelizer;
                        LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i2);
                        if (linkText != null) {
                            i2 = R.id.MediaBrowserCompatSearchCallback;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                            if (somaTextView2 != null) {
                                return new FeedbackToastBinding(constraintLayout, appCompatImageView, constraintLayout, somaTextView, appCompatImageView2, linkText, somaTextView2);
                            }
                        }
                    }
                } else {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 69;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i5 = i2 + 111;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
