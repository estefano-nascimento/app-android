package br.com.xpinc.commons.shared.binding;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.squareup.picasso.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/commons/shared/binding/BindingAdapters$setCircularImageUrl$1;", "Lcom/squareup/picasso/Callback;", "", "ColorUtilsCompanion", "()V", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p0", "IsEnabledMessage", "(Ljava/lang/Exception;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$setCircularImageUrl$1 implements Callback {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    final /* synthetic */ ImageView ColorUtils;

    @Override // com.squareup.picasso.Callback
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Drawable drawable = this.ColorUtils.getDrawable();
        Intrinsics.checkNotNull(drawable, "");
        RoundedBitmapDrawable roundedBitmapDrawableColorUtilsCompanion = RoundedBitmapDrawableFactory.ColorUtilsCompanion(this.ColorUtils.getResources(), ((BitmapDrawable) drawable).getBitmap());
        Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableColorUtilsCompanion, "");
        roundedBitmapDrawableColorUtilsCompanion.IsEnabledMessageCompanion(true);
        roundedBitmapDrawableColorUtilsCompanion.IsEnabledMessageCompanion(Math.max(r1.getWidth(), r1.getHeight()) / 2.0f);
        this.ColorUtils.setImageDrawable(roundedBitmapDrawableColorUtilsCompanion);
        int i4 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.squareup.picasso.Callback
    public final void IsEnabledMessage(Exception p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
