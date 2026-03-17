package br.com.xpinc.commons.xpuzzle.components;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardImageVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.xpinc.soma.cards.SomaCardImage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardImage;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardImageVO;", "p0", "", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/cards/SomaCardImage;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardImageVO;)V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "IsEnabledMessage", "(Lcom/xpinc/soma/cards/SomaCardImage;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaCardImageComponentViewKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static final void IsEnabledMessageCompanion(final SomaCardImage somaCardImage, final SomaCardImageVO somaCardImageVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCardImage, "");
        somaCardImage.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.SomaCardImageComponentViewKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                FlutterError = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    SomaCardImageComponentViewKt.FlutterError(somaCardImageVO, somaCardImage);
                    obj.hashCode();
                    throw null;
                }
                SomaCardImageComponentViewKt.FlutterError(somaCardImageVO, somaCardImage);
                int i4 = FlutterError + 17;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 30 / 0;
        }
    }

    private static final void IsEnabledMessageCompanion(SomaCardImageVO somaCardImageVO, final SomaCardImage somaCardImage) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaCardImage, "");
        if (somaCardImageVO != null) {
            somaCardImage.setTitle(somaCardImageVO.getTitle());
            somaCardImage.setContent(somaCardImageVO.getDescription());
            Picasso.IsEnabledMessage().ColorUtils(somaCardImageVO.getImage()).IsEnabledMessage(new Target() { // from class: br.com.xpinc.commons.xpuzzle.components.SomaCardImageComponentViewKt$bindVOToView$1$1$target$1
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // com.squareup.picasso.Target
                public final void IsEnabledMessage(Bitmap bitmap) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 57;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    somaCardImage.setImageBitmap(bitmap);
                    int i7 = IsEnabledMessageCompanion + 29;
                    ColorUtilsCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        int i8 = 44 / 0;
                    }
                }

                @Override // com.squareup.picasso.Target
                public final void IsEnabledMessageCompanion(Exception p0, Drawable p1) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 89;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    somaCardImage.setImageBitmap(null);
                    int i7 = IsEnabledMessageCompanion + 99;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }

                @Override // com.squareup.picasso.Target
                public final void FlutterError(Drawable p0) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 93;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 43 / 0;
                    }
                }
            });
            int i4 = ColorUtils + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static final void IsEnabledMessage(final SomaCardImage somaCardImage, final XPuzzleStyle xPuzzleStyle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCardImage, "");
        somaCardImage.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.SomaCardImageComponentViewKt$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPuzzleStyle xPuzzleStyle2 = xPuzzleStyle;
                if (i4 != 0) {
                    SomaCardImageComponentViewKt.IsEnabledMessageCompanion(xPuzzleStyle2, somaCardImage);
                } else {
                    SomaCardImageComponentViewKt.IsEnabledMessageCompanion(xPuzzleStyle2, somaCardImage);
                    throw null;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void ColorUtils(XPuzzleStyle xPuzzleStyle, SomaCardImage somaCardImage) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaCardImage, "");
            int i3 = 6 / 0;
            if (xPuzzleStyle == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(somaCardImage, "");
            if (xPuzzleStyle == null) {
                return;
            }
        }
        ViewExtKt.ColorUtilsCompanion(somaCardImage, xPuzzleStyle.getBounds());
        ViewExtKt.ColorUtilsCompanion(somaCardImage, xPuzzleStyle.getBackgroundColor());
        int i4 = ColorUtils + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 % 4;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(XPuzzleStyle xPuzzleStyle, SomaCardImage somaCardImage) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPuzzleStyle, somaCardImage);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(SomaCardImageVO somaCardImageVO, SomaCardImage somaCardImage) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaCardImageVO, somaCardImage);
        int i4 = ColorUtilsCompanion + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
