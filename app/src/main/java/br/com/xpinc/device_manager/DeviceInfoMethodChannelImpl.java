package br.com.xpinc.device_manager;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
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
import br.com.xp.components.XPValueSelectorView;
import br.com.xpinc.xmd.XMD;
import br.com.xpinc.xmd.common.external.ExtraItem;
import br.com.xpinc.xmd.common.external.ExtraParam;
import br.com.xpinc.xmd.common.external.ExtraValue;
import br.com.xpinc.xmd.common.external.XMDExtractorType;
import br.com.xpinc.xmd.external.exception.XmdException;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsCallback;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;
import o._CREATION;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\n\u0010\u0013J\u0019\u0010\u0011\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0015J\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u000bJ\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019"}, d2 = {"Lbr/com/xpinc/device_manager/DeviceInfoMethodChannelImpl;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "", "FlutterError", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "", "p2", "p3", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ColorUtils", "", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;Z)V", "Lbr/com/xpinc/xmd/XMD$HMACSize;", "(Ljava/lang/String;)Lbr/com/xpinc/xmd/XMD$HMACSize;", "onMethodCall", "ColorUtilsCompanion", "IsEnabledMessage", "Landroid/content/Context;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceInfoMethodChannelImpl implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context IsEnabledMessage;
    private static final byte[] $$c = {108, PSSSigner.TRAILER_IMPLICIT, 74, -36};
    private static final int $$d = 197;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {4, 32, -127, -11, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 11;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static long ColorUtilsCompanion = 4626249980785337113L;
    private static int ColorUtils = -1159847143;
    private static char FlutterError = 9371;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r7, short r8, int r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r7 = 68 - r7
            byte[] r0 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.$$c
            int r9 = r9 * 4
            int r9 = 1 - r9
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2b
        L14:
            r3 = r2
        L15:
            r6 = r8
            r8 = r7
            r7 = r6
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r6
        L2b:
            int r8 = r8 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.$$e(byte, short, int):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = (~(i5 | i4)) | i;
        int i8 = (~((~i4) | i5)) | i;
        int i9 = (~i) | i5;
        int i10 = i + i5 + i3 + (440753341 * i6) + ((-634449194) * i2);
        int i11 = i10 * i10;
        int i12 = ((-907101825) * i) + 1075183616 + ((-1421434046) * i5) + (i7 * (-1603099839)) + ((-1603099839) * i8) + (1603099839 * i9) + (181665792 * i3) + (780402688 * i6) + ((-180879360) * i2) + (353763328 * i11);
        int i13 = (i * 892202253) + 1676176333 + (i5 * 892200102) + (i7 * (-717)) + (i8 * (-717)) + (i9 * 717) + (i3 * 892200819) + (i6 * (-770690073)) + (i2 * 448958498) + (i11 * 1390542848);
        return i12 + ((i13 * i13) * (-1042677760)) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r0 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.$$a
            int r9 = r9 * 3
            int r9 = r9 + 67
            int r7 = r7 + 10
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r9 = r8
            r4 = r2
            goto L2a
        L15:
            r3 = r2
            r6 = r9
            r9 = r8
            r8 = r6
        L19:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L28:
            r3 = r0[r9]
        L2a:
            int r8 = r8 + r3
            int r9 = r9 + 1
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.a(short, short, short, java.lang.Object[]):void");
    }

    public DeviceInfoMethodChannelImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = context;
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr2.length;
        char[] cArr4 = new char[length];
        int length2 = cArr.length;
        char[] cArr5 = new char[length2];
        int i4 = 0;
        System.arraycopy(cArr2, 0, cArr4, 0, length);
        System.arraycopy(cArr, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i5 = $10 + 23;
            $11 = i5 % 128;
            int i6 = i5 % i2;
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i4] = iCustomTabsCallbackDefault;
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    char cRgb = (char) (Color.rgb(i4, i4, i4) + 16777216);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 808;
                    int iRed = Color.red(i4) + 35;
                    byte b = (byte) ($$d & 3);
                    byte b2 = (byte) (b - 1);
                    String str$$e = $$e(b, b2, b2);
                    Class[] clsArr = new Class[1];
                    clsArr[i4] = Object.class;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cRgb, iIndexOf, iRed, -1047576528, false, str$$e, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                try {
                    Object[] objArr3 = new Object[1];
                    objArr3[i4] = iCustomTabsCallbackDefault;
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 3;
                        byte b4 = (byte) (b3 - 3);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.getCapsMode("", i4, i4) + 46053), 3120 - View.MeasureSpec.getMode(i4), Color.green(i4) + 63, -1368802314, false, $$e(b3, b4, b4), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                    try {
                        Object[] objArr4 = {iCustomTabsCallbackDefault, Integer.valueOf(cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718), Integer.valueOf(cArr5[iIntValue])};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                        if (objColorUtils3 == null) {
                            byte b5 = (byte) 0;
                            byte b6 = b5;
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ImageFormat.getBitsPerPixel(0) + 27400), Gravity.getAbsoluteGravity(0, 0) + 1247, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 5, 2069268111, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                        }
                        ((Method) objColorUtils3).invoke(null, objArr4);
                        try {
                            Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                            Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                            if (objColorUtils4 == null) {
                                byte b7 = (byte) 2;
                                byte b8 = (byte) (b7 - 2);
                                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (64823 - KeyEvent.normalizeMetaState(0)), 1221 - KeyEvent.keyCodeFromString(""), 26 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), -1308901185, false, $$e(b7, b8, b8), new Class[]{Integer.TYPE, Integer.TYPE});
                            }
                            cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                            cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                            cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (ColorUtilsCompanion ^ 4626249980785337113L)) ^ ((long) ((int) (((long) ColorUtils) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) FlutterError) ^ 4626249980785337113L))));
                            iCustomTabsCallbackDefault.FlutterError++;
                            int i7 = $10 + 43;
                            $11 = i7 % 128;
                            if (i7 % 2 == 0) {
                                int i8 = 3 % 2;
                            }
                            i2 = 2;
                            i4 = 0;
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

    /* JADX WARN: Removed duplicated region for block: B:49:0x0556 A[Catch: Exception -> 0x06d7, PHI: r3
      0x0556: PHI (r3v36 java.lang.String) = (r3v35 java.lang.String), (r3v37 java.lang.String) binds: [B:48:0x0554, B:45:0x054f] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x06d7, blocks: (B:3:0x0013, B:5:0x0027, B:6:0x0064, B:8:0x00ef, B:9:0x0127, B:11:0x013c, B:13:0x0145, B:14:0x017e, B:38:0x04c9, B:40:0x04d8, B:43:0x054a, B:87:0x068b, B:49:0x0556, B:50:0x055a, B:52:0x055f, B:55:0x0569, B:57:0x058a, B:60:0x0594, B:62:0x05bc, B:65:0x062f, B:67:0x0633, B:70:0x063c, B:72:0x0640, B:75:0x0649, B:77:0x064d, B:80:0x0656, B:82:0x065a, B:85:0x0663, B:47:0x0552, B:89:0x068f, B:91:0x069a, B:95:0x06a9, B:96:0x06b1, B:97:0x06b9, B:98:0x06be, B:15:0x01f1, B:26:0x0362, B:28:0x0368, B:29:0x03ae, B:31:0x0429, B:33:0x0436, B:34:0x0470, B:36:0x0486, B:37:0x04c2, B:99:0x06bf, B:100:0x06c4, B:102:0x06c6, B:104:0x06cc, B:105:0x06cd, B:107:0x06cf, B:109:0x06d5, B:110:0x06d6, B:30:0x03b3, B:21:0x02b7, B:23:0x02e1, B:24:0x0357, B:16:0x026b, B:18:0x027f, B:19:0x02b0), top: B:118:0x0013, inners: #0, #1, #3 }] */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r31, io.flutter.plugin.common.MethodChannel.Result r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2019
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private final void ColorUtilsCompanion(MethodCall p0, MethodChannel.Result p1) {
        XMD.Environment environment;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) p0.argument("environment");
        String lowerCase = null;
        if (str != null) {
            int i4 = IsEnabledMessage + 87;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.checkNotNullExpressionValue(str.toLowerCase(Locale.ROOT), "");
                lowerCase.hashCode();
                throw null;
            }
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        }
        XMD.Builder builder = new XMD.Builder();
        if (Intrinsics.areEqual(lowerCase, "prod") || Intrinsics.areEqual(lowerCase, "prd")) {
            environment = XMD.Environment.IsEnabledMessage;
        } else {
            int i5 = ToggleMessage + 75;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            environment = XMD.Environment.IsEnabledMessageCompanion;
            int i7 = ToggleMessage + 3;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        builder.IsEnabledMessageCompanion(environment);
        XMD.Builder.ColorUtils(this.IsEnabledMessage);
        p1.success(Boolean.TRUE);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final MethodCall methodCall = (MethodCall) objArr[0];
        final MethodChannel.Result result = (MethodChannel.Result) objArr[1];
        int i = 2 % 2;
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>() { // from class: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl$collectData$1
            private static final byte[] $$c = {110, -60, -37, -73};
            private static final int $$d = 99;
            private static int $10 = 0;
            private static int $11 = 1;
            private static final byte[] $$a = {109, -106, -80, -79, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
            private static final int $$b = DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER;
            private static int $ColorUtils = 0;
            private static int $IsEnabledMessageCompanion = 1;
            private static char[] ColorUtilsCompanion = {7700, 7876, 7878, 7872, 7935, 7875, 7877, 7718, 7901, 7934, 7903, 7727, 7877, 7925, 7928, 7875, 7878, 7895, 7892, 7874, 7878, 7876, 7791, 7686, 7686, 7737, 7729, 7724, 7733, 7739, 7733, 7736, 7732, 7734, 7731, 7725, 7739, 7787, 7732, 7729, 7726, 7723, 7739, 7709, 7703, 7735, 7738, 7739, 7696, 7706, 7734, 7734, 7736, 7785, 7688, 7684, 7732, 7737, 7738, 7739, 7737, 7732, 7724, 7731, 7731, 7723, 7741, 7689, 7735};

            /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0028). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$e(short r6, short r7, int r8) {
                /*
                    int r8 = r8 * 4
                    int r8 = r8 + 4
                    byte[] r0 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl$collectData$1.$$c
                    int r7 = r7 + 104
                    int r6 = r6 * 4
                    int r1 = r6 + 1
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    if (r0 != 0) goto L14
                    r3 = r8
                    r4 = r2
                    goto L28
                L14:
                    r3 = r2
                L15:
                    byte r4 = (byte) r7
                    r1[r3] = r4
                    if (r3 != r6) goto L20
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    return r6
                L20:
                    r4 = r0[r8]
                    int r3 = r3 + 1
                    r5 = r3
                    r3 = r8
                    r8 = r4
                    r4 = r5
                L28:
                    int r8 = -r8
                    int r7 = r7 + r8
                    int r8 = r3 + 1
                    r3 = r4
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl$collectData$1.$$e(short, short, int):java.lang.String");
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void a(short r6, short r7, byte r8, java.lang.Object[] r9) {
                /*
                    int r8 = r8 * 3
                    int r8 = 37 - r8
                    int r7 = r7 * 3
                    int r7 = r7 + 67
                    int r0 = 25 - r6
                    byte[] r1 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl$collectData$1.$$a
                    byte[] r0 = new byte[r0]
                    int r6 = 24 - r6
                    r2 = 0
                    if (r1 != 0) goto L17
                    r7 = r6
                    r3 = r8
                    r4 = r2
                    goto L2d
                L17:
                    r3 = r2
                L18:
                    byte r4 = (byte) r7
                    r0[r3] = r4
                    if (r3 != r6) goto L25
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r0, r2)
                    r9[r2] = r6
                    return
                L25:
                    int r3 = r3 + 1
                    r4 = r1[r8]
                    r5 = r3
                    r3 = r8
                    r8 = r4
                    r4 = r5
                L2d:
                    int r8 = -r8
                    int r7 = r7 + r8
                    int r8 = r3 + 1
                    r3 = r4
                    goto L18
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl$collectData$1.a(short, short, byte, java.lang.Object[]):void");
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() throws Throwable {
                int i2 = 2 % 2;
                int i3 = $IsEnabledMessageCompanion + 85;
                $ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ColorUtilsCompanion();
                Unit unit = Unit.INSTANCE;
                int i5 = $ColorUtils + 93;
                $IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 56 / 0;
                }
                return unit;
            }

            private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr2) throws Throwable {
                int i2;
                int length;
                char[] cArr;
                int i3;
                int i4 = 2 % 2;
                _CREATION _creation = new _CREATION();
                int i5 = 0;
                int i6 = iArr[0];
                int i7 = iArr[1];
                int i8 = iArr[2];
                int i9 = iArr[3];
                char[] cArr2 = ColorUtilsCompanion;
                char c = '0';
                int i10 = 65428;
                float f = 0.0f;
                if (cArr2 != null) {
                    int i11 = $10 + 21;
                    $11 = i11 % 128;
                    if (i11 % 2 == 0) {
                        length = cArr2.length;
                        cArr = new char[length];
                        i3 = 1;
                    } else {
                        length = cArr2.length;
                        cArr = new char[length];
                        i3 = 0;
                    }
                    while (i3 < length) {
                        try {
                            Object[] objArr3 = new Object[1];
                            objArr3[i5] = Integer.valueOf(cArr2[i3]);
                            Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                            if (objColorUtils == null) {
                                byte b = (byte) i5;
                                byte b2 = b;
                                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (i10 - (TypedValue.complexToFraction(i5, f, f) > f ? 1 : (TypedValue.complexToFraction(i5, f, f) == f ? 0 : -1))), AndroidCharacter.getMirror(c) + 3032, 40 - (ViewConfiguration.getKeyRepeatDelay() >> 16), -452356506, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                            }
                            cArr[i3] = ((Character) ((Method) objColorUtils).invoke(null, objArr3)).charValue();
                            i3++;
                            i5 = 0;
                            c = '0';
                            i10 = 65428;
                            f = 0.0f;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    }
                    int i12 = $10 + 75;
                    $11 = i12 % 128;
                    int i13 = i12 % 2;
                    cArr2 = cArr;
                }
                char[] cArr3 = new char[i7];
                System.arraycopy(cArr2, i6, cArr3, 0, i7);
                if (bArr != null) {
                    char[] cArr4 = new char[i7];
                    _creation.FlutterError = 0;
                    char c2 = 0;
                    while (_creation.FlutterError < i7) {
                        int i14 = $11 + 49;
                        $10 = i14 % 128;
                        if (i14 % 2 == 0 ? bArr[_creation.FlutterError] != 1 : bArr[_creation.FlutterError] != 0) {
                            int i15 = _creation.FlutterError;
                            try {
                                Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                                Object objColorUtils2 = ICustomTabsService.ColorUtils(1757979146);
                                if (objColorUtils2 == null) {
                                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getLongPressTimeout() >> 16), (-16776996) - Color.rgb(0, 0, 0), 28 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                                }
                                cArr4[i15] = ((Character) ((Method) objColorUtils2).invoke(null, objArr4)).charValue();
                            } catch (Throwable th2) {
                                Throwable cause2 = th2.getCause();
                                if (cause2 == null) {
                                    throw th2;
                                }
                                throw cause2;
                            }
                        } else {
                            int i16 = _creation.FlutterError;
                            Object[] objArr5 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1316338894);
                            if (objColorUtils3 == null) {
                                byte b3 = (byte) 0;
                                byte b4 = (byte) (b3 + 1);
                                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 981 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 48 - (ViewConfiguration.getWindowTouchSlop() >> 8), 1245306614, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                            }
                            cArr4[i16] = ((Character) ((Method) objColorUtils3).invoke(null, objArr5)).charValue();
                        }
                        c2 = cArr4[_creation.FlutterError];
                        Object[] objArr6 = {_creation, _creation};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                        if (objColorUtils4 == null) {
                            byte b5 = (byte) 0;
                            byte b6 = (byte) (b5 + 2);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (65428 - (KeyEvent.getMaxKeyCode() >> 16)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 3079, 41 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 1584975169, false, $$e(b5, b6, (byte) (b6 - 2)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objColorUtils4).invoke(null, objArr6);
                    }
                    cArr3 = cArr4;
                }
                if (i9 > 0) {
                    char[] cArr5 = new char[i7];
                    i2 = 0;
                    System.arraycopy(cArr3, 0, cArr5, 0, i7);
                    int i17 = i7 - i9;
                    System.arraycopy(cArr5, 0, cArr3, i17, i9);
                    System.arraycopy(cArr5, i9, cArr3, 0, i17);
                } else {
                    i2 = 0;
                }
                if (z) {
                    char[] cArr6 = new char[i7];
                    _creation.FlutterError = i2;
                    int i18 = $11 + 7;
                    $10 = i18 % 128;
                    int i19 = 2;
                    int i20 = i18 % 2;
                    while (_creation.FlutterError < i7) {
                        int i21 = $11 + 77;
                        $10 = i21 % 128;
                        if (i21 % i19 != 0) {
                            cArr6[_creation.FlutterError] = cArr3[(i7 >>> _creation.FlutterError) >> 1];
                        } else {
                            cArr6[_creation.FlutterError] = cArr3[(i7 - _creation.FlutterError) - 1];
                        }
                        _creation.FlutterError++;
                        i19 = 2;
                    }
                    cArr3 = cArr6;
                }
                if (i8 > 0) {
                    int i22 = $10 + 79;
                    $11 = i22 % 128;
                    int i23 = i22 % 2;
                    int i24 = 0;
                    while (true) {
                        _creation.FlutterError = i24;
                        if (_creation.FlutterError >= i7) {
                            break;
                        }
                        cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                        i24 = _creation.FlutterError + 1;
                    }
                }
                objArr2[0] = new String(cArr3);
            }

            public final void ColorUtilsCompanion() throws Throwable {
                Object[] objArr2;
                char c;
                Object[] objArr3;
                char c2;
                int i2 = 2 % 2;
                int i3 = $ColorUtils + 7;
                $IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = (String) methodCall.argument("ik");
                if (str == null) {
                    str = "";
                }
                String str2 = (String) methodCall.argument("ial");
                if (str2 == null) {
                    str2 = "";
                }
                MethodChannel.Result result2 = result;
                Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
                if (objColorUtils == null) {
                    char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                    int i5 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
                    byte[] bArr = $$a;
                    Object[] objArr4 = new Object[1];
                    a(bArr[15], bArr[18], bArr[34], objArr4);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, i5, minimumFlingVelocity, 573025130, false, (String) objArr4[0], null);
                }
                long j = ((Field) objColorUtils).getLong(null);
                Object[] objArr5 = new Object[1];
                b(false, new int[]{0, 22, 50, 0}, new byte[]{1, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, objArr5);
                Class<?> cls = Class.forName((String) objArr5[0]);
                Object[] objArr6 = new Object[1];
                b(true, new int[]{22, 15, 0, 9}, new byte[]{1, 1, 0, 1, 0, 1, 1, 1, 1, 0, 0, 0, 1, 0, 1}, objArr6);
                long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr6[0], new Class[0]).invoke(null, new Object[0])).longValue();
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
                if (objColorUtils2 == null) {
                    int pressedStateDuration = 872 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
                    byte[] bArr2 = $$a;
                    Object[] objArr7 = new Object[1];
                    a(bArr2[23], bArr2[15], bArr2[29], objArr7);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), pressedStateDuration, packedPositionChild, -1719256914, false, (String) objArr7[0], null);
                }
                if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils3 == null) {
                        char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0');
                        int i6 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35;
                        byte[] bArr3 = $$a;
                        Object[] objArr8 = new Object[1];
                        a(bArr3[7], bArr3[11], bArr3[15], objArr8);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, iIndexOf, i6, 1224434860, false, (String) objArr8[0], null);
                    }
                    Object[] objArr9 = (Object[]) ((Field) objColorUtils3).get(null);
                    objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                    int i7 = ((int[]) objArr9[2])[0];
                    int i8 = ((int[]) objArr9[3])[0];
                    String[] strArr = (String[]) objArr9[1];
                    int iIdentityHashCode = System.identityHashCode(this);
                    int i9 = (((~(iIdentityHashCode | 1018347714)) | 137242818) * 56) + 2104541004 + (((~((~iIdentityHashCode) | 137242818)) | 1018347714) * 56) + 367071530;
                    int i10 = (i9 << 13) ^ i9;
                    int i11 = i10 ^ (i10 >>> 17);
                    ((int[]) objArr2[0])[0] = i11 ^ (i11 << 5);
                    c = 3;
                } else {
                    Object[] objArr10 = new Object[1];
                    b(true, new int[]{37, 16, 0, 0}, new byte[]{1, 0, 1, 1, 0, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1}, objArr10);
                    Class<?> cls2 = Class.forName((String) objArr10[0]);
                    Object[] objArr11 = new Object[1];
                    b(false, new int[]{53, 16, 0, 5}, new byte[]{0, 1, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0}, objArr11);
                    int iIntValue = ((Integer) cls2.getMethod((String) objArr11[0], Object.class).invoke(null, this)).intValue();
                    try {
                        Object[] objArr12 = {-1165845124};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                        if (objColorUtils4 == null) {
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 1187 - TextUtils.indexOf((CharSequence) "", '0', 0), TextUtils.indexOf((CharSequence) "", '0') + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                        }
                        Object[] objArr13 = {Integer.valueOf(iIntValue), 0, 367071530, ((Constructor) objColorUtils4).newInstance(objArr12), false};
                        Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                        if (objColorUtils5 == null) {
                            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                            int i12 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
                            int i13 = 36 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                            byte[] bArr4 = $$a;
                            Object[] objArr14 = new Object[1];
                            a(bArr4[7], bArr4[11], bArr4[15], objArr14);
                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i12, i13, -905420359, false, (String) objArr14[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", ""), 1090 - KeyEvent.keyCodeFromString(""), 51 - Process.getGidForName("")), Boolean.TYPE});
                        }
                        objArr2 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr13);
                        Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                        if (objColorUtils6 == null) {
                            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 872;
                            int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
                            byte[] bArr5 = $$a;
                            Object[] objArr15 = new Object[1];
                            a(bArr5[7], bArr5[11], bArr5[15], objArr15);
                            objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iCombineMeasuredStates, iLastIndexOf, 1224434860, false, (String) objArr15[0], null);
                        }
                        ((Field) objColorUtils6).set(null, objArr2);
                        try {
                            Object[] objArr16 = new Object[1];
                            b(false, new int[]{0, 22, 50, 0}, new byte[]{1, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, objArr16);
                            Class<?> cls3 = Class.forName((String) objArr16[0]);
                            Object[] objArr17 = new Object[1];
                            b(true, new int[]{22, 15, 0, 9}, new byte[]{1, 1, 0, 1, 0, 1, 1, 1, 1, 0, 0, 0, 1, 0, 1}, objArr17);
                            long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                            Long lValueOf = Long.valueOf(jLongValue2);
                            Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                            if (objColorUtils7 == null) {
                                char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                                int gidForName = Process.getGidForName("") + 873;
                                int i14 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                                byte[] bArr6 = $$a;
                                Object[] objArr18 = new Object[1];
                                a(bArr6[23], bArr6[15], bArr6[29], objArr18);
                                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, gidForName, i14, -1719256914, false, (String) objArr18[0], null);
                            }
                            ((Field) objColorUtils7).set(null, lValueOf);
                            Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                            Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                            if (objColorUtils8 == null) {
                                char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                                int keyRepeatTimeout = 872 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                                int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 35;
                                byte[] bArr7 = $$a;
                                Object[] objArr19 = new Object[1];
                                a(bArr7[15], bArr7[18], bArr7[34], objArr19);
                                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, keyRepeatTimeout, iKeyCodeFromString, 573025130, false, (String) objArr19[0], null);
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
                int i15 = ((int[]) objArr2[c])[0];
                int i16 = ((int[]) objArr2[2])[0];
                if (i16 != i15) {
                    ArrayList arrayList = new ArrayList();
                    String[] strArr2 = (String[]) objArr2[1];
                    if (strArr2 != null) {
                        for (String str3 : strArr2) {
                            arrayList.add(str3);
                        }
                    }
                    Toast.makeText((Context) null, i16 / (((i16 - 1) * i16) % 2), 0).show();
                    objArr3 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                    int i17 = ((int[]) objArr2[0])[0];
                    int i18 = ((int[]) objArr2[2])[0];
                    int i19 = ((int[]) objArr2[3])[0];
                    String[] strArr3 = (String[]) objArr2[1];
                    int i20 = (int) Runtime.getRuntime().totalMemory();
                    int i21 = ~i20;
                    int i22 = i17 + 1795768044 + ((i20 | 352994274) * 140) + (((~(352994274 | i21)) | 718578688) * (-280)) + (((~(i20 | (-718578689))) | (~(802596258 | i21)) | 268976704) * 140);
                    int i23 = (i22 << 13) ^ i22;
                    int i24 = i23 ^ (i23 >>> 17);
                    c2 = 0;
                    ((int[]) objArr3[0])[0] = i24 ^ (i24 << 5);
                } else {
                    int i25 = $ColorUtils + 97;
                    $IsEnabledMessageCompanion = i25 % 128;
                    int i26 = i25 % 2;
                    objArr3 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                    int i27 = ((int[]) objArr2[0])[0];
                    int i28 = ((int[]) objArr2[2])[0];
                    int i29 = ((int[]) objArr2[3])[0];
                    String[] strArr4 = (String[]) objArr2[1];
                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    int i30 = ~iFreeMemory;
                    int i31 = (~((-244590153) | i30)) | 100925960;
                    int i32 = ~(iFreeMemory | 1054664572);
                    int i33 = i27 + 280814900 + ((i31 | i32) * AppToAppConstants.ERROR_INVALID_CARD) + ((i32 | (~(i30 | (-143664193)))) * 502);
                    int i34 = (i33 << 13) ^ i33;
                    int i35 = i34 ^ (i34 >>> 17);
                    c2 = 0;
                    ((int[]) objArr3[0])[0] = i35 ^ (i35 << 5);
                }
                XMD.Companion companion = XMD.INSTANCE;
                ExtraParam extraParam = new ExtraParam(CollectionsKt.emptyList());
                int i36 = ((int[]) objArr3[c2])[c2];
                int i37 = i36 * i36;
                int i38 = -(660046252 * i36);
                int i39 = (i37 & i38) + (i37 | i38);
                int i40 = -(i36 * (-1694063044));
                int i41 = (i39 & i40) + (i40 | i39);
                int i42 = (i41 & 1025908880) + (1025908880 | i41);
                int i43 = i42 >> 16;
                int i44 = ((((-131071) | i43) << 1) - (i43 ^ (-131071))) / C.DEFAULT_BUFFER_SEGMENT_SIZE;
                int i45 = (i42 - (~((i44 & 1) + (i44 | 1)))) - 1;
                int i46 = i42 >> 29;
                int i47 = (-(i45 ^ ((((i46 ^ (-15)) + ((i46 & (-15)) << 1)) / 8) + 1))) + 8;
                int i48 = i47 >> 28;
                int i49 = ((((i48 | (-31)) << 1) - (i48 ^ (-31))) / 16) + 1;
                result2.success(XMD.Companion.ColorUtils("0\\18\\8\\10\\".substring(44080 / ((i47 & (-((i49 ^ 1) + ((i49 & 1) << 1)))) * 551)), "", extraParam, str2, str));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, 31, null);
        int i2 = ToggleMessage + 87;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static void IsEnabledMessageCompanion(final MethodCall p0, final MethodChannel.Result p1) {
        int i = 2 % 2;
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>() { // from class: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl$login$1
            private static final byte[] $$c = {7, -41, 6, -73};
            private static final int $$d = 21;
            private static int $10 = 0;
            private static int $11 = 1;
            private static final byte[] $$a = {69, -35, SignedBytes.MAX_POWER_OF_TWO, 1, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
            private static final int $$b = 126;
            private static int $IsEnabledMessageCompanion = 0;
            private static int $ColorUtils = 1;
            private static int[] ColorUtilsCompanion = {-820305575, -913385678, 1068588330, 289166359, 912500223, -1775096382, 753667485, -1285380853, -1862886834, -522804166, 630903026, -103941541, 74566793, -117443726, 1338532555, 1116992249, -1257196449, 1649502965};

            private static String $$e(short s, int i2, byte b) {
                int i3 = b * 2;
                byte[] bArr = $$c;
                int i4 = 111 - (s * 8);
                int i5 = 3 - (i2 * 4);
                byte[] bArr2 = new byte[i3 + 1];
                int i6 = -1;
                if (bArr == null) {
                    i4 += i5;
                    i5 = i5;
                    i6 = -1;
                }
                while (true) {
                    int i7 = i6 + 1;
                    bArr2[i7] = (byte) i4;
                    int i8 = i5 + 1;
                    if (i7 == i3) {
                        return new String(bArr2, 0);
                    }
                    i4 += bArr[i8];
                    i5 = i8;
                    i6 = i7;
                }
            }

            private static void a(short s, int i2, int i3, Object[] objArr) {
                int i4 = i3 + 4;
                int i5 = 73 - (s * 3);
                byte[] bArr = $$a;
                byte[] bArr2 = new byte[i2 + 10];
                int i6 = i2 + 9;
                int i7 = -1;
                if (bArr == null) {
                    i5 += i6;
                }
                while (true) {
                    i4++;
                    i7++;
                    bArr2[i7] = (byte) i5;
                    if (i7 == i6) {
                        objArr[0] = new String(bArr2, 0);
                        return;
                    }
                    i5 += bArr[i4];
                }
            }

            private static void b(int i2, int[] iArr, Object[] objArr) throws Throwable {
                int i3 = 2 % 2;
                ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length * 2];
                int[] iArr2 = ColorUtilsCompanion;
                int i4 = 503835884;
                long j = 0;
                int i5 = 1;
                int i6 = 0;
                if (iArr2 != null) {
                    int length = iArr2.length;
                    int[] iArr3 = new int[length];
                    int i7 = 0;
                    while (i7 < length) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(iArr2[i7])};
                            Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                            if (objColorUtils == null) {
                                char c = (char) ((SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) - 1);
                                int i8 = 2886 - (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1));
                                int iMyTid = 41 - (Process.myTid() >> 22);
                                byte b = (byte) ($$d & 3);
                                byte b2 = (byte) (b - 1);
                                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, i8, iMyTid, -441159384, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                            }
                            iArr3[i7] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                            i7++;
                            int i9 = $11 + 41;
                            $10 = i9 % 128;
                            int i10 = i9 % 2;
                            i4 = 503835884;
                            j = 0;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    }
                    iArr2 = iArr3;
                }
                int length2 = iArr2.length;
                int[] iArr4 = new int[length2];
                int[] iArr5 = ColorUtilsCompanion;
                if (iArr5 != null) {
                    int length3 = iArr5.length;
                    int[] iArr6 = new int[length3];
                    int i11 = $11 + 93;
                    $10 = i11 % 128;
                    int i12 = 2;
                    int i13 = i11 % 2;
                    int i14 = 0;
                    while (i14 < length3) {
                        int i15 = $10 + 83;
                        $11 = i15 % 128;
                        int i16 = i15 % i12;
                        try {
                            Object[] objArr3 = new Object[i5];
                            objArr3[i6] = Integer.valueOf(iArr5[i14]);
                            Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                            if (objColorUtils2 == null) {
                                int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 2885;
                                int i17 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 40;
                                byte b3 = (byte) ($$d & 3);
                                byte b4 = (byte) (b3 - 1);
                                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), scrollDefaultDelay, i17, -441159384, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE});
                            }
                            iArr6[i14] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                            i14++;
                            i12 = 2;
                            i5 = 1;
                            i6 = 0;
                        } catch (Throwable th2) {
                            Throwable cause2 = th2.getCause();
                            if (cause2 == null) {
                                throw th2;
                            }
                            throw cause2;
                        }
                    }
                    iArr5 = iArr6;
                }
                int i18 = i6;
                System.arraycopy(iArr5, i18, iArr4, i18, length2);
                iCustomTabsCallback.ColorUtilsCompanion = i18;
                while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
                    cArr[i18] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
                    cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
                    cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
                    cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
                    iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
                    iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
                    ICustomTabsCallback.IsEnabledMessageCompanion(iArr4);
                    int i19 = 0;
                    for (int i20 = 16; i19 < i20; i20 = 16) {
                        int i21 = $11 + 37;
                        $10 = i21 % 128;
                        if (i21 % 2 != 0) {
                            iCustomTabsCallback.FlutterError ^= iArr4[i19];
                            try {
                                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                                if (objColorUtils3 == null) {
                                    byte b5 = (byte) 0;
                                    byte b6 = b5;
                                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getMode(0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 3547, ExpandableListView.getPackedPositionChild(0L) + 22, -1900563236, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                                }
                                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                                i19 += 60;
                            } catch (Throwable th3) {
                                Throwable cause3 = th3.getCause();
                                if (cause3 == null) {
                                    throw th3;
                                }
                                throw cause3;
                            }
                        } else {
                            iCustomTabsCallback.FlutterError ^= iArr4[i19];
                            Object[] objArr5 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                            Object objColorUtils4 = ICustomTabsService.ColorUtils(1963206936);
                            if (objColorUtils4 == null) {
                                byte b7 = (byte) 0;
                                byte b8 = b7;
                                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (KeyEvent.getMaxKeyCode() >> 16), 3547 - Color.alpha(0), View.MeasureSpec.getMode(0) + 21, -1900563236, false, $$e(b7, b8, b8), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                            iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue2;
                            i19++;
                        }
                    }
                    int i22 = iCustomTabsCallback.FlutterError;
                    iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                    iCustomTabsCallback.IsEnabledMessageCompanion = i22;
                    iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr4[16];
                    iCustomTabsCallback.FlutterError ^= iArr4[17];
                    int i23 = iCustomTabsCallback.FlutterError;
                    int i24 = iCustomTabsCallback.IsEnabledMessageCompanion;
                    cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
                    cArr[1] = (char) iCustomTabsCallback.FlutterError;
                    cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
                    cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
                    ICustomTabsCallback.IsEnabledMessageCompanion(iArr4);
                    cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
                    cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
                    cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
                    cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
                    Object[] objArr6 = {iCustomTabsCallback, iCustomTabsCallback};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(-1478229478);
                    if (objColorUtils5 == null) {
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 132 - (Process.myPid() >> 22), 23 - TextUtils.lastIndexOf("", '0', 0), 1549246430, false, "n", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils5).invoke(null, objArr6);
                    i18 = 0;
                }
                String str = new String(cArr2, 0, i2);
                int i25 = $11 + 41;
                $10 = i25 % 128;
                if (i25 % 2 != 0) {
                    throw null;
                }
                objArr[0] = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() throws Throwable {
                Object[] objArr;
                char c;
                char c2;
                int i2 = 2 % 2;
                int i3 = $IsEnabledMessageCompanion + 59;
                $ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
                int i5 = 0;
                if (objColorUtils == null) {
                    char c3 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
                    int i6 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 35;
                    Object[] objArr2 = new Object[1];
                    a(r1[15], (byte) (-$$a[23]), r1[11], objArr2);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c3, jumpTapTimeout, i6, 573025130, false, (String) objArr2[0], null);
                }
                long j = ((Field) objColorUtils).getLong(null);
                Object[] objArr3 = new Object[1];
                b(View.resolveSize(0, 0) + 22, new int[]{-1463118282, 328437281, 1871807569, -1745176156, -63049026, 32046079, -1163221754, -1112386561, 1834785306, -1363289553, -1886879965, 2136859024}, objArr3);
                Class<?> cls = Class.forName((String) objArr3[0]);
                Object[] objArr4 = new Object[1];
                b(16 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), new int[]{-382810645, -1934897603, 858598136, -1270392465, 293159483, 1553109710, 2041275478, 880334846}, objArr4);
                long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
                if (objColorUtils2 == null) {
                    char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                    int i7 = 873 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    byte[] bArr = $$a;
                    Object[] objArr5 = new Object[1];
                    a((byte) (-bArr[18]), bArr[15], (byte) (-bArr[12]), objArr5);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, i7, longPressTimeout, -1719256914, false, (String) objArr5[0], null);
                }
                if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils3 == null) {
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
                        int i8 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
                        int iAlpha = 35 - Color.alpha(0);
                        Object[] objArr6 = new Object[1];
                        a(r4[3], (byte) (-$$a[18]), (byte) ($$b & 160), objArr6);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i8, iAlpha, 1224434860, false, (String) objArr6[0], null);
                    }
                    Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                    objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                    int i9 = ((int[]) objArr7[2])[0];
                    int i10 = ((int[]) objArr7[3])[0];
                    String[] strArr = (String[]) objArr7[1];
                    int iMyUid = Process.myUid();
                    int i11 = ~iMyUid;
                    int i12 = (-205734012) + (((~(655793762 | i11)) | 415777024) * 184) + ((iMyUid | 571774016) * (-184)) + ((~((-499796771) | i11)) * 184) + 1485146967;
                    int i13 = (i12 << 13) ^ i12;
                    int i14 = i13 ^ (i13 >>> 17);
                    ((int[]) objArr[0])[0] = i14 ^ (i14 << 5);
                    c2 = 3;
                    c = 2;
                } else {
                    Object[] objArr8 = new Object[1];
                    b(16 - (ViewConfiguration.getTouchSlop() >> 8), new int[]{-318858655, 712435629, 622984974, -2074880255, -719691277, -1485938066, -672424788, 639837929}, objArr8);
                    Class<?> cls2 = Class.forName((String) objArr8[0]);
                    Object[] objArr9 = new Object[1];
                    b((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 15, new int[]{-207060938, 1325979378, 81207821, 512540300, 1834911105, 1175553120, -108024206, -362254128}, objArr9);
                    int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
                    try {
                        Object[] objArr10 = {1191700829};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                        if (objColorUtils4 == null) {
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1187, 33 - TextUtils.indexOf("", ""), 1316315053, false, null, new Class[]{Integer.TYPE});
                        }
                        Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1485146967, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                        Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                        if (objColorUtils5 == null) {
                            char cAlpha = (char) Color.alpha(0);
                            int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0');
                            int i15 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                            Object[] objArr12 = new Object[1];
                            a(r13[3], (byte) (-$$a[18]), (byte) ($$b & 160), objArr12);
                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iLastIndexOf, i15, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (Process.myTid() >> 22), 1089 - TextUtils.lastIndexOf("", '0', 0), 52 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), Boolean.TYPE});
                        }
                        objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                        Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                        if (objColorUtils6 == null) {
                            char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                            int iAlpha2 = Color.alpha(0) + 35;
                            Object[] objArr13 = new Object[1];
                            a(r11[3], (byte) (-$$a[18]), (byte) ($$b & 160), objArr13);
                            objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(mirror, iIndexOf, iAlpha2, 1224434860, false, (String) objArr13[0], null);
                        }
                        ((Field) objColorUtils6).set(null, objArr);
                        try {
                            Object[] objArr14 = new Object[1];
                            b(21 - TextUtils.lastIndexOf("", '0', 0), new int[]{-1463118282, 328437281, 1871807569, -1745176156, -63049026, 32046079, -1163221754, -1112386561, 1834785306, -1363289553, -1886879965, 2136859024}, objArr14);
                            Class<?> cls3 = Class.forName((String) objArr14[0]);
                            Object[] objArr15 = new Object[1];
                            b(Color.blue(0) + 15, new int[]{-382810645, -1934897603, 858598136, -1270392465, 293159483, 1553109710, 2041275478, 880334846}, objArr15);
                            long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                            Long lValueOf = Long.valueOf(jLongValue2);
                            Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                            if (objColorUtils7 == null) {
                                char cGreen = (char) Color.green(0);
                                int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                                int iLastIndexOf2 = TextUtils.lastIndexOf("", '0', 0, 0) + 36;
                                byte[] bArr2 = $$a;
                                Object[] objArr16 = new Object[1];
                                a((byte) (-bArr2[18]), bArr2[15], (byte) (-bArr2[12]), objArr16);
                                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cGreen, capsMode, iLastIndexOf2, -1719256914, false, (String) objArr16[0], null);
                            }
                            ((Field) objColorUtils7).set(null, lValueOf);
                            Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                            Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                            if (objColorUtils8 == null) {
                                char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0));
                                int iRgb = (-16776344) - Color.rgb(0, 0, 0);
                                int iResolveSizeAndState = 35 - View.resolveSizeAndState(0, 0, 0);
                                Object[] objArr17 = new Object[1];
                                a(r1[15], (byte) (-$$a[23]), r1[11], objArr17);
                                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iRgb, iResolveSizeAndState, 573025130, false, (String) objArr17[0], null);
                            }
                            ((Field) objColorUtils8).set(null, lValueOf2);
                            int i16 = $IsEnabledMessageCompanion + 71;
                            $ColorUtils = i16 % 128;
                            c = 2;
                            int i17 = i16 % 2;
                            c2 = 3;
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
                if (((int[]) objArr[c])[0] != ((int[]) objArr[c2])[0]) {
                    ArrayList arrayList = new ArrayList();
                    String[] strArr2 = (String[]) objArr[1];
                    if (strArr2 == null) {
                        throw null;
                    }
                    int i18 = $ColorUtils + 91;
                    $IsEnabledMessageCompanion = i18 % 128;
                    int i19 = i18 % 2;
                    while (i5 < strArr2.length) {
                        arrayList.add(strArr2[i5]);
                        i5++;
                        int i20 = $IsEnabledMessageCompanion + 23;
                        $ColorUtils = i20 % 128;
                        int i21 = i20 % 2;
                    }
                    throw null;
                }
                Object[] objArr18 = new Object[4];
                objArr18[0] = new int[1];
                objArr18[c] = new int[]{i};
                objArr18[3] = new int[]{i};
                int i22 = ((int[]) objArr[0])[0];
                int i23 = ((int[]) objArr[c])[0];
                int i24 = ((int[]) objArr[3])[0];
                objArr18[1] = (String[]) objArr[1];
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int i25 = ~elapsedCpuTime;
                int i26 = i22 + (((~((-590300740) | i25)) | (~((-565289794) | elapsedCpuTime)) | (~(i25 | 565289793))) * 959) + 708410308 + (((~(elapsedCpuTime | 565289793)) | (~(i25 | (-565289794))) | (~((-590300740) | elapsedCpuTime))) * 959);
                int i27 = (i26 << 13) ^ i26;
                int i28 = i27 ^ (i27 >>> 17);
                ((int[]) objArr18[0])[0] = i28 ^ (i28 << 5);
                int i29 = $ColorUtils + 57;
                $IsEnabledMessageCompanion = i29 % 128;
                int i30 = i29 % 2;
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                try {
                    String str = (String) p0.argument("token");
                    if (str == null) {
                        throw new IllegalArgumentException("Token is required");
                    }
                    int i3 = $ColorUtils + 85;
                    $IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    String str2 = (String) p0.argument("loginDocument");
                    if (str2 == null) {
                        throw new IllegalArgumentException("LoginDocument is required");
                    }
                    String str3 = (String) p0.argument("fingerprintSessionId");
                    if (str3 == null) {
                        throw new IllegalArgumentException("FingerprintSessionId is required");
                    }
                    String str4 = (String) p0.argument("loginAuthType");
                    if (str4 == null) {
                        throw new IllegalArgumentException("LoginAuthType is required");
                    }
                    ExtraItem extraItem = new ExtraItem(XMDExtractorType.AUTHENTICATION, CollectionsKt.listOf((Object[]) new ExtraValue[]{new ExtraValue("loginAuthType", str4), new ExtraValue("loginDocument", str2)}));
                    MethodChannel.Result result = p1;
                    XMD.Companion companion = XMD.INSTANCE;
                    result.success(XMD.Companion.ColorUtils(str, str3, new ExtraParam(CollectionsKt.listOf(extraItem))));
                    int i5 = $ColorUtils + 23;
                    $IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 65 / 0;
                    }
                } catch (XmdException e) {
                    p1.error("ENCRYPT_DECRYPT_ERROR", e.getMessage(), null);
                } catch (IllegalArgumentException e2) {
                    p1.error("INVALID_ARGS", e2.getMessage(), null);
                } catch (Exception e3) {
                    p1.error(Global.UNKNOWN, e3.getMessage(), null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, 31, null);
        int i2 = ToggleMessage + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static void ColorUtils(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        try {
            String str = (String) p0.argument("input");
            if (str == null) {
                throw new IllegalArgumentException("Input is required");
            }
            String str2 = (String) p0.argument(Constants.KEY);
            if (str2 == null) {
                throw new IllegalArgumentException("Key is required");
            }
            int i4 = IsEnabledMessage + 53;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            String str3 = (String) p0.argument("alias");
            if (str3 == null) {
                str3 = null;
            }
            String str4 = (String) p0.argument("hmacSize");
            if (str4 == null) {
                str4 = null;
            }
            XMD.HMACSize hMACSizeColorUtils = ColorUtils(str4);
            XMD.Companion companion = XMD.INSTANCE;
            p1.success(XMD.Companion.ColorUtilsCompanion(str, str2, str3, hMACSizeColorUtils));
        } catch (XmdException e) {
            p1.error("ENCRYPT_DECRYPT_ERROR", e.getMessage(), null);
        } catch (IllegalArgumentException e2) {
            p1.error("INVALID_ARGS", e2.getMessage(), null);
        } catch (Exception e3) {
            p1.error(Global.UNKNOWN, e3.getMessage(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[Catch: Exception -> 0x0020, TRY_LEAVE, TryCatch #0 {Exception -> 0x0020, blocks: (B:4:0x000e, B:6:0x0014), top: B:14:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.xmd.XMD.HMACSize ColorUtils(java.lang.String r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r3 == 0) goto L14
            br.com.xpinc.xmd.XMD$HMACSize r3 = br.com.xpinc.xmd.XMD.HMACSize.valueOf(r3)     // Catch: java.lang.Exception -> L20
            if (r3 != 0) goto L22
        L14:
            br.com.xpinc.xmd.XMD$HMACSize r3 = br.com.xpinc.xmd.XMD.HMACSize.IsEnabledMessage     // Catch: java.lang.Exception -> L20
            int r1 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage = r2
            int r1 = r1 % r0
            goto L22
        L20:
            br.com.xpinc.xmd.XMD$HMACSize r3 = br.com.xpinc.xmd.XMD.HMACSize.IsEnabledMessage
        L22:
            int r1 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L2e
            return r3
        L2e:
            r3 = 0
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ColorUtils(java.lang.String):br.com.xpinc.xmd.XMD$HMACSize");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (r6 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        r0 = (java.lang.String) r1.argument("iv");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r0 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        r1 = (java.lang.String) r1.argument("alias");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r1 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r9 != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        r7 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage + 87;
        br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if ((r7 % 2) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r0 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r1 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        throw new java.lang.IllegalArgumentException("IV or Alias is required");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        if (r9 == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        r9 = ColorUtils(r5, r6, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        r9 = IsEnabledMessageCompanion(r5, r6, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        r2.success(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
    
        throw new java.lang.IllegalArgumentException("Key is required");
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
    
        if (r6 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r9) {
        /*
            r0 = 0
            r1 = r9[r0]
            io.flutter.plugin.common.MethodCall r1 = (io.flutter.plugin.common.MethodCall) r1
            r2 = 1
            r2 = r9[r2]
            io.flutter.plugin.common.MethodChannel$Result r2 = (io.flutter.plugin.common.MethodChannel.Result) r2
            r3 = 2
            r9 = r9[r3]
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            int r4 = r3 % r3
            r4 = 0
            java.lang.String r5 = "input"
            java.lang.Object r5 = r1.argument(r5)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            if (r5 == 0) goto L8d
            int r6 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage
            int r6 = r6 + 7
            int r7 = r6 % 128
            br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage = r7
            int r6 = r6 % r3
            java.lang.String r7 = "key"
            if (r6 != 0) goto L39
            java.lang.Object r6 = r1.argument(r7)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            r7 = 51
            int r7 = r7 / r0
            if (r6 == 0) goto L85
            goto L42
        L39:
            java.lang.Object r0 = r1.argument(r7)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            if (r6 == 0) goto L85
        L42:
            java.lang.String r0 = "iv"
            java.lang.Object r0 = r1.argument(r0)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            if (r0 != 0) goto L4d
            r0 = r4
        L4d:
            java.lang.String r7 = "alias"
            java.lang.Object r1 = r1.argument(r7)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            if (r1 != 0) goto L58
            r1 = r4
        L58:
            if (r9 != 0) goto L76
            int r7 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage
            int r7 = r7 + 87
            int r8 = r7 % 128
            br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage = r8
            int r7 = r7 % r3
            if (r7 == 0) goto L72
            if (r0 != 0) goto L76
            if (r1 == 0) goto L6a
            goto L76
        L6a:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            java.lang.String r0 = "IV or Alias is required"
            r9.<init>(r0)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            throw r9     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
        L72:
            r4.hashCode()
            throw r4
        L76:
            if (r9 == 0) goto L7d
            java.lang.String r9 = ColorUtils(r5, r6, r0, r1)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            goto L81
        L7d:
            java.lang.String r9 = IsEnabledMessageCompanion(r5, r6, r0, r1)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
        L81:
            r2.success(r9)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            return r4
        L85:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            java.lang.String r0 = "Key is required"
            r9.<init>(r0)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            throw r9     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
        L8d:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            java.lang.String r0 = "Input is required"
            r9.<init>(r0)     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
            throw r9     // Catch: java.lang.Exception -> L95 java.lang.IllegalArgumentException -> La0 br.com.xpinc.xmd.external.exception.XmdException -> Lab
        L95:
            r9 = move-exception
            java.lang.String r0 = "unknown"
            java.lang.String r9 = r9.getMessage()
            r2.error(r0, r9, r4)
            return r4
        La0:
            r9 = move-exception
            java.lang.String r0 = "INVALID_ARGS"
            java.lang.String r9 = r9.getMessage()
            r2.error(r0, r9, r4)
            return r4
        Lab:
            r9 = move-exception
            java.lang.String r0 = "ENCRYPT_DECRYPT_ERROR"
            java.lang.String r9 = r9.getMessage()
            r2.error(r0, r9, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String ColorUtils(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L29
            int r2 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage
            int r2 = r2 + 81
            int r3 = r2 % 128
            br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L1e
            int r1 = r1.length()
            r2 = 68
            int r2 = r2 / 0
            if (r1 == 0) goto L29
            goto L24
        L1e:
            int r1 = r1.length()
            if (r1 == 0) goto L29
        L24:
            byte[] r6 = android.util.Base64.decode(r6, r0)
            goto L33
        L29:
            int r6 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage
            int r6 = r6 + 23
            int r1 = r6 % 128
            br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage = r1
            int r6 = r6 % r0
            r6 = 0
        L33:
            br.com.xpinc.xmd.XMD$Companion r0 = br.com.xpinc.xmd.XMD.INSTANCE
            java.lang.String r4 = br.com.xpinc.xmd.XMD.Companion.IsEnabledMessage(r4, r5, r6, r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ColorUtils(java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    private static String IsEnabledMessageCompanion(String p0, String p1, String p2, String p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        XMD.Companion companion = XMD.INSTANCE;
        if (p2 == null) {
            int i4 = IsEnabledMessage;
            int i5 = i4 + 73;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 1;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            p2 = "";
        }
        return XMD.Companion.ColorUtilsCompanion(p0, p1, p2, p3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r4 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        r1 = br.com.xpinc.xmd.XMD.INSTANCE;
        r5.success(br.com.xpinc.xmd.XMD.Companion.FlutterError(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r4 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage + 79;
        br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if ((r4 % 2) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        throw new java.lang.IllegalArgumentException("Path is required");
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r4 != null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void IsEnabledMessage(io.flutter.plugin.common.MethodCall r4, io.flutter.plugin.common.MethodChannel.Result r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = "path"
            r3 = 0
            if (r1 != 0) goto L22
            java.lang.Object r4 = r4.argument(r2)     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
            int r1 = r0 / 0
            if (r4 == 0) goto L40
            goto L2a
        L1c:
            r4 = move-exception
            goto L48
        L1e:
            r4 = move-exception
            goto L52
        L20:
            r4 = move-exception
            goto L5c
        L22:
            java.lang.Object r4 = r4.argument(r2)     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
            if (r4 == 0) goto L40
        L2a:
            br.com.xpinc.xmd.XMD$Companion r1 = br.com.xpinc.xmd.XMD.INSTANCE     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
            java.lang.String r4 = br.com.xpinc.xmd.XMD.Companion.FlutterError(r4)     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
            r5.success(r4)     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
            int r4 = br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage
            int r4 = r4 + 79
            int r5 = r4 % 128
            br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.ToggleMessage = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L3f
            return
        L3f:
            throw r3
        L40:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
            java.lang.String r0 = "Path is required"
            r4.<init>(r0)     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
            throw r4     // Catch: java.lang.Exception -> L1c java.lang.IllegalArgumentException -> L1e br.com.xpinc.xmd.external.exception.XmdException -> L20
        L48:
            java.lang.String r0 = "unknown"
            java.lang.String r4 = r4.getMessage()
            r5.error(r0, r4, r3)
            return
        L52:
            java.lang.String r0 = "INVALID_ARGS"
            java.lang.String r4 = r4.getMessage()
            r5.error(r0, r4, r3)
            return
        L5c:
            br.com.xpinc.xmd.external.exception.Codes r0 = r4.IsEnabledMessageCompanion()
            java.lang.String r0 = r0.name()
            java.lang.String r4 = r4.getMessage()
            r5.error(r0, r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_manager.DeviceInfoMethodChannelImpl.IsEnabledMessage(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private static void FlutterError(MethodCall p0, MethodChannel.Result p1, boolean p2) {
        ColorUtilsCompanion(-455669087, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), new Object[]{p0, p1, Boolean.valueOf(p2)}, XPValueSelectorView.FlutterError(), 455669088, XPValueSelectorView.FlutterError());
    }

    private static void FlutterError(MethodCall p0, MethodChannel.Result p1) {
        int iFlutterError = XPValueSelectorView.FlutterError();
        ColorUtilsCompanion(-1856079721, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), new Object[]{p0, p1}, iFlutterError, 1856079721, XPValueSelectorView.FlutterError());
    }
}
