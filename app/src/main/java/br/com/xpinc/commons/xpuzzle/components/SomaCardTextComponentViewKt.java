package br.com.xpinc.commons.xpuzzle.components;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import com.xpinc.soma.cards.SomaCardText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardText;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "p0", "", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/cards/SomaCardText;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextVO;", "ColorUtils", "(Lcom/xpinc/soma/cards/SomaCardText;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextVO;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaCardTextComponentViewKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final void IsEnabledMessageCompanion(final SomaCardText somaCardText, final XPuzzleStyle xPuzzleStyle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCardText, "");
        somaCardText.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.SomaCardTextComponentViewKt$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPuzzleStyle xPuzzleStyle2 = xPuzzleStyle;
                if (i4 != 0) {
                    SomaCardTextComponentViewKt.ColorUtilsCompanion(xPuzzleStyle2, somaCardText);
                    return;
                }
                SomaCardTextComponentViewKt.ColorUtilsCompanion(xPuzzleStyle2, somaCardText);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(XPuzzleStyle xPuzzleStyle, SomaCardText somaCardText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCardText, "");
        if (xPuzzleStyle != null) {
            int i2 = ColorUtils + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ViewExtKt.ColorUtilsCompanion(somaCardText, xPuzzleStyle.getBackgroundColor());
            ViewExtKt.ColorUtilsCompanion(somaCardText, xPuzzleStyle.getBounds());
            int i4 = IsEnabledMessage + 83;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 % 2;
            }
        }
    }

    public static final void ColorUtils(final SomaCardText somaCardText, final SomaCardTextVO somaCardTextVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCardText, "");
        somaCardText.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.SomaCardTextComponentViewKt$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SomaCardTextVO somaCardTextVO2 = somaCardTextVO;
                if (i4 == 0) {
                    SomaCardTextComponentViewKt.IsEnabledMessageCompanion(somaCardTextVO2, somaCardText);
                    return;
                }
                SomaCardTextComponentViewKt.IsEnabledMessageCompanion(somaCardTextVO2, somaCardText);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(SomaCardTextVO somaCardTextVO, SomaCardText somaCardText) {
        Drawable drawable;
        Drawable drawable2;
        String text;
        String url;
        Drawable drawable3;
        String text2;
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(somaCardText, "");
        if (somaCardTextVO != null) {
            Context context = somaCardText.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            String icon = somaCardTextVO.getIcon();
            if (icon == null) {
                icon = "";
            }
            Integer numFlutterError = ContextExtKt.FlutterError(context, icon);
            Drawable drawable4 = null;
            if (numFlutterError != null) {
                drawable = ContextCompat.getDrawable(somaCardText.getContext(), numFlutterError.intValue());
                int i2 = ColorUtils + 37;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
            } else {
                drawable = null;
            }
            somaCardText.setIcon(drawable);
            somaCardText.setTitle(somaCardTextVO.getTitle());
            somaCardText.setDescription(somaCardTextVO.getDescription());
            somaCardText.setLinkText(somaCardTextVO.getLinkText());
            Context context2 = somaCardText.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            String linkIcon = somaCardTextVO.getLinkIcon();
            if (linkIcon == null) {
                linkIcon = "";
            }
            Integer numFlutterError2 = ContextExtKt.FlutterError(context2, linkIcon);
            if (numFlutterError2 != null) {
                int i4 = IsEnabledMessage + 49;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                drawable2 = ContextCompat.getDrawable(somaCardText.getContext(), numFlutterError2.intValue());
            } else {
                drawable2 = null;
            }
            somaCardText.setLinkIcon(drawable2);
            SomaCardTextButtonV0 secondaryButton = somaCardTextVO.getSecondaryButton();
            somaCardText.setButtonSecondaryText(secondaryButton != null ? secondaryButton.getText() : null);
            SomaCardTextButtonV0 leftGhostButton = somaCardTextVO.getLeftGhostButton();
            if (leftGhostButton != null) {
                int i6 = IsEnabledMessage + 107;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                text = leftGhostButton.getText();
            } else {
                text = null;
            }
            somaCardText.setButtonGhostLeftText(text);
            Context context3 = somaCardText.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "");
            SomaCardTextButtonV0 leftGhostButton2 = somaCardTextVO.getLeftGhostButton();
            if (leftGhostButton2 != null) {
                int i8 = ColorUtils + 21;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    leftGhostButton2.getUrl();
                    throw null;
                }
                url = leftGhostButton2.getUrl();
            } else {
                url = null;
            }
            if (url == null) {
                url = "";
            }
            Integer numFlutterError3 = ContextExtKt.FlutterError(context3, url);
            if (numFlutterError3 != null) {
                int i9 = ColorUtils + 45;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                drawable3 = ContextCompat.getDrawable(somaCardText.getContext(), numFlutterError3.intValue());
            } else {
                drawable3 = null;
            }
            somaCardText.setButtonGhostLeftIcon(drawable3);
            SomaCardTextButtonV0 rightGhostButton = somaCardTextVO.getRightGhostButton();
            if (rightGhostButton != null) {
                int i11 = ColorUtils + 115;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
                text2 = rightGhostButton.getText();
            } else {
                text2 = null;
            }
            somaCardText.setButtonGhostRightText(text2);
            Context context4 = somaCardText.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "");
            SomaCardTextButtonV0 rightGhostButton2 = somaCardTextVO.getRightGhostButton();
            String url2 = rightGhostButton2 != null ? rightGhostButton2.getUrl() : null;
            if (url2 == null) {
                int i13 = IsEnabledMessage + 125;
                ColorUtils = i13 % 128;
                if (i13 % 2 == 0) {
                    drawable4.hashCode();
                    throw null;
                }
                url2 = "";
            }
            Integer numFlutterError4 = ContextExtKt.FlutterError(context4, url2);
            somaCardText.setButtonGhostRightIcon(numFlutterError4 != null ? ContextCompat.getDrawable(somaCardText.getContext(), numFlutterError4.intValue()) : null);
            Context context5 = somaCardText.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "");
            String backgroundIcon = somaCardTextVO.getBackgroundIcon();
            if (backgroundIcon == null) {
                int i14 = ColorUtils + 67;
                IsEnabledMessage = i14 % 128;
                if (i14 % 2 != 0) {
                    drawable4.hashCode();
                    throw null;
                }
            } else {
                str = backgroundIcon;
            }
            Integer numColorUtils = ContextExtKt.ColorUtils(context5, str);
            if (numColorUtils != null) {
                int i15 = IsEnabledMessage + 5;
                ColorUtils = i15 % 128;
                int i16 = i15 % 2;
                int iIntValue = numColorUtils.intValue();
                Drawable drawable5 = ContextCompat.getDrawable(somaCardText.getContext(), br.com.xpinc.commons.xpuzzle.R.drawable.IsEnabledMessage);
                if (drawable5 != null) {
                    drawable5.setTint(ContextCompat.getColor(somaCardText.getContext(), iIntValue));
                    drawable4 = drawable5;
                }
            }
            somaCardText.setBackgroundIcon(drawable4);
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaCardTextVO somaCardTextVO, SomaCardText somaCardText) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(somaCardTextVO, somaCardText);
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPuzzleStyle xPuzzleStyle, SomaCardText somaCardText) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPuzzleStyle, somaCardText);
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
