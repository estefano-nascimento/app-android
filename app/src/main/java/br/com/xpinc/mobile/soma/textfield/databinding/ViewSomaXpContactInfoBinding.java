package br.com.xpinc.mobile.soma.textfield.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.textfield.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpContactInfoBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final LinearLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 29 / 0;
        }
        return linearLayoutIsEnabledMessageCompanion;
    }

    private ViewSomaXpContactInfoBinding(LinearLayout linearLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtils = linearLayout;
        this.ColorUtilsCompanion = somaTextView;
        this.FlutterError = somaTextView2;
    }

    public static ViewSomaXpContactInfoBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false) : layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        return ColorUtils(viewInflate);
    }

    private static ViewSomaXpContactInfoBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.FlutterError;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
            if (somaTextView != null) {
                i3 = R.id.IsEnabledMessageCompanion;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView2 != null) {
                    ViewSomaXpContactInfoBinding viewSomaXpContactInfoBinding = new ViewSomaXpContactInfoBinding((LinearLayout) view, somaTextView, somaTextView2);
                    int i4 = IsEnabledMessageCompanion + 115;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return viewSomaXpContactInfoBinding;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        LinearLayout linearLayout = this.ColorUtils;
        int i4 = i3 + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayout;
        }
        obj.hashCode();
        throw null;
    }
}
