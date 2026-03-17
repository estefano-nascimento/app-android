package br.com.xpinc.finance.activation.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountActivationSkeletonBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ShimmerFrameLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return shimmerFrameLayoutIsEnabledMessage;
    }

    private ShimmerFrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
