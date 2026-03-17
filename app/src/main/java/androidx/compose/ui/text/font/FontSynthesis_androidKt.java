package androidx.compose.ui.text.font;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/font/FontSynthesis;", "", "p0", "Landroidx/compose/ui/text/font/Font;", "p1", "Landroidx/compose/ui/text/font/FontWeight;", "p2", "Landroidx/compose/ui/text/font/FontStyle;", "p3", "IsEnabledMessage", "(ILjava/lang/Object;Landroidx/compose/ui/text/font/Font;Landroidx/compose/ui/text/font/FontWeight;I)Ljava/lang/Object;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FontSynthesis_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object IsEnabledMessage(int r5, java.lang.Object r6, androidx.compose.ui.text.font.Font r7, androidx.compose.ui.text.font.FontWeight r8, int r9) {
        /*
            boolean r0 = r6 instanceof android.graphics.Typeface
            if (r0 != 0) goto L5
            return r6
        L5:
            boolean r0 = androidx.compose.ui.text.font.FontSynthesis.ColorUtilsCompanion(r5)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L3d
            androidx.compose.ui.text.font.FontWeight r0 = r7.getColorUtilsCompanion()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 != 0) goto L3d
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.INSTANCE
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.AndroidFontUtils_androidKt.ColorUtilsCompanion()
            int r3 = r8.FlutterError
            int r0 = r0.FlutterError
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r3, r0)
            if (r0 < 0) goto L3d
            androidx.compose.ui.text.font.FontWeight r0 = r7.getColorUtilsCompanion()
            androidx.compose.ui.text.font.FontWeight$Companion r3 = androidx.compose.ui.text.font.FontWeight.INSTANCE
            androidx.compose.ui.text.font.FontWeight r3 = androidx.compose.ui.text.font.AndroidFontUtils_androidKt.ColorUtilsCompanion()
            int r0 = r0.FlutterError
            int r3 = r3.FlutterError
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r0, r3)
            if (r0 >= 0) goto L3d
            r0 = r2
            goto L3e
        L3d:
            r0 = r1
        L3e:
            boolean r5 = androidx.compose.ui.text.font.FontSynthesis.IsEnabledMessageCompanion(r5)
            if (r5 == 0) goto L50
            int r5 = r7.getIsEnabledMessageCompanion()
            boolean r5 = androidx.compose.ui.text.font.FontStyle.IsEnabledMessageCompanion(r9, r5)
            if (r5 != 0) goto L50
            r5 = r2
            goto L51
        L50:
            r5 = r1
        L51:
            if (r5 != 0) goto L56
            if (r0 != 0) goto L56
            return r6
        L56:
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r3 >= r4) goto L77
            if (r5 == 0) goto L6c
            androidx.compose.ui.text.font.FontStyle$Companion r5 = androidx.compose.ui.text.font.FontStyle.INSTANCE
            int r5 = androidx.compose.ui.text.font.FontStyle.Companion.FlutterError()
            boolean r5 = androidx.compose.ui.text.font.FontStyle.IsEnabledMessageCompanion(r9, r5)
            if (r5 != 0) goto L6b
            goto L6c
        L6b:
            r1 = r2
        L6c:
            int r5 = androidx.compose.ui.text.font.AndroidFontUtils_androidKt.ColorUtilsCompanion(r0, r1)
            android.graphics.Typeface r6 = (android.graphics.Typeface) r6
            android.graphics.Typeface r5 = android.graphics.Typeface.create(r6, r5)
            goto La9
        L77:
            if (r0 == 0) goto L7e
            int r8 = r8.getFlutterError()
            goto L86
        L7e:
            androidx.compose.ui.text.font.FontWeight r8 = r7.getColorUtilsCompanion()
            int r8 = r8.getFlutterError()
        L86:
            if (r5 == 0) goto L93
            androidx.compose.ui.text.font.FontStyle$Companion r5 = androidx.compose.ui.text.font.FontStyle.INSTANCE
            int r5 = androidx.compose.ui.text.font.FontStyle.Companion.FlutterError()
            boolean r5 = androidx.compose.ui.text.font.FontStyle.IsEnabledMessageCompanion(r9, r5)
            goto La1
        L93:
            int r5 = r7.getIsEnabledMessageCompanion()
            androidx.compose.ui.text.font.FontStyle$Companion r7 = androidx.compose.ui.text.font.FontStyle.INSTANCE
            int r7 = androidx.compose.ui.text.font.FontStyle.Companion.FlutterError()
            boolean r5 = androidx.compose.ui.text.font.FontStyle.IsEnabledMessageCompanion(r5, r7)
        La1:
            androidx.compose.ui.text.font.TypefaceHelperMethodsApi28 r7 = androidx.compose.ui.text.font.TypefaceHelperMethodsApi28.INSTANCE
            android.graphics.Typeface r6 = (android.graphics.Typeface) r6
            android.graphics.Typeface r5 = r7.FlutterError(r6, r8, r5)
        La9:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.FontSynthesis_androidKt.IsEnabledMessage(int, java.lang.Object, androidx.compose.ui.text.font.Font, androidx.compose.ui.text.font.FontWeight, int):java.lang.Object");
    }
}
