package br.com.xpinc.mobile.facialbiometrics.shared.bindadapter;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.databinding.BindingAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/widget/ImageView;", "Landroid/graphics/Bitmap;", "p0", "", "FlutterError", "(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ImageViewBindAdapterKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @BindingAdapter({"app:bindBitmap"})
    public static final void FlutterError(ImageView imageView, Bitmap bitmap) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(imageView, "");
        if (bitmap != null) {
            int i4 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            imageView.setImageBitmap(bitmap);
        }
        int i6 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 85 / 0;
        }
    }
}
