package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.cells.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCellLabelTextBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    public final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ViewSomaXpCellLabelTextBinding(ConstraintLayout constraintLayout, ImageView imageView, SomaTextView somaTextView, ConstraintLayout constraintLayout2, SomaTextView somaTextView2) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.FlutterError = imageView;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = constraintLayout2;
        this.IsEnabledMessage = somaTextView2;
    }

    public static ViewSomaXpCellLabelTextBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 81;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.IsEnabledMessageCompanion;
            z = true;
        } else {
            i = R.layout.IsEnabledMessageCompanion;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = ToggleMessage + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return viewSomaXpCellLabelTextBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.ImageView) = (r2v2 android.widget.ImageView), (r2v8 android.widget.ImageView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding IsEnabledMessageCompanion(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding.Messages_gKt
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.mobile.soma.cells.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 25
            int r3 = r3 / 0
            if (r2 == 0) goto L59
            goto L27
        L1d:
            int r1 = br.com.xpinc.mobile.soma.cells.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L59
        L27:
            r5 = r2
            int r1 = br.com.xpinc.mobile.soma.cells.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r6 = r2
            com.xpinc.soma.typography.SomaTextView r6 = (com.xpinc.soma.typography.SomaTextView) r6
            if (r6 == 0) goto L59
            r7 = r9
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            int r1 = br.com.xpinc.mobile.soma.cells.R.id.IPostMessageServiceStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r2
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto L59
            br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding r9 = new br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding
            r3 = r9
            r4 = r7
            r3.<init>(r4, r5, r6, r7, r8)
            int r1 = br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding.ToggleMessage
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L54
            return r9
        L54:
            r9 = 0
            r9.hashCode()
            throw r9
        L59:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding");
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 91;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
