package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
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
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class he implements gy {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final String[] b;
    private static char[] c;
    private static int d;
    private static long e;

    private static String $$c(short s, short s2, short s3) {
        int i = 3 - (s3 * 3);
        int i2 = s2 * 4;
        byte[] bArr = $$a;
        int i3 = 113 - s;
        byte[] bArr2 = new byte[1 - i2];
        int i4 = 0 - i2;
        int i5 = -1;
        if (bArr == null) {
            i3 = (-i3) + i4;
            i = i;
            i5 = -1;
        }
        while (true) {
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i3;
            if (i6 == i4) {
                return new String(bArr2, 0);
            }
            int i7 = i + 1;
            i3 = (-bArr[i7]) + i3;
            i = i7;
            i5 = i6;
        }
    }

    static void c() {
        d = 780577530;
        c = new char[]{6989, 28651, 61973, 17790, 51645, 23804, 42789, 10849, 48808, 497, 37944, 8035, 25495, 63177, 30978, 52341, 20628, 56116, 11891, 45745, 1520, 27772, 6357, 25150, 5775, 35708, 15360, 45254, 9621, 56955, 21274, 51158, 30892, 60769, 26156, 6900, 36783, 'v', 46384, 10718, 41551, 13003, 18042, 56246, 27900, 57393, 30060, 36532, 1023, 38694, 10320, 48546, 14027, 18963, 57164, 20614, 58831, 31037, 62134, 2019, 39721, 11366, 41344, 15080, 20030, 50017, 21639, 58540, 36893, 3537, 47771, 13910, 41739, 22739, 54680, 16705, 65079, 27587, 57529, 40043, 2359, 34537, 13219, 44902, 9469, 53652, 11070, 24463, 49731, 29961, 63940, 27801, 38721, 6666, 36563, 12709, 42059, 12074};
        e = 8066861009446246566L;
    }

    static void init$0() {
        $$a = new byte[]{123, -87, -25, -80};
        $$b = 42;
    }

    @Override // com.facetec.sdk.gy
    public final void e(gu guVar, int i) throws IOException {
        guVar.c(b[i]);
    }

    @Override // com.facetec.sdk.gy
    public final void b(gu guVar, int i) throws IOException {
        guVar.d(b[i]);
    }

    private static void f(int i, int i2, char c2, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            int i3 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(c[i + i3])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    objD = al.c((char) (45149 - TextUtils.indexOf((CharSequence) "", '0')), 2150 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 24, 1926116241, false, $$c((byte) ($$b & 28), b2, b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i3), Long.valueOf(e), Integer.valueOf(c2)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    byte b3 = (byte) 0;
                    objD2 = al.c((char) (Color.rgb(0, 0, 0) + 16777216), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 1834, (ViewConfiguration.getTouchSlop() >> 8) + 24, -1880730373, false, $$c((byte) 7, b3, b3), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i3] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    byte b4 = (byte) 0;
                    objD3 = al.c((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2341, View.getDefaultSize(0, 0) + 24, -1839099840, false, $$c((byte) 11, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr5 = {hhVar, hhVar};
            Object objD4 = al.d(898558648);
            if (objD4 == null) {
                byte b5 = (byte) 0;
                objD4 = al.c((char) View.getDefaultSize(0, 0), 2341 - (ViewConfiguration.getPressedStateDuration() >> 16), 24 - View.combineMeasuredStates(0, 0), -1839099840, false, $$c((byte) 11, b5, b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    private static void a(int i, boolean z, int i2, int i3, String str, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        hp hpVar = new hp();
        char[] cArr = new char[i];
        hpVar.d = 0;
        while (hpVar.d < i) {
            hpVar.b = charArray[hpVar.d];
            cArr[hpVar.d] = (char) (i2 + hpVar.b);
            int i4 = hpVar.d;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i4]), Integer.valueOf(d)};
                Object objD = al.d(-1738479149);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    objD = al.c((char) (19485 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 730 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 24, 1066373931, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr[i4] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {hpVar, hpVar};
                Object objD2 = al.d(1965925374);
                if (objD2 == null) {
                    objD2 = al.c((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 24339), Gravity.getAbsoluteGravity(0, 0) + 1621, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 24, -758982394, false, "v", new Class[]{Object.class, Object.class});
                }
                ((Method) objD2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (i3 > 0) {
            hpVar.a = i3;
            char[] cArr2 = new char[i];
            System.arraycopy(cArr, 0, cArr2, 0, i);
            System.arraycopy(cArr2, 0, cArr, i - hpVar.a, hpVar.a);
            System.arraycopy(cArr2, hpVar.a, cArr, 0, i - hpVar.a);
        }
        if (z) {
            char[] cArr3 = new char[i];
            hpVar.d = 0;
            while (hpVar.d < i) {
                cArr3[hpVar.d] = cArr[(i - hpVar.d) - 1];
                Object[] objArr4 = {hpVar, hpVar};
                Object objD3 = al.d(1965925374);
                if (objD3 == null) {
                    objD3 = al.c((char) (24339 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 1621 - TextUtils.indexOf("", "", 0, 0), 24 - TextUtils.getCapsMode("", 0, 0), -758982394, false, "v", new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    static {
        init$0();
        c();
        Object[] objArr = new Object[1];
        a(4 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), false, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 111, -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "\u0000￼\u0006", objArr);
        String str = (String) objArr[0];
        Object[] objArr2 = new Object[1];
        a(AndroidCharacter.getMirror('0') - '-', false, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 113, 2 - TextUtils.lastIndexOf("", '0'), "\ufffb\u0005\u0001", objArr2);
        String str2 = (String) objArr2[0];
        Object[] objArr3 = new Object[1];
        a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 12, false, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 108, 4 - Color.alpha(0), "\n\ufff8\ufffe￼￼\t\t\u0006\t￤￼\n", objArr3);
        String str3 = (String) objArr3[0];
        Object[] objArr4 = new Object[1];
        a((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18, true, 108 - (ViewConfiguration.getJumpTapTimeout() >> 16), 16 - ExpandableListView.getPackedPositionChild(0L), "\u0005\u0006\u0000\n\n￼￪\u000b\u0005￼\u0004\u0003\u0003\u0006\t\u0005￼\ufffb￠", objArr4);
        String str4 = (String) objArr4[0];
        Object[] objArr5 = new Object[1];
        f(ViewConfiguration.getEdgeSlop() >> 16, 21 - KeyEvent.keyCodeFromString(""), (char) (View.MeasureSpec.getSize(0) + 30526), objArr5);
        String str5 = (String) objArr5[0];
        Object[] objArr6 = new Object[1];
        f(View.resolveSize(0, 0) + 21, 2 - Color.blue(0), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), objArr6);
        String str6 = (String) objArr6[0];
        Object[] objArr7 = new Object[1];
        a((ViewConfiguration.getEdgeSlop() >> 16) + 4, false, 110 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), -TextUtils.indexOf((CharSequence) "", '0', 0), "\b\t\ufff6￼", objArr7);
        String str7 = (String) objArr7[0];
        Object[] objArr8 = new Object[1];
        a(14 - (ViewConfiguration.getWindowTouchSlop() >> 8), true, 108 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 12, "\u0010￫\ufffa\u0000\u000b\n\u0006\u0005\ufffe\ufff8\u0000\ufffb￼\u0007", objArr8);
        String str8 = (String) objArr8[0];
        Object[] objArr9 = new Object[1];
        f(View.resolveSize(0, 0) + 23, Gravity.getAbsoluteGravity(0, 0) + 18, (char) (3661 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), objArr9);
        String str9 = (String) objArr9[0];
        Object[] objArr10 = new Object[1];
        f(40 - Process.getGidForName(""), TextUtils.getCapsMode("", 0, 0) + 26, (char) (24244 - TextUtils.indexOf((CharSequence) "", '0', 0)), objArr10);
        String str10 = (String) objArr10[0];
        Object[] objArr11 = new Object[1];
        f(View.resolveSize(0, 0) + 67, (ViewConfiguration.getScrollBarSize() >> 8) + 19, (char) (35026 - ExpandableListView.getPackedPositionGroup(0L)), objArr11);
        String str11 = (String) objArr11[0];
        Object[] objArr12 = new Object[1];
        f(86 - Color.blue(0), 12 - View.resolveSize(0, 0), (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 18240), objArr12);
        String str12 = (String) objArr12[0];
        Object[] objArr13 = new Object[1];
        a(4 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), true, 113 - TextUtils.getOffsetBefore("", 0), Drawable.resolveOpacity(0, 0) + 3, "\u0001\u0005￼\u0000", objArr13);
        b = new String[]{str2, str5, str12, str7, str8, str, str4, str11, str9, str3, (String) objArr13[0], str6, str10};
    }
}
