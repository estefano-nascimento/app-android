package br.com.xpinc.stock.analysis.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.analysis.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class NewSymbolItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaCheckBox IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = Messages_gKt + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private NewSymbolItemBinding(ConstraintLayout constraintLayout, SomaCheckBox somaCheckBox, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = somaCheckBox;
        this.ColorUtilsCompanion = somaTextView;
        this.FlutterError = somaTextView2;
    }

    public static NewSymbolItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false));
    }

    private static NewSymbolItemBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.ICustomTabsService_Parcel;
            SomaCheckBox somaCheckBox = (SomaCheckBox) ViewBindings.findChildViewById(view, i3);
            if (somaCheckBox != null) {
                i3 = R.id.INotificationSideChannelStubProxy;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    int i4 = Messages_gKt + 7;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.INotificationSideChannelStub;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                    if (somaTextView2 != null) {
                        return new NewSymbolItemBinding((ConstraintLayout) view, somaCheckBox, somaTextView, somaTextView2);
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 17;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
