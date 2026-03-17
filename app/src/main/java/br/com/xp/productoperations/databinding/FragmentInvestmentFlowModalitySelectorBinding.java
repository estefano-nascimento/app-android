package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentInvestmentFlowModalitySelectorBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final SomaButton ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private FragmentInvestmentFlowModalitySelectorBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, SomaButton somaButton) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = recyclerView;
        this.ColorUtils = somaButton;
    }

    public static FragmentInvestmentFlowModalitySelectorBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentFlowModalitySelectorBinding fragmentInvestmentFlowModalitySelectorBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.ArtificialStackFrames, viewGroup, false));
        int i4 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentInvestmentFlowModalitySelectorBindingFlutterError;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r3 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        r1 = new br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding((androidx.constraintlayout.widget.ConstraintLayout) r5, r2, r3);
        r5 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessageCompanion + 59;
        br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessage = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
    
        if (r3 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding FlutterError(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessage
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.productoperations.R.id.AudioAttributesImplBaseParcelizer
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            if (r2 == 0) goto L4b
            int r1 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessageCompanion
            int r1 = r1 + 121
            int r3 = r1 % 128
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessage = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L30
            int r1 = br.com.xp.productoperations.R.id.MediaDescriptionCompat
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.buttons.SomaButton r3 = (com.xpinc.soma.buttons.SomaButton) r3
            r4 = 62
            int r4 = r4 / 0
            if (r3 == 0) goto L4b
            goto L3a
        L30:
            int r1 = br.com.xp.productoperations.R.id.MediaDescriptionCompat
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.buttons.SomaButton r3 = (com.xpinc.soma.buttons.SomaButton) r3
            if (r3 == 0) goto L4b
        L3a:
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding r1 = new br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1.<init>(r5, r2, r3)
            int r5 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessageCompanion
            int r5 = r5 + 59
            int r2 = r5 % 128
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessage = r2
            int r5 = r5 % r0
            return r1
        L4b:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding.FlutterError(android.view.View):br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding");
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
