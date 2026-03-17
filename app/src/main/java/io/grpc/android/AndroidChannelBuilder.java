package io.grpc.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.grpc.CallOptions;
import io.grpc.ClientCall;
import io.grpc.ConnectivityState;
import io.grpc.ForwardingChannelBuilder;
import io.grpc.InternalManagedChannelProvider;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.ManagedChannelProvider;
import io.grpc.MethodDescriptor;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes5.dex */
public final class AndroidChannelBuilder extends ForwardingChannelBuilder<AndroidChannelBuilder> {

    @Nullable
    private static final ManagedChannelProvider IsEnabledMessage = IsEnabledMessageCompanion();

    @Nullable
    public Context FlutterError;
    private final ManagedChannelBuilder<?> IsEnabledMessageCompanion;

    private static ManagedChannelProvider IsEnabledMessageCompanion() {
        try {
            ManagedChannelProvider managedChannelProvider = (ManagedChannelProvider) Class.forName("io.grpc.okhttp.OkHttpChannelProvider").asSubclass(ManagedChannelProvider.class).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (InternalManagedChannelProvider.ColorUtilsCompanion(managedChannelProvider)) {
                return managedChannelProvider;
            }
            return null;
        } catch (ClassCastException | ClassNotFoundException | Exception unused) {
            return null;
        }
    }

    static final class AndroidChannel extends ManagedChannel {

        @Nullable
        private final Context ColorUtils;
        private Runnable ColorUtilsCompanion;

        @Nullable
        private final ConnectivityManager FlutterError;
        private final Object IsEnabledMessage = new Object();
        private final ManagedChannel IsEnabledMessageCompanion;

        class NetworkReceiver extends BroadcastReceiver {
            private boolean IsEnabledMessageCompanion;
            private static final byte[] $$c = {53, -18, 68, -110};
            private static final int $$d = 148;
            private static int $10 = 0;
            private static int $11 = 1;
            private static final byte[] $$a = {Ascii.FF, -121, 59, -20, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
            private static final int $$b = 193;
            private static int WakelockPlusApi = 0;
            private static int ToggleMessageCompanion = 1;
            private static long FlutterError = 4626249980785337113L;
            private static int ColorUtilsCompanion = -1159847143;
            private static char IsEnabledMessage = 9899;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0028). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$e(int r6, short r7, int r8) {
                /*
                    int r8 = r8 + 65
                    byte[] r0 = io.grpc.android.AndroidChannelBuilder.AndroidChannel.NetworkReceiver.$$c
                    int r6 = r6 * 3
                    int r6 = r6 + 4
                    int r7 = r7 * 4
                    int r1 = r7 + 1
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    if (r0 != 0) goto L14
                    r3 = r7
                    r4 = r2
                    goto L28
                L14:
                    r3 = r2
                L15:
                    byte r4 = (byte) r8
                    r1[r3] = r4
                    if (r3 != r7) goto L20
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    return r6
                L20:
                    int r3 = r3 + 1
                    r4 = r0[r6]
                    r5 = r3
                    r3 = r8
                    r8 = r4
                    r4 = r5
                L28:
                    int r6 = r6 + 1
                    int r8 = -r8
                    int r8 = r8 + r3
                    r3 = r4
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: io.grpc.android.AndroidChannelBuilder.AndroidChannel.NetworkReceiver.$$e(int, short, int):java.lang.String");
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0030). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void a(short r6, int r7, short r8, java.lang.Object[] r9) {
                /*
                    int r6 = r6 * 3
                    int r6 = r6 + 67
                    byte[] r0 = io.grpc.android.AndroidChannelBuilder.AndroidChannel.NetworkReceiver.$$a
                    int r1 = 25 - r8
                    int r7 = r7 * 3
                    int r7 = 36 - r7
                    byte[] r1 = new byte[r1]
                    int r8 = 24 - r8
                    r2 = 0
                    if (r0 != 0) goto L17
                    r3 = r7
                    r7 = r8
                    r4 = r2
                    goto L30
                L17:
                    r3 = r2
                L18:
                    int r7 = r7 + 1
                    byte r4 = (byte) r6
                    r1[r3] = r4
                    if (r3 != r8) goto L27
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    r9[r2] = r6
                    return
                L27:
                    int r3 = r3 + 1
                    r4 = r0[r7]
                    r5 = r7
                    r7 = r6
                    r6 = r4
                    r4 = r3
                    r3 = r5
                L30:
                    int r6 = -r6
                    int r6 = r6 + r7
                    r7 = r3
                    r3 = r4
                    goto L18
                */
                throw new UnsupportedOperationException("Method not decompiled: io.grpc.android.AndroidChannelBuilder.AndroidChannel.NetworkReceiver.a(short, int, short, java.lang.Object[]):void");
            }

            private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
                char c2;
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
                int i3 = $10 + 35;
                $11 = i3 % 128;
                int i4 = i3 % 2;
                while (iCustomTabsCallbackDefault.FlutterError < length3) {
                    int i5 = $10 + 5;
                    $11 = i5 % 128;
                    int i6 = i5 % 2;
                    try {
                        Object[] objArr2 = {iCustomTabsCallbackDefault};
                        Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                        if (objColorUtils == null) {
                            byte b = (byte) 0;
                            byte b2 = b;
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getPressedStateDuration() >> 16), 807 - (ViewConfiguration.getLongPressTimeout() >> 16), 35 - View.resolveSize(0, 0), -1047576528, false, $$e(b, b2, (byte) (b2 + 2)), new Class[]{Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                        Object[] objArr3 = {iCustomTabsCallbackDefault};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                        if (objColorUtils2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (46053 - View.resolveSizeAndState(0, 0, 0)), View.MeasureSpec.getSize(0) + 3120, View.MeasureSpec.getSize(0) + 63, -1368802314, false, $$e(b3, b4, b4), new Class[]{Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                        Object[] objArr4 = {iCustomTabsCallbackDefault, Integer.valueOf(cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718), Integer.valueOf(cArr5[iIntValue])};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                        if (objColorUtils3 == null) {
                            byte b5 = (byte) 0;
                            byte b6 = b5;
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.alpha(0) + 27399), 1246 - TextUtils.indexOf((CharSequence) "", '0', 0), 6 - (ViewConfiguration.getTapTimeout() >> 16), 2069268111, false, $$e(b5, b6, (byte) (b6 + 3)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                        }
                        ((Method) objColorUtils3).invoke(null, objArr4);
                        Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                        if (objColorUtils4 == null) {
                            char touchSlop = (char) (64823 - (ViewConfiguration.getTouchSlop() >> 8));
                            int mode = 1221 - View.MeasureSpec.getMode(0);
                            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 26;
                            byte b7 = (byte) 0;
                            byte b8 = b7;
                            String str$$e = $$e(b7, b8, (byte) (b8 + 1));
                            c2 = 2;
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, mode, iNormalizeMetaState, -1308901185, false, str$$e, new Class[]{Integer.TYPE, Integer.TYPE});
                        } else {
                            c2 = 2;
                        }
                        cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                        cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                        cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr3[iCustomTabsCallbackDefault.FlutterError] ^ cArr4[iIntValue2])) ^ (FlutterError ^ 4626249980785337113L)) ^ ((long) ((int) (((long) ColorUtilsCompanion) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) IsEnabledMessage) ^ 4626249980785337113L))));
                        iCustomTabsCallbackDefault.FlutterError++;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                objArr[0] = new String(cArr6);
            }

            private NetworkReceiver() {
                this.IsEnabledMessageCompanion = false;
            }

            /* synthetic */ NetworkReceiver(AndroidChannel androidChannel, byte b) {
                this();
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) throws Throwable {
                Object[] objArr;
                char c;
                int i = 2 % 2;
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                boolean z = this.IsEnabledMessageCompanion;
                boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
                this.IsEnabledMessageCompanion = z2;
                if (z2) {
                    int i2 = WakelockPlusApi;
                    int i3 = i2 + 109;
                    ToggleMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    if (!z) {
                        int i5 = i2 + 115;
                        ToggleMessageCompanion = i5 % 128;
                        if (i5 % 2 == 0) {
                            AndroidChannel.this.IsEnabledMessageCompanion.ColorUtilsCompanion();
                            int i6 = 57 / 0;
                        } else {
                            AndroidChannel.this.IsEnabledMessageCompanion.ColorUtilsCompanion();
                        }
                    }
                }
                Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
                if (objColorUtils == null) {
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    int gidForName = Process.getGidForName("") + 873;
                    int i7 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
                    byte[] bArr = $$a;
                    Object[] objArr2 = new Object[1];
                    a(bArr[18], bArr[34], bArr[15], objArr2);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, gidForName, i7, 573025130, false, (String) objArr2[0], null);
                }
                long j = ((Field) objColorUtils).getLong(null);
                Object[] objArr3 = new Object[1];
                b((char) (ImageFormat.getBitsPerPixel(0) + 1), new char[]{0, 0, 0, 0}, TextUtils.getTrimmedLength(""), new char[]{59811, 17626, 11237, 407}, new char[]{22301, 46410, 29186, 6843, 62747, 63514, 50188, 43207, 31593, 63910, 31977, 58624, 3514, 18123, 34707, 7967, 31766, 21855, 63000, 12609, 30331, 7180}, objArr3);
                Class<?> cls = Class.forName((String) objArr3[0]);
                Object[] objArr4 = new Object[1];
                b((char) (63805 - (ViewConfiguration.getFadingEdgeLength() >> 16)), new char[]{0, 0, 0, 0}, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1756385778, new char[]{62246, 45137, 15720, 4857}, new char[]{55407, 29811, 8368, 32005, 42591, 45522, 23544, 27293, 59622, 7787, 20161, 54299, 56916, 27138, 64677}, objArr4);
                long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
                if (objColorUtils2 == null) {
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0') + 1);
                    int i8 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 36;
                    byte[] bArr2 = $$a;
                    Object[] objArr5 = new Object[1];
                    a(bArr2[15], bArr2[29], bArr2[23], objArr5);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i8, iIndexOf, -1719256914, false, (String) objArr5[0], null);
                }
                if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                    Object[] objArr6 = new Object[1];
                    b((char) (39360 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), new char[]{0, 0, 0, 0}, ViewConfiguration.getMinimumFlingVelocity() >> 16, new char[]{51122, 6466, 49177, 23193}, new char[]{47418, 20257, 36847, 33559, 59281, 9023, 5049, 2711, 15210, 7876, 39812, 27902, 48089, 64362, 12293, 34965}, objArr6);
                    Class<?> cls2 = Class.forName((String) objArr6[0]);
                    Object[] objArr7 = new Object[1];
                    b((char) (18350 - TextUtils.lastIndexOf("", '0', 0)), new char[]{0, 0, 0, 0}, ViewConfiguration.getDoubleTapTimeout() >> 16, new char[]{9442, 25828, 44923, 29255}, new char[]{18770, 45877, 50943, 57357, 32597, 27663, 28414, 10273, 63955, 33818, 20940, 63154, 31620, 47250, 13782, 13289}, objArr7);
                    int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
                    try {
                        Object[] objArr8 = {-1007493316};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), TextUtils.lastIndexOf("", '0', 0) + 1189, (ViewConfiguration.getEdgeSlop() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                        }
                        Object[] objArr9 = {Integer.valueOf(iIntValue), 0, 406715801, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                        if (objColorUtils4 == null) {
                            char c2 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                            int i9 = 872 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                            int iRed = Color.red(0) + 35;
                            byte[] bArr3 = $$a;
                            Object[] objArr10 = new Object[1];
                            a(bArr3[11], bArr3[15], bArr3[7], objArr10);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(c2, i9, iRed, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Drawable.resolveOpacity(0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1090, 52 - KeyEvent.keyCodeFromString("")), Boolean.TYPE});
                        }
                        Object[] objArr11 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                        Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                        if (objColorUtils5 == null) {
                            char mode = (char) View.MeasureSpec.getMode(0);
                            int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                            int i10 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                            byte[] bArr4 = $$a;
                            byte b = bArr4[11];
                            byte b2 = bArr4[15];
                            byte b3 = bArr4[7];
                            Object[] objArr12 = new Object[1];
                            a(b, b2, b3, objArr12);
                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(mode, capsMode, i10, 1224434860, false, (String) objArr12[0], null);
                        }
                        ((Field) objColorUtils5).set(null, objArr11);
                        try {
                            Object[] objArr13 = new Object[1];
                            b((char) ExpandableListView.getPackedPositionGroup(0L), new char[]{0, 0, 0, 0}, ViewConfiguration.getMaximumFlingVelocity() >> 16, new char[]{59811, 17626, 11237, 407}, new char[]{22301, 46410, 29186, 6843, 62747, 63514, 50188, 43207, 31593, 63910, 31977, 58624, 3514, 18123, 34707, 7967, 31766, 21855, 63000, 12609, 30331, 7180}, objArr13);
                            Class<?> cls3 = Class.forName((String) objArr13[0]);
                            Object[] objArr14 = new Object[1];
                            b((char) (63804 - TextUtils.indexOf((CharSequence) "", '0')), new char[]{0, 0, 0, 0}, 1756385779 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), new char[]{62246, 45137, 15720, 4857}, new char[]{55407, 29811, 8368, 32005, 42591, 45522, 23544, 27293, 59622, 7787, 20161, 54299, 56916, 27138, 64677}, objArr14);
                            long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                            Long lValueOf = Long.valueOf(jLongValue2);
                            Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                            if (objColorUtils6 == null) {
                                char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                                int iIndexOf2 = TextUtils.indexOf("", "") + 872;
                                int gidForName2 = Process.getGidForName("") + 36;
                                byte[] bArr5 = $$a;
                                Object[] objArr15 = new Object[1];
                                a(bArr5[15], bArr5[29], bArr5[23], objArr15);
                                objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iIndexOf2, gidForName2, -1719256914, false, (String) objArr15[0], null);
                            }
                            ((Field) objColorUtils6).set(null, lValueOf);
                            Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                            Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                            if (objColorUtils7 == null) {
                                char cIndexOf2 = (char) TextUtils.indexOf("", "", 0, 0);
                                int iIndexOf3 = 872 - TextUtils.indexOf("", "", 0);
                                int i11 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34;
                                byte[] bArr6 = $$a;
                                Object[] objArr16 = new Object[1];
                                a(bArr6[18], bArr6[34], bArr6[15], objArr16);
                                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iIndexOf3, i11, 573025130, false, (String) objArr16[0], null);
                            }
                            ((Field) objColorUtils7).set(null, lValueOf2);
                            objArr = objArr11;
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
                } else {
                    int i12 = ToggleMessageCompanion + 113;
                    WakelockPlusApi = i12 % 128;
                    int i13 = i12 % 2;
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils8 == null) {
                        char cIndexOf3 = (char) TextUtils.indexOf("", "", 0);
                        int i14 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 871;
                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[11], bArr7[15], bArr7[7], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf3, i14, scrollDefaultDelay, 1224434860, false, (String) objArr17[0], null);
                    }
                    Object[] objArr18 = (Object[]) ((Field) objColorUtils8).get(null);
                    objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                    int i15 = ((int[]) objArr18[2])[0];
                    int i16 = ((int[]) objArr18[3])[0];
                    String[] strArr = (String[]) objArr18[1];
                    int iIdentityHashCode = System.identityHashCode(this);
                    int i17 = 593863156 + ((~(iIdentityHashCode | 327943623)) * 216);
                    int i18 = ~iIdentityHashCode;
                    int i19 = i17 + (((-542171705) | i18) * (-216)) + (((~(i18 | 327943623)) | 827646909) * 216) + 406715801;
                    int i20 = (i19 << 13) ^ i19;
                    int i21 = i20 ^ (i20 >>> 17);
                    ((int[]) objArr[0])[0] = i21 ^ (i21 << 5);
                    c = 3;
                }
                int i22 = ((int[]) objArr[c])[0];
                int i23 = ((int[]) objArr[2])[0];
                if (i23 == i22) {
                    Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
                    int i24 = ((int[]) objArr[0])[0];
                    int i25 = ((int[]) objArr[2])[0];
                    int i26 = ((int[]) objArr[3])[0];
                    String[] strArr2 = (String[]) objArr[1];
                    int iIdentityHashCode2 = System.identityHashCode(this);
                    int i27 = ~((-872585994) | iIdentityHashCode2);
                    int i28 = ~iIdentityHashCode2;
                    int i29 = i24 + 1561280244 + ((i27 | (~(283004539 | i28))) * (-1808)) + (((~((-268569098) | iIdentityHashCode2)) | (~(i28 | 887021435))) * 904) + (((~(iIdentityHashCode2 | (-283004540))) | 604016896 | (~(872585993 | i28))) * 904);
                    int i30 = (i29 << 13) ^ i29;
                    int i31 = i30 ^ (i30 >>> 17);
                    ((int[]) objArr19[0])[0] = i31 ^ (i31 << 5);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                String[] strArr3 = (String[]) objArr[1];
                if (strArr3 != null) {
                    int i32 = 0;
                    while (i32 < strArr3.length) {
                        int i33 = WakelockPlusApi + 111;
                        ToggleMessageCompanion = i33 % 128;
                        if (i33 % 2 == 0) {
                            arrayList.add(strArr3[i32]);
                            i32 += 2;
                        } else {
                            arrayList.add(strArr3[i32]);
                            i32++;
                        }
                    }
                }
                int[] iArr = new int[i23];
                int i34 = i23 - 1;
                iArr[i34] = 1;
                Toast.makeText((Context) null, iArr[((i23 * i34) % 2) - 1], 1).show();
                Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
                int i35 = ((int[]) objArr[0])[0];
                int i36 = ((int[]) objArr[2])[0];
                int i37 = ((int[]) objArr[3])[0];
                String[] strArr4 = (String[]) objArr[1];
                int iIdentityHashCode3 = System.identityHashCode(this);
                int i38 = i35 + (-194486768) + (((-12588165) | iIdentityHashCode3) * (-381)) + (((~((~iIdentityHashCode3) | 840936192)) | (-551458181)) * 381) + 501123188;
                int i39 = (i38 << 13) ^ i38;
                int i40 = i39 ^ (i39 >>> 17);
                ((int[]) objArr20[0])[0] = i40 ^ (i40 << 5);
            }
        }

        AndroidChannel(ManagedChannel managedChannel, @Nullable Context context) {
            this.IsEnabledMessageCompanion = managedChannel;
            this.ColorUtils = context;
            if (context != null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                this.FlutterError = connectivityManager;
                try {
                    byte b = 0;
                    if (Build.VERSION.SDK_INT >= 24 && connectivityManager != null) {
                        final DefaultNetworkCallback defaultNetworkCallback = new DefaultNetworkCallback(this, b);
                        connectivityManager.registerDefaultNetworkCallback(defaultNetworkCallback);
                        this.ColorUtilsCompanion = new Runnable() { // from class: io.grpc.android.AndroidChannelBuilder.AndroidChannel.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AndroidChannel.this.FlutterError.unregisterNetworkCallback(defaultNetworkCallback);
                            }
                        };
                        return;
                    } else {
                        final NetworkReceiver networkReceiver = new NetworkReceiver(this, b);
                        context.registerReceiver(networkReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        this.ColorUtilsCompanion = new Runnable() { // from class: io.grpc.android.AndroidChannelBuilder.AndroidChannel.2
                            @Override // java.lang.Runnable
                            public void run() {
                                AndroidChannel.this.ColorUtils.unregisterReceiver(networkReceiver);
                            }
                        };
                        return;
                    }
                } catch (SecurityException unused) {
                    return;
                }
            }
            this.FlutterError = null;
        }

        private void ColorUtils() {
            synchronized (this.IsEnabledMessage) {
                Runnable runnable = this.ColorUtilsCompanion;
                if (runnable != null) {
                    runnable.run();
                    this.ColorUtilsCompanion = null;
                }
            }
        }

        @Override // io.grpc.ManagedChannel
        public final ManagedChannel IsEnabledMessageCompanion() {
            ColorUtils();
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }

        @Override // io.grpc.ManagedChannel
        public final ManagedChannel IsEnabledMessage() {
            ColorUtils();
            return this.IsEnabledMessageCompanion.IsEnabledMessage();
        }

        @Override // io.grpc.ManagedChannel
        public final boolean ColorUtils(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.IsEnabledMessageCompanion.ColorUtils(j, timeUnit);
        }

        @Override // io.grpc.Channel
        public final <RequestT, ResponseT> ClientCall<RequestT, ResponseT> ColorUtils(MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
            return this.IsEnabledMessageCompanion.ColorUtils(methodDescriptor, callOptions);
        }

        @Override // io.grpc.Channel
        public final String FlutterError() {
            return this.IsEnabledMessageCompanion.FlutterError();
        }

        @Override // io.grpc.ManagedChannel
        public final ConnectivityState IsEnabledMessage(boolean z) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(z);
        }

        @Override // io.grpc.ManagedChannel
        public final void IsEnabledMessage(ConnectivityState connectivityState, Runnable runnable) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(connectivityState, runnable);
        }

        @Override // io.grpc.ManagedChannel
        public final void ColorUtilsCompanion() {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }

        class DefaultNetworkCallback extends ConnectivityManager.NetworkCallback {
            private DefaultNetworkCallback() {
            }

            /* synthetic */ DefaultNetworkCallback(AndroidChannel androidChannel, byte b) {
                this();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                AndroidChannel.this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onBlockedStatusChanged(Network network, boolean z) {
                if (z) {
                    return;
                }
                AndroidChannel.this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            }
        }
    }

    public static AndroidChannelBuilder IsEnabledMessageCompanion(ManagedChannelBuilder<?> managedChannelBuilder) {
        return new AndroidChannelBuilder(managedChannelBuilder);
    }

    private AndroidChannelBuilder(ManagedChannelBuilder<?> managedChannelBuilder) {
        this.IsEnabledMessageCompanion = (ManagedChannelBuilder) Preconditions.checkNotNull(managedChannelBuilder, "delegateBuilder");
    }

    @Override // io.grpc.ForwardingChannelBuilder, io.grpc.ManagedChannelBuilder
    public final ManagedChannel ColorUtilsCompanion() {
        return new AndroidChannel(this.IsEnabledMessageCompanion.ColorUtilsCompanion(), this.FlutterError);
    }

    @Override // io.grpc.ForwardingChannelBuilder
    public final ManagedChannelBuilder<?> IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
