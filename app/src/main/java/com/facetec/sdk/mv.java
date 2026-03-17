package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.common.base.Ascii;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes4.dex */
public final class mv {
    private static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    final String a;
    final int b;
    final String c;

    @Nullable
    public final List<String> e;
    private final String f;
    private final String g;
    private final List<String> h;
    private final String i;

    @Nullable
    private final String j;

    public final String c() {
        return this.c;
    }

    public final String g() {
        return this.a;
    }

    public final int h() {
        return this.b;
    }

    public final String toString() {
        return this.f;
    }

    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char[] h;
        private static long i;
        private static int l;
        private static int n;

        @Nullable
        String a;

        @Nullable
        String e;
        final List<String> f;

        @Nullable
        List<String> g;

        @Nullable
        String j;
        String c = "";
        String b = "";
        int d = -1;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(byte r6, int r7, int r8) {
            /*
                int r8 = r8 * 3
                int r6 = r6 + 102
                byte[] r0 = com.facetec.sdk.mv.d.$$c
                int r7 = r7 + 4
                int r1 = 1 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                int r8 = 0 - r8
                if (r0 != 0) goto L14
                r3 = r7
                r4 = r2
                goto L2a
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r6
                int r7 = r7 + 1
                r1[r3] = r4
                if (r3 != r8) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r4 = r0[r7]
                int r3 = r3 + 1
                r5 = r3
                r3 = r7
                r7 = r4
                r4 = r5
            L2a:
                int r7 = -r7
                int r6 = r6 + r7
                r7 = r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mv.d.$$e(byte, int, int):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x00f4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static /* synthetic */ java.lang.Object e(int r6, int r7, int r8, java.lang.Object[] r9, int r10, int r11, int r12) {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mv.d.e(int, int, int, java.lang.Object[], int, int, int):java.lang.Object");
        }

        static void init$0() {
            $$a = new byte[]{90, 122, 71, 33};
            $$b = 77;
        }

        static void init$1() {
            $$c = new byte[]{36, 100, 1, 58};
            $$d = 144;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void m(short r5, int r6, byte r7, java.lang.Object[] r8) {
            /*
                int r5 = r5 + 97
                int r7 = r7 * 2
                int r7 = 1 - r7
                byte[] r0 = com.facetec.sdk.mv.d.$$a
                int r6 = r6 + 4
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L13
                r5 = r6
                r4 = r7
                r3 = r2
                goto L27
            L13:
                r3 = r2
            L14:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r3 = r3 + 1
                int r6 = r6 + 1
                if (r3 != r7) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L25:
                r4 = r0[r6]
            L27:
                int r5 = r5 + r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mv.d.m(short, int, byte, java.lang.Object[]):void");
        }

        private static void k(char c, int i2, int i3, Object[] objArr) throws Throwable {
            hh hhVar = new hh();
            long[] jArr = new long[i3];
            hhVar.e = 0;
            while (hhVar.e < i3) {
                int i4 = $11 + 103;
                $10 = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = hhVar.e;
                    try {
                        Object[] objArr2 = {Integer.valueOf(h[i2 * i5])};
                        Object objD = al.d(-719238807);
                        if (objD == null) {
                            char size = (char) (45150 - View.MeasureSpec.getSize(0));
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L);
                            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                            byte b = (byte) (-$$c[2]);
                            objD = al.c(size, packedPositionChild + 2151, 25 - (jCurrentThreadTimeMillis > (-1L) ? 1 : (jCurrentThreadTimeMillis == (-1L) ? 0 : -1)), 1926116241, false, $$e((byte) 3, b, (byte) (b + 1)), new Class[]{Integer.TYPE});
                        }
                        Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i5), Long.valueOf(i), Integer.valueOf(c)};
                        Object objD2 = al.d(671690243);
                        if (objD2 == null) {
                            char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                            long jCurrentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
                            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0);
                            byte[] bArr = $$c;
                            byte length = (byte) bArr.length;
                            byte b2 = (byte) (-bArr[2]);
                            objD2 = al.c(maximumFlingVelocity, 1835 - (jCurrentThreadTimeMillis2 > (-1L) ? 1 : (jCurrentThreadTimeMillis2 == (-1L) ? 0 : -1)), iCombineMeasuredStates + 24, -1880730373, false, $$e(length, b2, (byte) (b2 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                        }
                        jArr[i5] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                        Object[] objArr4 = {hhVar, hhVar};
                        Object objD3 = al.d(898558648);
                        if (objD3 == null) {
                            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                            int offsetAfter = TextUtils.getOffsetAfter("", 0);
                            int threadPriority = Process.getThreadPriority(0);
                            byte b3 = $$c[2];
                            byte b4 = (byte) (b3 - 1);
                            byte b5 = (byte) (-b3);
                            objD3 = al.c(edgeSlop, 2341 - offsetAfter, 24 - ((threadPriority + 20) >> 6), -1839099840, false, $$e(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objD3).invoke(null, objArr4);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    int i6 = hhVar.e;
                    Object[] objArr5 = {Integer.valueOf(h[i2 + i6])};
                    Object objD4 = al.d(-719238807);
                    if (objD4 == null) {
                        char edgeSlop2 = (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 45150);
                        int iGreen = Color.green(0);
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(0);
                        byte b6 = (byte) (-$$c[2]);
                        objD4 = al.c(edgeSlop2, 2150 - iGreen, bitsPerPixel + 25, 1926116241, false, $$e((byte) 3, b6, (byte) (b6 + 1)), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr6 = {Long.valueOf(((Long) ((Method) objD4).invoke(null, objArr5)).longValue()), Long.valueOf(i6), Long.valueOf(i), Integer.valueOf(c)};
                    Object objD5 = al.d(671690243);
                    if (objD5 == null) {
                        char trimmedLength = (char) TextUtils.getTrimmedLength("");
                        int iBlue = Color.blue(0);
                        long packedPositionForChild = ExpandableListView.getPackedPositionForChild(0, 0);
                        byte[] bArr2 = $$c;
                        byte length2 = (byte) bArr2.length;
                        byte b7 = (byte) (-bArr2[2]);
                        objD5 = al.c(trimmedLength, 1834 - iBlue, (packedPositionForChild > 0L ? 1 : (packedPositionForChild == 0L ? 0 : -1)) + 25, -1880730373, false, $$e(length2, b7, (byte) (b7 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i6] = ((Long) ((Method) objD5).invoke(null, objArr6)).longValue();
                    Object[] objArr7 = {hhVar, hhVar};
                    Object objD6 = al.d(898558648);
                    if (objD6 == null) {
                        char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                        int iMyPid = Process.myPid();
                        int trimmedLength2 = TextUtils.getTrimmedLength("");
                        byte b8 = $$c[2];
                        byte b9 = (byte) (b8 - 1);
                        byte b10 = (byte) (-b8);
                        objD6 = al.c(modifierMetaStateMask, (iMyPid >> 22) + 2341, 24 - trimmedLength2, -1839099840, false, $$e(b9, b10, (byte) (b10 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD6).invoke(null, objArr7);
                }
            }
            char[] cArr = new char[i3];
            hhVar.e = 0;
            $11 = ($10 + 71) % 128;
            while (hhVar.e < i3) {
                cArr[hhVar.e] = (char) jArr[hhVar.e];
                Object[] objArr8 = {hhVar, hhVar};
                Object objD7 = al.d(898558648);
                if (objD7 == null) {
                    char maximumFlingVelocity2 = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration();
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0);
                    byte b11 = $$c[2];
                    byte b12 = (byte) (b11 - 1);
                    byte b13 = (byte) (-b11);
                    objD7 = al.c(maximumFlingVelocity2, (scrollBarFadeDuration >> 16) + 2341, iLastIndexOf + 25, -1839099840, false, $$e(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD7).invoke(null, objArr8);
            }
            objArr[0] = new String(cArr);
        }

        public d() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add("");
        }

        final int e() {
            int i2 = (n + 59) % 128;
            l = i2;
            int i3 = this.d;
            if (i3 == -1) {
                return mv.e(this.e);
            }
            n = (i2 + 23) % 128;
            return i3;
        }

        public final d d(@Nullable String str) throws Throwable {
            int i2 = l + 65;
            n = i2 % 128;
            List<String> listD = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (str != null) {
                Object[] objArr = new Object[1];
                k((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), Color.argb(0, 0, 0, 0), 6 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr);
                listD = mv.d(mv.d(str, (String) objArr[0], true, false, true, true));
            }
            this.g = listD;
            n = (l + 11) % 128;
            return this;
        }

        public final mv a() throws Throwable {
            n = (l + 7) % 128;
            if (this.e == null) {
                Object[] objArr = new Object[1];
                k((char) (47114 - View.MeasureSpec.makeMeasureSpec(0, 0)), 6 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 14, objArr);
                throw new IllegalStateException((String) objArr[0]);
            }
            if (this.a != null) {
                mv mvVar = new mv(this);
                l = (n + 49) % 128;
                return mvVar;
            }
            Object[] objArr2 = new Object[1];
            k((char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), 20 - KeyEvent.keyCodeFromString(""), 12 - ExpandableListView.getPackedPositionType(0L), objArr2);
            throw new IllegalStateException((String) objArr2[0]);
        }

        public final String toString() throws Throwable {
            StringBuilder sb = new StringBuilder();
            String str = this.e;
            if (str != null) {
                sb.append(str);
                Object[] objArr = new Object[1];
                k((char) (19089 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), TextUtils.indexOf((CharSequence) "", '0', 0) + 33, 3 - Color.alpha(0), objArr);
                sb.append((String) objArr[0]);
            } else {
                Object[] objArr2 = new Object[1];
                k((char) (6700 - TextUtils.getOffsetAfter("", 0)), 34 - TextUtils.lastIndexOf("", '0'), 2 - TextUtils.indexOf("", ""), objArr2);
                sb.append((String) objArr2[0]);
            }
            if (!this.c.isEmpty() || !this.b.isEmpty()) {
                sb.append(this.c);
                if (!this.b.isEmpty()) {
                    int i2 = l + 59;
                    n = i2 % 128;
                    if (i2 % 2 != 0) {
                        sb.append('?');
                    } else {
                        sb.append(':');
                    }
                    sb.append(this.b);
                }
                sb.append('@');
            }
            String str2 = this.a;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.a);
                    sb.append(']');
                } else {
                    sb.append(this.a);
                }
            }
            if (this.d != -1 || this.e != null) {
                int iE = e();
                String str3 = this.e;
                if (str3 == null || iE != mv.e(str3)) {
                    sb.append(':');
                    sb.append(iE);
                }
            }
            mv.a(sb, this.f);
            if (this.g != null) {
                int i3 = l + 59;
                n = i3 % 128;
                if (i3 % 2 != 0) {
                    sb.append(':');
                } else {
                    sb.append('?');
                }
                mv.e(sb, this.g);
            }
            if (this.j != null) {
                sb.append('#');
                sb.append(this.j);
            }
            return sb.toString();
        }

        /* JADX WARN: Code restructure failed: missing block: B:59:0x0371, code lost:
        
            if (r6 != (-1)) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x03ac, code lost:
        
            if (r6 != (-1)) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x03af, code lost:
        
            r12 = new java.lang.Object[r14];
            k((char) (31172 - (android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1))), 193 - (android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), android.text.TextUtils.lastIndexOf(r13, '0') + 20, r12);
            r2 = new java.lang.StringBuilder((java.lang.String) r12[0]);
            r2.append(r30.substring(r4, r8));
            r2.append('\"');
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x03eb, code lost:
        
            throw new java.lang.IllegalArgumentException(r2.toString());
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final com.facetec.sdk.mv.d d(@javax.annotation.Nullable com.facetec.sdk.mv r29, java.lang.String r30) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1336
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mv.d.d(com.facetec.sdk.mv, java.lang.String):com.facetec.sdk.mv$d");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void a(java.lang.String r21, int r22, int r23) throws java.lang.Throwable {
            /*
                r20 = this;
                r0 = r20
                r1 = r21
                r2 = r22
                r3 = r23
                if (r2 != r3) goto Lb
                return
            Lb:
                char r4 = r21.charAt(r22)
                r5 = 47
                java.lang.String r6 = ""
                r7 = 1
                if (r4 == r5) goto L2e
                int r5 = com.facetec.sdk.mv.d.n
                int r5 = r5 + 85
                int r5 = r5 % 128
                com.facetec.sdk.mv.d.l = r5
                r5 = 92
                if (r4 != r5) goto L23
                goto L2e
            L23:
                java.util.List<java.lang.String> r4 = r0.f
                int r5 = r4.size()
                int r5 = r5 - r7
                r4.set(r5, r6)
                goto L3a
            L2e:
                java.util.List<java.lang.String> r4 = r0.f
                r4.clear()
                java.util.List<java.lang.String> r4 = r0.f
                r4.add(r6)
                int r2 = r2 + 1
            L3a:
                if (r2 >= r3) goto Lb0
                int r4 = com.facetec.sdk.mv.d.l
                int r4 = r4 + r7
                int r4 = r4 % 128
                com.facetec.sdk.mv.d.n = r4
                r4 = 0
                int r5 = android.view.View.MeasureSpec.getSize(r4)
                char r5 = (char) r5
                int r8 = android.os.Process.getGidForName(r6)
                int r9 = android.text.TextUtils.getTrimmedLength(r6)
                java.lang.Object[] r10 = new java.lang.Object[r7]
                int r8 = 232 - r8
                r11 = 2
                int r9 = 2 - r9
                k(r5, r8, r9, r10)
                r5 = r10[r4]
                java.lang.String r5 = (java.lang.String) r5
                int r5 = com.facetec.sdk.nh.b(r1, r2, r3, r5)
                if (r5 >= r3) goto L72
                int r8 = com.facetec.sdk.mv.d.n
                int r8 = r8 + r7
                int r9 = r8 % 128
                com.facetec.sdk.mv.d.l = r9
                int r8 = r8 % r11
                if (r8 != 0) goto L70
                goto L72
            L70:
                r8 = r7
                goto L73
            L72:
                r8 = r4
            L73:
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
                java.lang.Boolean r10 = java.lang.Boolean.valueOf(r8)
                r12 = 5
                java.lang.Object[] r12 = new java.lang.Object[r12]
                r12[r4] = r0
                r12[r7] = r1
                r12[r11] = r2
                r2 = 3
                r12[r2] = r9
                r2 = 4
                r12[r2] = r10
                int r14 = com.facetec.sdk.ou.d()
                int r13 = com.facetec.sdk.ou.d()
                r15 = -2027364431(0xffffffff8728dfb1, float:-1.2704652E-34)
                int r17 = com.facetec.sdk.ou.d()
                int r18 = com.facetec.sdk.ou.d()
                r19 = 2027364433(0x78d72051, float:3.4906227E34)
                r16 = r12
                e(r13, r14, r15, r16, r17, r18, r19)
                if (r8 == r7) goto Lac
                goto Lae
            Lac:
                int r5 = r5 + 1
            Lae:
                r2 = r5
                goto L3a
            Lb0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mv.d.a(java.lang.String, int, int):void");
        }

        private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
            d dVar = (d) objArr[0];
            String str = (String) objArr[1];
            int iIntValue = ((Number) objArr[2]).intValue();
            int iIntValue2 = ((Number) objArr[3]).intValue();
            boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
            Object[] objArr2 = new Object[1];
            k((char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 10325), (ViewConfiguration.getLongPressTimeout() >> 16) + 235, Color.blue(0) + 13, objArr2);
            String strE = mv.e(str, iIntValue, iIntValue2, (String) objArr2[0], true, false, false, true, null);
            if (e(strE)) {
                return null;
            }
            if (!c(strE)) {
                List<String> list = dVar.f;
                if (list.get(list.size() - 1).isEmpty()) {
                    List<String> list2 = dVar.f;
                    list2.set(list2.size() - 1, strE);
                } else {
                    dVar.f.add(strE);
                }
                if (zBooleanValue) {
                    int i2 = n + 13;
                    l = i2 % 128;
                    if (i2 % 2 != 0) {
                        dVar.f.add("");
                    } else {
                        dVar.f.add("");
                        throw null;
                    }
                }
                return null;
            }
            int i3 = l + 3;
            n = i3 % 128;
            if (i3 % 2 == 0) {
                e(ou.d(), ou.d(), 1240308393, new Object[]{dVar}, ou.d(), ou.d(), -1240308392);
                return null;
            }
            e(ou.d(), ou.d(), 1240308393, new Object[]{dVar}, ou.d(), ou.d(), -1240308392);
            throw null;
        }

        private static boolean e(String str) throws Throwable {
            k((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1834), Gravity.getAbsoluteGravity(0, 0) + 248, (Process.myTid() >> 22) + 1, new Object[1]);
            if (!str.equals((String) r5[0])) {
                n = (l + 95) % 128;
                k((char) View.resolveSize(0, 0), 250 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 3 - View.resolveSize(0, 0), new Object[1]);
                if (!str.equalsIgnoreCase((String) r5[0])) {
                    l = (n + 77) % 128;
                    return false;
                }
            }
            int i2 = n + 89;
            l = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x00ab, code lost:
        
            if (r10.equalsIgnoreCase((java.lang.String) r6[0]) != false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x00d3, code lost:
        
            if (r10.equalsIgnoreCase((java.lang.String) r6[0]) != false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x00d6, code lost:
        
            com.facetec.sdk.mv.d.n = (com.facetec.sdk.mv.d.l + 33) % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x00de, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean c(java.lang.String r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 224
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mv.d.c(java.lang.String):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:59:? A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static int c(java.lang.String r9, int r10, int r11) {
            /*
                int r0 = com.facetec.sdk.mv.d.l
                int r0 = r0 + 61
                int r0 = r0 % 128
                com.facetec.sdk.mv.d.n = r0
                int r0 = r11 - r10
                r1 = -1
                r2 = 2
                if (r0 >= r2) goto Lf
                return r1
            Lf:
                char r0 = r9.charAt(r10)
                r3 = 90
                r4 = 122(0x7a, float:1.71E-43)
                r5 = 97
                r6 = 65
                if (r0 < r5) goto L1f
                if (r0 <= r4) goto L34
            L1f:
                if (r0 < r6) goto L74
                int r7 = com.facetec.sdk.mv.d.l
                int r7 = r7 + 87
                int r8 = r7 % 128
                com.facetec.sdk.mv.d.n = r8
                int r7 = r7 % r2
                if (r7 == 0) goto L31
                r7 = 23
                if (r0 <= r7) goto L34
                goto L74
            L31:
                if (r0 <= r3) goto L34
                goto L74
            L34:
                int r10 = r10 + 1
                if (r10 >= r11) goto L74
                char r0 = r9.charAt(r10)
                if (r0 < r5) goto L40
                if (r0 <= r4) goto L34
            L40:
                if (r0 < r6) goto L44
                if (r0 <= r3) goto L34
            L44:
                r7 = 48
                if (r0 < r7) goto L4c
                r7 = 57
                if (r0 <= r7) goto L34
            L4c:
                r7 = 43
                if (r0 == r7) goto L34
                r7 = 45
                if (r0 == r7) goto L34
                r7 = 46
                if (r0 == r7) goto L34
                r9 = 58
                if (r0 != r9) goto L6c
                int r9 = com.facetec.sdk.mv.d.n
                int r9 = r9 + r6
                int r11 = r9 % 128
                com.facetec.sdk.mv.d.l = r11
                int r9 = r9 % r2
                if (r9 == 0) goto L67
                return r10
            L67:
                r9 = 0
                r9.hashCode()
                throw r9
            L6c:
                int r9 = com.facetec.sdk.mv.d.n
                int r9 = r9 + 17
                int r9 = r9 % 128
                com.facetec.sdk.mv.d.l = r9
            L74:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mv.d.c(java.lang.String, int, int):int");
        }

        private static int b(String str, int i2, int i3) {
            int i4 = 0;
            while (i2 < i3) {
                char cCharAt = str.charAt(i2);
                if (cCharAt != '\\') {
                    l = (n + 55) % 128;
                    if (cCharAt != '/') {
                        break;
                    }
                }
                i4++;
                i2++;
                l = (n + 5) % 128;
            }
            return i4;
        }

        private static int d(String str, int i2, int i3) {
            while (i2 < i3) {
                int i4 = l + 61;
                n = i4 % 128;
                if (i4 % 2 == 0) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == ':') {
                        return i2;
                    }
                    if (cCharAt == '[') {
                        while (true) {
                            i2++;
                            if (i2 < i3) {
                                int i5 = l + 87;
                                n = i5 % 128;
                                if (i5 % 2 != 0) {
                                    if (str.charAt(i2) == 16) {
                                        break;
                                    }
                                } else if (str.charAt(i2) == ']') {
                                    break;
                                }
                            }
                        }
                        l = (n + 29) % 128;
                    }
                    i2++;
                } else {
                    str.charAt(i2);
                    throw null;
                }
            }
            return i3;
        }

        private static int i(String str, int i2, int i3) {
            try {
                int i4 = Integer.parseInt(mv.e(str, i2, i3, "", false, false, false, true, null));
                Object obj = null;
                if (i4 > 0) {
                    int i5 = l + 73;
                    int i6 = i5 % 128;
                    n = i6;
                    if (i5 % 2 != 0) {
                        throw null;
                    }
                    if (i4 <= 65535) {
                        int i7 = i6 + 101;
                        l = i7 % 128;
                        if (i7 % 2 != 0) {
                            return i4;
                        }
                        obj.hashCode();
                        throw null;
                    }
                }
                int i8 = l + 101;
                n = i8 % 128;
                if (i8 % 2 == 0) {
                    return -1;
                }
                throw null;
            } catch (NumberFormatException unused) {
                return -1;
            }
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            n = 0;
            l = 1;
            char[] cArr = new char[2424];
            ByteBuffer.wrap("l:LÖ-á\u000eìï\u009cÈ\u009fÔcô\u009d\u0095¤¶¿WÅpÓ\u0011¤2¯Ó]ün\u009d2¾__TxjlrL\u009b-µ\u000e¤ï\u0082È\u0081©³\u008a¸k\u0004D1%:\u0006L&±\u0006Jgxv\u0019V÷lrL\u0080-²\u000e ïÑÈ\u0086lrL\u0080-²\u000e ïÑ>k\u001e\u0099\u007f«\\¹½\u0081ðïÐ\u001d±/\u0092=ÑEñ\u0096\u0090¬³¯RÛuÒ\u0014ñ7æÖPù\u000b\u0098\u001e»vZ\b}e\u001cg<\u009aß\u0085þ£\u0081Ù \u008aC¿bî\u0005\u0000$\u0016Ç æ\u0019\u0089\f¨uKzkÖ\nÃ-ºÌ´ïÚ\u008eìQùp_\u0013F26Õ7ôD\u0097>¶{V\u009by\u009b\u0018ö;ãö\u00ads|S¯2\u0095\u0011\u0096ðâ×ë¶È\u0095ßti[2:'\u0019Oø1ß\\¾^\u009e£}¼\\\u009a#à\u0002³á\u0086À×§9\u0086/e\u0019D +5\nLéCÉï¨ú\u008f\u0083n\u008dMã,ÕóÀÒf±\u007f\u0090\u000fw\u000eV}5\u0007\u0014[ô¬Ûñº\u008c\u0099\u0092xç_ö>Ù\u001deü$Ã\u0000¢\f\u0081-`}GF'²\u0006»å\u0087lZLÛ-\u009a\u000eïï\u0081l:LÖ-á\u000eêï\u0099È\u0080©³\u008a¦k*D\u001f%\u000b\u0006~çRÀw¡c\u0081\u0094bÕC\u0088<\u0099\u001d\u0093 ª\u0000Uac\u0015\u00905YTswr\u0096\r±\u0016Ð)ó{\u0012ü=Õ\\Ù\u007fÃ\u009e\u0081¹ Ø¯ø_\u001b\u0003:7EGlSL\u009a-°\u000e±ïÎÈÕ©ê\u008a¸k?D\u0016%\u001a\u0006\u0000çZÀc¡m\u0081\u009cbÀCô<\u0084l%L×l5L¨Dod\u0083\u0005¯&»Ç©à\u0089\u0081 ¢°CCl>\r_.JÏDk\u001fl?LÆ-£l4LÚl?LÆ-£\u000eþl4LÑ-ô\u000eµ«P\u008b©êÌÉ\u009a(ÿ\u000f¶\u008e±®\u0014Ï'ì\"\r\t*_Kehp\u0089\u008a¦¦Ç»ä×\u0005Þ\"×Cûc\b\u0080\u001a¡\"ÞGÿG\u001cu=GZ\u0099{\u008c\u0098¯¹ÃÖ×\u000eÁ.dOWlR\u008dyª/Ë\u0015è\u0000\tú&ÖGËd§\u0085®¢§Ã\u009aãu\u0000~!E^\r\u007f \u009c\u0006½\u001aÚùûø\u0018Úl5L\u0090-£\u000e¦ï\u008dÈÛ©á\u008aôk\u000eD\"%?\u0006SçZÀS¡m\u0081\u0091b\u0094C·l5L\u0087-¿\u000e£ï\u008dÈÑ©á\u008aük\u001fD(%3\u0006\u000fçUÀc¡r\u0081\u008cb\u009cC½<Õ\u001dØþÝßþ¸\u000f\u0099\fz>[A4D\u0015y\u009dÅ½aÜBÿC\u001e}9(X\u0019{F\u009aêµÆÔÉ÷ l5L\u0091-²\u000e³ï\u008dÈÏ©ç\u008aõkDD4%$\u0006OçBl5L\u0087-¢\u000e³ïÃÈÎ©ê\u008a·k8D\u0002%\u001b\u0006OçDÀi¡Z\u0081\u0089b\u008eCµl5L\u0090-§\u000e¤ïÃÈ\u0093© \u008aûk\u001aD1%?\u0006NçTÀclhL\u009b-è\u000e²ïÍÈÓ©ú\u008a¶k\u0018D!%2\u0006Rç]Àe¡z\u0081·b\u0094C±<Ò\u001dïþæßò¸\u001d\u0099IlhL\u009b-è\u000e²ïÍÈÓ©ú\u008a¶k\u0018D!%2\u0006Rç]Àe¡z\u0081·b\u0094C±<Ò\u001dïþæßò¸\u001d\u0099J{\u009c[.:\u0016\u0019\nø\u007fßp¾J\u009d\u001e|¯S\u00842\u009d\u0011¦ð÷×Ì¶Õ\u0096/u1TS+|\nv\u0003«#NBram\u0080\u001e§\u0017y¢YQ\u0087á§SÆkåw\u0004\u0002#\rB7ac\u0080Ü¯ùÎìíÛ\f\u0088+½J§jI\u0089x¨M×_ö\n\u001534%SÏr\u0081\u0091ý°\u009fß\u008cþ \u001d´=W\\F\u0095:µ\u0088Ô°÷¬\u0016Ù1ÖPìs¸\u0092\u0007½\"Ü7ÿ\u0000\u001eS9fX|x\u0092\u009b£º\u0096Å\u0084äÏ\u0007ÿ&üA\u0011l5L\u0087-¿\u000e£ïÖÈÙ©ã\u008a·k\u0006D-%4\u0006\u000fç^Àe¡|\u0081\u0086b\u009fC¹<Ó\u001dæþÏßì¸\u001c\u0099\u0017z:[\n4E\u0015ol5L\u0090-£\u000e¦ï\u008dÈÒ©ë\u008aõk\u001fD#%#\u0006EçAÀxlhL\u009b-è\u000e²ï×ÈÕ©â\u008aükDD,%9\u0006SçFltL\u0091-§\u000e£ïÇÈ\u0092©à\u008aýk\u001eä&Ä\u0097¥§\u0086¬gÒ@\u0080!û\u0002âã\u0015Ì2\u00ad6\u008eJoRHk)h\t\u0096ê\u009axíX\b92\u001a<ûHÜClhL\u009b-è\u000e ïÐÈÓ©ê\u008aík\tD0%x\u0006MçSÀb¡k\u0081\u008eb\u009bC·<Ò\u001dÅþðßù¸\u001c5[\u0015·t\u008eW\u008fljL\u0091-´\u000e£ïËÈÏ©ú\u008a¶k\u0019D=%%\u0006\u000eçPÀh¡0\u0081\u008cb\u009fC¶<Ó\u001d×þ¬ßû¸\u001e\u0099\rzd[B4W\u0015köwÖ³·\u0099\u0090¸q¯Rë3ôìõÍ\f®\u0018\u008f+h*IO*vljL\u0091-´\u000e£ïËÈÏ©ú\u008a¶k\u0019D=%%\u0006\u000eçPÀh¡0\u0081\u008cb\u009fC¶<Ó\u001d×þ¬ßû¸\u001e\u0099\rzd[B4W\u0015köwÖ³·\u0099\u0090¸q¯Rë3ðìõÍ\f®\u0018\u008f!h*ljL\u0091-´\u000e£ïËÈÏ©ú\u008a¶k\u0019D=%%\u0006\u000eçPÀh¡0\u0081\u008cb\u009fC¶<Ó\u001d×þ¬ßî¸\u0001\u0099Vz)[U4_·Ï\u00974ö\u0011Õ\u00064n\u0013jr_Q\u0013°¼\u009f\u0098þ\u0080Ý«<õ\u001bÍz\u0095Z)¹:\u0098\u0013çvÆr%\t\u0004Kc¤Bó¡\u0083\u0080àïðÏÿï\u0004\u008e!\u00ad6L^kZ\no)#È\u008cç¨\u0086°¥\u009bDÅcý\u0002¥\"\u0019Á\nà#\u009fF¾B]9|{\u001b\u0094:ÃÙ²øÒ\u0097À\u000b\u001a+áJÄiÓ\u0088»¯¿Î\u008aíÆ\fi#MBUa~\u0080 §\u0018Æ@æü\u0005ï$Æ[£z§\u0099Ü¸\u009eßqþ&\u001dW<:S%v\u0086V|7C\u0014Bõ;Ò0l5L\u0084-´\u000e¿ïÁÈ\u0093©ã\u008a÷k\u000eD1%:\u0006EçAllL\u0096-©\u000e¨ïÅÈÉ©ë\u008aëk\u001e\u0019¬9\u001eX&{:\u009aO½@Üzÿ.\u001e\u00951¯P®sÔ\u0092ÎµâÔèô\u0003\u0017\b6bIHh@\u008buªaÍ\u0098ì\u0096\u000f .\u0090AÜ`à\u0083ø£\u0001Â\u0002å<\u0004\u001c'^Fz\u0099{¸\u008dÛ\u0080ú¥\u001dï<Ù_ü~ýl5L\u0082-£\u000e¾ïÆÈÓ©ü\u008a·k\u0006D-%4\u0006\u0016ç\u0006À#¡v\u0081\u009fbÕCµ<Ó\u001dÔþëßó¸@\u0099\bz8[M4[\u0015aö`Ö\u0095·Ð\u0090¿q³RÚ3âìÿÍ\u0015®\u000f\u008f`h+IEl5L\u0082-£\u000e¾ïÆÈÓ©ü\u008a·k\u0006D-%4\u0006\u0016ç\u0006À#¡v\u0081\u009fbÕC¼<Ñ\u001dÓþíßñ¸\u001e\u0099\u0017z9[A4D\u0015.öeÖ\u0085·\u0090\u0090¬qµRÃ3õì¾Í\u0011®\u0013\u0081Î¡|ÀDãX\u0002-%\"D\u0018gL\u0086ý©ÖÈÏëí\ný-ØL\u0086l\u007f\u008fn®ZÑ9ð\u0014\u0013\u00182\u000eUñtï\u0097î¶¶Ù£ø\u008f\u001b\u008c;eZc}R\u009cB¿*ÞP\u0001\b éC÷b\u009b\u0085Ð¤¾µÜ\u0095xô[×Z6d\u0011<p\tS\u0018²÷\u009d\u0082üÖß§>²\u0019\u0091xÙXb»\u007f\u009aRå:Ä='\u0018\u0006\u0010aõ@ç£Ê\u0082®íºÌÇ/\u0089\u000ffl]L\u0091-¨\u000e©ïÏÈÓ©ú\u008añk\u0005D*äEÄ°¥\u0087\u0086\u0094gç@á!ÊlyL\u009c-´\u000e¿ïÏÈÕ©û\u008aõeJE¹$Ê\u0007\u0082æòÁñ È\u0083Ïb+M\u0012,Z\u000ffîuÉX¨U\u0088©k½llL\u0096-©\u000e¨ï\u009aÈ\u008a©þ]\u001e}ò\u001cË?ÖÞ³ù¶\u0098\u008eTPt¼\u0015\u00856\u0098×ýðø\u0091À²êS?|Q\u001dM\\\u000f|ã\u001dÚ>Çß¢ø§\u0099\u009fºµ[`t\u000e\u0015\u00126\r×vðJNøn\u000b\u000fx,0Í@êC\u008bz¨}I\u0099f \u0007è$ÝÅÍâø\u0083ë£\u0014liL\u0090-\u00ad\u0011Æ1 P\ns\u0005\u0092zµqÔX÷Sì&Ìù\u00adË\u008e\u008do\u008dH´)\u009d\n\u0091ë~ÄT¥N\u0086}g)@\u001e!\u0011\u0001µâÄÃÁ¼©\u009d¢~\u0092_\u0084\u0010\u00840EQ}r}\u0093\u0012´\nÕ5ög\u0017æ8ßYÂzß\u009b\u008f¼¦Ý¨ý[\u001eQ?+@\u001fa\u0000\u0082/£cÄÉå\u009f\u0006£l[L\u009a-¢\u000e¢ïÍÈÕ©ê\u008a¸k9D\u0000%\u001d\u0006\u0000çPÀy¡w\u0081\u0084b\u008eCô<À\u001dßþðß¼¸\u0016\u0099@z|[{4\u0000\u00154ÿ\u007fß\u008c¾ÿ\u009d¯|Ô[Ù:ý\u0019øø\u001c×!¶$ÀUà³\u0081\u0082¢\u009cCìdý\u0005Õ&Ø¶\u0098\u0096b÷]Ô\\5n\u0012~»ð\u009b\rú0Ù+8R\u001fQTÒt!\u0015R6\u001a×jði\u0091P²WS³|\u008a\u001dÂ>øßúø×\u0099Ê¹6ÜMü¾\u009dÍ¾\u009e_âxë\u0019Å:ØÛ#ôO\u0095\u0002¶`Wzp\\c\u0099lhL\u009b-è\u000e£ïÇÈß©û\u008aêk\u000fA¸lhL\u009b-è\u000e²ï×ÈÕ©â\u008aükDD4%$\u0006OçVÀy¡}\u0081\u009cl|L\u0081-ª\u000e¼ïýÈÄ©¶\u008a®Ø\u009føl\u0099\u001fºE[ |\"\u001d\u0015>\u000bß³ðÕ\u0091È²¹S¢t\u009e\u0015\u009b5oÖ\u007f÷J\u0088?©3\u0000å \tA0b-\u0083H¤MÅuæ/\u0007\u0081(¸I¥j\u0097\u008bÍ¬ñÍèí\u0015\u000e\u0010/%P]l}L\u0091-¨\u000eµïÐÈÕ©í\u008aÇk\u0012D|%`\u0006\u000fçAÀh¡u\u0081·b\u0082Cì<\u0090\u001d\u009fþåßù¸\u0000\u0099\u001dz8[M4U\u0015_öjÖÔ·Èl}L\u0091-¨\u000eµïÐÈÕ©í\u008a·k\rD+%9\u0006Gç^Ài¡A\u0081\u009bb\u009eC¿<\u0089\u001d×þçßò¸\u000b\u0099\nz#[Gl}L\u0091-¨\u000eµïÐÈÕ©í\u008a·k\u001cD&%9\u0006Xç\nÀ:¡n\u0081Çb\u008cC¶<É\u001dÈþºßª¸\u001ew(WÎ6ü\u0015âô\u009bÓ\u008c²ô\u0091¾p[_z>\\\u001d\u0012ü\u0017Û1º$\u009aÓyÊXÞ'\u008b\u0006ÝåáÄæ£\\\u0082Haq@\u0014/\u0011\u000e<í$Íæ¬Ó\u008b¥j¹\u0000É :AIb\u0013\u0083l¤rÅ[æU\u0007¤(\u0084I\u0093jä\u008bálhL\u009b-è\u000e²ïÍÈÓ©ú\u008añk\u0007D%%1\u0006Eç\u001cÀn¡k\u0081\u0081b\u0096C°<\u0088\u001dÖþëßò¸\t\u0099\u001dz8[T4D\u0015iö|Ö\u0098l[L\u009a-¢\u000e¢ïÍÈÕ©ê\u008aµk\u0012D|%`lhL\u009b-è\u000e²ï×ÈÕ©â\u008aükDD %?\u0006SçBÀ`¡\u007f\u0081\u0091bÔC½<ÂÃ\u000fãð\u0082Ô¡Å@îlsL\u009a-¯\u000e¤ï\u008cÈÏ©ø\u008aûkDD5%3\u0006MçGÀ!¡n\u0081\u009ab\u0095C¤<Õ\u001cÂ<8]\u0002~\f\u009f%¸}ÙPú\u001f\u001b®4\u008cU\u0096vç\u0097ð°ÀÑÎñ2[2{È\u001aò9üØÕÿ\u0096\u009e±½ï\\Us|\u0012d1\u001cÐ4÷6\u0096&¶ÜUÆtÿ\u000b\u009elkL\u0091-«\u000e¥ï\u008cÈÏ©è\u008a¶k\u0006D'%2\u0006\u007fçVÀi¡p\u0081\u009bb\u0093C <ßlhL\u009b-è\u000e»ïÇÈÎ©à\u008aýk\u0006Dj%7\u0006NçVÀ~¡q\u0081\u0081b\u009eCú<×\u001dÕþïßé¸\n\u001d»=H\\;\u007fa\u009e\u001e¹\u0000Ø)ûe\u001aÈ5òTèw\u0086\u0096Ï±¾Ð»ð_\u0013v2iM\u0014l\u000e\u008f4lhL\u009b-è\u000e¿ïÆÈÑ© \u008aúk\u001fD-%:\u0006Dç\u001cÀj¡w\u0081\u0086b\u009dC±<Ô\u001dÀþðßõ¸\u0000\u0099\f³\u0006\u0093õò\u0086ÑÎ0¾\u0017½v\u0084U\u0083´g\u009b^ú\u0016Ù,8)\u001f\u000b~\u001c^â½º\u009cÜã¡Â°!\u008b\u0000\u0097grFf¥V\u0084#ë6Ê\u001alhL\u009b-è\u000e£ïÛÈÏ©ú\u008aýk\u0007Dj%4\u0006Uç[À`¡z\u0081Æb\u009cC½<È\u001d×þçßî¸\u001e\u0099\nz#[J4BlhL\u009b-è\u000e£ïÛÈÏ©ú\u008aýk\u0007D\u001b%3\u0006XçFÀ\"¡|\u0081\u009db\u0093C¸<Â\u001d\u009eþäßõ¸\u0000\u0099\u001fz/[V4F\u0015rö{Ö\u0082·\u008alhL\u009b-è\u000e¦ïÇÈÒ©ê\u008a÷k\u0018Dj%4\u0006Uç[À`¡z\u0081Æb\u009cC½<È\u001d×þçßî¸\u001e\u0099\nz#[J4BeïE\u001c$o\u0007!æ@ÁU m\u0083pb\u009fM\u009c,µ\u000fËîÞÉæ¨·\u0088\rk\bJ:5M\u0014S÷+Ö}±\u0080\u0090\u0091sªRÆ=Ã\u001c÷ÿçß\u0002¾\u0017\u0099;Ü¿l6LÔYMl3\u001ez>ß_ì|é\u009dÂº\u0082Û¤øº\u0019P6TWit\u0006\u0095\r²&l5L\u0090-£\u000e¦ï\u008dÈÏ©á\u008aûk\u0001D!%\"\u0006\u000fçPÀm¡m\u0081\u008db\u0098Cµ<È\u001dÔþÝßû¸\u000b\u0099\u0016z3[@S\u0083s&\u0012\u00151\u0010Ð;÷y\u0096WµMT·{\u0097\u001a\u00949¹Øãÿß\u009eÆ¾'](\u0000Ò wADbA\u0083j¤(Å\u0006æ\u001c\u0007æ(ÆIÅjè\u008b¤¬\u008eÍ\u0094íz\u000ey$\u0086\u00044e\fF\u0010§>\u0080~áXÂF#¬\f¨m\u0091Ná¯à\u0088ÜéÈl5L\u0087-¿\u000e£ïÖÈÙ©ã\u008a·k\u0006D-%4\u0006\u000fç^Àe¡|\u0081\u008bb¥C¹<Ç\u001dÜþîßó¸\r\u0099'z.[A4T\u0015uöuÖ³·\u008f\u0090\u00adq·RÁ3¨ìãÍ\rl5L\u0090-£\u000e¦ï\u008dÈÞ©ý\u008aìk5D#%&\u0006S\r\u0097-2L\u0001o\u0004\u008e/©|È_ëN\n\u0097%\u0092D\u009dgï\u0086õl5L\u0090-£\u000e¦ï\u008dÈÏ©á\u008aûk\u0001D!%\"\u0006\u000fçPÀ\u007f¡j\u0081\u008eb\u0095C¸<Â\u001dÕþðßøl5L\u0087-¿\u000e£ïÖÈÙ©ã\u008a·k\u0006D-%4\u0006\u000fç^Àe¡|\u0081\u008ab\u0089C <À\u001dßþîßø¸\u000b\u0099\nz\u0015[N4X\u0015iö<Ö\u009f·\u0091ñgÑÂ°ñ\u0093ôrßU\u008c4¯\u0017¾öYÙu¸g\u009b\u0017l5L\u0090-£\u000e¦ï\u008dÈÞ©ý\u008aìk\rD=%$\u0006OÍ¡í\u0004\u008c7¯2N\u0019iJ\bi+xÊ\u0093åµ\u0084¥§Úl5L\u0090-£\u000e¦ï\u008dÈÞ©ý\u008aìk\u0005D6%?\u0006Ed\u0089D,%\u001f\u0006\u001aç1Àb¡A\u0082Pc L\u0095-\u0099\u000eû\u0083\u008d£(Â\u001bá\u001e\u00005'fFEeT\u0084¢«\u009bÊ\u008féñ\bú/×ã\u000bÃ®¢\u009d\u0081\u0098`³Gà&Ã\u0005Òä\u000bË\u0013ª\u0005\u0089{\u009d\u0007½¢Ü\u0095ÿ\u0096\u001eñ9¡XØ{Å\u009a/µ\u0018Ô\b÷}\u0016a1ZP_põ\u0093æ²\u009eÍöì\u00ad\u000fÒ.ÝI(h!l5L\u0099-¨\u000e¤ï\u008dÈË©ç\u008aök\u000eD+%!\u0006Sç\u001dÀN¡m\u0081\u009cb©C¼<Ç\u001dÂþçßø¸(\u0099\u0017z&[@4S\u0015rºr\u009aÃûóØø9\u0086\u001eÔ\u007f \\°½]\u0092lócÐ\u00131\u0006¯m\u008fÕîçÍ·,ß\u008c/¬\u009eÍ®î¥\u000fÛ(\u0089Içjç\u008b\u001c¤8ÅcæW\u0007I fAwÅ}å\u0086\u0084§§¼FÎaÓ\u0000í#¶Â\rí+\u008c:¯DNTie\bm(\u0080ËÔê§\u0095ÉlvL\u009d-¤\u000e\u0097ïîÈù©Ý\u008aÇk\bD7%\"\u0006\u000eçAÀcã\u0018Ã¼¢\u009f\u0081\u009e` Gü&Æ\u0005Ñä.Ë\bª$\u0089nhpOE.V\u000e¦í¤Ì×³ó\u0092ðqÃN:nÚ\u000fñ,÷Í\u0093ê\u008a\u008b\u00ad¨¹ICfuXExá\u0019Â:ÃÛýü¡\u009d\u0091¾\u009d_tp@\u0011U-3\r\u0096l¡O¢®Å\u0089\u0095èìËñ*\u001b\u0005,d<GI¦U\u0081nàkÀÁ#Ò\u0002¶}Ð\\\u0099¿å\u009eêù\u0018Ø\r;b\u001aZu]Tjq¼Q\r0=\u00136òHÕ\u001a´d\u0097av\u0096Y¤8±\u001bÏúÔQ\u009dq[\u0010j3tÒ\u0004õ\u0015\u0094=·0LolÊ\rý.þÏ\u0099èÉ\u0089¹ª«KCd}\u0005#&\nÇ\u001aà9\u0081\"¡ÛBÌcë\u001c\u008f=ÅÞ»ÿ³\u0098F¹\rZ {Q\u0014\u000f55Ö%ö\u0098\u0097É°ûQãr\u009c\u0013³Ì¼íQ\u008eT¯`H,i\u001d\n;+!ËÏäÁ\u0085û¦á".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2424);
            h = cArr;
            i = 1495042293025492212L;
        }

        /* JADX WARN: Removed duplicated region for block: B:130:0x0dc8  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0eb0  */
        /* JADX WARN: Removed duplicated region for block: B:182:0x12a6  */
        /* JADX WARN: Removed duplicated region for block: B:202:0x1417  */
        /* JADX WARN: Removed duplicated region for block: B:296:0x2a44  */
        /* JADX WARN: Removed duplicated region for block: B:307:0x2b2b A[Catch: all -> 0x0248, TryCatch #8 {all -> 0x0248, blocks: (B:6:0x00fe, B:8:0x010b, B:9:0x014a, B:24:0x02e9, B:26:0x02f7, B:28:0x0345, B:35:0x04bc, B:37:0x04c9, B:38:0x0505, B:70:0x0759, B:72:0x075f, B:74:0x07a5, B:101:0x0a5f, B:103:0x0a6d, B:105:0x0ab7, B:122:0x0d41, B:124:0x0d4e, B:125:0x0d90, B:148:0x0eec, B:150:0x0ef9, B:152:0x0f45, B:161:0x1130, B:163:0x113e, B:164:0x1181, B:208:0x14dd, B:210:0x14ea, B:211:0x152a, B:222:0x16ab, B:224:0x16b8, B:225:0x16f5, B:232:0x17d8, B:234:0x17de, B:235:0x1817, B:238:0x18bc, B:240:0x18ce, B:242:0x1917, B:248:0x19f6, B:250:0x1a03, B:251:0x1a4d, B:254:0x1a5f, B:256:0x1a76, B:258:0x1ab9, B:305:0x2b1e, B:307:0x2b2b, B:308:0x2b6d, B:327:0x3067, B:329:0x3075, B:331:0x30c3, B:368:0x376c, B:370:0x377c, B:372:0x37da, B:403:0x3ab7, B:405:0x3ac4, B:406:0x3b03, B:348:0x32ec, B:350:0x32f9, B:351:0x333b, B:337:0x3191, B:339:0x319f, B:340:0x31e6, B:311:0x2b7b, B:313:0x2b93, B:314:0x2bd8, B:266:0x2807, B:268:0x2814, B:270:0x285c, B:279:0x2885, B:281:0x2895, B:283:0x28de, B:111:0x0b96, B:113:0x0ba4, B:114:0x0beb, B:47:0x061f, B:49:0x062c, B:50:0x0673, B:60:0x06c5, B:62:0x06d2, B:63:0x0718), top: B:433:0x00fe }] */
        /* JADX WARN: Removed duplicated region for block: B:310:0x2b76  */
        /* JADX WARN: Removed duplicated region for block: B:311:0x2b7b A[Catch: all -> 0x0248, TryCatch #8 {all -> 0x0248, blocks: (B:6:0x00fe, B:8:0x010b, B:9:0x014a, B:24:0x02e9, B:26:0x02f7, B:28:0x0345, B:35:0x04bc, B:37:0x04c9, B:38:0x0505, B:70:0x0759, B:72:0x075f, B:74:0x07a5, B:101:0x0a5f, B:103:0x0a6d, B:105:0x0ab7, B:122:0x0d41, B:124:0x0d4e, B:125:0x0d90, B:148:0x0eec, B:150:0x0ef9, B:152:0x0f45, B:161:0x1130, B:163:0x113e, B:164:0x1181, B:208:0x14dd, B:210:0x14ea, B:211:0x152a, B:222:0x16ab, B:224:0x16b8, B:225:0x16f5, B:232:0x17d8, B:234:0x17de, B:235:0x1817, B:238:0x18bc, B:240:0x18ce, B:242:0x1917, B:248:0x19f6, B:250:0x1a03, B:251:0x1a4d, B:254:0x1a5f, B:256:0x1a76, B:258:0x1ab9, B:305:0x2b1e, B:307:0x2b2b, B:308:0x2b6d, B:327:0x3067, B:329:0x3075, B:331:0x30c3, B:368:0x376c, B:370:0x377c, B:372:0x37da, B:403:0x3ab7, B:405:0x3ac4, B:406:0x3b03, B:348:0x32ec, B:350:0x32f9, B:351:0x333b, B:337:0x3191, B:339:0x319f, B:340:0x31e6, B:311:0x2b7b, B:313:0x2b93, B:314:0x2bd8, B:266:0x2807, B:268:0x2814, B:270:0x285c, B:279:0x2885, B:281:0x2895, B:283:0x28de, B:111:0x0b96, B:113:0x0ba4, B:114:0x0beb, B:47:0x061f, B:49:0x062c, B:50:0x0673, B:60:0x06c5, B:62:0x06d2, B:63:0x0718), top: B:433:0x00fe }] */
        /* JADX WARN: Removed duplicated region for block: B:347:0x32eb  */
        /* JADX WARN: Removed duplicated region for block: B:355:0x3419  */
        /* JADX WARN: Removed duplicated region for block: B:359:0x3462  */
        /* JADX WARN: Removed duplicated region for block: B:362:0x372f  */
        /* JADX WARN: Removed duplicated region for block: B:391:0x3a55  */
        /* JADX WARN: Removed duplicated region for block: B:392:0x3a5d  */
        /* JADX WARN: Removed duplicated region for block: B:405:0x3ac4 A[Catch: all -> 0x0248, TryCatch #8 {all -> 0x0248, blocks: (B:6:0x00fe, B:8:0x010b, B:9:0x014a, B:24:0x02e9, B:26:0x02f7, B:28:0x0345, B:35:0x04bc, B:37:0x04c9, B:38:0x0505, B:70:0x0759, B:72:0x075f, B:74:0x07a5, B:101:0x0a5f, B:103:0x0a6d, B:105:0x0ab7, B:122:0x0d41, B:124:0x0d4e, B:125:0x0d90, B:148:0x0eec, B:150:0x0ef9, B:152:0x0f45, B:161:0x1130, B:163:0x113e, B:164:0x1181, B:208:0x14dd, B:210:0x14ea, B:211:0x152a, B:222:0x16ab, B:224:0x16b8, B:225:0x16f5, B:232:0x17d8, B:234:0x17de, B:235:0x1817, B:238:0x18bc, B:240:0x18ce, B:242:0x1917, B:248:0x19f6, B:250:0x1a03, B:251:0x1a4d, B:254:0x1a5f, B:256:0x1a76, B:258:0x1ab9, B:305:0x2b1e, B:307:0x2b2b, B:308:0x2b6d, B:327:0x3067, B:329:0x3075, B:331:0x30c3, B:368:0x376c, B:370:0x377c, B:372:0x37da, B:403:0x3ab7, B:405:0x3ac4, B:406:0x3b03, B:348:0x32ec, B:350:0x32f9, B:351:0x333b, B:337:0x3191, B:339:0x319f, B:340:0x31e6, B:311:0x2b7b, B:313:0x2b93, B:314:0x2bd8, B:266:0x2807, B:268:0x2814, B:270:0x285c, B:279:0x2885, B:281:0x2895, B:283:0x28de, B:111:0x0b96, B:113:0x0ba4, B:114:0x0beb, B:47:0x061f, B:49:0x062c, B:50:0x0673, B:60:0x06c5, B:62:0x06d2, B:63:0x0718), top: B:433:0x00fe }] */
        /* JADX WARN: Removed duplicated region for block: B:431:0x395f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:462:0x38de A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x069c  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0736  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0956  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.Object[] b(android.content.Context r64, int r65, int r66, int r67) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 15499
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mv.d.b(android.content.Context, int, int, int):java.lang.Object[]");
        }

        static String e(String str, int i2, int i3) {
            return (String) e(ou.d(), ou.d(), -461853234, new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i3)}, ou.d(), ou.d(), 461853234);
        }

        private void b() {
            e(ou.d(), ou.d(), 1240308393, new Object[]{this}, ou.d(), ou.d(), -1240308392);
        }

        private void c(String str, int i2, int i3, boolean z) {
            e(ou.d(), ou.d(), -2027364431, new Object[]{this, str, Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z)}, ou.d(), ou.d(), 2027364433);
        }
    }

    mv(d dVar) {
        this.c = dVar.e;
        this.g = c(dVar.c, false);
        this.i = c(dVar.b, false);
        this.a = dVar.a;
        this.b = dVar.e();
        this.h = c(dVar.f, false);
        this.e = dVar.g != null ? c(dVar.g, true) : null;
        this.j = dVar.j != null ? c(dVar.j, false) : null;
        this.f = dVar.toString();
    }

    public final boolean a() {
        return this.c.equals("https");
    }

    public final String e() {
        if (this.g.isEmpty()) {
            return "";
        }
        int length = this.c.length() + 3;
        String str = this.f;
        return this.f.substring(length, nh.b(str, length, str.length(), ":@"));
    }

    public final String b() {
        if (this.i.isEmpty()) {
            return "";
        }
        int iIndexOf = this.f.indexOf(58, this.c.length() + 3);
        return this.f.substring(iIndexOf + 1, this.f.indexOf(64));
    }

    public static int e(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public final String f() {
        int iIndexOf = this.f.indexOf(47, this.c.length() + 3);
        String str = this.f;
        return this.f.substring(iIndexOf, nh.b(str, iIndexOf, str.length(), "?#"));
    }

    static void a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(JsonPointer.SEPARATOR);
            sb.append(list.get(i));
        }
    }

    public final List<String> i() {
        int iIndexOf = this.f.indexOf(47, this.c.length() + 3);
        String str = this.f;
        int iB = nh.b(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iB) {
            int i = iIndexOf + 1;
            int iC = nh.c(this.f, i, iB, JsonPointer.SEPARATOR);
            arrayList.add(this.f.substring(i, iC));
            iIndexOf = iC;
        }
        return arrayList;
    }

    @Nullable
    public final String j() {
        if (this.e == null) {
            return null;
        }
        int iIndexOf = this.f.indexOf(63) + 1;
        String str = this.f;
        return this.f.substring(iIndexOf, nh.c(str, iIndexOf, str.length(), '#'));
    }

    public static void e(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    static List<String> d(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    @Nullable
    public final d b(String str) {
        try {
            return new d().d(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static mv c(String str) {
        return new d().d(null, str).a();
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof mv) && ((mv) obj).f.equals(this.f);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    private static String c(String str, boolean z) {
        return d(str, 0, str.length(), z);
    }

    private static List<String> c(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? c(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static String d(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                pk pkVar = new pk();
                pkVar.e(str, i, i3);
                a(pkVar, str, i3, i2, z);
                return pkVar.k();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.facetec.sdk.pk r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L2d
            int r1 = r7 + 2
            if (r1 >= r8) goto L2d
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = com.facetec.sdk.nh.a(r2)
            char r3 = r6.charAt(r1)
            int r3 = com.facetec.sdk.nh.a(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.g(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.g(r1)
            goto L3c
        L39:
            r5.d(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mv.a(com.facetec.sdk.pk, java.lang.String, int, int, boolean):void");
    }

    private static boolean c(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && nh.a(str.charAt(i + 1)) != -1 && nh.a(str.charAt(i3)) != -1;
    }

    static String e(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) throws Throwable {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i3 = 43;
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || c(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3)))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                pk pkVar = new pk();
                pkVar.e(str, i, iCharCount);
                pk pkVar2 = null;
                while (iCharCount < i2) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == i3 && z3) {
                            pkVar.c(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && z4) || str2.indexOf(iCodePointAt2) != -1 || (iCodePointAt2 == 37 && (!z || (z2 && !c(str, iCharCount, i2)))))) {
                            if (pkVar2 == null) {
                                pkVar2 = new pk();
                            }
                            if (charset == null || charset.equals(nh.a)) {
                                pkVar2.d(iCodePointAt2);
                            } else {
                                int iCharCount2 = Character.charCount(iCodePointAt2) + iCharCount;
                                if (str == null) {
                                    throw new IllegalArgumentException("string == null");
                                }
                                if (iCharCount < 0) {
                                    throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(iCharCount)));
                                }
                                if (iCharCount2 < iCharCount) {
                                    StringBuilder sb = new StringBuilder("endIndex < beginIndex: ");
                                    sb.append(iCharCount2);
                                    sb.append(" < ");
                                    sb.append(iCharCount);
                                    throw new IllegalArgumentException(sb.toString());
                                }
                                if (iCharCount2 > str.length()) {
                                    StringBuilder sb2 = new StringBuilder("endIndex > string.length: ");
                                    sb2.append(iCharCount2);
                                    sb2.append(" > ");
                                    sb2.append(str.length());
                                    throw new IllegalArgumentException(sb2.toString());
                                }
                                if (charset == null) {
                                    throw new IllegalArgumentException("charset == null");
                                }
                                if (charset.equals(qd.e)) {
                                    pkVar2.e(str, iCharCount, iCharCount2);
                                } else {
                                    byte[] bytes = str.substring(iCharCount, iCharCount2).getBytes(charset);
                                    pkVar2.e(bytes, 0, bytes.length);
                                }
                            }
                            while (!pkVar2.b()) {
                                byte bJ = pkVar2.j();
                                pkVar.g(37);
                                char[] cArr = d;
                                pkVar.g((int) cArr[((bJ & 255) >> 4) & 15]);
                                pkVar.g((int) cArr[bJ & Ascii.SI]);
                            }
                        } else {
                            pkVar.d(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i3 = 43;
                }
                return pkVar.k();
            }
        }
        return str.substring(i, i2);
    }

    static String b(String str, String str2, Charset charset) {
        return e(str, 0, str.length(), str2, false, false, true, true, charset);
    }

    static String d(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return e(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }

    public final URI d() throws Throwable {
        d dVar = new d();
        dVar.e = this.c;
        dVar.c = e();
        dVar.b = b();
        dVar.a = this.a;
        dVar.d = this.b != e(this.c) ? this.b : -1;
        dVar.f.clear();
        dVar.f.addAll(i());
        dVar.d(j());
        dVar.j = this.j == null ? null : this.f.substring(this.f.indexOf(35) + 1);
        int size = dVar.f.size();
        for (int i = 0; i < size; i++) {
            dVar.f.set(i, d(dVar.f.get(i), WeJson.EMPTY_ARR, true, true, false, true));
        }
        if (dVar.g != null) {
            int size2 = dVar.g.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str = dVar.g.get(i2);
                if (str != null) {
                    dVar.g.set(i2, d(str, "\\^`{|}", true, true, true, true));
                }
            }
        }
        if (dVar.j != null) {
            dVar.j = d(dVar.j, " \"#<>\\^`{|}", true, true, false, false);
        }
        String string = dVar.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }
}
