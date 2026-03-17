package com.auth0.android.provider;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u000eR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0015\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lcom/auth0/android/provider/AuthenticationActivity;", "Landroid/app/Activity;", "<init>", "()V", "", "p0", "p1", "Landroid/content/Intent;", "p2", "", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/os/Bundle;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onSaveInstanceState", "Lcom/auth0/android/provider/CustomTabsController;", "ColorUtilsCompanion", "Lcom/auth0/android/provider/CustomTabsController;", "ColorUtils", "", "FlutterError", "Z", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class AuthenticationActivity extends Activity {
    private static char ColorUtils;
    private static char IsEnabledMessage;
    private static char IsEnabledMessageCompanion;
    private static int ToggleMessage;
    private static char WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private CustomTabsController ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;
    private static final byte[] $$c = {118, 16, -114, Ascii.SO};
    private static final int $$d = 161;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {125, 60, 78, -16, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 89;
    private static int WakelockPlusApi = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, short r7, byte r8) {
        /*
            int r8 = r8 * 4
            int r8 = 4 - r8
            int r7 = r7 * 2
            int r7 = 107 - r7
            byte[] r0 = com.auth0.android.provider.AuthenticationActivity.$$c
            int r6 = r6 * 2
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r8
            r4 = r2
            goto L2d
        L16:
            r3 = r2
            r5 = r8
            r8 = r7
            r7 = r5
        L1a:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2d:
            int r7 = -r7
            int r8 = r8 + r7
            int r7 = r3 + 1
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.auth0.android.provider.AuthenticationActivity.$$e(short, short, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 37 - r6
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r0 = 25 - r8
            byte[] r1 = com.auth0.android.provider.AuthenticationActivity.$$a
            byte[] r0 = new byte[r0]
            int r8 = 24 - r8
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2f
        L17:
            r3 = r2
        L18:
            r5 = r7
            r7 = r6
            r6 = r5
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L28:
            r4 = r1[r7]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r5
        L2f:
            int r6 = r6 + 1
            int r4 = -r4
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.auth0.android.provider.AuthenticationActivity.a(int, byte, short, java.lang.Object[]):void");
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            super.onNewIntent(p0);
            setIntent(p0);
        } else {
            super.onNewIntent(p0);
            setIntent(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        if (p1 == 0) {
            p2 = new Intent();
            int i2 = WakelockPlusApi + 97;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 3 / 5;
            }
        }
        WebAuthProvider webAuthProvider = WebAuthProvider.INSTANCE;
        WebAuthProvider.IsEnabledMessage(p2);
        finish();
        int i4 = WakelockPlusApi + 31;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onSaveInstanceState(p0);
            p0.putBoolean("com.auth0.android.EXTRA_INTENT_LAUNCHED", this.ColorUtilsCompanion);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onSaveInstanceState(p0);
            p0.putBoolean("com.auth0.android.EXTRA_INTENT_LAUNCHED", this.ColorUtilsCompanion);
            int i3 = 49 / 0;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        if (p0 != null) {
            int i2 = Messages_gKt + 27;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtilsCompanion = p0.getBoolean("com.auth0.android.EXTRA_INTENT_LAUNCHED", false);
        }
        int i4 = Messages_gKt + 17;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i4 = $11 + 59;
            $10 = i4 % 128;
            int i5 = 58224;
            if (i4 % 2 != 0) {
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                i2 = 1;
            } else {
                cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
                i2 = 0;
            }
            while (i2 < 16) {
                char c = cArr3[1];
                char c2 = cArr3[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i5) ^ ((c2 << 4) + ((char) (((long) IsEnabledMessage) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(WakelockPlusApiCompanion)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 907 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.lastIndexOf("", '0', 0, 0) + 38, 418503545, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf((cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) IsEnabledMessageCompanion) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(ColorUtils)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getLongPressTimeout() >> 16) + 907, Color.argb(0, 0, 0, 0) + 37, 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i2++;
                    int i6 = $10 + 97;
                    $11 = i6 % 128;
                    int i7 = i6 % 2;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr3[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr3[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 47, Drawable.resolveOpacity(0, 0) + 27, -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x055b, code lost:
    
        if (r2.getExtras() == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0562, code lost:
    
        if (r2.getExtras() == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0564, code lost:
    
        finish();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0567, code lost:
    
        return;
     */
    /* JADX WARN: Type inference failed for: r2v58, types: [boolean, int] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onResume() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.auth0.android.provider.AuthenticationActivity.onResume():void");
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onDestroy();
            obj.hashCode();
            throw null;
        }
        super.onDestroy();
        CustomTabsController customTabsController = this.ColorUtils;
        if (customTabsController != null) {
            Intrinsics.checkNotNull(customTabsController);
            Context context = customTabsController.IsEnabledMessageCompanion.get();
            if (customTabsController.IsEnabledMessage && context != null) {
                int i3 = WakelockPlusApi + 101;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
                context.unbindService(customTabsController);
                customTabsController.IsEnabledMessage = false;
                int i5 = Messages_gKt + 77;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
            }
            this.ColorUtils = null;
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 35;
            byte[] bArr = $$a;
            byte b = bArr[34];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cArgb, maxKeyCode, iCombineMeasuredStates, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(TextUtils.getCapsMode("", 0, 0) + 22, new char[]{63650, 22484, 30535, 29911, 11154, 24630, 61666, 48242, 22457, 39186, 55739, 10973, 18177, 24707, 908, 46169, 34059, 16932, 34687, 10849, 22198, 686}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, new char[]{64150, 60171, 41454, 11396, 10993, 7421, 12024, 21018, 1504, 5388, 7120, 58863, 43505, 58542, 53529, 33467}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
            int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0);
            int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[29], bArr2[18], bArr2[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, iLastIndexOf, iMakeMeasureSpec, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = WakelockPlusApi + 63;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 872;
                int defaultSize = View.getDefaultSize(0, 0) + 35;
                byte[] bArr3 = $$a;
                byte b3 = bArr3[15];
                byte b4 = bArr3[11];
                byte b5 = bArr3[7];
                Object[] objArr6 = new Object[1];
                a(b3, b4, b5, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, fadingEdgeLength, defaultSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i6 = (~((-971371524) | iIdentityHashCode)) | 148960257;
            int i7 = ~((~iIdentityHashCode) | 1006630275);
            int i8 = (((-1847532710) + ((i6 | i7) * (-470))) + (((~(iIdentityHashCode | (-822411267))) | i7) * 470)) - 1701798851;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) - 82, new char[]{46184, 26491, 47593, 64630, 15208, 26660, 63650, 22484, 47513, 33909, 53417, 11319, 59825, 51221, 44451, 26979}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_poll_after_selection).substring(0, 6).codePointAt(5) - 16, new char[]{9882, 4684, 43734, 62816, 41319, 13191, 49450, 11303, 20793, 2979, 20507, 23425, 12037, 61789, 22672, 28721}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1649412290};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getMode(0), View.resolveSizeAndState(0, 0, 0) + 1188, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1701798851, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    int i11 = 872 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    int iRed = Color.red(0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[15], bArr4[11], bArr4[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, i11, iRed, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), View.MeasureSpec.getSize(0) + 1090, Color.blue(0) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cArgb2 = (char) Color.argb(0, 0, 0, 0);
                    int i12 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[15], bArr5[11], bArr5[7], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cArgb2, i12, windowTouchSlop, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) - 92, new char[]{63650, 22484, 30535, 29911, 11154, 24630, 61666, 48242, 22457, 39186, 55739, 10973, 18177, 24707, 908, 46169, 34059, 16932, 34687, 10849, 22198, 686}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(Gravity.getAbsoluteGravity(0, 0) + 15, new char[]{64150, 60171, 41454, 11396, 10993, 7421, 12024, 21018, 1504, 5388, 7120, 58863, 43505, 58542, 53529, 33467}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                        int touchSlop = 35 - (ViewConfiguration.getTouchSlop() >> 8);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[29], bArr6[18], bArr6[23], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, scrollBarSize, touchSlop, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int mirror = 920 - AndroidCharacter.getMirror('0');
                        int iNormalizeMetaState = 35 - KeyEvent.normalizeMetaState(0);
                        byte[] bArr7 = $$a;
                        byte b6 = bArr7[34];
                        byte b7 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        a(b6, b7, b7, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), mirror, iNormalizeMetaState, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i13 = ((int[]) objArr[3])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 == i13) {
            int i15 = WakelockPlusApi + 83;
            Messages_gKt = i15 % 128;
            int i16 = i15 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i17 = ((int[]) objArr[0])[0];
            int i18 = ((int[]) objArr[2])[0];
            int i19 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i20 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigationHidden;
            int i21 = ~i20;
            int i22 = (-1149792172) + (((~(745609588 | i21)) | 269402112) * (-1188));
            int i23 = (~(i20 | (-745609589))) | 269402112;
            int i24 = ~(409980944 | i21);
            int i25 = i17 + i22 + ((i23 | i24) * 594) + (((~((-745609589) | i21)) | 605030756 | i24) * 594);
            int i26 = (i25 << 13) ^ i25;
            int i27 = i26 ^ (i26 >>> 17);
            ((int[]) objArr18[0])[0] = i27 ^ (i27 << 5);
            int i28 = Messages_gKt + 17;
            WakelockPlusApi = i28 % 128;
            int i29 = i28 % 2;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i30 = 0;
            while (i30 < strArr3.length) {
                int i31 = WakelockPlusApi + 81;
                Messages_gKt = i31 % 128;
                if (i31 % 2 == 0) {
                    arrayList.add(strArr3[i30]);
                    i30 += 86;
                } else {
                    arrayList.add(strArr3[i30]);
                    i30++;
                }
            }
        }
        int[] iArr = new int[i14];
        int i32 = i14 - 1;
        iArr[i32] = 1;
        Toast.makeText((Context) null, iArr[((i14 * i32) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i33 = ((int[]) objArr[0])[0];
        int i34 = ((int[]) objArr[2])[0];
        int i35 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i36 = ~iIdentityHashCode2;
        int i37 = (~((-513027963) | i36)) | 412091760 | (~(642562570 | i36));
        int i38 = i33 + 2039583140 + (((~(iIdentityHashCode2 | (-541626369))) | i37) * 590) + (i37 * (-1180)) + (((~((-642562571) | i36)) | (~(i36 | 513027962))) * 590);
        int i39 = (i38 << 13) ^ i38;
        int i40 = i39 ^ (i39 >>> 17);
        ((int[]) objArr19[0])[0] = i40 ^ (i40 << 5);
    }

    static void IsEnabledMessageCompanion() {
        IsEnabledMessageCompanion = (char) 42583;
        ColorUtils = (char) 1910;
        IsEnabledMessage = (char) 12802;
        WakelockPlusApiCompanion = (char) 61111;
    }

    @Override // android.app.Activity
    protected void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        int i5 = WakelockPlusApi + 93;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApi + 7;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        ToggleMessage = 1;
        IsEnabledMessageCompanion();
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessageCompanion + 45;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
