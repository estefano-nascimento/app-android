package br.com.xpinc.xmd;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.xpinc.xmd.common.external.ExtraParam;
import br.com.xpinc.xmd.domain.usecase.detection.DetectionDominator;
import br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl;
import br.com.xpinc.xmd.domain.usecase.detection.DetectionPreDominator;
import br.com.xpinc.xmd.domain.usecase.headers.GetHeadersUseCaseImpl;
import br.com.xpinc.xmd.external.exception.Codes;
import br.com.xpinc.xmd.external.exception.XmdException;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import o.ICustomTabsService;
import x.a1;
import x.a3;
import x.b4;
import x.c;
import x.c1;
import x.c4;
import x.d0;
import x.d2;
import x.e2;
import x.e3;
import x.e4;
import x.f2;
import x.f4;
import x.g2;
import x.h0;
import x.h3;
import x.h4;
import x.i0;
import x.i4;
import x.j4;
import x.k;
import x.k3;
import x.l1;
import x.l2;
import x.l4;
import x.m0;
import x.m1;
import x.m2;
import x.n4;
import x.o4;
import x.p;
import x.p0;
import x.p1;
import x.p2;
import x.p3;
import x.q;
import x.s;
import x.s2;
import x.s4;
import x.t0;
import x.t2;
import x.t4;
import x.u1;
import x.u3;
import x.v;
import x.v1;
import x.v2;
import x.v3;
import x.w3;
import x.x3;
import x.y;
import x.z1;
import x.z2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0004\u0005\u0004\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/xmd/XMD;", "", "<init>", "()V", "Companion", "Builder", "Environment", "HMACSize"}, k = 1, mv = {1, 7, 1})
public final class XMD {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    public Function0<String> ColorUtilsCompanion;
    public h0 IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    public static final Lazy<XMD> ColorUtils = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.IsEnabledMessage);
    public final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new b());
    public Environment FlutterError = Environment.IsEnabledMessage;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006J&\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fJ6\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J,\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006J8\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006J.\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006J.\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019J\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006¨\u0006 "}, d2 = {"Lbr/com/xpinc/xmd/XMD$Companion;", "", "Landroid/content/Context;", "context", "", "start", "", "token", "collect", "", "sendData", "fingerprintSessionId", "Lbr/com/xpinc/xmd/common/external/ExtraParam;", "extractorExtraItems", "ial", "ik", "input", "k", "iv", "alias", "decrypt", "alg", Constants.KEY, "", "encrypt", "Lbr/com/xpinc/xmd/XMD$HMACSize;", ContentDisposition.Parameters.Size, "hmac", "path", "xmdHeaders", "<init>", "()V", "xmd_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private static final byte[] $$c = {Ascii.CAN, -89, -40, -119};
        private static final int $$d = 221;
        private static int $10 = 0;
        private static int $11 = 1;
        private static final byte[] $$a = {67, 42, 120, -124, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
        private static final int $$b = 220;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static long IsEnabledMessageCompanion = 1371452859764051949L;

        private static String $$e(byte b, int i, byte b2) {
            int i2 = 3 - (b * 3);
            int i3 = 113 - (i * 4);
            int i4 = b2 * 4;
            byte[] bArr = $$c;
            byte[] bArr2 = new byte[1 - i4];
            int i5 = 0 - i4;
            int i6 = -1;
            if (bArr == null) {
                i6 = -1;
                i3 = i2 + i3;
                i2 = i2;
            }
            while (true) {
                int i7 = i2 + 1;
                int i8 = i6 + 1;
                bArr2[i8] = (byte) i3;
                if (i8 == i5) {
                    return new String(bArr2, 0);
                }
                i6 = i8;
                i3 = bArr[i7] + i3;
                i2 = i7;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void a(byte r7, byte r8, int r9, java.lang.Object[] r10) {
            /*
                int r7 = r7 * 3
                int r7 = 73 - r7
                int r8 = r8 + 10
                byte[] r0 = br.com.xpinc.xmd.XMD.Companion.$$a
                int r9 = r9 * 3
                int r9 = 36 - r9
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L15
                r7 = r8
                r3 = r9
                r5 = r2
                goto L2c
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                int r5 = r3 + 1
                r1[r3] = r4
                int r9 = r9 + 1
                if (r5 != r8) goto L27
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L27:
                r3 = r0[r9]
                r6 = r3
                r3 = r9
                r9 = r6
            L2c:
                int r9 = -r9
                int r7 = r7 + r9
                r9 = r3
                r3 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.XMD.Companion.a(byte, byte, int, java.lang.Object[]):void");
        }

        public static XMD ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            XMD value = XMD.ColorUtils.getValue();
            int i4 = FlutterError + 113;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return value;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x01a6  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x01a7  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void b(int r21, char[] r22, java.lang.Object[] r23) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 432
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.XMD.Companion.b(int, char[], java.lang.Object[]):void");
        }

        public static String ColorUtilsCompanion(String str, String str2, String str3, String str4) throws Throwable {
            Object[] objArr;
            char c;
            Object[] objArr2;
            String strColorUtilsCompanion;
            int i = 2 % 2;
            int i2 = FlutterError + 55;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils == null) {
                char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                int i4 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 871;
                int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
                byte[] bArr = $$a;
                Object[] objArr3 = new Object[1];
                a(bArr[15], bArr[23], bArr[34], objArr3);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, i4, iLastIndexOf, 573025130, false, (String) objArr3[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr4 = new Object[1];
            b(41113 - (ViewConfiguration.getKeyRepeatDelay() >> 16), new char[]{6580, 47394, 22659, 63596, 39902, 15169, 55847, 32212, 7538, 48327, 23553, 65301, 40576, 15971, 53759, 28999, 4136, 46015, 21371, 62177, 37442, 13619}, objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            b((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 37087, new char[]{6576, 35174, 14346, 43832, 23258, 52715, 31883, 61342, 40776, 3683, 45327, 8244, 54216, 17131, 62850}, objArr5);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
                int offsetBefore = 35 - TextUtils.getOffsetBefore("", 0);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[18], bArr2[15], bArr2[29], objArr6);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, edgeSlop, offsetBefore, -1719256914, false, (String) objArr6[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char cRed = (char) Color.red(0);
                    int i5 = 872 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    int iMyTid = (Process.myTid() >> 22) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr7 = new Object[1];
                    a(bArr3[11], bArr3[18], bArr3[15], objArr7);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cRed, i5, iMyTid, 1224434860, false, (String) objArr7[0], null);
                }
                Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i6 = ((int[]) objArr8[2])[0];
                int i7 = ((int[]) objArr8[3])[0];
                String[] strArr = (String[]) objArr8[1];
                int iMyPid = Process.myPid();
                int i8 = (-442420284) + ((iMyPid | 390016466) * (-50));
                int i9 = ~((-86059411) | iMyPid);
                int i10 = ~iMyPid;
                int i11 = ((i8 + ((i9 | (~((-679514657) | i10))) * 50)) + (((~(i10 | 390016466)) | ((~((-765574067) | i10)) | 679514656)) * 50)) - 2095647100;
                int i12 = (i11 << 13) ^ i11;
                int i13 = i12 ^ (i12 >>> 17);
                ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
                int i14 = FlutterError + 27;
                IsEnabledMessage = i14 % 128;
                int i15 = i14 % 2;
                c = 3;
            } else {
                int length = str != null ? str.length() : 0;
                try {
                    Object[] objArr9 = {-302538426};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ImageFormat.getBitsPerPixel(0) + 1), 1187 - MotionEvent.axisFromString(""), TextUtils.getTrimmedLength("") + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    Object[] objArr10 = {Integer.valueOf(length), 0, -2095647100, ((Constructor) objColorUtils4).newInstance(objArr9), false};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                    if (objColorUtils5 == null) {
                        char cAlpha = (char) Color.alpha(0);
                        int iResolveSize = 872 - View.resolveSize(0, 0);
                        int iArgb = Color.argb(0, 0, 0, 0) + 35;
                        byte[] bArr4 = $$a;
                        Object[] objArr11 = new Object[1];
                        a(bArr4[11], bArr4[18], bArr4[15], objArr11);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iResolveSize, iArgb, -905420359, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.alpha(0), 1090 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), ExpandableListView.getPackedPositionType(0L) + 52), Boolean.TYPE});
                    }
                    objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr10);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils6 == null) {
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 872;
                        int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr12 = new Object[1];
                        a(bArr5[11], bArr5[18], bArr5[15], objArr12);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, keyRepeatDelay, offsetAfter, 1224434860, false, (String) objArr12[0], null);
                    }
                    ((Field) objColorUtils6).set(null, objArr);
                    try {
                        Object[] objArr13 = new Object[1];
                        b(41114 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), new char[]{6580, 47394, 22659, 63596, 39902, 15169, 55847, 32212, 7538, 48327, 23553, 65301, 40576, 15971, 53759, 28999, 4136, 46015, 21371, 62177, 37442, 13619}, objArr13);
                        Class<?> cls2 = Class.forName((String) objArr13[0]);
                        Object[] objArr14 = new Object[1];
                        b(37086 - Process.getGidForName(""), new char[]{6576, 35174, 14346, 43832, 23258, 52715, 31883, 61342, 40776, 3683, 45327, 8244, 54216, 17131, 62850}, objArr14);
                        long jLongValue2 = ((Long) cls2.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                            int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                            int i16 = 35 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            byte[] bArr6 = $$a;
                            Object[] objArr15 = new Object[1];
                            a(bArr6[18], bArr6[15], bArr6[29], objArr15);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, iResolveSizeAndState, i16, -1719256914, false, (String) objArr15[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char c2 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                            int offsetBefore2 = TextUtils.getOffsetBefore("", 0) + 872;
                            int mirror = AndroidCharacter.getMirror('0') - '\r';
                            byte[] bArr7 = $$a;
                            Object[] objArr16 = new Object[1];
                            a(bArr7[15], bArr7[23], bArr7[34], objArr16);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, offsetBefore2, mirror, 573025130, false, (String) objArr16[0], null);
                        }
                        ((Field) objColorUtils8).set(null, lValueOf2);
                        c = 3;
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
            int i17 = ((int[]) objArr[c])[0];
            int i18 = ((int[]) objArr[2])[0];
            if (i18 == i17) {
                objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i19 = ((int[]) objArr[0])[0];
                int i20 = ((int[]) objArr[2])[0];
                int i21 = ((int[]) objArr[3])[0];
                String[] strArr2 = (String[]) objArr[1];
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i22 = ~iElapsedRealtime;
                int i23 = i19 + 217295046 + ((iElapsedRealtime | 459750005) * (-859)) + (((~(iElapsedRealtime | (-157362694))) | (~(459750005 | i22))) * 859) + (((~((-695840528) | i22)) | 538477834) * 859);
                int i24 = (i23 << 13) ^ i23;
                int i25 = i24 ^ (i24 >>> 17);
                ((int[]) objArr2[0])[0] = i25 ^ (i25 << 5);
            } else {
                ArrayList arrayList = new ArrayList();
                String[] strArr3 = (String[]) objArr[1];
                if (strArr3 != null) {
                    int i26 = FlutterError + 103;
                    IsEnabledMessage = i26 % 128;
                    int i27 = i26 % 2;
                    for (String str5 : strArr3) {
                        arrayList.add(str5);
                    }
                }
                Toast.makeText((Context) null, i18 / (((i18 - 1) * i18) % 2), 0).show();
                objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i28 = ((int[]) objArr[0])[0];
                int i29 = ((int[]) objArr[2])[0];
                int i30 = ((int[]) objArr[3])[0];
                String[] strArr4 = (String[]) objArr[1];
                int i31 = (~((int) Runtime.getRuntime().freeMemory())) | 539651942;
                int i32 = i28 + 576055769 + (i31 * 495) + (((~i31) | 539126278) * 495);
                int i33 = (i32 << 13) ^ i32;
                int i34 = i33 ^ (i33 >>> 17);
                ((int[]) objArr2[0])[0] = i34 ^ (i34 << 5);
            }
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            int i35 = ((int[]) objArr2[0])[0];
            int i36 = i35 * i35;
            int i37 = -(1852008884 * i35);
            int i38 = ((i36 | i37) << 1) - (i36 ^ i37);
            int i39 = -(i35 * 119045010);
            int i40 = (i38 ^ i39) + ((i39 & i38) << 1);
            int i41 = (i40 ^ 111580105) + ((111580105 & i40) << 1);
            int i42 = i41 >> 20;
            int i43 = (((i42 | (-8191)) << 1) - (i42 ^ (-8191))) / 4096;
            int i44 = -((((i43 | 1) << 1) - (i43 ^ 1)) ^ ((i41 - (~(((i42 - 8191) / 4096) + 1))) - 1));
            int i45 = (i44 & 2) + (i44 | 2);
            int i46 = i45 >> 26;
            int i47 = ((i46 & (-127)) + (i46 | (-127))) / 64;
            int i48 = (i47 & 1) + (i47 | 1);
            Intrinsics.checkNotNullParameter(str3, "29\\iv".substring(2526 / (((-((i48 ^ 1) + ((i48 & 1) << 1))) & i45) * 421)));
            try {
                strColorUtilsCompanion = ((v1) ColorUtils().IsEnabledMessageCompanion.getValue()).ColorUtilsCompanion(str, str3, str2, str4);
            } catch (Exception unused2) {
            }
            return strColorUtilsCompanion == null ? Global.UNDERSCORE : strColorUtilsCompanion;
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.String FlutterError(java.lang.String r6) {
            /*
                java.lang.String r0 = ""
                r1 = 2
                int r2 = r1 % r1
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                br.com.xpinc.xmd.XMD r3 = ColorUtils()
                x.h0 r3 = r3.IsEnabledMessage
                if (r3 == 0) goto L24
                int r4 = br.com.xpinc.xmd.XMD.Companion.IsEnabledMessage
                int r4 = r4 + 63
                int r5 = r4 % 128
                br.com.xpinc.xmd.XMD.Companion.FlutterError = r5
                int r4 = r4 % r1
                java.util.Map r6 = r3.IsEnabledMessage(r6)
                if (r6 != 0) goto L2f
            L24:
                int r6 = br.com.xpinc.xmd.XMD.Companion.FlutterError
                int r6 = r6 + 95
                int r3 = r6 % 128
                br.com.xpinc.xmd.XMD.Companion.IsEnabledMessage = r3
                int r6 = r6 % r1
                java.lang.String r6 = "{}"
            L2f:
                java.lang.String r6 = r2.toJson(r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.XMD.Companion.FlutterError(java.lang.String):java.lang.String");
        }

        public static String ColorUtilsCompanion(String str, String str2, String str3, HMACSize hMACSize) throws XmdException {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            try {
                v1 v1Var = (v1) ColorUtils().IsEnabledMessageCompanion.getValue();
                Intrinsics.checkNotNull(hMACSize);
                String strColorUtils = v1Var.ColorUtils(str, str2, str3, hMACSize.IsEnabledMessage());
                if (strColorUtils != null) {
                    return strColorUtils;
                }
                int i4 = IsEnabledMessage + 5;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 50 / 0;
                }
                return Global.UNDERSCORE;
            } catch (XmdException e) {
                throw e;
            } catch (Exception unused) {
                throw new XmdException(Codes.CODE_900, null, 2, null);
            }
        }

        public static String IsEnabledMessage(String str, String str2, byte[] bArr, String str3) throws Throwable {
            Object[] objArr;
            char c;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            int i4 = 0;
            if (objColorUtils == null) {
                char cAlpha = (char) Color.alpha(0);
                int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0);
                int iMyPid = 35 - (Process.myPid() >> 22);
                byte[] bArr2 = $$a;
                Object[] objArr2 = new Object[1];
                a(bArr2[15], bArr2[23], bArr2[34], objArr2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iIndexOf, iMyPid, 573025130, false, (String) objArr2[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr3 = new Object[1];
            b(TextUtils.indexOf((CharSequence) "", '0', 0) + 41114, new char[]{6580, 47394, 22659, 63596, 39902, 15169, 55847, 32212, 7538, 48327, 23553, 65301, 40576, 15971, 53759, 28999, 4136, 46015, 21371, 62177, 37442, 13619}, objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            b(Color.red(0) + 37087, new char[]{6576, 35174, 14346, 43832, 23258, 52715, 31883, 61342, 40776, 3683, 45327, 8244, 54216, 17131, 62850}, objArr4);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
                int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0, 0);
                byte[] bArr3 = $$a;
                Object[] objArr5 = new Object[1];
                a(bArr3[18], bArr3[15], bArr3[29], objArr5);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, scrollDefaultDelay, iLastIndexOf, -1719256914, false, (String) objArr5[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                int i5 = FlutterError + 113;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                    int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                    int i7 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr6 = new Object[1];
                    a(bArr4[11], bArr4[18], bArr4[15], objArr6);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, capsMode, i7, 1224434860, false, (String) objArr6[0], null);
                }
                Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i8 = ((int[]) objArr7[2])[0];
                int i9 = ((int[]) objArr7[3])[0];
                String[] strArr = (String[]) objArr7[1];
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i10 = (((((~((-839737368) | iFreeMemory)) | 551479674) * 398) + 305457766) + (((~((~iFreeMemory) | (-839737368))) | 551479674) * 398)) - 1052517993;
                int i11 = (i10 << 13) ^ i10;
                int i12 = i11 ^ (i11 >>> 17);
                ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
                c = 3;
            } else {
                int length = str != null ? str.length() : 0;
                try {
                    Object[] objArr8 = {-118890067};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.getDeadChar(0, 0), Color.rgb(0, 0, 0) + 16778404, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    Object[] objArr9 = {Integer.valueOf(length), 0, -1052517993, ((Constructor) objColorUtils4).newInstance(objArr8), false};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                    if (objColorUtils5 == null) {
                        char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 872;
                        int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
                        byte[] bArr5 = $$a;
                        Object[] objArr10 = new Object[1];
                        a(bArr5[11], bArr5[18], bArr5[15], objArr10);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, pressedStateDuration, packedPositionType, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ImageFormat.getBitsPerPixel(0) + 1), TextUtils.lastIndexOf("", '0') + 1091, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 52), Boolean.TYPE});
                    }
                    objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr9);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils6 == null) {
                        char packedPositionType2 = (char) ExpandableListView.getPackedPositionType(0L);
                        int touchSlop = 872 - (ViewConfiguration.getTouchSlop() >> 8);
                        int keyRepeatDelay = 35 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        byte[] bArr6 = $$a;
                        Object[] objArr11 = new Object[1];
                        a(bArr6[11], bArr6[18], bArr6[15], objArr11);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType2, touchSlop, keyRepeatDelay, 1224434860, false, (String) objArr11[0], null);
                    }
                    ((Field) objColorUtils6).set(null, objArr);
                    try {
                        Object[] objArr12 = new Object[1];
                        b(41112 - MotionEvent.axisFromString(""), new char[]{6580, 47394, 22659, 63596, 39902, 15169, 55847, 32212, 7538, 48327, 23553, 65301, 40576, 15971, 53759, 28999, 4136, 46015, 21371, 62177, 37442, 13619}, objArr12);
                        Class<?> cls2 = Class.forName((String) objArr12[0]);
                        Object[] objArr13 = new Object[1];
                        b(KeyEvent.keyCodeFromString("") + 37087, new char[]{6576, 35174, 14346, 43832, 23258, 52715, 31883, 61342, 40776, 3683, 45327, 8244, 54216, 17131, 62850}, objArr13);
                        long jLongValue2 = ((Long) cls2.getDeclaredMethod((String) objArr13[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                            int packedPositionType3 = ExpandableListView.getPackedPositionType(0L) + 872;
                            int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 36;
                            byte[] bArr7 = $$a;
                            Object[] objArr14 = new Object[1];
                            a(bArr7[18], bArr7[15], bArr7[29], objArr14);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, packedPositionType3, iIndexOf2, -1719256914, false, (String) objArr14[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            int trimmedLength = 872 - TextUtils.getTrimmedLength("");
                            int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 36;
                            byte[] bArr8 = $$a;
                            Object[] objArr15 = new Object[1];
                            a(bArr8[15], bArr8[23], bArr8[34], objArr15);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, trimmedLength, modifierMetaStateMask2, 573025130, false, (String) objArr15[0], null);
                        }
                        ((Field) objColorUtils8).set(null, lValueOf2);
                        c = 3;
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
            if (((int[]) objArr[2])[0] != ((int[]) objArr[c])[0]) {
                ArrayList arrayList = new ArrayList();
                String[] strArr2 = (String[]) objArr[1];
                if (strArr2 == null) {
                    throw null;
                }
                while (i4 < strArr2.length) {
                    arrayList.add(strArr2[i4]);
                    i4++;
                    int i13 = IsEnabledMessage + 97;
                    FlutterError = i13 % 128;
                    int i14 = i13 % 2;
                }
                throw null;
            }
            Object[] objArr16 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i18 = (~((-421168673) | iMaxMemory)) | 151126560;
            int i19 = ~((~iMaxMemory) | 1004463972);
            int i20 = i15 + (-829370300) + ((i18 | i19) * (-470)) + (((~(iMaxMemory | (-270042113))) | i19) * 470);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            Object obj = objArr16[0];
            ((int[]) obj)[0] = i22 ^ (i22 << 5);
            int i23 = ((int[]) obj)[0];
            int i24 = ((((i23 * i23) - (~(-(2140221684 * i23)))) - 1) - (~(-(i23 * 564209152)))) - 1;
            int i25 = ((i24 | 1060517412) << 1) - (1060517412 ^ i24);
            int i26 = i25 >> 28;
            int i27 = ((i26 & (-31)) + (i26 | (-31))) / 16;
            int i28 = ((i27 | 1) << 1) - (i27 ^ 1);
            int i29 = ((i25 | i28) << 1) - (i28 ^ i25);
            int i30 = i25 >> 23;
            int i31 = ((i30 & (-1023)) + (i30 | (-1023))) / 512;
            int i32 = -(((i31 & 1) + (i31 | 1)) ^ i29);
            int i33 = (i32 ^ 4) + ((i32 & 4) << 1);
            int i34 = ((i33 >> 24) + AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT) / 256;
            int i35 = ((i34 | 1) << 1) - (i34 ^ 1);
            Intrinsics.checkNotNullParameter(str, "20,13,input".substring(15912 / (((-((i35 & 1) + (i35 | 1))) & i33) * 663)));
            Intrinsics.checkNotNullParameter(str2, "");
            try {
                String strIsEnabledMessageCompanion = ((v1) ColorUtils().IsEnabledMessageCompanion.getValue()).IsEnabledMessageCompanion(str, str2, bArr, str3);
                if (strIsEnabledMessageCompanion != null) {
                    return strIsEnabledMessageCompanion;
                }
                int i36 = IsEnabledMessage + 57;
                FlutterError = i36 % 128;
                int i37 = i36 % 2;
                return Global.UNDERSCORE;
            } catch (XmdException e) {
                throw e;
            } catch (Exception unused2) {
                throw new XmdException(Codes.CODE_900, null, 2, null);
            }
        }

        public static void FlutterError(Context context) {
            XMD xmd;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            if (ColorUtils().IsEnabledMessage == null) {
                int i2 = FlutterError + 105;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                XMD xmdColorUtils = ColorUtils();
                h0 h0Var = ColorUtils().IsEnabledMessage;
                if (h0Var == null) {
                    i4 i4Var = new i4(context, ColorUtils().FlutterError, ColorUtils().ColorUtilsCompanion);
                    s4 s4Var = new s4(i4Var.FlutterError, (t4) i4Var.FlutterError("provideServiceRepository", new f4(i4Var)));
                    List listListOf = CollectionsKt.listOf((Object[]) new g2[]{new c(i4Var.FlutterError), new m1(i4Var.FlutterError, (t2) i4Var.FlutterError("provideLocalStorageRepository", new c4(i4Var))), new h3(i4Var.FlutterError), new e3(i4Var.FlutterError), new v2(i4Var.FlutterError), new a3(i4Var.FlutterError), new p1(i4Var.FlutterError), new p2(i4Var.FlutterError, i4Var.IsEnabledMessage), new s(i4Var.FlutterError), new q(i4Var.FlutterError), new o4(i4Var.FlutterError), new k3(i4Var.FlutterError), (p3) i4Var.FlutterError("providerPlayIntegrityExtractor", new h4(i4Var))});
                    w3 w3Var = w3.FlutterError;
                    m0 m0Var = new m0((v) i4Var.FlutterError("provideCacheRepository", w3Var), listListOf);
                    p0 p0Var = new p0(CollectionsKt.listOf((Object[]) new p[]{(p) i4Var.FlutterError("provideApplicationsExtractor", new v3(i4Var)), (p) i4Var.FlutterError("provideAdvertisingExtractor", new u3(i4Var)), (p) i4Var.FlutterError("providePlatformProtectExtractor", new e4(i4Var))}), CollectionsKt.listOf((p3) i4Var.FlutterError("providerPlayIntegrityExtractor", new h4(i4Var))), (v) i4Var.FlutterError("provideCacheRepository", w3Var));
                    u1 u1Var = new u1(i4Var.ColorUtilsCompanion());
                    l1 l1Var = new l1(i4Var.ColorUtilsCompanion());
                    z1 z1Var = new z1(i4Var.ColorUtilsCompanion());
                    d2 d2Var = new d2(new l2());
                    Context context2 = i4Var.FlutterError;
                    v vVar = (v) i4Var.FlutterError("provideCacheRepository", w3Var);
                    b4 b4Var = b4.ColorUtilsCompanion;
                    z2 z2Var = new z2(context2, vVar, new n4((m2) i4Var.FlutterError("provideHeadersRepository", b4Var), i4Var.ColorUtilsCompanion(), new c1(i4Var.IsEnabledMessageCompanion)));
                    s2 s2Var = new s2(i4Var.FlutterError, CollectionsKt.listOf((Object[]) new k[]{z2Var, new j4((v) i4Var.FlutterError("provideCacheRepository", w3Var), CollectionsKt.listOf((Object[]) new p[]{(p) i4Var.FlutterError("provideApplicationsExtractor", new v3(i4Var)), (p) i4Var.FlutterError("providePlatformProtectExtractor", new e4(i4Var)), (p) i4Var.FlutterError("provideAdvertisingExtractor", new u3(i4Var))}))}), CollectionsKt.listOf(z2Var));
                    GetHeadersUseCaseImpl getHeadersUseCaseImpl = new GetHeadersUseCaseImpl(new DetectionImpl(new DetectionPreDominator(new DetectionDominator())), (m2) i4Var.FlutterError("provideHeadersRepository", b4Var));
                    Context context3 = i4Var.FlutterError;
                    i0 i0Var = new i0(s4Var, m0Var, p0Var, u1Var, l1Var, z1Var, d2Var, s2Var, getHeadersUseCaseImpl, new a1(context3, new l4(context3, (m2) i4Var.FlutterError("provideHeadersRepository", b4Var)), new n4((m2) i4Var.FlutterError("provideHeadersRepository", b4Var), i4Var.ColorUtilsCompanion(), new c1(i4Var.IsEnabledMessageCompanion))), new t0(), new d0((y) i4Var.FlutterError("provideCdnDataRepository", new x3(i4Var)), (t2) i4Var.FlutterError("provideLocalStorageRepository", new c4(i4Var))));
                    int i4 = FlutterError + 119;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    h0Var = i0Var;
                    xmd = xmdColorUtils;
                } else {
                    xmd = xmdColorUtils;
                }
                xmd.IsEnabledMessage = h0Var;
                h0 h0Var2 = ColorUtils().IsEnabledMessage;
                if (h0Var2 != null) {
                    h0Var2.ColorUtils();
                }
            }
        }

        public static String ColorUtils(String str, String str2, ExtraParam extraParam) throws Throwable {
            Object[] objArr;
            int i;
            char c;
            Object[] objArr2;
            int i2 = 2 % 2;
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils == null) {
                char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                int i3 = 873 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                byte[] bArr = $$a;
                Object[] objArr3 = new Object[1];
                a(bArr[15], bArr[23], bArr[34], objArr3);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, i3, fadingEdgeLength, 573025130, false, (String) objArr3[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr4 = new Object[1];
            b(41113 - (ViewConfiguration.getJumpTapTimeout() >> 16), new char[]{6580, 47394, 22659, 63596, 39902, 15169, 55847, 32212, 7538, 48327, 23553, 65301, 40576, 15971, 53759, 28999, 4136, 46015, 21371, 62177, 37442, 13619}, objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            b((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 37087, new char[]{6576, 35174, 14346, 43832, 23258, 52715, 31883, 61342, 40776, 3683, 45327, 8244, 54216, 17131, 62850}, objArr5);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                int offsetAfter = TextUtils.getOffsetAfter("", 0) + 872;
                int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[18], bArr2[15], bArr2[29], objArr6);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, offsetAfter, iNormalizeMetaState, -1719256914, false, (String) objArr6[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                    int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 872;
                    int iResolveSize = View.resolveSize(0, 0) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr7 = new Object[1];
                    a(bArr3[11], bArr3[18], bArr3[15], objArr7);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, fadingEdgeLength2, iResolveSize, 1224434860, false, (String) objArr7[0], null);
                }
                Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i4 = ((int[]) objArr8[2])[0];
                int i5 = ((int[]) objArr8[3])[0];
                String[] strArr = (String[]) objArr8[1];
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i6 = ~iElapsedRealtime;
                int i7 = (-559052588) + (((~((-153744628) | i6)) | 153154705 | (~((-1001845906) | i6)) | (~(1002435827 | iElapsedRealtime))) * (-84));
                int i8 = (~(iElapsedRealtime | (-1001845906))) | 153744627;
                int i9 = ~(i6 | 1001845905);
                int i10 = ((i7 + ((i8 | i9) * (-84))) + (((-1002435828) | i9) * 84)) - 1597377670;
                int i11 = (i10 << 13) ^ i10;
                int i12 = i11 ^ (i11 >>> 17);
                ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
                c = 3;
                i = 2;
            } else {
                int length = str != null ? str.length() : 0;
                try {
                    Object[] objArr9 = {-1179459923};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.rgb(0, 0, 0) + 16777216), (ViewConfiguration.getTapTimeout() >> 16) + 1188, 33 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    Object[] objArr10 = {Integer.valueOf(length), 0, -1597377670, ((Constructor) objColorUtils4).newInstance(objArr9), false};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                    if (objColorUtils5 == null) {
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                        int i13 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                        int iAlpha = 35 - Color.alpha(0);
                        byte[] bArr4 = $$a;
                        Object[] objArr11 = new Object[1];
                        a(bArr4[11], bArr4[18], bArr4[15], objArr11);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, i13, iAlpha, -905420359, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getPressedStateDuration() >> 16), 1090 - View.resolveSizeAndState(0, 0, 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 52), Boolean.TYPE});
                    }
                    objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr10);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils6 == null) {
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int maximumFlingVelocity = 872 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        int i14 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
                        byte[] bArr5 = $$a;
                        Object[] objArr12 = new Object[1];
                        a(bArr5[11], bArr5[18], bArr5[15], objArr12);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, maximumFlingVelocity, i14, 1224434860, false, (String) objArr12[0], null);
                    }
                    ((Field) objColorUtils6).set(null, objArr);
                    try {
                        Object[] objArr13 = new Object[1];
                        b(KeyEvent.keyCodeFromString("") + 41113, new char[]{6580, 47394, 22659, 63596, 39902, 15169, 55847, 32212, 7538, 48327, 23553, 65301, 40576, 15971, 53759, 28999, 4136, 46015, 21371, 62177, 37442, 13619}, objArr13);
                        Class<?> cls2 = Class.forName((String) objArr13[0]);
                        Object[] objArr14 = new Object[1];
                        b(37086 - ExpandableListView.getPackedPositionChild(0L), new char[]{6576, 35174, 14346, 43832, 23258, 52715, 31883, 61342, 40776, 3683, 45327, 8244, 54216, 17131, 62850}, objArr14);
                        long jLongValue2 = ((Long) cls2.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            int iIndexOf = TextUtils.indexOf("", "", 0) + 35;
                            byte[] bArr6 = $$a;
                            Object[] objArr15 = new Object[1];
                            a(bArr6[18], bArr6[15], bArr6[29], objArr15);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), scrollDefaultDelay, iIndexOf, -1719256914, false, (String) objArr15[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            int iNormalizeMetaState2 = 872 - KeyEvent.normalizeMetaState(0);
                            int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                            byte[] bArr7 = $$a;
                            Object[] objArr16 = new Object[1];
                            a(bArr7[15], bArr7[23], bArr7[34], objArr16);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, iNormalizeMetaState2, iIndexOf2, 573025130, false, (String) objArr16[0], null);
                        }
                        ((Field) objColorUtils8).set(null, lValueOf2);
                        int i15 = IsEnabledMessage + 67;
                        FlutterError = i15 % 128;
                        i = 2;
                        int i16 = i15 % 2;
                        c = 3;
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
            int i17 = ((int[]) objArr[c])[0];
            int i18 = ((int[]) objArr[i])[0];
            if (i18 == i17) {
                int i19 = FlutterError + 87;
                IsEnabledMessage = i19 % 128;
                int i20 = i19 % i;
                objArr2 = new Object[4];
                objArr2[0] = new int[1];
                objArr2[i] = new int[]{i};
                objArr2[3] = new int[]{i};
                int i21 = ((int[]) objArr[0])[0];
                int i22 = ((int[]) objArr[i])[0];
                int i23 = ((int[]) objArr[3])[0];
                objArr2[1] = (String[]) objArr[1];
                int iMyUid = Process.myUid();
                int i24 = ~iMyUid;
                int i25 = i21 + (-1937304021) + (((~((-388972258) | i24)) | (~(iMyUid | 766618275))) * 333) + (((~(iMyUid | (-388972258))) | (~(i24 | 766618275))) * 333);
                int i26 = (i25 << 13) ^ i25;
                int i27 = i26 ^ (i26 >>> 17);
                ((int[]) objArr2[0])[0] = i27 ^ (i27 << 5);
            } else {
                ArrayList arrayList = new ArrayList();
                String[] strArr2 = (String[]) objArr[1];
                if (strArr2 != null) {
                    for (String str3 : strArr2) {
                        arrayList.add(str3);
                    }
                }
                Toast.makeText((Context) null, i18 / (((i18 - 1) * i18) % 2), 0).show();
                objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i28 = ((int[]) objArr[0])[0];
                int i29 = ((int[]) objArr[2])[0];
                int i30 = ((int[]) objArr[3])[0];
                String[] strArr3 = (String[]) objArr[1];
                int iMyPid = Process.myPid();
                int i31 = i28 + 1908815520 + (((~((-1425465) | iMyPid)) | 65544) * 345) + (((~((-1425465) | (~iMyPid))) | 1154099524) * 345) + ((~(iMyPid | (-65545))) * 345);
                int i32 = (i31 << 13) ^ i31;
                int i33 = i32 ^ (i32 >>> 17);
                ((int[]) objArr2[0])[0] = i33 ^ (i33 << 5);
            }
            int i34 = ((int[]) objArr2[0])[0];
            int i35 = i34 * i34;
            int i36 = -(1221277598 * i34);
            int i37 = ((((i35 | i36) << 1) - (i35 ^ i36)) - (~(-(i34 * (-1623725996))))) - (-417996848);
            int i38 = i37 >> 17;
            int i39 = (((-65535) & i38) + (i38 | (-65535))) / 32768;
            int i40 = ((i39 | 1) << 1) - (i39 ^ 1);
            int i41 = (i37 ^ i40) + ((i40 & i37) << 1);
            int i42 = ((i37 >> 18) - 32767) / 16384;
            int i43 = -(i41 ^ ((i42 & 1) + (i42 | 1)));
            int i44 = (i43 ^ 6) + ((i43 & 6) << 1);
            int i45 = ((i44 >> 24) + AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT) / 256;
            int i46 = (i45 & 1) + (i45 | 1);
            Intrinsics.checkNotNullParameter(str, "11;token".substring(10404 / (((-((i46 & 1) + (i46 | 1))) & i44) * 578)));
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(extraParam, "");
            try {
                h0 h0Var = ColorUtils().IsEnabledMessage;
                if (h0Var != null) {
                    String strColorUtils = h0Var.ColorUtils(str, true, str2, extraParam, null, null);
                    if (strColorUtils != null) {
                        return strColorUtils;
                    }
                    int i47 = IsEnabledMessage + 53;
                    FlutterError = i47 % 128;
                    int i48 = i47 % 2;
                }
            } catch (Exception unused2) {
            }
            return Global.UNDERSCORE;
        }

        /* JADX WARN: Path cross not found for [B:42:0x04f8, B:54:0x0534], limit reached: 87 */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0533  */
        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:72:0x0534
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.String ColorUtils(java.lang.String r24, java.lang.String r25, br.com.xpinc.xmd.common.external.ExtraParam r26, java.lang.String r27, java.lang.String r28) {
            /*
                Method dump skipped, instruction units count: 1483
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.XMD.Companion.ColorUtils(java.lang.String, java.lang.String, br.com.xpinc.xmd.common.external.ExtraParam, java.lang.String, java.lang.String):java.lang.String");
        }
    }

    public static final class a extends Lambda implements Function0<XMD> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final a IsEnabledMessage = new a();
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final XMD invoke() {
            int i = 2 % 2;
            XMD xmd = new XMD();
            int i2 = IsEnabledMessageCompanion + 85;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return xmd;
            }
            throw null;
        }

        public a() {
            super(0);
        }

        static {
            int i = ColorUtilsCompanion + 63;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    static {
        int i = Messages_gKt + 35;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/xmd/XMD$Builder;", "", "<init>", "()V", "Lkotlin/Function0;", "", "p0", "FlutterError", "(Lkotlin/jvm/functions/Function0;)Lbr/com/xpinc/xmd/XMD$Builder;", "Lbr/com/xpinc/xmd/XMD$Environment;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/xmd/XMD$Environment;)Lbr/com/xpinc/xmd/XMD$Builder;", "Landroid/content/Context;", "", "ColorUtils", "(Landroid/content/Context;)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        public final Builder FlutterError(Function0<String> p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 49;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Companion companion = XMD.INSTANCE;
            XMD xmdColorUtils = Companion.ColorUtils();
            Function0<String> function0 = Companion.ColorUtils().ColorUtilsCompanion;
            if (function0 != null) {
                int i4 = ColorUtilsCompanion + 65;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                p0 = function0;
            }
            xmdColorUtils.ColorUtilsCompanion = p0;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(Environment p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 19;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Companion companion = XMD.INSTANCE;
            XMD xmdColorUtils = Companion.ColorUtils();
            Intrinsics.checkNotNullParameter(p0, "");
            xmdColorUtils.FlutterError = p0;
            int i4 = ColorUtilsCompanion + 89;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public static void ColorUtils(Context p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 103;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Companion companion = XMD.INSTANCE;
            Companion.FlutterError(p0);
            int i4 = ColorUtilsCompanion + 31;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static final class b extends Lambda implements Function0<v1> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final v1 invoke() {
            int i = 2 % 2;
            f2 f2Var = new f2(XMD.this.FlutterError);
            e2 e2Var = new e2(f2Var);
            ConcurrentHashMap<String, Object> concurrentHashMap = f2Var.IsEnabledMessage;
            Object objInvoke = concurrentHashMap.get("provideExternalController");
            if (objInvoke == null) {
                int i2 = FlutterError + 41;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                objInvoke = e2Var.invoke();
                Object objPutIfAbsent = concurrentHashMap.putIfAbsent("provideExternalController", objInvoke);
                if (objPutIfAbsent != null) {
                    objInvoke = objPutIfAbsent;
                }
            }
            v1 v1Var = (v1) objInvoke;
            int i4 = FlutterError + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return v1Var;
        }

        public b() {
            super(0);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/xmd/XMD$HMACSize;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HMACSize {
        private static int Messages_gKt = 0;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApiCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;
        public static final HMACSize IsEnabledMessage = new HMACSize("SHA256", 0, "HmacSHA256");
        public static final HMACSize FlutterError = new HMACSize("SHA384", 1, "HmacSHA384");
        public static final HMACSize ColorUtils = new HMACSize("SHA512", 2, "HmacSHA512");
        private static final /* synthetic */ HMACSize[] ColorUtilsCompanion = FlutterError();

        public final String IsEnabledMessage() {
            String str;
            int i = 2 % 2;
            int i2 = Messages_gKt;
            int i3 = i2 + 43;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.IsEnabledMessage;
                int i4 = 53 / 0;
            } else {
                str = this.IsEnabledMessage;
            }
            int i5 = i2 + 81;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 54 / 0;
            }
            return str;
        }

        public static HMACSize[] values() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 69;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            HMACSize[] hMACSizeArr = (HMACSize[]) ColorUtilsCompanion.clone();
            int i4 = WakelockPlusApiCompanion + 77;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return hMACSizeArr;
        }

        public static HMACSize valueOf(String str) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 49;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            HMACSize hMACSize = (HMACSize) Enum.valueOf(HMACSize.class, str);
            int i4 = WakelockPlusApiCompanion + 123;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 17 / 0;
            }
            return hMACSize;
        }

        private HMACSize(String str, int i, String str2) {
            this.IsEnabledMessage = str2;
        }

        static {
            int i = ToggleMessage + 27;
            ToggleMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ HMACSize[] FlutterError() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 111;
            int i3 = i2 % 128;
            Messages_gKt = i3;
            int i4 = i2 % 2;
            HMACSize[] hMACSizeArr = {IsEnabledMessage, FlutterError, ColorUtils};
            int i5 = i3 + 97;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 41 / 0;
            }
            return hMACSizeArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/xmd/XMD$Environment;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Environment {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int WakelockPlusApi = 0;
        private static int WakelockPlusApiCompanion = 1;
        public static final Environment IsEnabledMessage = new Environment("PRD", 0);
        public static final Environment IsEnabledMessageCompanion = new Environment("HML", 1);
        private static final /* synthetic */ Environment[] FlutterError = ColorUtils();

        public static Environment[] values() {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Environment[] environmentArr = (Environment[]) FlutterError.clone();
            int i4 = ColorUtils + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return environmentArr;
        }

        public static Environment valueOf(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Environment environment = (Environment) Enum.valueOf(Environment.class, str);
            int i4 = ColorUtils + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return environment;
        }

        private Environment(String str, int i) {
        }

        static {
            int i = WakelockPlusApi + 7;
            WakelockPlusApiCompanion = i % 128;
            int i2 = i % 2;
        }

        private static final /* synthetic */ Environment[] ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Environment[] environmentArr = {IsEnabledMessage, IsEnabledMessageCompanion};
            int i5 = i3 + 37;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return environmentArr;
        }
    }
}
