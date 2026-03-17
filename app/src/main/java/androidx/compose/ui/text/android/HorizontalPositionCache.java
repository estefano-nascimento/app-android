package androidx.compose.ui.text.android;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/text/android/HorizontalPositionCache;", "", "Landroidx/compose/ui/text/android/TextLayout;", "p0", "<init>", "(Landroidx/compose/ui/text/android/TextLayout;)V", "", "", "p1", "p2", "p3", "", "IsEnabledMessage", "(IZZZ)F", "I", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "FlutterError", "Landroidx/compose/ui/text/android/TextLayout;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HorizontalPositionCache {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextLayout IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtils = -1;

    public HorizontalPositionCache(TextLayout textLayout) {
        this.IsEnabledMessage = textLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float IsEnabledMessage(int r6, boolean r7, boolean r8, boolean r9) {
        /*
            r5 = this;
            r0 = 0
            r1 = 1
            if (r7 == 0) goto L22
            androidx.compose.ui.text.android.TextLayout r2 = r5.IsEnabledMessage
            android.text.Layout r2 = r2.getWakelockPlusApiCompanion()
            int r2 = androidx.compose.ui.text.android.LayoutCompatKt.IsEnabledMessageCompanion(r2, r6, r7)
            androidx.compose.ui.text.android.TextLayout r3 = r5.IsEnabledMessage
            android.text.Layout r3 = r3.WakelockPlusApiCompanion
            int r3 = r3.getLineStart(r2)
            androidx.compose.ui.text.android.TextLayout r4 = r5.IsEnabledMessage
            int r2 = r4.IsEnabledMessage(r2)
            if (r6 == r3) goto L20
            if (r6 != r2) goto L22
        L20:
            r2 = r1
            goto L23
        L22:
            r2 = r0
        L23:
            if (r9 == 0) goto L2b
            if (r2 == 0) goto L29
            r2 = r0
            goto L30
        L29:
            r2 = r1
            goto L30
        L2b:
            if (r2 == 0) goto L2f
            r2 = 2
            goto L30
        L2f:
            r2 = 3
        L30:
            int r3 = r6 * 4
            int r3 = r3 + r2
            int r2 = r5.ColorUtils
            if (r2 != r3) goto L3a
            float r6 = r5.IsEnabledMessageCompanion
            return r6
        L3a:
            r2 = 0
            if (r9 == 0) goto L57
            androidx.compose.ui.text.android.TextLayout r9 = r5.IsEnabledMessage
            androidx.compose.ui.text.android.LayoutHelper r0 = r9.ColorUtils()
            float r7 = r0.IsEnabledMessageCompanion(r6, r1, r7)
            android.text.Layout r0 = r9.WakelockPlusApiCompanion
            int r6 = r0.getLineForOffset(r6)
            int r0 = r9.ArtificialStackFrames
            int r0 = r0 - r1
            if (r6 != r0) goto L72
            float r6 = r9.WakelockPlusApiCompanioncodec2
            float r9 = r9.ICustomTabsCallbackDefault
            goto L70
        L57:
            androidx.compose.ui.text.android.TextLayout r9 = r5.IsEnabledMessage
            androidx.compose.ui.text.android.LayoutHelper r4 = r9.ColorUtils()
            float r7 = r4.IsEnabledMessageCompanion(r6, r0, r7)
            android.text.Layout r0 = r9.WakelockPlusApiCompanion
            int r6 = r0.getLineForOffset(r6)
            int r0 = r9.ArtificialStackFrames
            int r0 = r0 - r1
            if (r6 != r0) goto L72
            float r6 = r9.WakelockPlusApiCompanioncodec2
            float r9 = r9.ICustomTabsCallbackDefault
        L70:
            float r2 = r6 + r9
        L72:
            float r7 = r7 + r2
            if (r8 == 0) goto L79
            r5.ColorUtils = r3
            r5.IsEnabledMessageCompanion = r7
        L79:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.android.HorizontalPositionCache.IsEnabledMessage(int, boolean, boolean, boolean):float");
    }
}
