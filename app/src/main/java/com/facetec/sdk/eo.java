package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: classes4.dex */
public final class eo {
    public static final String b = null;
    private fa A;
    private fa B;
    private List<fb> C;
    private ThreadLocal<Map<gw<?>, d<?>>> e;
    private fl f;
    private fm g;
    private ConcurrentMap<gw<?>, fd<?>> h;
    private gb i;
    private List<fb> j;
    private boolean k;
    private ek l;
    private Map<Type, em<?>> m;
    private boolean n;

    /* JADX INFO: renamed from: o */
    private boolean f185o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private ey u;
    private int v;
    private String w;

    /* JADX INFO: renamed from: x */
    private List<fb> f186x;
    private int y;
    private List<ez> z;
    private static ek a = eg.IDENTITY;
    public static final fa d = fc.DOUBLE;
    public static final fa c = fc.LAZILY_PARSED_NUMBER;

    /* JADX INFO: renamed from: com.facetec.sdk.eo$2 */
    public class AnonymousClass2 extends fd<Number> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static long c;
        private static int d;

        /* JADX WARN: Removed duplicated region for block: B:20:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x0028). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(byte r6, byte r7, short r8) {
            /*
                byte[] r0 = com.facetec.sdk.eo.AnonymousClass2.$$c
                int r6 = r6 * 4
                int r6 = r6 + 4
                int r7 = r7 * 3
                int r1 = r7 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L13
                r8 = r6
                r4 = r7
                r3 = r2
                goto L28
            L13:
                int r8 = r8 + 119
                r3 = r2
                r5 = r8
                r8 = r6
                r6 = r5
            L19:
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r7) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                int r3 = r3 + 1
                r4 = r0[r8]
            L28:
                int r6 = r6 + r4
                int r8 = r8 + 1
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.eo.AnonymousClass2.$$e(byte, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            b = 1;
            c = -4086139492799279122L;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void g(int r7, int r8, short r9, java.lang.Object[] r10) {
            /*
                byte[] r0 = com.facetec.sdk.eo.AnonymousClass2.$$a
                int r9 = r9 * 2
                int r9 = 4 - r9
                int r8 = r8 * 3
                int r8 = r8 + 1
                int r7 = r7 + 97
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r9
                r5 = r2
                r9 = r8
                goto L2b
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r8) goto L25
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L25:
                r3 = r0[r9]
                r6 = r9
                r9 = r7
                r7 = r3
                r3 = r6
            L2b:
                int r7 = r7 + r9
                int r9 = r3 + 1
                r3 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.eo.AnonymousClass2.g(int, int, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{52, Base64.padSymbol, -78, -87};
            $$b = 153;
        }

        static void init$1() {
            $$c = new byte[]{79, 86, -115, -16};
            $$d = 186;
        }

        private static void f(String str, int i, Object[] objArr) throws Throwable {
            $11 = ($10 + 23) % 128;
            char[] charArray = str != null ? str.toCharArray() : str;
            hv hvVar = new hv();
            hvVar.d = i;
            int length = charArray.length;
            long[] jArr = new long[length];
            hvVar.c = 0;
            while (hvVar.c < charArray.length) {
                $11 = ($10 + 99) % 128;
                int i2 = hvVar.c;
                try {
                    Object[] objArr2 = {Integer.valueOf(charArray[hvVar.c]), hvVar, hvVar};
                    Object objD = al.d(-1009843105);
                    if (objD == null) {
                        byte b2 = (byte) 0;
                        objD = al.c((char) (Color.alpha(0) + 33463), TextUtils.indexOf((CharSequence) "", '0') + 480, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 24, 1679851175, false, $$e(b2, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i2] = ((Long) ((Method) objD).invoke(null, objArr2)).longValue() ^ (c ^ 2966223176042272838L);
                    Object[] objArr3 = {hvVar, hvVar};
                    Object objD2 = al.d(95517984);
                    if (objD2 == null) {
                        byte b3 = (byte) 0;
                        objD2 = al.c((char) TextUtils.getOffsetBefore("", 0), 590 - TextUtils.lastIndexOf("", '0', 0), TextUtils.lastIndexOf("", '0', 0) + 25, -1570895912, false, $$e(b3, b3, b3), new Class[]{Object.class, Object.class});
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
            char[] cArr = new char[length];
            hvVar.c = 0;
            $11 = ($10 + 111) % 128;
            while (hvVar.c < charArray.length) {
                cArr[hvVar.c] = (char) jArr[hvVar.c];
                Object[] objArr4 = {hvVar, hvVar};
                Object objD3 = al.d(95517984);
                if (objD3 == null) {
                    byte b4 = (byte) 0;
                    objD3 = al.c((char) (ViewConfiguration.getFadingEdgeLength() >> 16), (Process.myTid() >> 22) + 591, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 24, -1570895912, false, $$e(b4, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr);
        }

        AnonymousClass2() {
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ void a(gu guVar, Number number) throws IOException {
            int i = d;
            int i2 = i + 85;
            b = i2 % 128;
            Number number2 = number;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (number2 == null) {
                b = (i + 71) % 128;
                guVar.g();
            } else {
                double dDoubleValue = number2.doubleValue();
                eo.a(dDoubleValue);
                guVar.d(dDoubleValue);
            }
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ Number b(gt gtVar) throws IOException {
            b = (d + 53) % 128;
            if (gtVar.f() == gs.NULL) {
                b = (d + 95) % 128;
                gtVar.k();
                return null;
            }
            return Double.valueOf(gtVar.m());
        }

        /* JADX WARN: Code restructure failed: missing block: B:179:0x07b2, code lost:
        
            if (r0 == false) goto L190;
         */
        /* JADX WARN: Removed duplicated region for block: B:143:0x04a9  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x05c8 A[Catch: all -> 0x06d2, TryCatch #2 {all -> 0x06d2, blocks: (B:157:0x05bb, B:159:0x05c8, B:160:0x060a), top: B:209:0x05bb, outer: #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:165:0x06c4  */
        /* JADX WARN: Removed duplicated region for block: B:175:0x0702 A[Catch: all -> 0x08a1, TryCatch #0 {all -> 0x08a1, blocks: (B:173:0x06f5, B:175:0x0702, B:176:0x0740), top: B:205:0x06f5, outer: #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:182:0x089b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:183:0x089c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.Object[] a(android.content.Context r33, int r34, int r35, int r36) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 2355
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.eo.AnonymousClass2.a(android.content.Context, int, int, int):java.lang.Object[]");
        }
    }

    public eo() {
        this(fm.c, a, Collections.emptyMap(), false, false, false, true, false, false, false, true, ey.DEFAULT, b, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), d, c, Collections.emptyList());
    }

    eo(fm fmVar, ek ekVar, Map<Type, em<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, ey eyVar, String str, int i, int i2, List<fb> list, List<fb> list2, List<fb> list3, fa faVar, fa faVar2, List<ez> list4) {
        fd anonymousClass1;
        fd anonymousClass2;
        fd anonymousClass5;
        ArrayList arrayList = new ArrayList(list3);
        arrayList.add(new hg());
        this.e = new ThreadLocal<>();
        this.h = new ConcurrentHashMap();
        this.g = fmVar;
        this.l = ekVar;
        this.m = map;
        this.f = new fl(map, z8, list4);
        this.f185o = z;
        this.k = z2;
        this.n = z3;
        this.s = z4;
        this.r = z5;
        this.q = z6;
        this.t = z7;
        this.p = z8;
        this.u = eyVar;
        this.w = str;
        this.v = i;
        this.y = i2;
        this.f186x = list;
        this.C = list2;
        this.A = faVar;
        this.B = faVar2;
        this.z = list4;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(gj.B);
        arrayList2.add(gd.d(faVar));
        arrayList2.add(fmVar);
        arrayList2.addAll(arrayList);
        arrayList2.add(gj.t);
        arrayList2.add(gj.g);
        arrayList2.add(gj.a);
        arrayList2.add(gj.c);
        arrayList2.add(gj.f);
        if (eyVar == ey.DEFAULT) {
            anonymousClass1 = gj.l;
        } else {
            anonymousClass1 = new fd<Number>() { // from class: com.facetec.sdk.eo.1
                AnonymousClass1() {
                }

                @Override // com.facetec.sdk.fd
                public final /* synthetic */ void a(gu guVar, Number number) throws IOException {
                    Number number2 = number;
                    if (number2 == null) {
                        guVar.g();
                    } else {
                        guVar.d(number2.toString());
                    }
                }

                @Override // com.facetec.sdk.fd
                public final /* synthetic */ Number b(gt gtVar) throws IOException {
                    if (gtVar.f() == gs.NULL) {
                        gtVar.k();
                        return null;
                    }
                    return Long.valueOf(gtVar.l());
                }
            };
        }
        arrayList2.add(gj.a(Long.TYPE, Long.class, anonymousClass1));
        Class cls = Double.TYPE;
        if (z7) {
            anonymousClass2 = gj.f187o;
        } else {
            anonymousClass2 = new fd<Number>() { // from class: com.facetec.sdk.eo.2
                private static final byte[] $$a = null;
                private static final int $$b = 0;
                private static final byte[] $$c = null;
                private static final int $$d = 0;
                private static int $10;
                private static int $11;
                private static int b;
                private static long c;
                private static int d;

                private static String $$e(byte v, byte v2, short v3) {
                    /*
                        byte[] r0 = com.facetec.sdk.eo.AnonymousClass2.$$c
                        int r6 = r6 * 4
                        int r6 = r6 + 4
                        int r7 = r7 * 3
                        int r1 = r7 + 1
                        byte[] r1 = new byte[r1]
                        r2 = 0
                        if (r0 != 0) goto L13
                        r8 = r6
                        r4 = r7
                        r3 = r2
                        goto L28
                    L13:
                        int r8 = r8 + 119
                        r3 = r2
                        r5 = r8
                        r8 = r6
                        r6 = r5
                    L19:
                        byte r4 = (byte) r6
                        r1[r3] = r4
                        if (r3 != r7) goto L24
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r1, r2)
                        return r6
                    L24:
                        int r3 = r3 + 1
                        r4 = r0[r8]
                    L28:
                        int r6 = r6 + r4
                        int r8 = r8 + 1
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.eo.AnonymousClass2.$$e(byte, byte, short):java.lang.String");
                }

                static {
                    init$1();
                    $10 = 0;
                    $11 = 1;
                    init$0();
                    d = 0;
                    b = 1;
                    c = -4086139492799279122L;
                }

                private static void g(int v, int v2, short v3, Object[] v4) {
                    /*
                        byte[] r0 = com.facetec.sdk.eo.AnonymousClass2.$$a
                        int r9 = r9 * 2
                        int r9 = 4 - r9
                        int r8 = r8 * 3
                        int r8 = r8 + 1
                        int r7 = r7 + 97
                        byte[] r1 = new byte[r8]
                        r2 = 0
                        if (r0 != 0) goto L15
                        r3 = r9
                        r5 = r2
                        r9 = r8
                        goto L2b
                    L15:
                        r3 = r2
                    L16:
                        byte r4 = (byte) r7
                        int r5 = r3 + 1
                        r1[r3] = r4
                        if (r5 != r8) goto L25
                        java.lang.String r7 = new java.lang.String
                        r7.<init>(r1, r2)
                        r10[r2] = r7
                        return
                    L25:
                        r3 = r0[r9]
                        r6 = r9
                        r9 = r7
                        r7 = r3
                        r3 = r6
                    L2b:
                        int r7 = r7 + r9
                        int r9 = r3 + 1
                        r3 = r5
                        goto L16
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.eo.AnonymousClass2.g(int, int, short, java.lang.Object[]):void");
                }

                static void init$0() {
                    $$a = new byte[]{52, Base64.padSymbol, -78, -87};
                    $$b = 153;
                }

                static void init$1() {
                    $$c = new byte[]{79, 86, -115, -16};
                    $$d = 186;
                }

                private static void f(String str2, int i3, Object[] objArr) throws Throwable {
                    $11 = ($10 + 23) % 128;
                    char[] charArray = str2 != null ? str2.toCharArray() : str2;
                    hv hvVar = new hv();
                    hvVar.d = i3;
                    int length = charArray.length;
                    long[] jArr = new long[length];
                    hvVar.c = 0;
                    while (hvVar.c < charArray.length) {
                        $11 = ($10 + 99) % 128;
                        int i22 = hvVar.c;
                        try {
                            Object[] objArr2 = {Integer.valueOf(charArray[hvVar.c]), hvVar, hvVar};
                            Object objD = al.d(-1009843105);
                            if (objD == null) {
                                byte b2 = (byte) 0;
                                objD = al.c((char) (Color.alpha(0) + 33463), TextUtils.indexOf((CharSequence) "", '0') + 480, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 24, 1679851175, false, $$e(b2, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                            }
                            jArr[i22] = ((Long) ((Method) objD).invoke(null, objArr2)).longValue() ^ (c ^ 2966223176042272838L);
                            Object[] objArr3 = {hvVar, hvVar};
                            Object objD2 = al.d(95517984);
                            if (objD2 == null) {
                                byte b3 = (byte) 0;
                                objD2 = al.c((char) TextUtils.getOffsetBefore("", 0), 590 - TextUtils.lastIndexOf("", '0', 0), TextUtils.lastIndexOf("", '0', 0) + 25, -1570895912, false, $$e(b3, b3, b3), new Class[]{Object.class, Object.class});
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
                    char[] cArr = new char[length];
                    hvVar.c = 0;
                    $11 = ($10 + 111) % 128;
                    while (hvVar.c < charArray.length) {
                        cArr[hvVar.c] = (char) jArr[hvVar.c];
                        Object[] objArr4 = {hvVar, hvVar};
                        Object objD3 = al.d(95517984);
                        if (objD3 == null) {
                            byte b4 = (byte) 0;
                            objD3 = al.c((char) (ViewConfiguration.getFadingEdgeLength() >> 16), (Process.myTid() >> 22) + 591, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 24, -1570895912, false, $$e(b4, b4, b4), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objD3).invoke(null, objArr4);
                    }
                    objArr[0] = new String(cArr);
                }

                AnonymousClass2() {
                }

                @Override // com.facetec.sdk.fd
                public final /* synthetic */ void a(gu guVar, Number number) throws IOException {
                    int i3 = d;
                    int i22 = i3 + 85;
                    b = i22 % 128;
                    Number number2 = number;
                    if (i22 % 2 == 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    if (number2 == null) {
                        b = (i3 + 71) % 128;
                        guVar.g();
                    } else {
                        double dDoubleValue = number2.doubleValue();
                        eo.a(dDoubleValue);
                        guVar.d(dDoubleValue);
                    }
                }

                @Override // com.facetec.sdk.fd
                public final /* synthetic */ Number b(gt gtVar) throws IOException {
                    b = (d + 53) % 128;
                    if (gtVar.f() == gs.NULL) {
                        b = (d + 95) % 128;
                        gtVar.k();
                        return null;
                    }
                    return Double.valueOf(gtVar.m());
                }

                /* JADX WARN: Code restructure failed: missing block: B:179:0x07b2, code lost:
                
                    if (r0 == false) goto L190;
                 */
                /* JADX WARN: Removed duplicated region for block: B:143:0x04a9  */
                /* JADX WARN: Removed duplicated region for block: B:159:0x05c8 A[Catch: all -> 0x06d2, TryCatch #2 {all -> 0x06d2, blocks: (B:157:0x05bb, B:159:0x05c8, B:160:0x060a), top: B:209:0x05bb, outer: #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:165:0x06c4  */
                /* JADX WARN: Removed duplicated region for block: B:175:0x0702 A[Catch: all -> 0x08a1, TryCatch #0 {all -> 0x08a1, blocks: (B:173:0x06f5, B:175:0x0702, B:176:0x0740), top: B:205:0x06f5, outer: #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:182:0x089b A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:183:0x089c  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public static java.lang.Object[] a(android.content.Context r33, int r34, int r35, int r36) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 2355
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.eo.AnonymousClass2.a(android.content.Context, int, int, int):java.lang.Object[]");
                }
            };
        }
        arrayList2.add(gj.a(cls, Double.class, anonymousClass2));
        Class cls2 = Float.TYPE;
        if (z7) {
            anonymousClass5 = gj.n;
        } else {
            anonymousClass5 = new fd<Number>() { // from class: com.facetec.sdk.eo.5
                AnonymousClass5() {
                }

                @Override // com.facetec.sdk.fd
                public final /* synthetic */ void a(gu guVar, Number number) throws IOException {
                    Number numberValueOf = number;
                    if (numberValueOf == null) {
                        guVar.g();
                        return;
                    }
                    float fFloatValue = numberValueOf.floatValue();
                    eo.a(fFloatValue);
                    if (!(numberValueOf instanceof Float)) {
                        numberValueOf = Float.valueOf(fFloatValue);
                    }
                    guVar.e(numberValueOf);
                }

                @Override // com.facetec.sdk.fd
                public final /* synthetic */ Number b(gt gtVar) throws IOException {
                    if (gtVar.f() == gs.NULL) {
                        gtVar.k();
                        return null;
                    }
                    return Float.valueOf((float) gtVar.m());
                }
            };
        }
        arrayList2.add(gj.a(cls2, Float.class, anonymousClass5));
        arrayList2.add(gg.e(faVar2));
        arrayList2.add(gj.j);
        arrayList2.add(gj.i);
        arrayList2.add(gj.d(AtomicLong.class, new fd<AtomicLong>() { // from class: com.facetec.sdk.eo.4
            AnonymousClass4() {
            }

            @Override // com.facetec.sdk.fd
            public final /* synthetic */ void a(gu guVar, AtomicLong atomicLong) throws IOException {
                fdVar.a(guVar, Long.valueOf(atomicLong.get()));
            }

            @Override // com.facetec.sdk.fd
            public final /* synthetic */ AtomicLong b(gt gtVar) throws IOException {
                return new AtomicLong(((Number) fdVar.b(gtVar)).longValue());
            }
        }.e()));
        arrayList2.add(gj.d(AtomicLongArray.class, new fd<AtomicLongArray>() { // from class: com.facetec.sdk.eo.3
            AnonymousClass3() {
            }

            @Override // com.facetec.sdk.fd
            public final /* synthetic */ void a(gu guVar, AtomicLongArray atomicLongArray) throws IOException {
                AtomicLongArray atomicLongArray2 = atomicLongArray;
                guVar.a();
                int length = atomicLongArray2.length();
                for (int i3 = 0; i3 < length; i3++) {
                    fdVar.a(guVar, Long.valueOf(atomicLongArray2.get(i3)));
                }
                guVar.b();
            }

            @Override // com.facetec.sdk.fd
            public final /* synthetic */ AtomicLongArray b(gt gtVar) throws IOException {
                ArrayList arrayList3 = new ArrayList();
                gtVar.a();
                while (gtVar.d()) {
                    arrayList3.add(Long.valueOf(((Number) fdVar.b(gtVar)).longValue()));
                }
                gtVar.e();
                int size = arrayList3.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i3 = 0; i3 < size; i3++) {
                    atomicLongArray.set(i3, ((Long) arrayList3.get(i3)).longValue());
                }
                return atomicLongArray;
            }
        }.e()));
        arrayList2.add(gj.h);
        arrayList2.add(gj.k);
        arrayList2.add(gj.p);
        arrayList2.add(gj.q);
        arrayList2.add(gj.d(BigDecimal.class, gj.m));
        arrayList2.add(gj.d(BigInteger.class, gj.s));
        arrayList2.add(gj.d(fo.class, gj.r));
        arrayList2.add(gj.u);
        arrayList2.add(gj.f188x);
        arrayList2.add(gj.v);
        arrayList2.add(gj.w);
        arrayList2.add(gj.D);
        arrayList2.add(gj.y);
        arrayList2.add(gj.b);
        arrayList2.add(gc.c);
        arrayList2.add(gj.A);
        if (gn.a) {
            arrayList2.add(gn.c);
            arrayList2.add(gn.e);
            arrayList2.add(gn.f);
        }
        arrayList2.add(fx.d);
        arrayList2.add(gj.d);
        arrayList2.add(new fy(this.f));
        arrayList2.add(new gh(this.f, z2));
        gb gbVar = new gb(this.f);
        this.i = gbVar;
        arrayList2.add(gbVar);
        arrayList2.add(gj.C);
        arrayList2.add(new ge(this.f, ekVar, fmVar, this.i, list4));
        this.j = Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.eo$5 */
    final class AnonymousClass5 extends fd<Number> {
        AnonymousClass5() {
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ void a(gu guVar, Number number) throws IOException {
            Number numberValueOf = number;
            if (numberValueOf == null) {
                guVar.g();
                return;
            }
            float fFloatValue = numberValueOf.floatValue();
            eo.a(fFloatValue);
            if (!(numberValueOf instanceof Float)) {
                numberValueOf = Float.valueOf(fFloatValue);
            }
            guVar.e(numberValueOf);
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ Number b(gt gtVar) throws IOException {
            if (gtVar.f() == gs.NULL) {
                gtVar.k();
                return null;
            }
            return Float.valueOf((float) gtVar.m());
        }
    }

    static void a(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(d2);
            sb.append(" is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.eo$1 */
    final class AnonymousClass1 extends fd<Number> {
        AnonymousClass1() {
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ void a(gu guVar, Number number) throws IOException {
            Number number2 = number;
            if (number2 == null) {
                guVar.g();
            } else {
                guVar.d(number2.toString());
            }
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ Number b(gt gtVar) throws IOException {
            if (gtVar.f() == gs.NULL) {
                gtVar.k();
                return null;
            }
            return Long.valueOf(gtVar.l());
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.eo$4 */
    final class AnonymousClass4 extends fd<AtomicLong> {
        AnonymousClass4() {
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ void a(gu guVar, AtomicLong atomicLong) throws IOException {
            fdVar.a(guVar, Long.valueOf(atomicLong.get()));
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ AtomicLong b(gt gtVar) throws IOException {
            return new AtomicLong(((Number) fdVar.b(gtVar)).longValue());
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.eo$3 */
    final class AnonymousClass3 extends fd<AtomicLongArray> {
        AnonymousClass3() {
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ void a(gu guVar, AtomicLongArray atomicLongArray) throws IOException {
            AtomicLongArray atomicLongArray2 = atomicLongArray;
            guVar.a();
            int length = atomicLongArray2.length();
            for (int i3 = 0; i3 < length; i3++) {
                fdVar.a(guVar, Long.valueOf(atomicLongArray2.get(i3)));
            }
            guVar.b();
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ AtomicLongArray b(gt gtVar) throws IOException {
            ArrayList arrayList3 = new ArrayList();
            gtVar.a();
            while (gtVar.d()) {
                arrayList3.add(Long.valueOf(((Number) fdVar.b(gtVar)).longValue()));
            }
            gtVar.e();
            int size = arrayList3.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i3 = 0; i3 < size; i3++) {
                atomicLongArray.set(i3, ((Long) arrayList3.get(i3)).longValue());
            }
            return atomicLongArray;
        }
    }

    public final <T> fd<T> a(gw<T> gwVar) {
        boolean z;
        Objects.requireNonNull(gwVar, "type must not be null");
        fd<T> fdVar = (fd) this.h.get(gwVar);
        if (fdVar != null) {
            return fdVar;
        }
        Map<gw<?>, d<?>> map = this.e.get();
        if (map == null) {
            map = new HashMap<>();
            this.e.set(map);
            z = true;
        } else {
            z = false;
        }
        d<?> dVar = map.get(gwVar);
        if (dVar != null) {
            return dVar;
        }
        try {
            d<?> dVar2 = new d<>();
            map.put(gwVar, dVar2);
            Iterator<fb> it = this.j.iterator();
            while (it.hasNext()) {
                fd<T> fdVarD = it.next().d(this, gwVar);
                if (fdVarD != null) {
                    fd<T> fdVar2 = (fd) this.h.putIfAbsent(gwVar, fdVarD);
                    if (fdVar2 != null) {
                        fdVarD = fdVar2;
                    }
                    if (dVar2.c != null) {
                        throw new AssertionError();
                    }
                    dVar2.c = fdVarD;
                    return fdVarD;
                }
            }
            throw new IllegalArgumentException("GSON (2.10) cannot handle ".concat(String.valueOf(gwVar)));
        } finally {
            map.remove(gwVar);
            if (z) {
                this.e.remove();
            }
        }
    }

    public final <T> fd<T> e(fb fbVar, gw<T> gwVar) {
        if (!this.j.contains(fbVar)) {
            fbVar = this.i;
        }
        boolean z = false;
        for (fb fbVar2 : this.j) {
            if (z) {
                fd<T> fdVarD = fbVar2.d(this, gwVar);
                if (fdVarD != null) {
                    return fdVarD;
                }
            } else if (fbVar2 == fbVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize ".concat(String.valueOf(gwVar)));
    }

    public final <T> fd<T> e(Class<T> cls) {
        return a((gw) gw.c(cls));
    }

    public final es a(Object obj) {
        if (obj == null) {
            return eq.b;
        }
        return b(obj, obj.getClass());
    }

    private es b(Object obj, Type type) {
        gf gfVar = new gf();
        c(obj, type, gfVar);
        return gfVar.c();
    }

    public final String c(Object obj) {
        if (obj == null) {
            return b(eq.b);
        }
        return a(obj, obj.getClass());
    }

    private String a(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    private void a(Object obj, Type type, Appendable appendable) throws et {
        try {
            c(obj, type, c(fv.c(appendable)));
        } catch (IOException e) {
            throw new et(e);
        }
    }

    private void c(Object obj, Type type, gu guVar) throws et {
        fd fdVarA = a((gw) gw.d(type));
        boolean zF = guVar.f();
        guVar.e(true);
        boolean zH = guVar.h();
        guVar.c(this.s);
        boolean zJ = guVar.j();
        guVar.d(this.f185o);
        try {
            try {
                fdVarA.a(guVar, obj);
            } catch (IOException e) {
                throw new et(e);
            } catch (AssertionError e2) {
                StringBuilder sb = new StringBuilder("AssertionError (GSON 2.10): ");
                sb.append(e2.getMessage());
                AssertionError assertionError = new AssertionError(sb.toString());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } finally {
            guVar.e(zF);
            guVar.c(zH);
            guVar.d(zJ);
        }
    }

    public final String b(es esVar) {
        StringWriter stringWriter = new StringWriter();
        a(esVar, stringWriter);
        return stringWriter.toString();
    }

    private void a(es esVar, Appendable appendable) throws et {
        try {
            c(esVar, c(fv.c(appendable)));
        } catch (IOException e) {
            throw new et(e);
        }
    }

    private gu c(Writer writer) throws IOException {
        if (this.n) {
            writer.write(")]}'\n");
        }
        gu guVar = new gu(writer);
        if (this.r) {
            guVar.e("  ");
        }
        guVar.c(this.s);
        guVar.e(this.q);
        guVar.d(this.f185o);
        return guVar;
    }

    private gt a(Reader reader) {
        gt gtVar = new gt(reader);
        gtVar.e(this.q);
        return gtVar;
    }

    private void c(es esVar, gu guVar) throws et {
        boolean zF = guVar.f();
        guVar.e(true);
        boolean zH = guVar.h();
        guVar.c(this.s);
        boolean zJ = guVar.j();
        guVar.d(this.f185o);
        try {
            try {
                fv.c(esVar, guVar);
            } catch (IOException e) {
                throw new et(e);
            } catch (AssertionError e2) {
                StringBuilder sb = new StringBuilder("AssertionError (GSON 2.10): ");
                sb.append(e2.getMessage());
                AssertionError assertionError = new AssertionError(sb.toString());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } finally {
            guVar.e(zF);
            guVar.c(zH);
            guVar.d(zJ);
        }
    }

    public final <T> T e(String str, Class<T> cls) throws ev {
        return (T) fw.b(cls).cast(e(str, gw.c(cls)));
    }

    private <T> T e(String str, gw<T> gwVar) throws ev {
        if (str == null) {
            return null;
        }
        return (T) a(new StringReader(str), gwVar);
    }

    private <T> T a(Reader reader, gw<T> gwVar) throws et, ev {
        gt gtVarA = a(reader);
        T t = (T) c(gtVarA, gwVar);
        d(t, gtVarA);
        return t;
    }

    private static void d(Object obj, gt gtVar) {
        if (obj != null) {
            try {
                if (gtVar.f() == gs.END_DOCUMENT) {
                } else {
                    throw new ev("JSON document was not fully consumed.");
                }
            } catch (gv e) {
                throw new ev(e);
            } catch (IOException e2) {
                throw new et(e2);
            }
        }
    }

    private <T> T c(gt gtVar, gw<T> gwVar) throws et, ev {
        boolean zQ = gtVar.q();
        boolean z = true;
        gtVar.e(true);
        try {
            try {
                try {
                    gtVar.f();
                    z = false;
                    return a((gw) gwVar).b(gtVar);
                } catch (IOException e) {
                    throw new ev(e);
                } catch (IllegalStateException e2) {
                    throw new ev(e2);
                }
            } catch (EOFException e3) {
                if (!z) {
                    throw new ev(e3);
                }
                gtVar.e(zQ);
                return null;
            } catch (AssertionError e4) {
                StringBuilder sb = new StringBuilder("AssertionError (GSON 2.10): ");
                sb.append(e4.getMessage());
                AssertionError assertionError = new AssertionError(sb.toString());
                assertionError.initCause(e4);
                throw assertionError;
            }
        } finally {
            gtVar.e(zQ);
        }
    }

    static final class d<T> extends gi<T> {
        fd<T> c;

        d() {
        }

        private fd<T> c() {
            fd<T> fdVar = this.c;
            if (fdVar != null) {
                return fdVar;
            }
            throw new IllegalStateException("Delegate has not been set yet");
        }

        @Override // com.facetec.sdk.gi
        public final fd<T> b() {
            return c();
        }

        @Override // com.facetec.sdk.fd
        public final T b(gt gtVar) throws IOException {
            return c().b(gtVar);
        }

        @Override // com.facetec.sdk.fd
        public final void a(gu guVar, T t) throws IOException {
            c().a(guVar, t);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{serializeNulls:");
        sb.append(this.f185o);
        sb.append(",factories:");
        sb.append(this.j);
        sb.append(",instanceCreators:");
        sb.append(this.f);
        sb.append("}");
        return sb.toString();
    }
}
