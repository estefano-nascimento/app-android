package br.com.xpinc.commons.xpuzzle.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.commons.xpuzzle.view.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class SkeletonCollectionShortcutsBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final ShimmerFrameLayout ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtils = ColorUtils();
        int i4 = Messages_gKt + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return shimmerFrameLayoutColorUtils;
        }
        throw null;
    }

    private SkeletonCollectionShortcutsBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3, View view4) {
        this.ColorUtils = shimmerFrameLayout;
        this.IsEnabledMessage = view;
        this.IsEnabledMessageCompanion = view2;
        this.FlutterError = view3;
        this.ColorUtilsCompanion = view4;
    }

    public static SkeletonCollectionShortcutsBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 39;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ColorUtils;
            z = true;
        } else {
            i = R.layout.ColorUtils;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        SkeletonCollectionShortcutsBinding skeletonCollectionShortcutsBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = Messages_gKt + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return skeletonCollectionShortcutsBindingIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033 A[PHI: r0
      0x0033: PHI (r0v3 android.view.View) = (r0v2 android.view.View), (r0v5 android.view.View) binds: [B:12:0x003b, B:9:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding IsEnabledMessage(android.view.View r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.id.ToggleMessageCompanion
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r8, r1)
            if (r4 == 0) goto L50
            int r1 = br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding.Messages_gKt
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.id.WakelockPlusApi
            android.view.View r5 = androidx.viewbinding.ViewBindings.findChildViewById(r8, r1)
            if (r5 == 0) goto L50
            int r1 = br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding.ToggleMessageCompanion
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L35
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r8, r1)
            r2 = 8
            int r2 = r2 / 0
            if (r0 == 0) goto L50
        L33:
            r6 = r0
            goto L3e
        L35:
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r8, r1)
            if (r0 == 0) goto L50
            goto L33
        L3e:
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.id.WakelockPlusApiCompanionExternalSyntheticLambda0
            android.view.View r7 = androidx.viewbinding.ViewBindings.findChildViewById(r8, r1)
            if (r7 == 0) goto L50
            br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding r0 = new br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding
            r3 = r8
            com.facebook.shimmer.ShimmerFrameLayout r3 = (com.facebook.shimmer.ShimmerFrameLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
        L50:
            android.content.res.Resources r8 = r8.getResources()
            java.lang.String r8 = r8.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r8 = r1.concat(r8)
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding.IsEnabledMessage(android.view.View):br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding");
    }

    public final ShimmerFrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
