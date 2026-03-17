package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;

/* JADX INFO: loaded from: classes4.dex */
public final class XpStepperStockuiBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public final ImageView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final EditText IsEnabledMessage;
    public final Guideline IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ToggleMessage + 121;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private XpStepperStockuiBinding(ConstraintLayout constraintLayout, EditText editText, Guideline guideline, ImageView imageView, ImageView imageView2) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessage = editText;
        this.IsEnabledMessageCompanion = guideline;
        this.ColorUtils = imageView;
        this.ColorUtilsCompanion = imageView2;
    }

    public static XpStepperStockuiBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.IPostMessageServiceStubProxy, viewGroup, false);
        viewGroup.addView(viewInflate);
        XpStepperStockuiBinding xpStepperStockuiBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = ToggleMessageCompanion + 111;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return xpStepperStockuiBindingIsEnabledMessage;
        }
        throw null;
    }

    private static XpStepperStockuiBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsService;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
        if (editText != null) {
            int i3 = ToggleMessage + 65;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i2 = R.id.IEngagementSignalsCallback;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
            if (guideline != null) {
                i2 = R.id.RemoteActionCompatParcelizer;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    int i4 = ToggleMessage + 5;
                    ToggleMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    i2 = R.id.IconCompatParcelizer;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView2 != null) {
                        return new XpStepperStockuiBinding((ConstraintLayout) view, editText, guideline, imageView, imageView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i3 + 73;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
