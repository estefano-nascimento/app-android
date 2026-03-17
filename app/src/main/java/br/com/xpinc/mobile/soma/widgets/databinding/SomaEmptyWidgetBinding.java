package br.com.xpinc.mobile.soma.widgets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.widgets.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaEmptyWidgetBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final LinkText ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private SomaEmptyWidgetBinding(ConstraintLayout constraintLayout, LinkText linkText, SomaTextView somaTextView, AppCompatImageView appCompatImageView, SomaTextView somaTextView2) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = linkText;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static SomaEmptyWidgetBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ColorUtils, viewGroup, true) : layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaEmptyWidgetBinding somaEmptyWidgetBindingFlutterError = FlutterError(viewInflate);
        int i3 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return somaEmptyWidgetBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SomaEmptyWidgetBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.ColorUtilsCompanion;
            LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i3);
            if (linkText != null) {
                i3 = R.id.IsEnabledMessage;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    i3 = R.id.ToggleMessage;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
                    if (appCompatImageView != null) {
                        int i4 = Messages_gKt + 29;
                        WakelockPlusApiCompanion = i4 % 128;
                        if (i4 % 2 != 0) {
                            i3 = R.id.WakelockPlusApi;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                            if (somaTextView2 != null) {
                                SomaEmptyWidgetBinding somaEmptyWidgetBinding = new SomaEmptyWidgetBinding((ConstraintLayout) view, linkText, somaTextView, appCompatImageView, somaTextView2);
                                int i5 = Messages_gKt + 101;
                                WakelockPlusApiCompanion = i5 % 128;
                                if (i5 % 2 != 0) {
                                    return somaEmptyWidgetBinding;
                                }
                                obj.hashCode();
                                throw null;
                            }
                        } else {
                            throw null;
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i3 + 81;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return constraintLayout;
    }
}
