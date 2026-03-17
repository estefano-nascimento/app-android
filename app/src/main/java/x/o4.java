package x;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.dynatrace.android.agent.AdkSettings;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes6.dex */
public final class o4 implements g2 {
    public final Context ColorUtilsCompanion;
    private static final byte[] $$a = {107, -28, -105, 108};
    private static final int $$b = 232;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int ToggleMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static char IsEnabledMessageCompanion = 47842;
    private static char IsEnabledMessage = 46329;
    private static char FlutterError = 12399;
    private static char ColorUtils = 29105;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, byte r7, byte r8) {
        /*
            byte[] r0 = x.o4.$$a
            int r8 = r8 * 4
            int r1 = r8 + 1
            int r7 = r7 * 2
            int r7 = r7 + 4
            int r6 = r6 * 3
            int r6 = 107 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L2a
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2a:
            int r6 = r6 + r7
            int r7 = r3 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: x.o4.$$c(short, byte, byte):java.lang.String");
    }

    @Override // x.g2
    public final h2 FlutterError(j0 j0Var) throws Throwable {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(j0Var, "");
        p4 p4Var = new p4();
        ContentResolver contentResolver = this.ColorUtilsCompanion.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "");
        w0 w0Var = w0.GLOBAL;
        String strIsEnabledMessage = x0.IsEnabledMessage(contentResolver, "development_settings_enabled", w0Var, AdkSettings.PLATFORM_TYPE_MOBILE);
        p4 p4Var2 = p4Var.FlutterError;
        KProperty<Object>[] kPropertyArr = p4.IsEnabledMessage;
        p4Var2.put(kPropertyArr[0].getName(), strIsEnabledMessage);
        ContentResolver contentResolver2 = this.ColorUtilsCompanion.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver2, "");
        p4Var.IsEnabledMessageCompanion.put(kPropertyArr[1].getName(), x0.IsEnabledMessage(contentResolver2, "adb_enabled", w0Var, AdkSettings.PLATFORM_TYPE_MOBILE));
        p4 p4Var3 = p4Var.ColorUtils;
        String name = kPropertyArr[2].getName();
        Object[] objArr = new Object[1];
        a(Drawable.resolveOpacity(0, 0) + 12, new char[]{46538, 14094, 6852, 12281, 22459, 3828, 60407, 7101, 53783, 19725, 56586, 7856}, objArr);
        p4Var3.put(name, ((String) objArr[0]).intern());
        p4 p4Var4 = p4Var.ColorUtilsCompanion;
        String name2 = kPropertyArr[3].getName();
        Object[] objArr2 = new Object[1];
        a(6 - Color.argb(0, 0, 0, 0), new char[]{46538, 14094, 64134, 35228, 42592, 41740}, objArr2);
        p4Var4.put(name2, ((String) objArr2[0]).intern());
        int i2 = ToggleMessageCompanion + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return p4Var;
    }

    private static void a(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            cArr3[i3] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i4 = 58224;
            int i5 = i3;
            while (i5 < 16) {
                int i6 = $11 + 89;
                $10 = i6 % 128;
                int i7 = i6 % 2;
                char c = cArr3[1];
                char c2 = cArr3[i3];
                int i8 = i5;
                int i9 = (c2 + i4) ^ ((c2 << 4) + ((char) (((long) FlutterError) ^ 4302155562274205189L)));
                int i10 = c2 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(ColorUtils);
                    objArr2[2] = Integer.valueOf(i10);
                    objArr2[1] = Integer.valueOf(i9);
                    objArr2[i3] = Integer.valueOf(c);
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                        int threadPriority = ((Process.getThreadPriority(i3) + 20) >> 6) + 907;
                        int longPressTimeout = 37 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        byte b = (byte) i3;
                        byte b2 = b;
                        String str$$c = $$c(b, b2, b2);
                        Class[] clsArr = new Class[4];
                        clsArr[i3] = Integer.TYPE;
                        clsArr[1] = Integer.TYPE;
                        clsArr[2] = Integer.TYPE;
                        clsArr[3] = Integer.TYPE;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, threadPriority, longPressTimeout, 418503545, false, str$$c, clsArr);
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    char[] cArr4 = cArr3;
                    Object[] objArr3 = {Integer.valueOf(cArr3[i3]), Integer.valueOf((cCharValue + i4) ^ ((cCharValue << 4) + ((char) (((long) IsEnabledMessageCompanion) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(IsEnabledMessage)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetBefore("", 0), TextUtils.getOffsetBefore("", 0) + 907, TextUtils.lastIndexOf("", '0', 0) + 38, 418503545, false, $$c(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i4 -= 40503;
                    i5 = i8 + 1;
                    cArr3 = cArr4;
                    i3 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr5 = cArr3;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr5[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr5[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.normalizeMetaState(0), ((byte) KeyEvent.getModifierMetaStateMask()) + 48, 26 - TextUtils.lastIndexOf("", '0', 0), -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            cArr3 = cArr5;
            i3 = 0;
        }
        String str = new String(cArr2, 0, i);
        int i11 = $11 + 83;
        $10 = i11 % 128;
        if (i11 % 2 == 0) {
            objArr[0] = str;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public o4(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
    }
}
