package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FeedbackMessageBinding extends ViewDataBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    public final LinkText ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final View IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessageCompanion;

    protected FeedbackMessageBinding(Object obj, View view, View view2, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView, LinkText linkText, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessage = view2;
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = linkText;
        this.ToggleMessageCompanion = somaTextView2;
    }

    public static FeedbackMessageBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FeedbackMessageBinding feedbackMessageBindingFlutterError = FlutterError(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessage + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return feedbackMessageBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static FeedbackMessageBinding FlutterError(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return (FeedbackMessageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, null, false, obj);
    }
}
