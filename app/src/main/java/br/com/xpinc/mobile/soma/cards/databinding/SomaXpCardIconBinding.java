package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardIconBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout ColorUtilsCompanion;
    public final View FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SomaXpCardIconBinding(ConstraintLayout constraintLayout, View view, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = view;
        this.IsEnabledMessage = somaTextView;
    }

    public static SomaXpCardIconBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaXpCardIconBinding somaXpCardIconBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup, false));
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return somaXpCardIconBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SomaXpCardIconBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.MediaBrowserCompatCustomActionCallback;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            int i3 = IsEnabledMessageCompanion + 43;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                i2 = R.id.MediaBrowserCompatItemCallbackItemCallbackApi23;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    SomaXpCardIconBinding somaXpCardIconBinding = new SomaXpCardIconBinding((ConstraintLayout) view, viewFindChildViewById, somaTextView);
                    int i4 = ColorUtils + 109;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 12 / 0;
                    }
                    return somaXpCardIconBinding;
                }
            } else {
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
