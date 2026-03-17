package br.com.xpinc.commons.xpuzzle.components;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.ImageCellItemVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/imagecellitem/ImageCellItemView;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/view/imagecellitem/ImageCellItemView;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V", "Lbr/com/xpinc/commons/xpuzzle/components/model/ImageCellItemVO;", "FlutterError", "(Lbr/com/xpinc/commons/xpuzzle/view/imagecellitem/ImageCellItemView;Lbr/com/xpinc/commons/xpuzzle/components/model/ImageCellItemVO;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ImageCellItemComponentViewKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static final void ColorUtilsCompanion(final ImageCellItemView imageCellItemView, final XPuzzleStyle xPuzzleStyle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(imageCellItemView, "");
        imageCellItemView.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.ImageCellItemComponentViewKt$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    ImageCellItemComponentViewKt.IsEnabledMessage(imageCellItemView, xPuzzleStyle);
                    int i4 = 49 / 0;
                } else {
                    ImageCellItemComponentViewKt.IsEnabledMessage(imageCellItemView, xPuzzleStyle);
                }
                int i5 = IsEnabledMessage + 67;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(ImageCellItemView imageCellItemView, XPuzzleStyle xPuzzleStyle) {
        XPuzzleBounds bounds;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(imageCellItemView, "");
        ImageCellItemView imageCellItemView2 = imageCellItemView;
        if (xPuzzleStyle != null) {
            bounds = xPuzzleStyle.getBounds();
            int i4 = IsEnabledMessage + 79;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            bounds = null;
        }
        ViewExtKt.ColorUtilsCompanion(imageCellItemView2, bounds);
    }

    public static final void FlutterError(final ImageCellItemView imageCellItemView, final ImageCellItemVO imageCellItemVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(imageCellItemView, "");
        imageCellItemView.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.ImageCellItemComponentViewKt$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ImageCellItemComponentViewKt.ColorUtils(imageCellItemVO, imageCellItemView);
                int i5 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(ImageCellItemVO imageCellItemVO, ImageCellItemView imageCellItemView) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(imageCellItemView, "");
        if (imageCellItemVO != null) {
            imageCellItemView.setTitle(imageCellItemVO.getTitle());
            imageCellItemView.setDescription(imageCellItemVO.getDescription());
            Context context = imageCellItemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            String iconColor = imageCellItemVO.getIconColor();
            if (iconColor == null) {
                iconColor = "";
            }
            Integer numColorUtils = ContextExtKt.ColorUtils(context, iconColor);
            imageCellItemView.setIconColor(numColorUtils != null ? Integer.valueOf(ContextCompat.getColor(imageCellItemView.getContext(), numColorUtils.intValue())).intValue() : 0);
            Context context2 = imageCellItemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            String icon = imageCellItemVO.getIcon();
            if (icon == null) {
                int i4 = IsEnabledMessage + 125;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                icon = "";
            }
            Integer numFlutterError = ContextExtKt.FlutterError(context2, icon);
            Drawable drawable = null;
            imageCellItemView.setIconDrawable(numFlutterError != null ? ContextCompat.getDrawable(imageCellItemView.getContext(), numFlutterError.intValue()) : null);
            Drawable drawable2 = ContextCompat.getDrawable(imageCellItemView.getContext(), br.com.xpinc.commons.xpuzzle.R.drawable.IsEnabledMessage);
            if (drawable2 != null) {
                Context context3 = imageCellItemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "");
                int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context3, br.com.xpinc.commons.xpuzzle.R.attr.IsEnabledMessageCompanion);
                Context context4 = imageCellItemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "");
                String backgroundIcon = imageCellItemVO.getBackgroundIcon();
                Integer numColorUtils2 = ContextExtKt.ColorUtils(context4, backgroundIcon != null ? backgroundIcon : "");
                if (numColorUtils2 != null) {
                    iIsEnabledMessageCompanion = ContextCompat.getColor(imageCellItemView.getContext(), numColorUtils2.intValue());
                }
                drawable2.setColorFilter(new PorterDuffColorFilter(iIsEnabledMessageCompanion, PorterDuff.Mode.SRC_IN));
                drawable = drawable2;
            }
            imageCellItemView.setBackgroundIcon(drawable);
        }
    }

    public static /* synthetic */ void IsEnabledMessage(ImageCellItemView imageCellItemView, XPuzzleStyle xPuzzleStyle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(imageCellItemView, xPuzzleStyle);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(ImageCellItemVO imageCellItemVO, ImageCellItemView imageCellItemView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(imageCellItemVO, imageCellItemView);
        if (i3 == 0) {
            throw null;
        }
    }
}
