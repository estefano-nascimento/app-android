package br.com.xp.base;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.SimpleAdditionalDataAdapter;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J!\u0010\r\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012"}, d2 = {"Lbr/com/xp/base/ExpandableToolbarMvvm;", "Lbr/com/xp/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtils", "FlutterError", "", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "a_", "(Ljava/lang/String;)V", "", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ExpandableToolbarMvvm extends BaseActivity {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;
    private static final byte[] $$c = {88, ByteSourceJsonBootstrapper.UTF8_BOM_2, -118, -78};
    private static final int $$f = 23;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {10, 16, -20, 93, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = TsExtractor.TS_STREAM_TYPE_SPLICE_INFO;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static char[] ColorUtilsCompanion = {7784, 7738, 7732, 7728, 7690, 7685, 7732, 7729, 7726, 7723, 7739, 7709, 7693, 7724, 7699, 7700, 7739, 7729, 7725, 7734, 7732, 7738, 7742, 7831, 7825, 7826, 7820, 7834, 7833, 7905, 7905, 7832, 7824, 7823, 7828, 7834, 7828, 7784, 7736, 7734, 7734, 7706, 7696, 7739, 7738, 7735, 7703, 7709, 7739, 7723, 7726, 7729, 7732, 7785, 7731, 7723, 7741, 7689, 7735, 7728, 7688, 7684, 7732, 7737, 7738, 7739, 7737, 7732, 7724};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(byte r7, int r8, int r9) {
        /*
            int r9 = r9 * 3
            int r9 = 3 - r9
            byte[] r0 = br.com.xp.base.ExpandableToolbarMvvm.$$c
            int r7 = r7 + 104
            int r8 = r8 * 2
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r7 = r8
            r3 = r9
            r5 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r9 = r9 + 1
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L2a:
            int r7 = r7 + r9
            r9 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.base.ExpandableToolbarMvvm.$$g(byte, int, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xp.base.ExpandableToolbarMvvm.$$a
            int r7 = r7 * 3
            int r7 = 36 - r7
            int r1 = 25 - r8
            int r6 = r6 * 3
            int r6 = 73 - r6
            byte[] r1 = new byte[r1]
            int r8 = 24 - r8
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L2f
        L16:
            r3 = r2
        L17:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2f:
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.base.ExpandableToolbarMvvm.a(byte, byte, short, java.lang.Object[]):void");
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        int i2 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr = ColorUtilsCompanion;
        long j = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i8 = 0;
            while (i8 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i3] = Integer.valueOf(cArr[i8]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        byte b = (byte) i3;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)) + 65427), (ViewConfiguration.getEdgeSlop() >> 16) + 3080, View.resolveSize(i3, i3) + 40, -452356506, false, $$g(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr2[i8] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i8++;
                    i3 = 0;
                    j = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr != null) {
            char[] cArr4 = new char[i5];
            _creation.FlutterError = 0;
            char c = 0;
            while (_creation.FlutterError < i5) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i9 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils2 == null) {
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        int iIndexOf = 981 - TextUtils.indexOf("", "");
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 48;
                        byte b3 = (byte) ($$f & 1);
                        byte b4 = (byte) (b3 - 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, iIndexOf, minimumFlingVelocity, 1245306614, false, $$g(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i9] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                } else {
                    int i10 = _creation.FlutterError;
                    try {
                        Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - Process.getGidForName("")), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 220, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 26, -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr4[i10] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                }
                c = cArr4[_creation.FlutterError];
                Object[] objArr5 = {_creation, _creation};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    char mirror = (char) (65476 - AndroidCharacter.getMirror('0'));
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0') + 3081;
                    int packedPositionType = 40 - ExpandableListView.getPackedPositionType(0L);
                    byte b5 = (byte) ($$f & 10);
                    byte b6 = (byte) (b5 - 2);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(mirror, iIndexOf2, packedPositionType, 1584975169, false, $$g(b5, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i7 > 0) {
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i11 = i5 - i7;
            System.arraycopy(cArr5, 0, cArr3, i11, i7);
            System.arraycopy(cArr5, i7, cArr3, 0, i11);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            _creation.FlutterError = i;
            int i12 = $11 + 15;
            $10 = i12 % 128;
            int i13 = i12 % 2;
            while (_creation.FlutterError < i5) {
                cArr6[_creation.FlutterError] = cArr3[(i5 - _creation.FlutterError) - 1];
                _creation.FlutterError++;
            }
            cArr3 = cArr6;
        }
        if (i6 > 0) {
            _creation.FlutterError = 0;
            int i14 = $10 + 107;
            $11 = i14 % 128;
            int i15 = i14 % 2;
            while (_creation.FlutterError < i5) {
                int i16 = $11 + 57;
                $10 = i16 % 128;
                int i17 = i16 % 2;
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                _creation.FlutterError++;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle p0) {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
            int trimmedLength = 35 - TextUtils.getTrimmedLength("");
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, r2[34], b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, deadChar, trimmedLength, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(true, new int[]{0, 22, 0, 0}, new byte[]{1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(true, new int[]{22, 15, 97, 0}, new byte[]{0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int maximumDrawingCacheSize = 872 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[18], bArr[29], bArr[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, maximumDrawingCacheSize, iResolveSizeAndState, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int tapTimeout = 872 - (ViewConfiguration.getTapTimeout() >> 16);
                int i4 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34;
                byte[] bArr2 = $$a;
                byte b2 = bArr2[11];
                byte b3 = bArr2[15];
                byte b4 = bArr2[7];
                Object[] objArr6 = new Object[1];
                a(b2, b3, b4, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), tapTimeout, i4, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = Settings.System.getInt(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getContentResolver(), "screen_brightness", -1);
            int i8 = ((((-2061753036) + (((~(508741278 | i7)) | 546054240) * (-140))) + ((~(1054795518 | i7)) * 70)) + (((~(i7 | 646849254)) | 954000504) * 70)) - 1708158393;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(false, new int[]{37, 16, 0, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 0, 1, 1, 0}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 0, 11}, new byte[]{1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 1, 0}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {468312309};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), ((byte) KeyEvent.getModifierMetaStateMask()) + 1189, 33 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1708158393, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRed = (char) Color.red(0);
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 872;
                    int i11 = 36 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[11], bArr3[15], bArr3[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRed, minimumFlingVelocity, i11, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1090 - TextUtils.getOffsetBefore("", 0), 52 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
                    int i12 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                    int i13 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    byte[] bArr4 = $$a;
                    byte b5 = bArr4[11];
                    byte b6 = bArr4[15];
                    byte b7 = bArr4[7];
                    Object[] objArr14 = new Object[1];
                    a(b5, b6, b7, objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, i12, i13, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(true, new int[]{0, 22, 0, 0}, new byte[]{1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(true, new int[]{22, 15, 97, 0}, new byte[]{0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cMyTid = (char) (Process.myTid() >> 22);
                        int iRgb = Color.rgb(0, 0, 0) + 16778088;
                        int i14 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[18], bArr5[29], bArr5[23], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, iRgb, i14, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c3 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 872;
                        int iGreen = 35 - Color.green(0);
                        byte b8 = $$a[15];
                        Object[] objArr18 = new Object[1];
                        a(b8, r5[34], b8, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c3, threadPriority, iGreen, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        int i15 = ((int[]) objArr[3])[0];
        int i16 = ((int[]) objArr[2])[0];
        if (i16 != i15) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i17 = FlutterError + 25;
                IsEnabledMessage = i17 % 128;
                int i18 = 2;
                int i19 = i17 % 2;
                int i20 = 0;
                while (i20 < strArr2.length) {
                    int i21 = FlutterError + 65;
                    IsEnabledMessage = i21 % 128;
                    int i22 = i21 % i18;
                    arrayList.add(strArr2[i20]);
                    i20++;
                    i18 = 2;
                }
            }
            int[] iArr = new int[i16];
            int i23 = i16 - 1;
            iArr[i23] = 1;
            Toast.makeText((Context) null, iArr[((i16 * i23) % 2) - 1], 1).show();
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i24 = ((int[]) objArr[0])[0];
            int i25 = ((int[]) objArr[2])[0];
            int i26 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int i27 = (int) Runtime.getRuntime().totalMemory();
            int i28 = ~i27;
            int i29 = (~((-51087034) | i28)) | android.R.attr.progressBarStyleLargeInverse;
            int i30 = ~(i27 | 1138747131);
            int i31 = i24 + 1021043242 + ((i29 | i30) * AppToAppConstants.ERROR_INVALID_CARD) + ((i30 | (~(i28 | (-34243633)))) * 502);
            int i32 = (i31 << 13) ^ i31;
            int i33 = i32 ^ (i32 >>> 17);
            ((int[]) objArr19[0])[0] = i33 ^ (i33 << 5);
        } else {
            int i34 = IsEnabledMessage + 99;
            FlutterError = i34 % 128;
            int i35 = i34 % 2;
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i36 = ((int[]) objArr[0])[0];
            int i37 = ((int[]) objArr[2])[0];
            int i38 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i39 = ~iIdentityHashCode;
            int i40 = i36 + (((~(i39 | 885442244)) | (~((-270148289) | i39)) | 1581056) * (-397)) + 1069346640 + ((iIdentityHashCode | 618456068) * 397);
            int i41 = (i40 << 13) ^ i40;
            int i42 = i41 ^ (i41 >>> 17);
            ((int[]) objArr20[0])[0] = i42 ^ (i42 << 5);
        }
        setSupportActionBar((Toolbar) findViewById(R.id.ToggleMessageCompanion));
        ((ImageView) findViewById(R.id.WakelockPlusApi)).setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.base.ExpandableToolbarMvvm$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i43 = 2 % 2;
                int i44 = ColorUtilsCompanion + 37;
                ColorUtils = i44 % 128;
                int i45 = i44 % 2;
                ExpandableToolbarMvvm.$r8$lambda$_M_1E_IUsBo0rN5cUYmtn7w4GOI(this.FlutterError, view);
                if (i45 == 0) {
                    int i46 = 51 / 0;
                }
            }
        });
    }

    private static final void FlutterError(ExpandableToolbarMvvm expandableToolbarMvvm) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(expandableToolbarMvvm, "");
        if (!(!expandableToolbarMvvm.ColorUtils)) {
            expandableToolbarMvvm.ColorUtils();
            int i2 = FlutterError + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        expandableToolbarMvvm.FlutterError();
        int i4 = IsEnabledMessage + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        float f;
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils = this.ColorUtils;
            View viewFindViewById = findViewById(R.id.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
            KotlinExtensionsKt.FlutterError(viewFindViewById);
            viewPropertyAnimatorAnimate = ((ImageView) findViewById(R.id.WakelockPlusApi)).animate();
            f = 1.0f;
        } else {
            this.ColorUtils = !this.ColorUtils;
            View viewFindViewById2 = findViewById(R.id.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "");
            KotlinExtensionsKt.FlutterError(viewFindViewById2);
            viewPropertyAnimatorAnimate = ((ImageView) findViewById(R.id.WakelockPlusApi)).animate();
            f = 0.0f;
        }
        viewPropertyAnimatorAnimate.rotation(f);
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = !this.ColorUtils;
        View viewFindViewById = findViewById(R.id.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        KotlinExtensionsKt.FlutterError((LinearLayout) viewFindViewById);
        ((ImageView) findViewById(R.id.WakelockPlusApi)).animate().rotation(45.0f);
        int i4 = IsEnabledMessage + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(List<? extends List<String>> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleAdditionalDataAdapter simpleAdditionalDataAdapter = new SimpleAdditionalDataAdapter(p0, 0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.IsEnabledMessage);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(simpleAdditionalDataAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void a_(String p0) {
        ActionBar supportActionBar;
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            supportActionBar = getSupportActionBar();
            int i3 = 89 / 0;
            if (supportActionBar == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            supportActionBar = getSupportActionBar();
            if (supportActionBar == null) {
                return;
            }
        }
        supportActionBar.IsEnabledMessage(p0);
        int i4 = IsEnabledMessage + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
            int iNormalizeMetaState = 35 - KeyEvent.normalizeMetaState(0);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, r2[34], b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, jumpTapTimeout, iNormalizeMetaState, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(true, new int[]{0, 22, 0, 0}, new byte[]{1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(true, new int[]{22, 15, 97, 0}, new byte[]{0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 872;
            int i3 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[18], bArr[29], bArr[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, minimumFlingVelocity, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
                int i4 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                byte[] bArr2 = $$a;
                byte b2 = bArr2[11];
                byte b3 = bArr2[15];
                byte b4 = bArr2[7];
                Object[] objArr6 = new Object[1];
                a(b2, b3, b4, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, packedPositionType, i4, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = ~iIdentityHashCode;
            int i8 = (~((-263101902) | i7)) | 86116741;
            int i9 = ~(iIdentityHashCode | 1069473791);
            int i10 = ((((i8 | i9) * (-252)) + 1382172784) + ((i9 | (~(i7 | (-176985161)))) * 252)) - 510589209;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(false, new int[]{37, 16, 0, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 0, 1, 1, 0}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 0, 11}, new byte[]{1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 1, 0}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {797410057};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1188, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -510589209, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                    int i13 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
                    int iIndexOf = 35 - TextUtils.indexOf("", "");
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[11], bArr3[15], bArr3[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, i13, iIndexOf, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), Process.getGidForName("") + 1091, 52 - (ViewConfiguration.getPressedStateDuration() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                    int offsetBefore = TextUtils.getOffsetBefore("", 0) + 872;
                    int i14 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[11], bArr4[15], bArr4[7], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, offsetBefore, i14, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(true, new int[]{0, 22, 0, 0}, new byte[]{1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(true, new int[]{22, 15, 97, 0}, new byte[]{0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                        int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
                        int threadPriority = 35 - ((Process.getThreadPriority(0) + 20) >> 6);
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr5[18], bArr5[29], bArr5[23], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, deadChar, threadPriority, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                        int iRgb = (-16776344) - Color.rgb(0, 0, 0);
                        int packedPositionChild = 34 - ExpandableListView.getPackedPositionChild(0L);
                        byte b5 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b5, r5[34], b5, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, iRgb, packedPositionChild, 573025130, false, (String) objArr17[0], null);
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
        int i15 = ((int[]) objArr[3])[0];
        int i16 = ((int[]) objArr[2])[0];
        if (i16 == i15) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i17 = ((int[]) objArr[0])[0];
            int i18 = ((int[]) objArr[2])[0];
            int i19 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int streamMaxVolume = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamMaxVolume(3);
            int i20 = ~streamMaxVolume;
            int i21 = (-559052588) + (((~((-107106716) | i20)) | 107090313 | (~((-1048483818) | i20)) | (~(1048500219 | streamMaxVolume))) * (-84));
            int i22 = (~(streamMaxVolume | (-1048483818))) | 107106715;
            int i23 = ~(i20 | 1048483817);
            int i24 = i17 + i21 + ((i22 | i23) * (-84)) + (((-1048500220) | i23) * 84);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i27 = FlutterError + 103;
            IsEnabledMessage = i27 % 128;
            int i28 = i27 % 2;
            while (i2 < strArr3.length) {
                int i29 = FlutterError + 65;
                IsEnabledMessage = i29 % 128;
                if (i29 % 2 == 0) {
                    arrayList.add(strArr3[i2]);
                    i2 += 102;
                } else {
                    arrayList.add(strArr3[i2]);
                    i2++;
                }
            }
        }
        throw new RuntimeException(String.valueOf(i16));
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = FlutterError + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = FlutterError + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(ExpandableToolbarMvvm expandableToolbarMvvm, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(expandableToolbarMvvm);
            Callback.onClick_exit();
            int i4 = FlutterError + 89;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 21 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$_M_1E_IUsBo0rN5cUYmtn7w4GOI(ExpandableToolbarMvvm expandableToolbarMvvm, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(expandableToolbarMvvm, view);
        if (i3 == 0) {
            int i4 = 52 / 0;
        }
        int i5 = IsEnabledMessage + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }
}
