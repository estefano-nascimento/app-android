package com.microsoft.appcenter.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.io.Closeable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
public class NetworkStateHelper implements Closeable {
    private static NetworkStateHelper FlutterError;
    private final ConnectivityManager ColorUtils;
    public String ColorUtilsCompanion;
    public final Set<Listener> IsEnabledMessage = new HashSet();
    public final Set<Network> IsEnabledMessageCompanion = new HashSet();
    private final Context ToggleMessage;
    private ConnectivityManager.NetworkCallback WakelockPlusApiCompanion;

    public interface Listener {
        void IsEnabledMessageCompanion(boolean z);
    }

    static /* synthetic */ void FlutterError(NetworkStateHelper networkStateHelper) {
        String string;
        NetworkInfo activeNetworkInfo = networkStateHelper.ColorUtils.getActiveNetworkInfo();
        AppCenterLog.FlutterError();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(activeNetworkInfo.getTypeName());
            sb.append(activeNetworkInfo.getSubtypeName());
            string = sb.toString();
        }
        networkStateHelper.ColorUtilsCompanion = string;
    }

    static /* synthetic */ void FlutterError(NetworkStateHelper networkStateHelper, boolean z) {
        Iterator<Listener> it = networkStateHelper.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion(z);
        }
    }

    private NetworkStateHelper(Context context) {
        this.ToggleMessage = context.getApplicationContext();
        this.ColorUtils = (ConnectivityManager) context.getSystemService("connectivity");
        ColorUtilsCompanion();
    }

    public static NetworkStateHelper ColorUtils(Context context) {
        if (FlutterError == null) {
            FlutterError = new NetworkStateHelper(context);
        }
        return FlutterError;
    }

    class ConnectivityReceiver extends BroadcastReceiver {
        final /* synthetic */ NetworkStateHelper FlutterError;
        private static final byte[] $$c = {Ascii.US, 107, -109, -41};
        private static final int $$d = 124;
        private static int $10 = 0;
        private static int $11 = 1;
        private static final byte[] $$a = {Ascii.US, Ascii.DC4, -29, 90, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
        private static final int $$b = 160;
        private static int IsEnabledMessage = 0;
        private static int ColorUtils = 1;
        private static char[] ColorUtilsCompanion = {13135, 42426, 7870, 63410, 26793, 49573, 47766, 5078, 33937, 32151, 54980, 20419, 8431, 39407, 29430, 60397, 23779, 13815, 44758, 1999, 63685, 20935, 40315, 2952, 45195, 22912, 50821, 28569, 5286, 48538, 10923, 54197, 30902, 57812, 36559, 14273, 56535, 55548, 19981, 62740, 7193, 33616, 10776, 20779, 63534, 28449, 38514, 15617, 42065, 52061, 29264, 39263, ']', 63785, 28638, 54481, 15808, 41692, 3019, 28904, 55791, 20184, 47083, 7415, 34198, 60091, 21405, 47240, 8579};
        private static long IsEnabledMessageCompanion = -3702137411787774508L;

        private static String $$e(short s, byte b, byte b2) {
            int i = (s * 3) + 98;
            int i2 = b * 2;
            byte[] bArr = $$c;
            int i3 = 3 - (b2 * 3);
            byte[] bArr2 = new byte[i2 + 1];
            int i4 = -1;
            if (bArr == null) {
                i += -i3;
                i3 = i3;
                i4 = -1;
            }
            while (true) {
                int i5 = i4 + 1;
                bArr2[i5] = (byte) i;
                if (i5 == i2) {
                    return new String(bArr2, 0);
                }
                int i6 = i3 + 1;
                i += -bArr[i6];
                i3 = i6;
                i4 = i5;
            }
        }

        private static void a(int i, byte b, short s, Object[] objArr) {
            int i2 = 73 - (i * 3);
            byte[] bArr = $$a;
            int i3 = (s * 3) + 4;
            byte[] bArr2 = new byte[b + 10];
            int i4 = b + 9;
            int i5 = -1;
            if (bArr == null) {
                i2 += i3;
                i3++;
                i5 = -1;
            }
            while (true) {
                int i6 = i5 + 1;
                bArr2[i6] = (byte) i2;
                if (i6 == i4) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                int i7 = i3;
                i2 += bArr[i3];
                i3 = i7 + 1;
                i5 = i6;
            }
        }

        private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
            int i3 = 2 % 2;
            ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
            long[] jArr = new long[i];
            artificialStackFrames.IsEnabledMessage = 0;
            while (artificialStackFrames.IsEnabledMessage < i) {
                int i4 = $11 + 19;
                $10 = i4 % 128;
                int i5 = i4 % 2;
                int i6 = artificialStackFrames.IsEnabledMessage;
                try {
                    Object[] objArr2 = {Integer.valueOf(ColorUtilsCompanion[i2 + i6])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                    if (objColorUtils == null) {
                        byte b = (byte) 1;
                        byte b2 = (byte) (b - 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 46917), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1682, TextUtils.indexOf("", "", 0, 0) + 33, -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i6), Long.valueOf(IsEnabledMessageCompanion), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 2638, 41 - TextUtils.lastIndexOf("", '0'), -1974939032, false, $$e(b3, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i6] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.keyCodeFromString(""), ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.ACK, 80 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                    int i7 = $10 + 125;
                    $11 = i7 % 128;
                    int i8 = i7 % 2;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr = new char[i];
            artificialStackFrames.IsEnabledMessage = 0;
            while (artificialStackFrames.IsEnabledMessage < i) {
                cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
                Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 5126 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 78, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            objArr[0] = new String(cArr);
        }

        /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            Object[] objArr;
            char c;
            int i = 2 % 2;
            String str = this.FlutterError.ColorUtilsCompanion;
            NetworkStateHelper.FlutterError(this.FlutterError);
            NetworkStateHelper networkStateHelper = this.FlutterError;
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            int i2 = 0;
            if (objColorUtils == null) {
                char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                int iResolveOpacity = 872 - Drawable.resolveOpacity(0, 0);
                int i3 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                byte[] bArr = $$a;
                byte b = bArr[15];
                Object[] objArr2 = new Object[1];
                a(b, (byte) (-bArr[23]), b, objArr2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, iResolveOpacity, i3, 573025130, false, (String) objArr2[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr3 = new Object[1];
            b(22 - (KeyEvent.getMaxKeyCode() >> 16), ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) Color.red(0), objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            b(16 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), AndroidCharacter.getMirror('0') - 26, (char) (44592 - View.resolveSize(0, 0)), objArr4);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
                int iIndexOf = TextUtils.indexOf("", "", 0) + 35;
                byte[] bArr2 = $$a;
                byte b2 = (byte) (-bArr2[18]);
                byte b3 = bArr2[15];
                Object[] objArr5 = new Object[1];
                a(b2, b3, (byte) (b3 | 8), objArr5);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, maximumFlingVelocity, iIndexOf, -1719256914, false, (String) objArr5[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char c2 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    int i4 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr6 = new Object[1];
                    a(bArr3[8], (byte) (-bArr3[18]), (byte) (-bArr3[34]), objArr6);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c2, minimumFlingVelocity, i4, 1224434860, false, (String) objArr6[0], null);
                }
                Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i5 = ((int[]) objArr7[2])[0];
                int i6 = ((int[]) objArr7[3])[0];
                String[] strArr = (String[]) objArr7[1];
                int iIdentityHashCode = System.identityHashCode(this);
                int i7 = ~iIdentityHashCode;
                int i8 = (((349972428 + (((~(1152965827 | i7)) | 2624705) * 220)) + (((~(i7 | 1077451971)) | 78138561) * (-440))) + ((iIdentityHashCode | 1152965827) * 220)) - 441275620;
                int i9 = (i8 << 13) ^ i8;
                int i10 = i9 ^ (i9 >>> 17);
                ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
                c = 3;
            } else {
                Object[] objArr8 = new Object[1];
                b(16 - (ViewConfiguration.getJumpTapTimeout() >> 16), 37 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (60344 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), objArr8);
                Class<?> cls2 = Class.forName((String) objArr8[0]);
                Object[] objArr9 = new Object[1];
                b(16 - TextUtils.getTrimmedLength(""), 53 - Color.red(0), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 51822), objArr9);
                int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
                try {
                    Object[] objArr10 = {473062328};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionGroup(0L), ((Process.getThreadPriority(0) + 20) >> 6) + 1188, 32 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -441275620, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                    if (objColorUtils5 == null) {
                        char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                        int size = View.MeasureSpec.getSize(0) + 872;
                        int edgeSlop = 35 - (ViewConfiguration.getEdgeSlop() >> 16);
                        byte[] bArr4 = $$a;
                        byte b4 = bArr4[8];
                        byte b5 = (byte) (-bArr4[18]);
                        byte b6 = (byte) (-bArr4[34]);
                        Object[] objArr12 = new Object[1];
                        a(b4, b5, b6, objArr12);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, size, edgeSlop, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1090 - KeyEvent.keyCodeFromString(""), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 52), Boolean.TYPE});
                    }
                    objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils6 == null) {
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        int i11 = 873 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int gidForName = Process.getGidForName("") + 36;
                        byte[] bArr5 = $$a;
                        Object[] objArr13 = new Object[1];
                        a(bArr5[8], (byte) (-bArr5[18]), (byte) (-bArr5[34]), objArr13);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, i11, gidForName, 1224434860, false, (String) objArr13[0], null);
                    }
                    ((Field) objColorUtils6).set(null, objArr);
                    try {
                        Object[] objArr14 = new Object[1];
                        b(KeyEvent.normalizeMetaState(0) + 22, 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) View.MeasureSpec.makeMeasureSpec(0, 0), objArr14);
                        Class<?> cls3 = Class.forName((String) objArr14[0]);
                        Object[] objArr15 = new Object[1];
                        b(15 - View.MeasureSpec.getMode(0), 23 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 44592), objArr15);
                        long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                            int i12 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            int packedPositionChild = 34 - ExpandableListView.getPackedPositionChild(0L);
                            byte[] bArr6 = $$a;
                            byte b7 = (byte) (-bArr6[18]);
                            byte b8 = bArr6[15];
                            Object[] objArr16 = new Object[1];
                            a(b7, b8, (byte) (b8 | 8), objArr16);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, i12, packedPositionChild, -1719256914, false, (String) objArr16[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                            int i13 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 872;
                            int capsMode = 35 - TextUtils.getCapsMode("", 0, 0);
                            byte[] bArr7 = $$a;
                            byte b9 = bArr7[15];
                            Object[] objArr17 = new Object[1];
                            a(b9, (byte) (-bArr7[23]), b9, objArr17);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(mirror, i13, capsMode, 573025130, false, (String) objArr17[0], null);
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
            if (((int[]) objArr[2])[0] != ((int[]) objArr[c])[0]) {
                ArrayList arrayList = new ArrayList();
                String[] strArr2 = (String[]) objArr[1];
                if (strArr2 != null) {
                    int i14 = IsEnabledMessage + 81;
                    ColorUtils = i14 % 128;
                    int i15 = 2;
                    loop0: while (true) {
                        int i16 = i14 % i15;
                        while (i2 < strArr2.length) {
                            arrayList.add(strArr2[i2]);
                            i2++;
                            int i17 = IsEnabledMessage + 61;
                            ColorUtils = i17 % 128;
                            i15 = 2;
                            if (i17 % 2 == 0) {
                                break;
                            }
                        }
                        i14 = 3;
                    }
                }
                throw null;
            }
            int i18 = IsEnabledMessage + 115;
            ColorUtils = i18 % 128;
            int i19 = i18 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i20 = ((int[]) objArr[0])[0];
            int i21 = ((int[]) objArr[2])[0];
            int i22 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i23 = ~iIdentityHashCode2;
            int i24 = i20 + 100078704 + (((~((-862037131) | i23)) | (~((-293553403) | iIdentityHashCode2))) * 210) + (((~(iIdentityHashCode2 | (-570466305))) | (~(i23 | (-1982577)))) * 210);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
            String str2 = networkStateHelper.ColorUtilsCompanion;
            if (str != null ? !str.equals(str2) : str2 != null) {
                NetworkStateHelper networkStateHelper2 = this.FlutterError;
                boolean z = (networkStateHelper2.ColorUtilsCompanion == null && networkStateHelper2.IsEnabledMessageCompanion.isEmpty()) ? false : true;
                if (z && str != null) {
                    NetworkStateHelper networkStateHelper3 = this.FlutterError;
                    int i27 = ((int[]) objArr18[0])[0];
                    int i28 = i27 * i27;
                    int i29 = -(230985527 * i27);
                    int i30 = (i28 & i29) + (i28 | i29);
                    int i31 = -(i27 * (-1967807969));
                    int i32 = (((i30 | i31) << 1) - (i31 ^ i30)) - (-1272873529);
                    int i33 = i32 >> 21;
                    int i34 = (((i33 ^ (-4095)) + ((i33 & (-4095)) << 1)) / 2048) + 1;
                    int i35 = ((i32 | i34) << 1) - (i34 ^ i32);
                    int i36 = ((i32 >> 24) + AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT) / 256;
                    int i37 = -(i35 ^ ((i36 ^ 1) + ((i36 & 1) << 1)));
                    int i38 = ((i37 | 1) << 1) - (i37 ^ 1);
                    int i39 = i38 >> 16;
                    int i40 = (((-131071) ^ i39) + ((i39 & (-131071)) << 1)) / C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    int i41 = (i40 & 1) + (i40 | 1);
                    NetworkStateHelper.FlutterError(networkStateHelper3, 0 / (((-(((i41 | 1) << 1) - (i41 ^ 1))) & i38) * 1712));
                }
                NetworkStateHelper.FlutterError(this.FlutterError, z);
            }
            int i42 = IsEnabledMessage + 69;
            ColorUtils = i42 % 128;
            if (i42 % 2 == 0) {
                throw null;
            }
        }
    }

    public final void ColorUtilsCompanion() {
        try {
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addCapability(16);
            this.WakelockPlusApiCompanion = new ConnectivityManager.NetworkCallback() { // from class: com.microsoft.appcenter.utils.NetworkStateHelper.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    NetworkStateHelper.this.IsEnabledMessageCompanion.add(network);
                    Set unused = NetworkStateHelper.this.IsEnabledMessageCompanion;
                    if (NetworkStateHelper.this.IsEnabledMessageCompanion.size() == 1) {
                        NetworkStateHelper.FlutterError(NetworkStateHelper.this, true);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    NetworkStateHelper.this.IsEnabledMessageCompanion.remove(network);
                    Set unused = NetworkStateHelper.this.IsEnabledMessageCompanion;
                    NetworkStateHelper.FlutterError(NetworkStateHelper.this, false);
                    if (NetworkStateHelper.this.IsEnabledMessageCompanion.isEmpty()) {
                        return;
                    }
                    NetworkStateHelper.FlutterError(NetworkStateHelper.this, true);
                }
            };
            this.ColorUtils.registerNetworkCallback(builder.build(), this.WakelockPlusApiCompanion);
        } catch (RuntimeException unused) {
            AppCenterLog.ColorUtilsCompanion();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.ColorUtils.unregisterNetworkCallback(this.WakelockPlusApiCompanion);
        this.IsEnabledMessageCompanion.clear();
    }
}
