package br.com.xpinc.commons.xpuzzle.components;

import br.com.xpinc.commons.xpuzzle.components.model.SomaCellItemVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import com.xpinc.soma.cells.SomaCellItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/cells/SomaCellItemView;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellItemVO;", "p0", "", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/cells/SomaCellItemView;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellItemVO;)V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "ColorUtils", "(Lcom/xpinc/soma/cells/SomaCellItemView;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaCellItemComponentViewKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final void IsEnabledMessageCompanion(final SomaCellItemView somaCellItemView, final SomaCellItemVO somaCellItemVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCellItemView, "");
        somaCellItemView.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SomaCellItemVO somaCellItemVO2 = somaCellItemVO;
                if (i4 == 0) {
                    SomaCellItemComponentViewKt.FlutterError(somaCellItemVO2, somaCellItemView);
                    return;
                }
                SomaCellItemComponentViewKt.FlutterError(somaCellItemVO2, somaCellItemView);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtils(br.com.xpinc.commons.xpuzzle.components.model.SomaCellItemVO r7, com.xpinc.soma.cells.SomaCellItemView r8) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt.ColorUtils(br.com.xpinc.commons.xpuzzle.components.model.SomaCellItemVO, com.xpinc.soma.cells.SomaCellItemView):void");
    }

    public static final void ColorUtils(final SomaCellItemView somaCellItemView, final XPuzzleStyle xPuzzleStyle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCellItemView, "");
        somaCellItemView.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SomaCellItemComponentViewKt.FlutterError(somaCellItemView, xPuzzleStyle);
                int i5 = ColorUtilsCompanion + 59;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032 A[PHI: r5
      0x0032: PHI (r5v4 com.xpinc.soma.cells.SomaCellItemView) = (r5v1 com.xpinc.soma.cells.SomaCellItemView), (r5v5 com.xpinc.soma.cells.SomaCellItemView) binds: [B:8:0x0022, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r5
      0x0024: PHI (r5v2 com.xpinc.soma.cells.SomaCellItemView) = (r5v1 com.xpinc.soma.cells.SomaCellItemView), (r5v5 com.xpinc.soma.cells.SomaCellItemView) binds: [B:8:0x0022, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(com.xpinc.soma.cells.SomaCellItemView r5, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt.ColorUtilsCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            android.view.View r5 = (android.view.View) r5
            r1 = 64
            int r1 = r1 / 0
            if (r6 == 0) goto L32
            goto L24
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            android.view.View r5 = (android.view.View) r5
            if (r6 == 0) goto L32
        L24:
            java.lang.String r1 = r6.getBackgroundColor()
            int r3 = br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt.ColorUtilsCompanion
            int r3 = r3 + 11
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt.ColorUtils = r4
            int r3 = r3 % r0
            goto L33
        L32:
            r1 = r2
        L33:
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtils(r5, r1)
            if (r6 == 0) goto L45
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds r2 = r6.getBounds()
            int r6 = br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt.ColorUtils
            int r6 = r6 + 61
            int r1 = r6 % 128
            br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt.ColorUtilsCompanion = r1
            int r6 = r6 % r0
        L45:
            br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt.ColorUtilsCompanion(r5, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt.IsEnabledMessageCompanion(com.xpinc.soma.cells.SomaCellItemView, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle):void");
    }

    public static /* synthetic */ void FlutterError(SomaCellItemVO somaCellItemVO, SomaCellItemView somaCellItemView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(somaCellItemVO, somaCellItemView);
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(SomaCellItemView somaCellItemView, XPuzzleStyle xPuzzleStyle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaCellItemView, xPuzzleStyle);
        int i4 = ColorUtils + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
