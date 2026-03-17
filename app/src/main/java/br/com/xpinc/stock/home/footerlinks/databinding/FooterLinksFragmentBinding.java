package br.com.xpinc.stock.home.footerlinks.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.footerlinks.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class FooterLinksFragmentBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final FooterLinksLoadingBinding ColorUtils;
    public final FooterLinksErrorBinding ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtils;
        }
        throw null;
    }

    private FooterLinksFragmentBinding(ConstraintLayout constraintLayout, FooterLinksErrorBinding footerLinksErrorBinding, FooterLinksLoadingBinding footerLinksLoadingBinding, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = footerLinksErrorBinding;
        this.ColorUtils = footerLinksLoadingBinding;
        this.FlutterError = recyclerView;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static FooterLinksFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ColorUtils;
            z = true;
        } else {
            i = R.layout.ColorUtils;
            z = false;
        }
        return ColorUtilsCompanion(layoutInflater.inflate(i, viewGroup, z));
    }

    private static FooterLinksFragmentBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ColorUtils;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            int i3 = WakelockPlusApiCompanion + 13;
            Messages_gKt = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                FooterLinksErrorBinding.IsEnabledMessage(viewFindChildViewById);
                ViewBindings.findChildViewById(view, R.id.IsEnabledMessage);
                throw null;
            }
            FooterLinksErrorBinding footerLinksErrorBindingIsEnabledMessage = FooterLinksErrorBinding.IsEnabledMessage(viewFindChildViewById);
            i2 = R.id.IsEnabledMessage;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById2 != null) {
                FooterLinksLoadingBinding footerLinksLoadingBindingColorUtils = FooterLinksLoadingBinding.ColorUtils(viewFindChildViewById2);
                i2 = R.id.ColorUtilsCompanion;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                if (recyclerView != null) {
                    i2 = R.id.ToggleMessageCompanion;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView != null) {
                        FooterLinksFragmentBinding footerLinksFragmentBinding = new FooterLinksFragmentBinding((ConstraintLayout) view, footerLinksErrorBindingIsEnabledMessage, footerLinksLoadingBindingColorUtils, recyclerView, somaTextView);
                        int i4 = Messages_gKt + 71;
                        WakelockPlusApiCompanion = i4 % 128;
                        if (i4 % 2 == 0) {
                            return footerLinksFragmentBinding;
                        }
                        obj.hashCode();
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        int i3 = 2 / 0;
        return this.IsEnabledMessage;
    }
}
