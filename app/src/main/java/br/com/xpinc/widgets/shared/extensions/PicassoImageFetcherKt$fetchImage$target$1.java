package br.com.xpinc.widgets.shared.extensions;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.Target;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\n\u001a\u00020\u00042\u000e\u0010\u0003\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\f2\b\u0010\t\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/widgets/shared/extensions/PicassoImageFetcherKt$fetchImage$target$1;", "Lcom/squareup/picasso/Target;", "Landroid/graphics/drawable/Drawable;", "p0", "", "FlutterError", "(Landroid/graphics/drawable/Drawable;)V", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p1", "IsEnabledMessageCompanion", "(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "Lcom/squareup/picasso/Picasso$LoadedFrom;", "IsEnabledMessage", "(Landroid/graphics/Bitmap;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PicassoImageFetcherKt$fetchImage$target$1 implements Target {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    final /* synthetic */ Function1<Drawable, Unit> ColorUtils;
    final /* synthetic */ String ColorUtilsCompanion;
    final /* synthetic */ Context FlutterError;
    final /* synthetic */ Function2<Drawable, Exception, Unit> IsEnabledMessageCompanion;

    @Override // com.squareup.picasso.Target
    public final void FlutterError(Drawable p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.invoke(p0);
            throw null;
        }
        this.ColorUtils.invoke(p0);
        int i3 = IsEnabledMessage + 69;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.squareup.picasso.Target
    public final void IsEnabledMessageCompanion(Exception p0, Drawable p1) {
        String message;
        int i = 2 % 2;
        Function2<Drawable, Exception, Unit> function2 = this.IsEnabledMessageCompanion;
        if (function2 != null) {
            Object[] objArr = new Object[2];
            objArr[0] = this.ColorUtilsCompanion;
            Throwable cause = null;
            if (p0 != null) {
                int i2 = WakelockPlusApiCompanion + 15;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    message = p0.getMessage();
                    int i3 = 30 / 0;
                } else {
                    message = p0.getMessage();
                }
            } else {
                message = null;
            }
            objArr[1] = message;
            String str = String.format("Failed to load image from: %s.\nCause: %s", Arrays.copyOf(objArr, 2));
            Intrinsics.checkNotNullExpressionValue(str, "");
            if (p0 != null) {
                cause = p0.getCause();
                int i4 = IsEnabledMessage + 7;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            function2.invoke(p1, new Exception(str, cause));
        }
    }

    @Override // com.squareup.picasso.Target
    public final void IsEnabledMessage(Bitmap bitmap) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.invoke(PicassoImageFetcherKt.ColorUtils(bitmap, this.FlutterError));
        } else {
            this.ColorUtils.invoke(PicassoImageFetcherKt.ColorUtils(bitmap, this.FlutterError));
            throw null;
        }
    }
}
