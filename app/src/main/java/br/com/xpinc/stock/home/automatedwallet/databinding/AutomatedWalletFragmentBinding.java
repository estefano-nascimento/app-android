package br.com.xpinc.stock.home.automatedwallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.automatedwallet.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class AutomatedWalletFragmentBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final AutomatedWalletLoadingBinding ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    public final LinkText IsEnabledMessage;
    public final AutomatedWalletErrorBinding IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private AutomatedWalletFragmentBinding(ConstraintLayout constraintLayout, AutomatedWalletErrorBinding automatedWalletErrorBinding, LinkText linkText, AutomatedWalletLoadingBinding automatedWalletLoadingBinding, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.WakelockPlusApi = constraintLayout;
        this.IsEnabledMessageCompanion = automatedWalletErrorBinding;
        this.IsEnabledMessage = linkText;
        this.ColorUtils = automatedWalletLoadingBinding;
        this.FlutterError = recyclerView;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static AutomatedWalletFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        ToggleMessageCompanion = i2 % 128;
        return ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.ColorUtils : R.layout.ColorUtils, viewGroup, false));
    }

    private static AutomatedWalletFragmentBinding ColorUtilsCompanion(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.FlutterError;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById2 != null) {
            AutomatedWalletErrorBinding automatedWalletErrorBindingColorUtils = AutomatedWalletErrorBinding.ColorUtils(viewFindChildViewById2);
            i2 = R.id.ColorUtilsCompanion;
            LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i2);
            if (linkText != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.WakelockPlusApiCompanion))) != null) {
                int i3 = ToggleMessageCompanion + 83;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
                AutomatedWalletLoadingBinding automatedWalletLoadingBindingIsEnabledMessage = AutomatedWalletLoadingBinding.IsEnabledMessage(viewFindChildViewById);
                i2 = R.id.WakelockPlusApi;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                if (recyclerView != null) {
                    int i5 = ToggleMessageCompanion + 113;
                    Messages_gKt = i5 % 128;
                    if (i5 % 2 != 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView != null) {
                        AutomatedWalletFragmentBinding automatedWalletFragmentBinding = new AutomatedWalletFragmentBinding((ConstraintLayout) view, automatedWalletErrorBindingColorUtils, linkText, automatedWalletLoadingBindingIsEnabledMessage, recyclerView, somaTextView);
                        int i6 = ToggleMessageCompanion + 87;
                        Messages_gKt = i6 % 128;
                        int i7 = i6 % 2;
                        return automatedWalletFragmentBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApi;
        }
        throw null;
    }
}
