package br.com.xpinc.commons.xpuzzle.components;

import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import com.xpinc.soma.banners.image.SomaBannerImage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/xpinc/soma/banners/image/SomaBannerImage;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "p0", "", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/banners/image/SomaBannerImage;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerImageComponentViewKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final void IsEnabledMessageCompanion(final SomaBannerImage somaBannerImage, final XPuzzleStyle xPuzzleStyle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBannerImage, "");
        somaBannerImage.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.SomaBannerImageComponentViewKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaBannerImageComponentViewKt.IsEnabledMessageCompanion(xPuzzleStyle, somaBannerImage);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SomaBannerImageComponentViewKt.IsEnabledMessageCompanion(xPuzzleStyle, somaBannerImage);
                int i4 = ColorUtils + 61;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 5 / 0;
                }
            }
        });
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(XPuzzleStyle xPuzzleStyle, SomaBannerImage somaBannerImage) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaBannerImage, "");
        if (xPuzzleStyle != null) {
            ViewExtKt.ColorUtilsCompanion(somaBannerImage, xPuzzleStyle.getBounds());
            ViewExtKt.ColorUtilsCompanion(somaBannerImage, xPuzzleStyle.getBackgroundColor());
        }
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(XPuzzleStyle xPuzzleStyle, SomaBannerImage somaBannerImage) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPuzzleStyle, somaBannerImage);
        int i4 = ColorUtils + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
