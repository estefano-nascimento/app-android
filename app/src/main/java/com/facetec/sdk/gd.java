package com.facetec.sdk;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class gd extends fd<Object> {
    private static final fb e = a((fa) fc.DOUBLE);
    private final eo a;
    private final fa c;

    /* synthetic */ gd(eo eoVar, fa faVar, byte b) {
        this(eoVar, faVar);
    }

    private gd(eo eoVar, fa faVar) {
        this.a = eoVar;
        this.c = faVar;
    }

    private static fb a(final fa faVar) {
        return new fb() { // from class: com.facetec.sdk.gd.3
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10;
            private static int $11;
            private static int[] a;
            private static int b;
            private static int e;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$e(byte r5, int r6, byte r7) {
                /*
                    byte[] r0 = com.facetec.sdk.gd.AnonymousClass3.$$c
                    int r5 = r5 * 3
                    int r5 = 73 - r5
                    int r7 = r7 * 4
                    int r6 = r6 * 2
                    int r6 = 4 - r6
                    int r1 = 1 - r7
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    int r7 = 0 - r7
                    if (r0 != 0) goto L19
                    r4 = r6
                    r5 = r7
                    r3 = r2
                    goto L29
                L19:
                    r3 = r2
                L1a:
                    byte r4 = (byte) r5
                    r1[r3] = r4
                    if (r3 != r7) goto L25
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r1, r2)
                    return r5
                L25:
                    int r3 = r3 + 1
                    r4 = r0[r6]
                L29:
                    int r6 = r6 + 1
                    int r5 = r5 + r4
                    goto L1a
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass3.$$e(byte, int, byte):java.lang.String");
            }

            static {
                init$1();
                $10 = 0;
                $11 = 1;
                init$0();
                b = 0;
                e = 1;
                a = new int[]{834378201, 1078345137, -64593554, 1308267944, 1277641588, -620565140, 1219853696, 1593672614, 416981121, 1477765251, 911282799, 1275671186, -1959694257, -1244798429, -1605159341, -887080565, 676376386, 729238586};
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002c). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void g(int r6, byte r7, short r8, java.lang.Object[] r9) {
                /*
                    int r6 = r6 * 3
                    int r6 = r6 + 4
                    byte[] r0 = com.facetec.sdk.gd.AnonymousClass3.$$a
                    int r8 = r8 * 2
                    int r1 = 1 - r8
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    int r8 = 0 - r8
                    if (r0 != 0) goto L15
                    r7 = r6
                    r4 = r8
                    r3 = r2
                    goto L2c
                L15:
                    int r7 = 101 - r7
                    r3 = r2
                    r5 = r7
                    r7 = r6
                    r6 = r5
                L1b:
                    byte r4 = (byte) r6
                    r1[r3] = r4
                    if (r3 != r8) goto L28
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    r9[r2] = r6
                    return
                L28:
                    r4 = r0[r7]
                    int r3 = r3 + 1
                L2c:
                    int r6 = r6 + r4
                    int r7 = r7 + 1
                    goto L1b
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass3.g(int, byte, short, java.lang.Object[]):void");
            }

            static void init$0() {
                $$a = new byte[]{66, 105, 75, -104};
                $$b = 100;
            }

            static void init$1() {
                $$c = new byte[]{120, Ascii.ETB, -59, 3};
                $$d = 173;
            }

            @Override // com.facetec.sdk.fb
            public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
                int i = e + 109;
                b = i % 128;
                Object obj = null;
                if (i % 2 != 0) {
                    gwVar.a();
                    throw null;
                }
                if (gwVar.a() != Object.class) {
                    return null;
                }
                gd gdVar = new gd(eoVar, faVar, (byte) 0);
                int i2 = b + 83;
                e = i2 % 128;
                if (i2 % 2 != 0) {
                    return gdVar;
                }
                obj.hashCode();
                throw null;
            }

            private static void f(int[] iArr, int i, Object[] objArr) throws Throwable {
                hl hlVar = new hl();
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length * 2];
                int[] iArr2 = a;
                int i2 = -915298838;
                if (iArr2 != null) {
                    int length = iArr2.length;
                    int[] iArr3 = new int[length];
                    int i3 = 0;
                    while (i3 < length) {
                        $10 = ($11 + 11) % 128;
                        try {
                            Object[] objArr2 = {Integer.valueOf(iArr2[i3])};
                            Object objD = al.d(-915298838);
                            if (objD == null) {
                                objD = al.c((char) (28976 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 1694 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 24 - View.resolveSizeAndState(0, 0, 0), 1855905554, false, "H", new Class[]{Integer.TYPE});
                            }
                            iArr3[i3] = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                            i3++;
                            $10 = ($11 + 15) % 128;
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
                int[] iArr5 = a;
                if (iArr5 != null) {
                    int length3 = iArr5.length;
                    int[] iArr6 = new int[length3];
                    int i4 = 0;
                    while (i4 < length3) {
                        Object[] objArr3 = {Integer.valueOf(iArr5[i4])};
                        Object objD2 = al.d(i2);
                        if (objD2 == null) {
                            objD2 = al.c((char) (28976 - View.MeasureSpec.makeMeasureSpec(0, 0)), KeyEvent.normalizeMetaState(0) + 1693, 24 - (ViewConfiguration.getEdgeSlop() >> 16), 1855905554, false, "H", new Class[]{Integer.TYPE});
                        }
                        iArr6[i4] = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                        i4++;
                        i2 = -915298838;
                    }
                    iArr5 = iArr6;
                }
                System.arraycopy(iArr5, 0, iArr4, 0, length2);
                hlVar.d = 0;
                while (hlVar.d < iArr.length) {
                    cArr[0] = (char) (iArr[hlVar.d] >> 16);
                    cArr[1] = (char) iArr[hlVar.d];
                    cArr[2] = (char) (iArr[hlVar.d + 1] >> 16);
                    cArr[3] = (char) iArr[hlVar.d + 1];
                    hlVar.c = (cArr[0] << 16) + cArr[1];
                    hlVar.e = (cArr[2] << 16) + cArr[3];
                    hl.d(iArr4);
                    int i5 = 0;
                    for (int i6 = 16; i5 < i6; i6 = 16) {
                        hlVar.c ^= iArr4[i5];
                        Object[] objArr4 = {hlVar, Integer.valueOf(hl.c(hlVar.c)), hlVar, hlVar};
                        Object objD3 = al.d(-1807501612);
                        if (objD3 == null) {
                            char c = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                            int size = View.MeasureSpec.getSize(0);
                            float fComplexToFloat = TypedValue.complexToFloat(0);
                            byte b2 = (byte) ($$d & 3);
                            byte b3 = (byte) (b2 - 1);
                            objD3 = al.c(c, 407 - size, 24 - (fComplexToFloat > 0.0f ? 1 : (fComplexToFloat == 0.0f ? 0 : -1)), 866962476, false, $$e(b2, b3, b3), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objD3).invoke(null, objArr4)).intValue();
                        hlVar.c = hlVar.e;
                        hlVar.e = iIntValue;
                        i5++;
                    }
                    int i7 = hlVar.c;
                    hlVar.c = hlVar.e;
                    hlVar.e = i7;
                    hlVar.e ^= iArr4[16];
                    hlVar.c ^= iArr4[17];
                    int i8 = hlVar.c;
                    int i9 = hlVar.e;
                    cArr[0] = (char) (hlVar.c >>> 16);
                    cArr[1] = (char) hlVar.c;
                    cArr[2] = (char) (hlVar.e >>> 16);
                    cArr[3] = (char) hlVar.e;
                    hl.d(iArr4);
                    cArr2[hlVar.d * 2] = cArr[0];
                    cArr2[(hlVar.d * 2) + 1] = cArr[1];
                    cArr2[(hlVar.d * 2) + 2] = cArr[2];
                    cArr2[(hlVar.d * 2) + 3] = cArr[3];
                    Object[] objArr5 = {hlVar, hlVar};
                    Object objD4 = al.d(-260749244);
                    if (objD4 == null) {
                        byte b4 = (byte) 0;
                        objD4 = al.c((char) ((KeyEvent.getMaxKeyCode() >> 16) + 18697), 1787 - ((Process.getThreadPriority(0) + 20) >> 6), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 24, 1469723324, false, $$e(b4, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD4).invoke(null, objArr5);
                }
                objArr[0] = new String(cArr2, 0, i);
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x047b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static java.lang.Object[] d(android.content.Context r28, int r29, int r30, int r31) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 2334
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass3.d(android.content.Context, int, int, int):java.lang.Object[]");
            }
        };
    }

    public static fb d(fa faVar) {
        return faVar == fc.DOUBLE ? e : a(faVar);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.gd$5, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gs.values().length];
            a = iArr;
            try {
                iArr[gs.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[gs.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[gs.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[gs.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[gs.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[gs.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static Object b(gt gtVar, gs gsVar) throws Throwable {
        int i = AnonymousClass5.a[gsVar.ordinal()];
        if (i == 1) {
            gtVar.a();
            return new ArrayList();
        }
        if (i != 2) {
            return null;
        }
        gtVar.b();
        return new fp();
    }

    private Object a(gt gtVar, gs gsVar) throws IOException {
        int i = AnonymousClass5.a[gsVar.ordinal()];
        if (i == 3) {
            return gtVar.g();
        }
        if (i == 4) {
            return this.c.c(gtVar);
        }
        if (i == 5) {
            return Boolean.valueOf(gtVar.j());
        }
        if (i == 6) {
            gtVar.k();
            return null;
        }
        throw new IllegalStateException("Unexpected token: ".concat(String.valueOf(gsVar)));
    }

    @Override // com.facetec.sdk.fd
    public final Object b(gt gtVar) throws Throwable {
        gs gsVarF = gtVar.f();
        Object objB = b(gtVar, gsVarF);
        if (objB == null) {
            return a(gtVar, gsVarF);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (gtVar.d()) {
                String strI = objB instanceof Map ? gtVar.i() : null;
                gs gsVarF2 = gtVar.f();
                Object objB2 = b(gtVar, gsVarF2);
                boolean z = objB2 != null;
                Object objA = objB2 == null ? a(gtVar, gsVarF2) : objB2;
                if (objB instanceof List) {
                    ((List) objB).add(objA);
                } else {
                    ((Map) objB).put(strI, objA);
                }
                if (z) {
                    arrayDeque.addLast(objB);
                    objB = objA;
                }
            } else {
                if (objB instanceof List) {
                    gtVar.e();
                } else {
                    gtVar.c();
                }
                if (arrayDeque.isEmpty()) {
                    return objB;
                }
                objB = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.facetec.sdk.fd
    public final void a(gu guVar, Object obj) throws IOException {
        if (obj == null) {
            guVar.g();
            return;
        }
        fd fdVarE = this.a.e(obj.getClass());
        if (fdVarE instanceof gd) {
            guVar.e();
            guVar.d();
        } else {
            fdVarE.a(guVar, obj);
        }
    }
}
