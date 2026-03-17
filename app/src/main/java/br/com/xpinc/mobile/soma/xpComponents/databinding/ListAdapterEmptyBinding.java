package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ListAdapterEmptyBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ConstraintLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private ListAdapterEmptyBinding(ConstraintLayout constraintLayout, ImageView imageView, SomaTextView somaTextView) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static ListAdapterEmptyBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        ListAdapterEmptyBinding listAdapterEmptyBindingColorUtils = ColorUtils(viewInflate);
        int i4 = FlutterError + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return listAdapterEmptyBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ListAdapterEmptyBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApiCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = IsEnabledMessage + 49;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                i2 = R.id.ITrustedWebActivityCallbackStub;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    ListAdapterEmptyBinding listAdapterEmptyBinding = new ListAdapterEmptyBinding((ConstraintLayout) view, imageView, somaTextView);
                    int i4 = FlutterError + 77;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return listAdapterEmptyBinding;
                }
            } else {
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.ColorUtils;
            int i4 = 78 / 0;
        } else {
            constraintLayout = this.ColorUtils;
        }
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
