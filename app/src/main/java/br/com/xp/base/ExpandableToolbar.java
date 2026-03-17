package br.com.xp.base;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.SimpleAdditionalDataAdapter;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanion;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use ExpandableToolbarMvvm instead")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J!\u0010\r\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00118\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\t\u0010\u0012"}, d2 = {"Lbr/com/xp/base/ExpandableToolbar;", "Lbr/com/xp/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "", "", "ColorUtilsCompanion", "(Ljava/util/List;)V", "b_", "(Ljava/lang/String;)V", "", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ExpandableToolbar extends BaseActivity {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean IsEnabledMessageCompanion;
    private static final byte[] $$c = {67, 42, 120, -124};
    private static final int $$f = 197;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {91, -58, Ascii.SI, 116, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 239;
    private static int FlutterError = 0;
    private static int ColorUtils = 1;
    private static long IsEnabledMessageCompanion = -6805261028329755189L;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(byte r6, byte r7, int r8) {
        /*
            int r6 = r6 * 4
            int r0 = r6 + 1
            int r8 = r8 * 2
            int r8 = 99 - r8
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r1 = br.com.xp.base.ExpandableToolbar.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            r4 = r1[r7]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r7 = -r7
            int r8 = r8 + 1
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.base.ExpandableToolbar.$$g(byte, byte, int):java.lang.String");
    }

    private static void a(short s, int i, int i2, Object[] objArr) {
        int i3 = i + 4;
        byte[] bArr = $$a;
        int i4 = 73 - (i2 * 3);
        byte[] bArr2 = new byte[s + 10];
        int i5 = s + 9;
        int i6 = -1;
        if (bArr == null) {
            i4 += -i5;
        }
        while (true) {
            i6++;
            bArr2[i6] = (byte) i4;
            if (i6 == i5) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i3++;
                i4 += -bArr[i3];
            }
        }
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanion wakelockPlusApiCompanion = new WakelockPlusApiCompanion();
        char[] cArrIsEnabledMessage = WakelockPlusApiCompanion.IsEnabledMessage(IsEnabledMessageCompanion ^ (-1117065236237390306L), cArr, i);
        wakelockPlusApiCompanion.IsEnabledMessageCompanion = 4;
        while (wakelockPlusApiCompanion.IsEnabledMessageCompanion < cArrIsEnabledMessage.length) {
            int i3 = $11 + 117;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            wakelockPlusApiCompanion.FlutterError = wakelockPlusApiCompanion.IsEnabledMessageCompanion - 4;
            int i5 = wakelockPlusApiCompanion.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Long.valueOf(cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion] ^ cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion % 4]), Long.valueOf(wakelockPlusApiCompanion.FlutterError), Long.valueOf(IsEnabledMessageCompanion)};
                Object objColorUtils = ICustomTabsService.ColorUtils(557098457);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (54901 - (Process.myPid() >> 22)), ImageFormat.getBitsPerPixel(0) + 604, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 35, -628672483, false, $$g(b, b2, b2), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrIsEnabledMessage[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {wakelockPlusApiCompanion, wakelockPlusApiCompanion};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1617390644);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (38271 - ((byte) KeyEvent.getModifierMetaStateMask())), MotionEvent.axisFromString("") + 2763, 40 - ((byte) KeyEvent.getModifierMetaStateMask()), -1680543248, false, $$g(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str = new String(cArrIsEnabledMessage, 4, cArrIsEnabledMessage.length - 4);
        int i6 = $11 + 69;
        $10 = i6 % 128;
        int i7 = i6 % 2;
        objArr[0] = str;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle p0) {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        setSupportActionBar((Toolbar) findViewById(R.id.ToggleMessageCompanion));
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            int gidForName = Process.getGidForName("") + 873;
            int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0');
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[2], bArr[8], bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, gidForName, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(1 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), new char[]{40614, 40647, 41791, 8324, 6300, 8018, 21298, 55359, 37277, 12415, 3590, 51663, 32865, 305, 16096, 63814, 45859, 4765, 11598, 59948, 41883, 25177, 23562, 39826, 53857, 29485}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_search_bar_search).substring(1, 2).length(), new char[]{18679, 18578, 1562, 34211, 23213, 23910, 42946, 11469, 18384, 38230, 19511, 15683, 22074, 41990, 31891, 3473, 25954, 47014, 28526}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cMyTid = (char) (Process.myTid() >> 22);
            int packedPositionGroup = 872 - ExpandableListView.getPackedPositionGroup(0L);
            int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[15], bArr2[12], bArr2[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, packedPositionGroup, fadingEdgeLength, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int i4 = 872 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                int iAxisFromString = MotionEvent.axisFromString("") + 36;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[18], (byte) ($$b & 48), bArr3[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, i4, iAxisFromString, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 429919513;
            int i7 = ((1483724020 + (((~((-280287309) | iCodePointAt)) | 875303224) * (-366))) + (((~(iCodePointAt | (-9488453))) | 604504368) * 366)) - 1308549270;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            int i10 = FlutterError + 13;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 17, new char[]{17209, 17235, 45362, 12934, 16345, 14341, 37643, 6165, 19523, 8823, 10566, 2486, 24054, 4961, 6616, 14677, 28342, 151, 2586, 10781}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(View.MeasureSpec.getMode(0) + 1, new char[]{14094, 14183, 42020, 10133, 50744, 49655, 36724, 1125, 14382, 14180, 53426, 5598, 10734, 1592, 57369, 9531, 6833, 5530, 62458, 13930}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {334556254};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1188, Drawable.resolveOpacity(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1308549270, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    int offsetAfter = 872 - TextUtils.getOffsetAfter("", 0);
                    int maximumFlingVelocity = 35 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[18], (byte) ($$b & 48), bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), offsetAfter, maximumFlingVelocity, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (Process.getGidForName("") + 1), 1090 - (KeyEvent.getMaxKeyCode() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[18], (byte) (48 & $$b), bArr5[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, iIndexOf2, iResolveSizeAndState, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 34, new char[]{40614, 40647, 41791, 8324, 6300, 8018, 21298, 55359, 37277, 12415, 3590, 51663, 32865, 305, 16096, 63814, 45859, 4765, 11598, 59948, 41883, 25177, 23562, 39826, 53857, 29485}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fallback_menu_item_share_link).substring(7, 8).length(), new char[]{18679, 18578, 1562, 34211, 23213, 23910, 42946, 11469, 18384, 38230, 19511, 15683, 22074, 41990, 31891, 3473, 25954, 47014, 28526}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char offsetAfter2 = (char) TextUtils.getOffsetAfter("", 0);
                        int i12 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                        int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[15], bArr6[12], bArr6[18], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter2, i12, maximumDrawingCacheSize, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cMyTid2 = (char) (Process.myTid() >> 22);
                        int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
                        int i13 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[2], bArr7[8], bArr7[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid2, packedPositionType, i13, 573025130, false, (String) objArr17[0], null);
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
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 == i14) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int mode = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getMode();
            int i19 = ~((-83954694) | mode);
            int i20 = ~mode;
            int i21 = i16 + 1128523253 + ((i19 | (~((-718442825) | i20))) * 497) + (((~(mode | (-718442825))) | (~((-353193016) | i20)) | 269238322) * 497);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr18[0])[0] = i23 ^ (i23 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                for (String str : strArr3) {
                    arrayList.add(str);
                }
            }
            int[] iArr = new int[i15];
            int i24 = i15 - 1;
            iArr[i24] = 1;
            Toast.makeText((Context) null, iArr[((i15 * i24) % 2) - 1], 1).show();
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i25 = ((int[]) objArr[0])[0];
            int i26 = ((int[]) objArr[2])[0];
            int i27 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iCodePointAt2 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_error_message).substring(7, 8).codePointAt(0) - 349494767;
            int i28 = i25 + 1560114230 + ((~((~iCodePointAt2) | (-536870929))) * 433) + (((~((-350123244) | iCodePointAt2)) | (-805467290)) * (-433)) + (((~(iCodePointAt2 | (-805467290))) | (-886994172)) * 433);
            int i29 = (i28 << 13) ^ i28;
            int i30 = i29 ^ (i29 >>> 17);
            ((int[]) objArr19[0])[0] = i30 ^ (i30 << 5);
        }
        ((ImageView) findViewById(R.id.WakelockPlusApi)).setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.base.ExpandableToolbar$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i31 = 2 % 2;
                int i32 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i32 % 128;
                if (i32 % 2 == 0) {
                    ExpandableToolbar.$r8$lambda$9DWq6oSzdcXkXSZKA595xkZ6o8E(this.FlutterError, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ExpandableToolbar.$r8$lambda$9DWq6oSzdcXkXSZKA595xkZ6o8E(this.FlutterError, view);
                int i33 = ColorUtilsCompanion + 31;
                IsEnabledMessageCompanion = i33 % 128;
                int i34 = i33 % 2;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        r3.IsEnabledMessageCompanion();
        r3 = br.com.xp.base.ExpandableToolbar.ColorUtils + 69;
        br.com.xp.base.ExpandableToolbar.FlutterError = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if ((r3 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (r3.IsEnabledMessageCompanion != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r3.IsEnabledMessageCompanion != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        r3.IsEnabledMessage();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtilsCompanion(br.com.xp.base.ExpandableToolbar r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.base.ExpandableToolbar.FlutterError
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xp.base.ExpandableToolbar.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r3.IsEnabledMessageCompanion
            r2 = 9
            int r2 = r2 / 0
            if (r1 == 0) goto L27
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r3.IsEnabledMessageCompanion
            if (r1 == 0) goto L27
        L23:
            r3.IsEnabledMessage()
            return
        L27:
            r3.IsEnabledMessageCompanion()
            int r3 = br.com.xp.base.ExpandableToolbar.ColorUtils
            int r3 = r3 + 69
            int r1 = r3 % 128
            br.com.xp.base.ExpandableToolbar.FlutterError = r1
            int r3 = r3 % r0
            if (r3 != 0) goto L36
            return
        L36:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.base.ExpandableToolbar.ColorUtilsCompanion(br.com.xp.base.ExpandableToolbar):void");
    }

    private void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = !this.IsEnabledMessageCompanion;
        View viewFindViewById = findViewById(R.id.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        KotlinExtensionsKt.FlutterError(viewFindViewById);
        ((ImageView) findViewById(R.id.WakelockPlusApi)).animate().rotation(0.0f);
        int i4 = FlutterError + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = !this.IsEnabledMessageCompanion;
        View viewFindViewById = findViewById(R.id.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        KotlinExtensionsKt.FlutterError((LinearLayout) viewFindViewById);
        ((ImageView) findViewById(R.id.WakelockPlusApi)).animate().rotation(45.0f);
        int i4 = ColorUtils + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(List<? extends List<String>> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleAdditionalDataAdapter simpleAdditionalDataAdapter = new SimpleAdditionalDataAdapter(p0, 0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.IsEnabledMessage);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(simpleAdditionalDataAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r1
      0x0027: PHI (r1v5 androidx.appcompat.app.ActionBar) = (r1v4 androidx.appcompat.app.ActionBar), (r1v7 androidx.appcompat.app.ActionBar) binds: [B:8:0x0025, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b_(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.base.ExpandableToolbar.FlutterError
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xp.base.ExpandableToolbar.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            androidx.appcompat.app.ActionBar r1 = r4.getSupportActionBar()
            r2 = 97
            int r2 = r2 / 0
            if (r1 == 0) goto L35
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            androidx.appcompat.app.ActionBar r1 = r4.getSupportActionBar()
            if (r1 == 0) goto L35
        L27:
            int r2 = br.com.xp.base.ExpandableToolbar.FlutterError
            int r2 = r2 + 53
            int r3 = r2 % 128
            br.com.xp.base.ExpandableToolbar.ColorUtils = r3
            int r2 = r2 % r0
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r1.IsEnabledMessage(r5)
        L35:
            int r5 = br.com.xp.base.ExpandableToolbar.ColorUtils
            int r5 = r5 + 113
            int r1 = r5 % 128
            br.com.xp.base.ExpandableToolbar.FlutterError = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L41
            return
        L41:
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.base.ExpandableToolbar.b_(java.lang.String):void");
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char defaultSize = (char) View.getDefaultSize(0, 0);
            int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            int iGreen = 35 - Color.green(0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[2], bArr[8], bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, fadingEdgeLength, iGreen, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.face_or_screen_lock_prompt_message).substring(0, 4).codePointAt(1) + PaymentManager.ERROR_INTERNAL_ADDRESS_UPDATED, new char[]{40614, 40647, 41791, 8324, 6300, 8018, 21298, 55359, 37277, 12415, 3590, 51663, 32865, 305, 16096, 63814, 45859, 4765, 11598, 59948, 41883, 25177, 23562, 39826, 53857, 29485}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(1 - View.MeasureSpec.makeMeasureSpec(0, 0), new char[]{18679, 18578, 1562, 34211, 23213, 23910, 42946, 11469, 18384, 38230, 19511, 15683, 22074, 41990, 31891, 3473, 25954, 47014, 28526}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
            int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
            int i2 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[15], bArr2[12], bArr2[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, edgeSlop, i2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = ColorUtils + 19;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                int iRed = 872 - Color.red(0);
                int mirror = 'S' - AndroidCharacter.getMirror('0');
                byte[] bArr3 = $$a;
                byte b = bArr3[18];
                byte b2 = (byte) (48 & $$b);
                byte b3 = bArr3[11];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, iRed, mirror, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = (int) Runtime.getRuntime().totalMemory();
            int i8 = ~i7;
            int i9 = ((((-309326716) + ((545392992 | i8) * (-192))) + (((~((-459141139) | i8)) | 151056402) * (-384))) + (((~(i7 | 1004534130)) | ((~(i8 | (-308084737))) | (~((-151056403) | i7)))) * 192)) - 1123122760;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            int i12 = ColorUtils + 119;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 34, new char[]{17209, 17235, 45362, 12934, 16345, 14341, 37643, 6165, 19523, 8823, 10566, 2486, 24054, 4961, 6616, 14677, 28342, 151, 2586, 10781}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 34, new char[]{14094, 14183, 42020, 10133, 50744, 49655, 36724, 1125, 14382, 14180, 53426, 5598, 10734, 1592, 57369, 9531, 6833, 5530, 62458, 13930}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1967787115};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), (Process.myTid() >> 22) + 1188, 32 - Process.getGidForName(""), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1123122760, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                    int i14 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[18], (byte) ($$b & 48), bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, doubleTapTimeout, i14, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.MeasureSpec.getMode(0), TextUtils.indexOf((CharSequence) "", '0', 0) + 1091, 52 - TextUtils.indexOf("", "")), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
                    int i15 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 871;
                    int iBlue = 35 - Color.blue(0);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[18], (byte) ($$b & 48), bArr5[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, i15, iBlue, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((ViewConfiguration.getEdgeSlop() >> 16) + 1, new char[]{40614, 40647, 41791, 8324, 6300, 8018, 21298, 55359, 37277, 12415, 3590, 51663, 32865, 305, 16096, 63814, 45859, 4765, 11598, 59948, 41883, 25177, 23562, 39826, 53857, 29485}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.nav_app_bar_navigate_up_description).substring(0, 3).codePointAt(0) - 77, new char[]{18679, 18578, 1562, 34211, 23213, 23910, 42946, 11469, 18384, 38230, 19511, 15683, 22074, 41990, 31891, 3473, 25954, 47014, 28526}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                        int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int deadChar = KeyEvent.getDeadChar(0, 0) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[15], bArr6[12], bArr6[18], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, scrollDefaultDelay, deadChar, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char deadChar2 = (char) KeyEvent.getDeadChar(0, 0);
                        int i16 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int offsetBefore = TextUtils.getOffsetBefore("", 0) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[2], bArr7[8], bArr7[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(deadChar2, i16, offsetBefore, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    c = 3;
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
        int i17 = ((int[]) objArr[c])[0];
        int i18 = ((int[]) objArr[2])[0];
        if (i18 != i17) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    int i19 = FlutterError + 113;
                    ColorUtils = i19 % 128;
                    int i20 = i19 % 2;
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i18));
        }
        int i21 = FlutterError + 51;
        ColorUtils = i21 % 128;
        int i22 = i21 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i23 = ((int[]) objArr[0])[0];
        int i24 = ((int[]) objArr[2])[0];
        int i25 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iMyUid = Process.myUid();
        int i26 = i23 + 1165785244 + (((~(332295744 | iMyUid)) | 537923844) * (-140)) + ((~(870219588 | iMyUid)) * 70) + (((~(iMyUid | 823294788)) | 584848644) * 70);
        int i27 = (i26 << 13) ^ i26;
        int i28 = i27 ^ (i27 >>> 17);
        ((int[]) objArr18[0])[0] = i28 ^ (i28 << 5);
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = FlutterError + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(ExpandableToolbar expandableToolbar, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(expandableToolbar);
            } else {
                ColorUtilsCompanion(expandableToolbar);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void $r8$lambda$9DWq6oSzdcXkXSZKA595xkZ6o8E(ExpandableToolbar expandableToolbar, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(expandableToolbar, view);
        int i4 = ColorUtils + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
