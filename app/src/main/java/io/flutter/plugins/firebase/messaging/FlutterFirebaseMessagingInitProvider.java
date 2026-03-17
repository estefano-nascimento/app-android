package io.flutter.plugins.firebase.messaging;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
public class FlutterFirebaseMessagingInitProvider extends ContentProvider {
    private static final byte[] $$c = {49, Ascii.NAK, Ascii.ETB, -6};
    private static final int $$d = 29;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {97, Ascii.DC4, Ascii.DC2, -95, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 213;
    private static int IsEnabledMessageCompanion = 0;
    private static int ColorUtils = 1;
    private static long ColorUtilsCompanion = 4626249980785337113L;
    private static int FlutterError = -788849190;
    private static char IsEnabledMessage = 8985;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r5, byte r6, byte r7) {
        /*
            byte[] r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingInitProvider.$$c
            int r5 = r5 * 2
            int r1 = 1 - r5
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r7 = 68 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r0[r6]
        L26:
            int r4 = -r4
            int r7 = r7 + r4
            int r6 = r6 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingInitProvider.$$e(int, byte, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, byte r6, byte r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r5 = r5 * 3
            int r5 = 73 - r5
            byte[] r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingInitProvider.$$a
            int r1 = 25 - r6
            byte[] r1 = new byte[r1]
            int r6 = 24 - r6
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            r3 = r0[r7]
        L28:
            int r3 = -r3
            int r5 = r5 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingInitProvider.a(byte, byte, byte, java.lang.Object[]):void");
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachInfo(context, providerInfo);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr2.length;
        char[] cArr4 = new char[length];
        int length2 = cArr.length;
        char[] cArr5 = new char[length2];
        System.arraycopy(cArr2, 0, cArr4, 0, length);
        System.arraycopy(cArr, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        int i3 = $11 + 103;
        $10 = i3 % 128;
        int i4 = i3 % 2;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i5 = $11 + 91;
            $10 = i5 % 128;
            int i6 = i5 % 2;
            try {
                Object[] objArr2 = {iCustomTabsCallbackDefault};
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 807, 35 - Color.blue(0), -1047576528, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                try {
                    Object[] objArr3 = {iCustomTabsCallbackDefault};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 46053), 3119 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 63, -1368802314, false, $$e(b3, b4, (byte) (b4 + 3)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                    try {
                        Object[] objArr4 = {iCustomTabsCallbackDefault, Integer.valueOf(cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718), Integer.valueOf(cArr5[iIntValue])};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                        if (objColorUtils3 == null) {
                            byte b5 = (byte) 0;
                            byte b6 = b5;
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.rgb(0, 0, 0) + 16804615), 1247 - KeyEvent.keyCodeFromString(""), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 6, 2069268111, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                        }
                        ((Method) objColorUtils3).invoke(null, objArr4);
                        try {
                            Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                            Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                            if (objColorUtils4 == null) {
                                byte b7 = (byte) 0;
                                byte b8 = b7;
                                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (64823 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getTouchSlop() >> 8) + 1221, View.combineMeasuredStates(0, 0) + 26, -1308901185, false, $$e(b7, b8, (byte) (b8 + 2)), new Class[]{Integer.TYPE, Integer.TYPE});
                            }
                            cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                            cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                            cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (ColorUtilsCompanion ^ 4626249980785337113L)) ^ ((long) ((int) (((long) FlutterError) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) IsEnabledMessage) ^ 4626249980785337113L))));
                            iCustomTabsCallbackDefault.FlutterError++;
                            int i7 = $10 + 121;
                            $11 = i7 % 128;
                            int i8 = i7 % 2;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                } catch (Throwable th3) {
                    Throwable cause3 = th3.getCause();
                    if (cause3 == null) {
                        throw th3;
                    }
                    throw cause3;
                }
            } catch (Throwable th4) {
                Throwable cause4 = th4.getCause();
                if (cause4 == null) {
                    throw th4;
                }
                throw cause4;
            }
        }
        objArr[0] = new String(cArr6);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    @Override // android.content.ContentProvider
    public boolean onCreate() throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "");
            int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 35;
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iCombineMeasuredStates, packedPositionType, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) KeyEvent.getDeadChar(0, 0), new char[]{0, 0, 0, 0}, TextUtils.getTrimmedLength(""), new char[]{12639, 60926, 47490, 60116}, new char[]{51893, 20188, 1912, 64158, 8194, 63384, 63041, 4308, 17459, 2049, 51854, 4326, 15733, 17747, 8643, 989, 39963, 53873, 58411, 10041, 62281, 11811}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (57774 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), new char[]{0, 0, 0, 0}, (Process.myPid() >> 22) + 1530789409, new char[]{8470, 15870, 44635, 35553}, new char[]{33998, 30210, 6111, 11520, 63289, 59898, 60288, 41472, 23495, 37835, 39923, 28322, 30865, 1949, 25810}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
            int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 872;
            int iRed = 35 - Color.red(0);
            byte[] bArr = $$a;
            byte b3 = bArr[18];
            byte b4 = bArr[23];
            Object[] objArr5 = new Object[1];
            a(b3, b4, (byte) (b4 & 56), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(mirror, iKeyCodeFromString, iRed, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                int packedPositionType2 = 872 - ExpandableListView.getPackedPositionType(0L);
                int scrollDefaultDelay = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                byte[] bArr2 = $$a;
                byte b5 = bArr2[11];
                byte b6 = bArr2[7];
                byte b7 = bArr2[34];
                Object[] objArr6 = new Object[1];
                a(b5, b6, b7, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, packedPositionType2, scrollDefaultDelay, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i2 = ((int[]) objArr7[2])[0];
            int i3 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i4 = (((~((-139249763) | iIdentityHashCode)) | 814743568) * 449) + 1561673090 + (((~((~iIdentityHashCode) | (-139249763))) | 814743568) * 449) + 1309887189;
            int i5 = (i4 << 13) ^ i4;
            int i6 = i5 ^ (i5 >>> 17);
            ((int[]) objArr[0])[0] = i6 ^ (i6 << 5);
            int i7 = ColorUtils + 9;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 51960), new char[]{0, 0, 0, 0}, KeyEvent.normalizeMetaState(0), new char[]{13932, 26642, 63736, 7882}, new char[]{6040, 53613, 26432, 33361, 41850, 4367, 20538, 2741, 5752, 53982, 15241, 28190, 54087, 42680, 57475, 16820}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (30052 - Color.red(0)), new char[]{0, 0, 0, 0}, (-1) - TextUtils.lastIndexOf("", '0'), new char[]{63169, 30568, 25722, 8309}, new char[]{13781, 50983, 60072, 48161, 52495, 14965, 211, 30497, 61062, 22505, 30808, 23250, 30250, 36696, 31167, 10463}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1879546863};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getTrimmedLength(""), ExpandableListView.getPackedPositionChild(0L) + 1189, ExpandableListView.getPackedPositionType(0L) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1309887189, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    int i9 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                    int tapTimeout = 35 - (ViewConfiguration.getTapTimeout() >> 16);
                    byte[] bArr3 = $$a;
                    byte b8 = bArr3[11];
                    byte b9 = bArr3[7];
                    byte b10 = bArr3[34];
                    Object[] objArr12 = new Object[1];
                    a(b8, b9, b10, objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, i9, tapTimeout, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getOffsetAfter("", 0), 1090 - TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getTouchSlop() >> 8) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 872;
                    int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[11], bArr4[7], bArr4[34], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, minimumFlingVelocity, longPressTimeout, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), new char[]{0, 0, 0, 0}, ViewConfiguration.getFadingEdgeLength() >> 16, new char[]{12639, 60926, 47490, 60116}, new char[]{51893, 20188, 1912, 64158, 8194, 63384, 63041, 4308, 17459, 2049, 51854, 4326, 15733, 17747, 8643, 989, 39963, 53873, 58411, 10041, 62281, 11811}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((char) (Color.green(0) + 57774), new char[]{0, 0, 0, 0}, 1530789408 - MotionEvent.axisFromString(""), new char[]{8470, 15870, 44635, 35553}, new char[]{33998, 30210, 6111, 11520, 63289, 59898, 60288, 41472, 23495, 37835, 39923, 28322, 30865, 1949, 25810}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                        int i10 = 873 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        int iIndexOf = TextUtils.indexOf("", "") + 35;
                        byte[] bArr5 = $$a;
                        byte b11 = bArr5[18];
                        byte b12 = bArr5[23];
                        Object[] objArr16 = new Object[1];
                        a(b11, b12, (byte) (b12 & 56), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i10, iIndexOf, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char packedPositionType3 = (char) ExpandableListView.getPackedPositionType(0L);
                        int i11 = 873 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                        byte b13 = $$a[15];
                        byte b14 = b13;
                        Object[] objArr17 = new Object[1];
                        a(b13, b14, b14, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType3, i11, scrollBarSize, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            int i12 = IsEnabledMessageCompanion + 85;
            ColorUtils = i12 % 128;
            for (int i13 = i12 % 2 != 0 ? 0 : 1; i13 < strArr2.length; i13++) {
                arrayList.add(strArr2[i13]);
            }
            throw null;
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i14 = ((int[]) objArr[0])[0];
        int i15 = ((int[]) objArr[2])[0];
        int i16 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i17 = (~((-571118813) | iIdentityHashCode2)) | 570561672;
        int i18 = i14 + (-786662972) + (i17 * 992) + ((i17 | (~((~iIdentityHashCode2) | 585028860))) * (-496)) + ((iIdentityHashCode2 | 584471720) * 496);
        int i19 = (i18 << 13) ^ i18;
        int i20 = i19 ^ (i19 >>> 17);
        ((int[]) objArr18[0])[0] = i20 ^ (i20 << 5);
        if (ContextHolder.getApplicationContext() == null) {
            Context context = getContext();
            if (context != null && context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            ContextHolder.setApplicationContext(context);
        }
        int i21 = ((int[]) objArr18[0])[0];
        int i22 = i21 * i21;
        int i23 = -(81888405 * i21);
        int i24 = ((((i22 | i23) << 1) - (i22 ^ i23)) - (~(-(i21 * 1289934231)))) - 1;
        int i25 = (i24 & (-2100773404)) + ((-2100773404) | i24);
        int i26 = i25 >> 20;
        int i27 = (((i26 | (-8191)) << 1) - (i26 ^ (-8191))) / 4096;
        int i28 = (i27 ^ 1) + ((i27 & 1) << 1);
        int i29 = ((i25 | i28) << 1) - (i28 ^ i25);
        int i30 = i25 >> 22;
        int i31 = ((i30 ^ (-2047)) + ((i30 & (-2047)) << 1)) / 1024;
        int i32 = -(((i31 ^ 1) + ((i31 & 1) << 1)) ^ i29);
        int i33 = (i32 & 4) + (i32 | 4);
        int i34 = i33 >> 22;
        int i35 = ((((i34 | (-2047)) << 1) - (i34 ^ (-2047))) / 1024) + 1;
        return 0 / (((-((i35 ^ 1) + ((i35 & 1) << 1))) & i33) * 589);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            int i4 = 92 / 0;
        }
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return 0;
    }
}
