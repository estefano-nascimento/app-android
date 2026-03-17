package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRotativeLoanHomeInfoBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaTextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    public final SomaToolbar IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ActivityRotativeLoanHomeInfoBinding(ConstraintLayout constraintLayout, SomaButton somaButton, RecyclerView recyclerView, SomaTextView somaTextView, SomaToolbar somaToolbar) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.FlutterError = recyclerView;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaToolbar;
    }

    public static ActivityRotativeLoanHomeInfoBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanHomeInfoBinding activityRotativeLoanHomeInfoBindingFlutterError = FlutterError(layoutInflater);
        int i4 = ToggleMessage + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return activityRotativeLoanHomeInfoBindingFlutterError;
    }

    private static ActivityRotativeLoanHomeInfoBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return FlutterError(layoutInflater.inflate(R.layout.Messages_gKt, (ViewGroup) null, false));
    }

    private static ActivityRotativeLoanHomeInfoBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.FlutterError;
            SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i3);
            if (somaButton != null) {
                int i4 = ToggleMessageCompanion + 89;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                i3 = R.id.RemoteActionCompatParcelizer;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i3);
                if (recyclerView != null) {
                    i3 = R.id.MediaBrowserCompatConnectionCallback;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                    if (somaTextView != null) {
                        i3 = R.id.MediaBrowserCompatMediaBrowserImplBase3;
                        SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i3);
                        if (somaToolbar != null) {
                            return new ActivityRotativeLoanHomeInfoBinding((ConstraintLayout) view, somaButton, recyclerView, somaTextView, somaToolbar);
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 61;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 13;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
