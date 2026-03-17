package x;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.xpinc.xmd.XMD;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 implements b1 {
    private static short[] WakelockPlusApi;
    public final XMD.Environment ColorUtils;
    private static final byte[] $$a = {97, Ascii.DC4, Ascii.DC2, -95};
    private static final int $$b = 229;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int ToggleMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int FlutterError = 1640185121;
    private static int IsEnabledMessageCompanion = -594961592;
    private static int IsEnabledMessage = -1681820490;
    private static byte[] ColorUtilsCompanion = {69, -75, 78, ByteSourceJsonBootstrapper.UTF8_BOM_2, ByteSourceJsonBootstrapper.UTF8_BOM_3, 66, 66, -76, 75, -67, -80, 76, -66, -66, 77, -67, -66, 77, -71, -78, 68, 67, -79, 67, 70, ByteSourceJsonBootstrapper.UTF8_BOM_3, 77, -66, -72, -67, 67, 66, -77, 76, 71, -75, 79, -70, ByteSourceJsonBootstrapper.UTF8_BOM_3, 68, 71, -67, 77, -72, -77, 67, -71, 71, -67, 76, -72, -76, 77, -72, -77, 76, -71, -77, 66, 65, -75, 66, 66, -76, 76, -72, -76, 67, -72, -72, -67, 75, -80, -72, -67, 75, -72, -75, 67, 71, -71, -67, 75, ByteSourceJsonBootstrapper.UTF8_BOM_3, -66, SignedBytes.MAX_POWER_OF_TWO, -71, ByteSourceJsonBootstrapper.UTF8_BOM_3, 65, -72, ByteSourceJsonBootstrapper.UTF8_BOM_3, 77, -66, -72, -67, 79, -72, -79, 78, -70, -80, 79, 70, -77, 78, PSSSigner.TRAILER_IMPLICIT, -66, 68, 70, -71, -67, 68, -72, 71, -67, 67, -72, -72, -67, 65, 69, -78, 68, 70, -66, 67, 66, -77, 65, -71, -66, 67, -71, 71, -67, 79, 68, -75, 75, ByteSourceJsonBootstrapper.UTF8_BOM_2, 71, -67, 67, -72, -67, 75, -66, ByteSourceJsonBootstrapper.UTF8_BOM_3, 65, 66, -75, SignedBytes.MAX_POWER_OF_TWO, -72, -80, 76, -71, -77, 75, -80, -72, -67, SignedBytes.MAX_POWER_OF_TWO, -71, ByteSourceJsonBootstrapper.UTF8_BOM_3, 65, -71, -66, 75, -66, ByteSourceJsonBootstrapper.UTF8_BOM_3, 75, PSSSigner.TRAILER_IMPLICIT, -79, 66, 70, -80, 78, -70, -80, 75, -72, -75, 76, -71, -77, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -79, 75, ByteSourceJsonBootstrapper.UTF8_BOM_3, -66, SignedBytes.MAX_POWER_OF_TWO, -71, ByteSourceJsonBootstrapper.UTF8_BOM_3, 78, PSSSigner.TRAILER_IMPLICIT, -71, -67, 65, 66, -75, SignedBytes.MAX_POWER_OF_TWO, -70, -66, 67, 69, -80, 67, SignedBytes.MAX_POWER_OF_TWO, -75, 67, -67, 79, 69, -76, 77, -71, -78, 68, 79, -75, 78, -67, -72, -67, 78, ByteSourceJsonBootstrapper.UTF8_BOM_2, ByteSourceJsonBootstrapper.UTF8_BOM_3, 79, -79, SignedBytes.MAX_POWER_OF_TWO, -70, -71, -67, 67, 66, -77, 76, 71, -75, 76, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, 78, -66, 71, -67, SignedBytes.MAX_POWER_OF_TWO, -72, -80, 77, -77, 65, 71, -80, 79, 70, -77, 78, -71, -79, 79, -71, -80, 76, -71, -77, 67, -71, 71, -67, 77, -67};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, byte r7, byte r8) {
        /*
            byte[] r0 = x.c1.$$a
            int r8 = r8 * 4
            int r8 = 3 - r8
            int r7 = 116 - r7
            int r6 = r6 * 3
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2a
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2a:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: x.c1.$$c(int, byte, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x01a8 A[PHI: r0
      0x01a8: PHI (r0v9 int) = (r0v8 int), (r0v48 int) binds: [B:41:0x01a6, B:38:0x0194] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01aa A[PHI: r0
      0x01aa: PHI (r0v45 int) = (r0v8 int), (r0v48 int) binds: [B:41:0x01a6, B:38:0x0194] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r24, short r25, byte r26, int r27, int r28, java.lang.Object[] r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.c1.a(int, short, byte, int, int, java.lang.Object[]):void");
    }

    @Override // x.b1
    public final String IsEnabledMessageCompanion() throws Throwable {
        String strIntern;
        int i = 2 % 2;
        if (this.ColorUtils == XMD.Environment.IsEnabledMessageCompanion) {
            Object[] objArr = new Object[1];
            a(View.MeasureSpec.getMode(0) + 2025988904, (short) (ViewConfiguration.getFadingEdgeLength() >> 16), (byte) Color.alpha(0), (-2101318810) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), TextUtils.lastIndexOf("", '0', 0, 0) + 1066061214, objArr);
            strIntern = ((String) objArr[0]).intern();
        } else {
            Object[] objArr2 = new Object[1];
            a(9044 - AndroidCharacter.getMirror('0'), (short) TextUtils.indexOf("", "", 0), (byte) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 2101318669, 1066061206 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr2);
            strIntern = ((String) objArr2[0]).intern();
            int i2 = Messages_gKt + 55;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ToggleMessageCompanion + 33;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // x.b1
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (this.ColorUtils != XMD.Environment.IsEnabledMessageCompanion) {
            return "サ";
        }
        int i4 = Messages_gKt + 63;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return "げ";
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public c1(XMD.Environment environment) {
        Intrinsics.checkNotNullParameter(environment, "");
        this.ColorUtils = environment;
    }
}
