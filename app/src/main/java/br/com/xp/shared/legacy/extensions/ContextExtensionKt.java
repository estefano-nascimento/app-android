package br.com.xp.shared.legacy.extensions;

import android.content.Context;
import android.util.TypedValue;
import android.widget.ImageView;
import android.widget.LinearLayout;
import br.com.xp.shared.legacy.R;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\b*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroid/content/Context;", "", "p0", "FlutterError", "(Landroid/content/Context;I)I", "Landroid/util/TypedValue;", "IsEnabledMessage", "(Landroid/content/Context;I)Landroid/util/TypedValue;", "Landroid/widget/ImageView;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/Integer;)Landroid/widget/ImageView;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtensionKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    private static int FlutterError(Context context, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        int iIsEnabledMessageCompanion = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(context, i);
        int i5 = ColorUtilsCompanion + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return iIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static TypedValue IsEnabledMessage(Context context, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        int i3 = ColorUtilsCompanion + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return typedValue;
    }

    public static /* synthetic */ ImageView IsEnabledMessageCompanion$default(Context context, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 51;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            num = null;
        }
        return IsEnabledMessageCompanion(context, num);
    }

    private static ImageView IsEnabledMessageCompanion(Context context, Integer num) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        ImageView imageView = new ImageView(context);
        int dimension = (int) context.getResources().getDimension(R.dimen.ColorUtils);
        int dimension2 = (int) context.getResources().getDimension(R.dimen.IsEnabledMessageCompanion);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimension, dimension);
        layoutParams.gravity = 8388613;
        layoutParams.bottomMargin = dimension2;
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(R.drawable.ColorUtils);
        ExtentionsKt.ColorUtils(imageView, FlutterError(context, IsEnabledMessage(context, R.attr.FlutterError).resourceId));
        if (num != null) {
            int i2 = ColorUtilsCompanion + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            imageView.setId(num.intValue());
            int i4 = ColorUtilsCompanion + 67;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        return imageView;
    }
}
