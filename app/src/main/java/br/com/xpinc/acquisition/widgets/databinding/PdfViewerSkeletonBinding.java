package br.com.xpinc.acquisition.widgets.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfViewerSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final ShimmerFrameLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
        return shimmerFrameLayoutColorUtilsCompanion;
    }

    private PdfViewerSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
    }

    public static PdfViewerSkeletonBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        PdfViewerSkeletonBinding pdfViewerSkeletonBinding = new PdfViewerSkeletonBinding((ShimmerFrameLayout) view);
        int i4 = FlutterError + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return pdfViewerSkeletonBinding;
    }

    private ShimmerFrameLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtilsCompanion;
        int i4 = i2 + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayout;
    }
}
