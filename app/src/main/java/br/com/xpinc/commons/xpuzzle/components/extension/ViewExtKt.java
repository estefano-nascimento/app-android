package br.com.xpinc.commons.xpuzzle.components.extension;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import br.com.xpinc.commons.xpuzzle.R;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\b2\b\u0010\u0002\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\n\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Landroid/view/View;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;", "p0", "", "ColorUtilsCompanion", "(Landroid/view/View;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;)V", "FlutterError", "ColorUtils", "Landroidx/cardview/widget/CardView;", "", "(Landroidx/cardview/widget/CardView;Ljava/lang/String;)V", "(Landroid/view/View;Ljava/lang/String;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewExtKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtilsCompanion(android.view.View r10, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            android.view.ViewGroup$LayoutParams r2 = r10.getLayoutParams()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r1)
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            android.content.Context r3 = r10.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            r4 = 0
            if (r11 == 0) goto L20
            java.lang.String r5 = r11.getLeft()
            goto L21
        L20:
            r5 = r4
        L21:
            if (r5 != 0) goto L2d
            int r5 = br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion
            int r5 = r5 + 117
            int r6 = r5 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.IsEnabledMessage = r6
            int r5 = r5 % r0
            r5 = r1
        L2d:
            java.lang.Integer r3 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.IsEnabledMessage(r3, r5)
            r5 = 0
            if (r3 == 0) goto L50
            int r6 = br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.IsEnabledMessage
            int r6 = r6 + 123
            int r7 = r6 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L49
            int r6 = r3.intValue()
            r7 = 41
            int r7 = r7 / r5
            if (r6 != 0) goto L50
            goto L4f
        L49:
            int r6 = r3.intValue()
            if (r6 != 0) goto L50
        L4f:
            r3 = r4
        L50:
            if (r3 == 0) goto L65
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            android.content.Context r6 = r10.getContext()
            android.content.res.Resources r6 = r6.getResources()
            int r3 = r6.getDimensionPixelSize(r3)
            goto L66
        L65:
            r3 = r5
        L66:
            android.content.Context r6 = r10.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            if (r11 == 0) goto L7d
            java.lang.String r7 = r11.getRight()
            int r8 = br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.IsEnabledMessage
            int r8 = r8 + 5
            int r9 = r8 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion = r9
            int r8 = r8 % r0
            goto L87
        L7d:
            int r7 = br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.IsEnabledMessage
            int r7 = r7 + 77
            int r8 = r7 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion = r8
            int r7 = r7 % r0
            r7 = r4
        L87:
            if (r7 != 0) goto L8a
            goto L8b
        L8a:
            r1 = r7
        L8b:
            java.lang.Integer r0 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.IsEnabledMessage(r6, r1)
            if (r0 == 0) goto L97
            int r1 = r0.intValue()
            if (r1 == 0) goto L98
        L97:
            r4 = r0
        L98:
            if (r4 == 0) goto Lac
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            android.content.Context r1 = r10.getContext()
            android.content.res.Resources r1 = r1.getResources()
            int r5 = r1.getDimensionPixelSize(r0)
        Lac:
            FlutterError(r10, r11)
            int r11 = r2.topMargin
            int r0 = r2.bottomMargin
            r2.setMargins(r3, r11, r5, r0)
            android.view.ViewGroup$LayoutParams r2 = (android.view.ViewGroup.LayoutParams) r2
            r10.setLayoutParams(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion(android.view.View, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(android.view.View r8, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            android.view.ViewGroup$LayoutParams r2 = r8.getLayoutParams()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r1)
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            android.content.Context r3 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            r4 = 0
            if (r9 == 0) goto L2f
            int r5 = br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion
            int r5 = r5 + 91
            int r6 = r5 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.IsEnabledMessage = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L2b
            java.lang.String r5 = r9.getTop()
            goto L30
        L2b:
            r9.getTop()
            throw r4
        L2f:
            r5 = r4
        L30:
            if (r5 != 0) goto L33
            r5 = r1
        L33:
            java.lang.Integer r3 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.IsEnabledMessage(r3, r5)
            if (r3 == 0) goto L40
            int r5 = r3.intValue()
            if (r5 != 0) goto L40
            r3 = r4
        L40:
            r5 = 0
            if (r3 == 0) goto L56
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            android.content.Context r6 = r8.getContext()
            android.content.res.Resources r6 = r6.getResources()
            int r3 = r6.getDimensionPixelSize(r3)
            goto L60
        L56:
            int r3 = br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.IsEnabledMessage
            int r3 = r3 + 125
            int r6 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion = r6
            int r3 = r3 % r0
            r3 = r5
        L60:
            android.content.Context r6 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            if (r9 == 0) goto L6e
            java.lang.String r9 = r9.getBottom()
            goto L6f
        L6e:
            r9 = r4
        L6f:
            if (r9 != 0) goto L80
            int r9 = br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.IsEnabledMessage
            int r9 = r9 + 35
            int r7 = r9 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion = r7
            int r9 = r9 % r0
            if (r9 != 0) goto L81
            r9 = 76
            int r9 = r9 / r5
            goto L81
        L80:
            r1 = r9
        L81:
            java.lang.Integer r9 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.IsEnabledMessage(r6, r1)
            if (r9 == 0) goto L9d
            int r1 = br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.IsEnabledMessage
            int r1 = r1 + 29
            int r6 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            if (r1 == 0) goto L99
            int r1 = r9.intValue()
            if (r1 == 0) goto L9e
            goto L9d
        L99:
            r9.intValue()
            throw r4
        L9d:
            r4 = r9
        L9e:
            if (r4 == 0) goto Lbb
            int r9 = br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.IsEnabledMessage
            int r9 = r9 + 23
            int r1 = r9 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion = r1
            int r9 = r9 % r0
            java.lang.Number r4 = (java.lang.Number) r4
            int r9 = r4.intValue()
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r5 = r0.getDimensionPixelSize(r9)
        Lbb:
            int r9 = r2.leftMargin
            int r0 = r2.rightMargin
            r2.setMargins(r9, r3, r0, r5)
            android.view.ViewGroup$LayoutParams r2 = (android.view.ViewGroup.LayoutParams) r2
            r8.setLayoutParams(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.FlutterError(android.view.View, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds):void");
    }

    public static final void ColorUtils(View view, XPuzzleBounds xPuzzleBounds) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(view, "");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        String left = xPuzzleBounds != null ? xPuzzleBounds.getLeft() : null;
        if (left == null) {
            left = "";
        }
        Integer numIsEnabledMessage = ContextExtKt.IsEnabledMessage(context, left);
        if (numIsEnabledMessage != null && numIsEnabledMessage.intValue() == 0) {
            numIsEnabledMessage = null;
        }
        int dimensionPixelSize = numIsEnabledMessage != null ? view.getContext().getResources().getDimensionPixelSize(numIsEnabledMessage.intValue()) : 0;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        String top = xPuzzleBounds != null ? xPuzzleBounds.getTop() : null;
        if (top == null) {
            top = "";
        }
        Integer numIsEnabledMessage2 = ContextExtKt.IsEnabledMessage(context2, top);
        if (numIsEnabledMessage2 != null) {
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                numIsEnabledMessage2.intValue();
                throw null;
            }
            if (numIsEnabledMessage2.intValue() == 0) {
                numIsEnabledMessage2 = null;
            }
        }
        int dimensionPixelSize2 = numIsEnabledMessage2 != null ? view.getContext().getResources().getDimensionPixelSize(numIsEnabledMessage2.intValue()) : 0;
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        String right = xPuzzleBounds != null ? xPuzzleBounds.getRight() : null;
        if (right == null) {
            int i3 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 17 / 0;
            }
            right = "";
        }
        Integer numIsEnabledMessage3 = ContextExtKt.IsEnabledMessage(context3, right);
        if (numIsEnabledMessage3 != null && numIsEnabledMessage3.intValue() == 0) {
            numIsEnabledMessage3 = null;
        }
        int dimensionPixelSize3 = numIsEnabledMessage3 != null ? view.getContext().getResources().getDimensionPixelSize(numIsEnabledMessage3.intValue()) : 0;
        Context context4 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "");
        String bottom = xPuzzleBounds != null ? xPuzzleBounds.getBottom() : null;
        if (bottom == null) {
            int i5 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                num.hashCode();
                throw null;
            }
        } else {
            str = bottom;
        }
        Integer numIsEnabledMessage4 = ContextExtKt.IsEnabledMessage(context4, str);
        num = (numIsEnabledMessage4 == null || numIsEnabledMessage4.intValue() != 0) ? numIsEnabledMessage4 : null;
        view.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, num != null ? view.getContext().getResources().getDimensionPixelSize(num.intValue()) : 0);
    }

    public static final void ColorUtilsCompanion(CardView cardView, String str) {
        int iIntValue;
        View viewFindViewById;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cardView, "");
        Context context = cardView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        if (str == null) {
            str = "";
        }
        Integer numColorUtils = ContextExtKt.ColorUtils(context, str);
        if (numColorUtils != null) {
            Drawable drawable = null;
            if (numColorUtils.intValue() == 0) {
                int i4 = IsEnabledMessage + 85;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                numColorUtils = null;
            }
            if (numColorUtils != null) {
                int i5 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    iIntValue = numColorUtils.intValue();
                    viewFindViewById = cardView.findViewById(R.id.FlutterError);
                    int i6 = 78 / 0;
                    if (viewFindViewById == null) {
                        return;
                    }
                } else {
                    iIntValue = numColorUtils.intValue();
                    viewFindViewById = cardView.findViewById(R.id.FlutterError);
                    if (viewFindViewById == null) {
                        return;
                    }
                }
                Drawable background = viewFindViewById.getBackground();
                if (background != null) {
                    background.setTint(ContextCompat.getColor(viewFindViewById.getContext(), iIntValue));
                    drawable = background;
                }
                viewFindViewById.setBackground(drawable);
                Context context2 = viewFindViewById.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                viewFindViewById.setForeground(ContextExtensionKt.FlutterError(context2, android.R.attr.selectableItemBackground));
                int i7 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        }
    }

    public static final void ColorUtils(View view, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        if (str == null) {
            int i2 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            str = "";
        }
        Integer numColorUtils = ContextExtKt.ColorUtils(context, str);
        if (numColorUtils != null) {
            int i3 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Integer num = numColorUtils.intValue() != 0 ? numColorUtils : null;
            if (num != null) {
                view.setBackgroundColor(ContextCompat.getColor(view.getContext(), num.intValue()));
            }
        }
    }
}
