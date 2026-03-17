package com.shockwave.pdfium;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.AudioTrack;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.util.Size;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes5.dex */
public class PdfiumCore {
    private static final byte[] $$a;
    private static final int $$b;
    private static final byte[] $$d;
    private static final int $$e;
    private static final Class FD_CLASS;
    private static final String FD_FIELD_NAME = "descriptor";
    private static final String TAG = "com.shockwave.pdfium.PdfiumCore";
    private static final Object lock;
    private static Field mFdField;
    private int mCurrentDpi;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 + 4
            int r0 = 21 - r7
            byte[] r1 = com.shockwave.pdfium.PdfiumCore.$$a
            int r6 = r6 + 98
            byte[] r0 = new byte[r0]
            int r7 = 20 - r7
            r2 = 0
            if (r1 != 0) goto L12
            r3 = r8
            r4 = r2
            goto L2e
        L12:
            r3 = r2
        L13:
            r5 = r8
            r8 = r6
            r6 = r5
            byte r4 = (byte) r8
            int r6 = r6 + 1
            r0[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = -r6
            int r3 = r3 + r6
            int r6 = r3 + (-5)
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shockwave.pdfium.PdfiumCore.a(int, short, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 67
            int r5 = r5 * 2
            int r0 = 10 - r5
            byte[] r1 = com.shockwave.pdfium.PdfiumCore.$$d
            int r6 = r6 * 4
            int r6 = 3 - r6
            byte[] r0 = new byte[r0]
            int r5 = 9 - r5
            r2 = 0
            if (r1 != 0) goto L18
            r3 = r5
            r4 = r2
            goto L2c
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r6 = r6 + 1
            int r4 = r3 + 1
            if (r3 != r5) goto L2a
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L2a:
            r3 = r1[r6]
        L2c:
            int r7 = r7 + r3
            int r7 = r7 + 7
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shockwave.pdfium.PdfiumCore.b(int, short, byte, java.lang.Object[]):void");
    }

    private native void nativeCloseDocument(long j);

    private native void nativeClosePage(long j);

    private native void nativeClosePages(long[] jArr);

    private native long nativeGetBookmarkDestIndex(long j, long j2);

    private native String nativeGetBookmarkTitle(long j);

    private native Integer nativeGetDestPageIndex(long j, long j2);

    private native String nativeGetDocumentMetaText(long j, String str);

    private native Long nativeGetFirstChildBookmark(long j, Long l);

    private native RectF nativeGetLinkRect(long j);

    private native String nativeGetLinkURI(long j, long j2);

    private native int nativeGetPageCount(long j);

    private native int nativeGetPageHeightPixel(long j, int i);

    private native int nativeGetPageHeightPoint(long j);

    private native long[] nativeGetPageLinks(long j);

    private native Size nativeGetPageSizeByIndex(long j, int i, int i2);

    private native int nativeGetPageWidthPixel(long j, int i);

    private native int nativeGetPageWidthPoint(long j);

    private native Long nativeGetSiblingBookmark(long j, long j2);

    private native long nativeLoadPage(long j, int i);

    private native long[] nativeLoadPages(long j, int i, int i2);

    private native long nativeOpenDocument(int i, String str);

    private native long nativeOpenMemDocument(byte[] bArr, String str);

    private native Point nativePageCoordsToDevice(long j, int i, int i2, int i3, int i4, int i5, double d, double d2);

    private native void nativeRenderPage(long j, Surface surface, int i, int i2, int i3, int i4, int i5, boolean z);

    private native void nativeRenderPageBitmap(long j, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, boolean z);

    static {
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte[] bArr = {36, 90, -97, -112, 37, -10, -4, -4, -36, Ascii.CAN, -18, -4, 0};
        $$d = bArr;
        $$e = 10;
        byte[] bArr2 = {36, 80, -2, 33, -9, -1, 36, 3, -4, 4, -26, 16, 46, -67, 6, -18, 2, 52, -41, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, 4, -26, 16, 46, -67, 6, -18, 2, 52, -42, -38, -3, 4, -10, 2, -3, -20, Ascii.GS, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, -3, -20, 44, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, 68, 48, -5, -3, -53, 36, -3, 41, -3, -4, -6, -3, 42, -1, -13, -45, 49, -4, -10, -4, -7};
        $$a = bArr2;
        $$b = 197;
        FD_CLASS = FileDescriptor.class;
        try {
            byte b5 = bArr2[5];
            byte b6 = (byte) (b5 + 1);
            Object[] objArr = new Object[1];
            a(b6, (byte) (b6 | Ascii.SI), b5, objArr);
            String str = (String) objArr[0];
            ClassLoader classLoader = PdfiumCore.class.getClassLoader();
            try {
                Object[] objArr2 = {-814379782};
                Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), (ViewConfiguration.getFadingEdgeLength() >> 16) + 1392, 33 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), -1455413996, false, null, new Class[]{Integer.TYPE});
                }
                try {
                    Object[] objArr3 = {str, classLoader, false, -1378946059, ((Constructor) objColorUtils).newInstance(objArr2), -1378946059};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                    if (objColorUtils2 == null) {
                        char offsetAfter = (char) (49854 - TextUtils.getOffsetAfter("", 0));
                        int edgeSlop = 1253 - (ViewConfiguration.getEdgeSlop() >> 16);
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 39;
                        byte b7 = bArr[12];
                        byte b8 = b7;
                        Object[] objArr4 = new Object[1];
                        b(b7, b8, b8, objArr4);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, edgeSlop, packedPositionChild, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 455 - View.MeasureSpec.getMode(0), (-16777158) - Color.rgb(0, 0, 0)), Integer.TYPE});
                    }
                    Object[] objArr5 = (Object[]) ((Method) objColorUtils2).invoke(null, objArr3);
                    if (((int[]) objArr5[0])[0] != ((int[]) objArr5[1])[0]) {
                        ArrayList arrayList = new ArrayList();
                        String[] strArr = (String[]) objArr5[2];
                        if (strArr != null) {
                            for (String str2 : strArr) {
                                arrayList.add(str2);
                            }
                        }
                    }
                    try {
                        byte[] bArr3 = $$a;
                        byte b9 = (byte) (-bArr3[42]);
                        byte b10 = bArr3[9];
                        Object[] objArr6 = new Object[1];
                        a(b9, b10, b10, objArr6);
                        Class<?> cls = Class.forName((String) objArr6[0]);
                        Object[] objArr7 = new Object[1];
                        a((byte) (-bArr3[42]), (byte) (bArr3[5] + 1), (byte) (-bArr3[61]), objArr7);
                        Class<?> cls2 = Class.forName((String) objArr7[0]);
                        Object[] objArr8 = new Object[1];
                        a((byte) (-bArr3[42]), (byte) (-bArr3[38]), (byte) (-bArr3[19]), objArr8);
                        Class<?> cls3 = Class.forName((String) objArr8[0]);
                        byte b11 = (byte) 55;
                        Object[] objArr9 = new Object[1];
                        a((byte) (-bArr3[38]), (byte) (-bArr3[21]), b11, objArr9);
                        Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                        Object[] objArr10 = new Object[1];
                        a((byte) (-bArr3[42]), bArr3[14], (byte) ($$b & 368), objArr10);
                        Class<?> cls4 = Class.forName((String) objArr10[0]);
                        byte b12 = (byte) 78;
                        Object[] objArr11 = new Object[1];
                        a((byte) (-bArr3[38]), (byte) (-bArr3[136]), b12, objArr11);
                        Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(PdfiumCore.class, new Object[0]);
                        if (Build.VERSION.SDK_INT <= 24) {
                            byte b13 = (byte) (-bArr3[58]);
                            byte b14 = b13;
                            b = b12;
                            Object[] objArr12 = new Object[1];
                            a(b13, b14, (byte) (b14 | 81), objArr12);
                            Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls3, cls2);
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(objInvoke, str, objInvoke2);
                        } else {
                            b = b12;
                            Object[] objArr13 = new Object[1];
                            a((byte) (-bArr3[58]), bArr3[41], (byte) 101, objArr13);
                            Method declaredMethod2 = cls.getDeclaredMethod((String) objArr13[0], cls2, cls3);
                            declaredMethod2.setAccessible(true);
                            declaredMethod2.invoke(objInvoke, objInvoke2, str);
                        }
                        byte b15 = bArr3[14];
                        Object[] objArr14 = new Object[1];
                        a(b15, (byte) (b15 | 9), (byte) 112, objArr14);
                        String str3 = (String) objArr14[0];
                        ClassLoader classLoader2 = PdfiumCore.class.getClassLoader();
                        try {
                            Object[] objArr15 = {-814379782};
                            Object objColorUtils3 = ICustomTabsService.ColorUtils(1391704272);
                            if (objColorUtils3 == null) {
                                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1392, ((byte) KeyEvent.getModifierMetaStateMask()) + 34, -1455413996, false, null, new Class[]{Integer.TYPE});
                            }
                            try {
                                Object[] objArr16 = {str3, classLoader2, false, -457053412, ((Constructor) objColorUtils3).newInstance(objArr15), -457053412};
                                Object objColorUtils4 = ICustomTabsService.ColorUtils(145214446);
                                if (objColorUtils4 == null) {
                                    char offsetBefore = (char) (49854 - TextUtils.getOffsetBefore("", 0));
                                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1253;
                                    int iIndexOf = TextUtils.indexOf("", "") + 38;
                                    byte b16 = $$d[12];
                                    byte b17 = b16;
                                    Object[] objArr17 = new Object[1];
                                    b(b16, b17, b17, objArr17);
                                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, scrollBarSize, iIndexOf, -216771030, false, (String) objArr17[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.blue(0), ExpandableListView.getPackedPositionType(0L) + 455, AndroidCharacter.getMirror('0') + '\n'), Integer.TYPE});
                                }
                                Object[] objArr18 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr16);
                                if (((int[]) objArr18[0])[0] != ((int[]) objArr18[1])[0]) {
                                    ArrayList arrayList2 = new ArrayList();
                                    String[] strArr2 = (String[]) objArr18[2];
                                    if (strArr2 != null) {
                                        for (String str4 : strArr2) {
                                            arrayList2.add(str4);
                                        }
                                    }
                                }
                                try {
                                    byte[] bArr4 = $$a;
                                    byte b18 = (byte) (-bArr4[42]);
                                    byte b19 = bArr4[9];
                                    Object[] objArr19 = new Object[1];
                                    a(b18, b19, b19, objArr19);
                                    Class<?> cls5 = Class.forName((String) objArr19[0]);
                                    Object[] objArr20 = new Object[1];
                                    a((byte) (-bArr4[42]), (byte) (bArr4[5] + 1), (byte) (-bArr4[61]), objArr20);
                                    Class<?> cls6 = Class.forName((String) objArr20[0]);
                                    Object[] objArr21 = new Object[1];
                                    a((byte) (-bArr4[42]), (byte) (-bArr4[38]), (byte) (-bArr4[19]), objArr21);
                                    Class<?> cls7 = Class.forName((String) objArr21[0]);
                                    Object[] objArr22 = new Object[1];
                                    a((byte) (-bArr4[38]), (byte) (-bArr4[21]), b11, objArr22);
                                    Object objInvoke3 = cls5.getMethod((String) objArr22[0], new Class[0]).invoke(null, new Object[0]);
                                    Object[] objArr23 = new Object[1];
                                    a((byte) (-bArr4[42]), bArr4[14], (byte) ($$b & 368), objArr23);
                                    Class<?> cls8 = Class.forName((String) objArr23[0]);
                                    Object[] objArr24 = new Object[1];
                                    byte b20 = b;
                                    a((byte) (-bArr4[38]), (byte) (-bArr4[136]), b20, objArr24);
                                    Object objInvoke4 = cls8.getMethod((String) objArr24[0], new Class[0]).invoke(PdfiumCore.class, new Object[0]);
                                    if (Build.VERSION.SDK_INT <= 24) {
                                        byte b21 = (byte) (-bArr4[58]);
                                        byte b22 = b21;
                                        b2 = b20;
                                        Object[] objArr25 = new Object[1];
                                        a(b21, b22, (byte) (b22 | 81), objArr25);
                                        Method declaredMethod3 = cls5.getDeclaredMethod((String) objArr25[0], cls7, cls6);
                                        declaredMethod3.setAccessible(true);
                                        declaredMethod3.invoke(objInvoke3, str3, objInvoke4);
                                    } else {
                                        b2 = b20;
                                        Object[] objArr26 = new Object[1];
                                        a((byte) (-bArr4[58]), bArr4[41], (byte) 101, objArr26);
                                        Method declaredMethod4 = cls5.getDeclaredMethod((String) objArr26[0], cls6, cls7);
                                        declaredMethod4.setAccessible(true);
                                        declaredMethod4.invoke(objInvoke3, objInvoke4, str3);
                                    }
                                    byte b23 = (byte) (-bArr4[38]);
                                    Object[] objArr27 = new Object[1];
                                    a(b23, (byte) (b23 | 10), (byte) 117, objArr27);
                                    String str5 = (String) objArr27[0];
                                    ClassLoader classLoader3 = PdfiumCore.class.getClassLoader();
                                    try {
                                        Object[] objArr28 = {-814379782};
                                        Object objColorUtils5 = ICustomTabsService.ColorUtils(1391704272);
                                        if (objColorUtils5 == null) {
                                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getLongPressTimeout() >> 16), 1392 - (ViewConfiguration.getLongPressTimeout() >> 16), 34 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), -1455413996, false, null, new Class[]{Integer.TYPE});
                                        }
                                        try {
                                            Object[] objArr29 = {str5, classLoader3, false, -561399551, ((Constructor) objColorUtils5).newInstance(objArr28), -561399551};
                                            Object objColorUtils6 = ICustomTabsService.ColorUtils(145214446);
                                            if (objColorUtils6 == null) {
                                                char c = (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 49854);
                                                int iAlpha = 1253 - Color.alpha(0);
                                                int i = 38 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                                byte b24 = $$d[12];
                                                byte b25 = b24;
                                                Object[] objArr30 = new Object[1];
                                                b(b24, b25, b25, objArr30);
                                                objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, iAlpha, i, -216771030, false, (String) objArr30[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.alpha(0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 454, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 59), Integer.TYPE});
                                            }
                                            Object[] objArr31 = (Object[]) ((Method) objColorUtils6).invoke(null, objArr29);
                                            if (((int[]) objArr31[0])[0] != ((int[]) objArr31[1])[0]) {
                                                ArrayList arrayList3 = new ArrayList();
                                                String[] strArr3 = (String[]) objArr31[2];
                                                if (strArr3 != null) {
                                                    for (String str6 : strArr3) {
                                                        arrayList3.add(str6);
                                                    }
                                                }
                                            }
                                            try {
                                                byte[] bArr5 = $$a;
                                                byte b26 = (byte) (-bArr5[42]);
                                                byte b27 = bArr5[9];
                                                Object[] objArr32 = new Object[1];
                                                a(b26, b27, b27, objArr32);
                                                Class<?> cls9 = Class.forName((String) objArr32[0]);
                                                Object[] objArr33 = new Object[1];
                                                a((byte) (-bArr5[42]), (byte) (bArr5[5] + 1), (byte) (-bArr5[61]), objArr33);
                                                Class<?> cls10 = Class.forName((String) objArr33[0]);
                                                Object[] objArr34 = new Object[1];
                                                a((byte) (-bArr5[42]), (byte) (-bArr5[38]), (byte) (-bArr5[19]), objArr34);
                                                Class<?> cls11 = Class.forName((String) objArr34[0]);
                                                Object[] objArr35 = new Object[1];
                                                a((byte) (-bArr5[38]), (byte) (-bArr5[21]), b11, objArr35);
                                                Object objInvoke5 = cls9.getMethod((String) objArr35[0], new Class[0]).invoke(null, new Object[0]);
                                                Object[] objArr36 = new Object[1];
                                                a((byte) (-bArr5[42]), bArr5[14], (byte) ($$b & 368), objArr36);
                                                Class<?> cls12 = Class.forName((String) objArr36[0]);
                                                Object[] objArr37 = new Object[1];
                                                byte b28 = b2;
                                                a((byte) (-bArr5[38]), (byte) (-bArr5[136]), b28, objArr37);
                                                Object objInvoke6 = cls12.getMethod((String) objArr37[0], new Class[0]).invoke(PdfiumCore.class, new Object[0]);
                                                if (Build.VERSION.SDK_INT <= 24) {
                                                    byte b29 = (byte) (-bArr5[58]);
                                                    byte b30 = b29;
                                                    b3 = b28;
                                                    Object[] objArr38 = new Object[1];
                                                    a(b29, b30, (byte) (b30 | 81), objArr38);
                                                    Method declaredMethod5 = cls9.getDeclaredMethod((String) objArr38[0], cls11, cls10);
                                                    declaredMethod5.setAccessible(true);
                                                    declaredMethod5.invoke(objInvoke5, str5, objInvoke6);
                                                } else {
                                                    b3 = b28;
                                                    Object[] objArr39 = new Object[1];
                                                    a((byte) (-bArr5[58]), bArr5[41], (byte) 101, objArr39);
                                                    Method declaredMethod6 = cls9.getDeclaredMethod((String) objArr39[0], cls10, cls11);
                                                    declaredMethod6.setAccessible(true);
                                                    declaredMethod6.invoke(objInvoke5, objInvoke6, str5);
                                                }
                                                byte b31 = bArr5[9];
                                                Object[] objArr40 = new Object[1];
                                                a(b31, (byte) (b31 | Ascii.VT), (byte) 122, objArr40);
                                                String str7 = (String) objArr40[0];
                                                ClassLoader classLoader4 = PdfiumCore.class.getClassLoader();
                                                try {
                                                    Object[] objArr41 = {-814379782};
                                                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1391704272);
                                                    if (objColorUtils7 == null) {
                                                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) View.getDefaultSize(0, 0), 1392 - KeyEvent.getDeadChar(0, 0), KeyEvent.keyCodeFromString("") + 33, -1455413996, false, null, new Class[]{Integer.TYPE});
                                                    }
                                                    try {
                                                        Object[] objArr42 = {str7, classLoader4, false, -356236122, ((Constructor) objColorUtils7).newInstance(objArr41), -356236122};
                                                        Object objColorUtils8 = ICustomTabsService.ColorUtils(145214446);
                                                        if (objColorUtils8 == null) {
                                                            char pressedStateDuration = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 49854);
                                                            int iBlue = Color.blue(0) + 1253;
                                                            int i2 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 37;
                                                            byte b32 = $$d[12];
                                                            byte b33 = b32;
                                                            Object[] objArr43 = new Object[1];
                                                            b(b32, b33, b33, objArr43);
                                                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, iBlue, i2, -216771030, false, (String) objArr43[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) KeyEvent.getDeadChar(0, 0), 455 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 58 - View.MeasureSpec.getSize(0)), Integer.TYPE});
                                                        }
                                                        Object[] objArr44 = (Object[]) ((Method) objColorUtils8).invoke(null, objArr42);
                                                        if (((int[]) objArr44[0])[0] != ((int[]) objArr44[1])[0]) {
                                                            ArrayList arrayList4 = new ArrayList();
                                                            String[] strArr4 = (String[]) objArr44[2];
                                                            if (strArr4 != null) {
                                                                for (String str8 : strArr4) {
                                                                    arrayList4.add(str8);
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            byte[] bArr6 = $$a;
                                                            byte b34 = (byte) (-bArr6[42]);
                                                            byte b35 = bArr6[9];
                                                            Object[] objArr45 = new Object[1];
                                                            a(b34, b35, b35, objArr45);
                                                            Class<?> cls13 = Class.forName((String) objArr45[0]);
                                                            Object[] objArr46 = new Object[1];
                                                            a((byte) (-bArr6[42]), (byte) (bArr6[5] + 1), (byte) (-bArr6[61]), objArr46);
                                                            Class<?> cls14 = Class.forName((String) objArr46[0]);
                                                            Object[] objArr47 = new Object[1];
                                                            a((byte) (-bArr6[42]), (byte) (-bArr6[38]), (byte) (-bArr6[19]), objArr47);
                                                            Class<?> cls15 = Class.forName((String) objArr47[0]);
                                                            Object[] objArr48 = new Object[1];
                                                            a((byte) (-bArr6[38]), (byte) (-bArr6[21]), b11, objArr48);
                                                            Object objInvoke7 = cls13.getMethod((String) objArr48[0], new Class[0]).invoke(null, new Object[0]);
                                                            Object[] objArr49 = new Object[1];
                                                            a((byte) (-bArr6[42]), bArr6[14], (byte) ($$b & 368), objArr49);
                                                            Class<?> cls16 = Class.forName((String) objArr49[0]);
                                                            Object[] objArr50 = new Object[1];
                                                            byte b36 = b3;
                                                            a((byte) (-bArr6[38]), (byte) (-bArr6[136]), b36, objArr50);
                                                            Object objInvoke8 = cls16.getMethod((String) objArr50[0], new Class[0]).invoke(PdfiumCore.class, new Object[0]);
                                                            if (Build.VERSION.SDK_INT <= 24) {
                                                                byte b37 = (byte) (-bArr6[58]);
                                                                byte b38 = b37;
                                                                b4 = b36;
                                                                Object[] objArr51 = new Object[1];
                                                                a(b37, b38, (byte) (b38 | 81), objArr51);
                                                                Method declaredMethod7 = cls13.getDeclaredMethod((String) objArr51[0], cls15, cls14);
                                                                declaredMethod7.setAccessible(true);
                                                                declaredMethod7.invoke(objInvoke7, str7, objInvoke8);
                                                            } else {
                                                                b4 = b36;
                                                                Object[] objArr52 = new Object[1];
                                                                a((byte) (-bArr6[58]), bArr6[41], (byte) 101, objArr52);
                                                                Method declaredMethod8 = cls13.getDeclaredMethod((String) objArr52[0], cls14, cls15);
                                                                declaredMethod8.setAccessible(true);
                                                                declaredMethod8.invoke(objInvoke7, objInvoke8, str7);
                                                            }
                                                            byte b39 = (byte) (-bArr6[136]);
                                                            byte b40 = (byte) (b39 | 8);
                                                            Object[] objArr53 = new Object[1];
                                                            a(b39, b40, (byte) (b40 | 112), objArr53);
                                                            String str9 = (String) objArr53[0];
                                                            ClassLoader classLoader5 = PdfiumCore.class.getClassLoader();
                                                            try {
                                                                Object[] objArr54 = {-814379782};
                                                                Object objColorUtils9 = ICustomTabsService.ColorUtils(1391704272);
                                                                if (objColorUtils9 == null) {
                                                                    objColorUtils9 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), AndroidCharacter.getMirror('0') + 1344, 33 - View.MeasureSpec.makeMeasureSpec(0, 0), -1455413996, false, null, new Class[]{Integer.TYPE});
                                                                }
                                                                try {
                                                                    Object[] objArr55 = {str9, classLoader5, false, -1708411625, ((Constructor) objColorUtils9).newInstance(objArr54), -1708411625};
                                                                    Object objColorUtils10 = ICustomTabsService.ColorUtils(145214446);
                                                                    if (objColorUtils10 == null) {
                                                                        char trimmedLength = (char) (TextUtils.getTrimmedLength("") + 49854);
                                                                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1253;
                                                                        int trimmedLength2 = TextUtils.getTrimmedLength("") + 38;
                                                                        byte b41 = $$d[12];
                                                                        byte b42 = b41;
                                                                        Object[] objArr56 = new Object[1];
                                                                        b(b41, b42, b42, objArr56);
                                                                        objColorUtils10 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, iNormalizeMetaState, trimmedLength2, -216771030, false, (String) objArr56[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-16777216) - Color.rgb(0, 0, 0)), 455 - KeyEvent.normalizeMetaState(0), View.combineMeasuredStates(0, 0) + 58), Integer.TYPE});
                                                                    }
                                                                    Object[] objArr57 = (Object[]) ((Method) objColorUtils10).invoke(null, objArr55);
                                                                    if (((int[]) objArr57[0])[0] != ((int[]) objArr57[1])[0]) {
                                                                        ArrayList arrayList5 = new ArrayList();
                                                                        String[] strArr5 = (String[]) objArr57[2];
                                                                        if (strArr5 != null) {
                                                                            for (String str10 : strArr5) {
                                                                                arrayList5.add(str10);
                                                                            }
                                                                        }
                                                                    }
                                                                    try {
                                                                        byte[] bArr7 = $$a;
                                                                        byte b43 = (byte) (-bArr7[42]);
                                                                        byte b44 = bArr7[9];
                                                                        Object[] objArr58 = new Object[1];
                                                                        a(b43, b44, b44, objArr58);
                                                                        Class<?> cls17 = Class.forName((String) objArr58[0]);
                                                                        Object[] objArr59 = new Object[1];
                                                                        a((byte) (-bArr7[42]), (byte) (bArr7[5] + 1), (byte) (-bArr7[61]), objArr59);
                                                                        Class<?> cls18 = Class.forName((String) objArr59[0]);
                                                                        Object[] objArr60 = new Object[1];
                                                                        a((byte) (-bArr7[42]), (byte) (-bArr7[38]), (byte) (-bArr7[19]), objArr60);
                                                                        Class<?> cls19 = Class.forName((String) objArr60[0]);
                                                                        Object[] objArr61 = new Object[1];
                                                                        a((byte) (-bArr7[38]), (byte) (-bArr7[21]), b11, objArr61);
                                                                        Object objInvoke9 = cls17.getMethod((String) objArr61[0], new Class[0]).invoke(null, new Object[0]);
                                                                        Object[] objArr62 = new Object[1];
                                                                        a((byte) (-bArr7[42]), bArr7[14], (byte) ($$b & 368), objArr62);
                                                                        Class<?> cls20 = Class.forName((String) objArr62[0]);
                                                                        Object[] objArr63 = new Object[1];
                                                                        a((byte) (-bArr7[38]), (byte) (-bArr7[136]), b4, objArr63);
                                                                        Object objInvoke10 = cls20.getMethod((String) objArr63[0], new Class[0]).invoke(PdfiumCore.class, new Object[0]);
                                                                        if (Build.VERSION.SDK_INT <= 24) {
                                                                            byte b45 = (byte) (-bArr7[58]);
                                                                            byte b46 = b45;
                                                                            Object[] objArr64 = new Object[1];
                                                                            a(b45, b46, (byte) (b46 | 81), objArr64);
                                                                            Method declaredMethod9 = cls17.getDeclaredMethod((String) objArr64[0], cls19, cls18);
                                                                            declaredMethod9.setAccessible(true);
                                                                            declaredMethod9.invoke(objInvoke9, str9, objInvoke10);
                                                                        } else {
                                                                            Object[] objArr65 = new Object[1];
                                                                            a((byte) (-bArr7[58]), bArr7[41], (byte) 101, objArr65);
                                                                            Method declaredMethod10 = cls17.getDeclaredMethod((String) objArr65[0], cls18, cls19);
                                                                            declaredMethod10.setAccessible(true);
                                                                            declaredMethod10.invoke(objInvoke9, objInvoke10, str9);
                                                                        }
                                                                    } catch (InvocationTargetException e) {
                                                                        Throwable cause = e.getCause();
                                                                        if (cause == null) {
                                                                            throw e;
                                                                        }
                                                                        throw cause;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    Throwable cause2 = th.getCause();
                                                                    if (cause2 == null) {
                                                                        throw th;
                                                                    }
                                                                    throw cause2;
                                                                }
                                                            } catch (Throwable th2) {
                                                                Throwable cause3 = th2.getCause();
                                                                if (cause3 == null) {
                                                                    throw th2;
                                                                }
                                                                throw cause3;
                                                            }
                                                        } catch (InvocationTargetException e2) {
                                                            Throwable cause4 = e2.getCause();
                                                            if (cause4 == null) {
                                                                throw e2;
                                                            }
                                                            throw cause4;
                                                        }
                                                    } catch (Throwable th3) {
                                                        Throwable cause5 = th3.getCause();
                                                        if (cause5 == null) {
                                                            throw th3;
                                                        }
                                                        throw cause5;
                                                    }
                                                } catch (Throwable th4) {
                                                    Throwable cause6 = th4.getCause();
                                                    if (cause6 == null) {
                                                        throw th4;
                                                    }
                                                    throw cause6;
                                                }
                                            } catch (InvocationTargetException e3) {
                                                Throwable cause7 = e3.getCause();
                                                if (cause7 == null) {
                                                    throw e3;
                                                }
                                                throw cause7;
                                            }
                                        } catch (Throwable th5) {
                                            Throwable cause8 = th5.getCause();
                                            if (cause8 == null) {
                                                throw th5;
                                            }
                                            throw cause8;
                                        }
                                    } catch (Throwable th6) {
                                        Throwable cause9 = th6.getCause();
                                        if (cause9 == null) {
                                            throw th6;
                                        }
                                        throw cause9;
                                    }
                                } catch (InvocationTargetException e4) {
                                    Throwable cause10 = e4.getCause();
                                    if (cause10 == null) {
                                        throw e4;
                                    }
                                    throw cause10;
                                }
                            } catch (Throwable th7) {
                                Throwable cause11 = th7.getCause();
                                if (cause11 == null) {
                                    throw th7;
                                }
                                throw cause11;
                            }
                        } catch (Throwable th8) {
                            Throwable cause12 = th8.getCause();
                            if (cause12 == null) {
                                throw th8;
                            }
                            throw cause12;
                        }
                    } catch (InvocationTargetException e5) {
                        Throwable cause13 = e5.getCause();
                        if (cause13 == null) {
                            throw e5;
                        }
                        throw cause13;
                    }
                } catch (Throwable th9) {
                    Throwable cause14 = th9.getCause();
                    if (cause14 == null) {
                        throw th9;
                    }
                    throw cause14;
                }
            } catch (Throwable th10) {
                Throwable cause15 = th10.getCause();
                if (cause15 == null) {
                    throw th10;
                }
                throw cause15;
            }
        } catch (UnsatisfiedLinkError unused) {
        }
        lock = new Object();
        mFdField = null;
    }

    public static int getNumFd(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            if (mFdField == null) {
                Field declaredField = FD_CLASS.getDeclaredField(FD_FIELD_NAME);
                mFdField = declaredField;
                declaredField.setAccessible(true);
            }
            return mFdField.getInt(parcelFileDescriptor.getFileDescriptor());
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return -1;
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public PdfiumCore(Context context) {
        this.mCurrentDpi = context.getResources().getDisplayMetrics().densityDpi;
    }

    public PdfDocument newDocument(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        return newDocument(parcelFileDescriptor, (String) null);
    }

    public PdfDocument newDocument(ParcelFileDescriptor parcelFileDescriptor, String str) throws IOException {
        PdfDocument pdfDocument = new PdfDocument();
        pdfDocument.parcelFileDescriptor = parcelFileDescriptor;
        synchronized (lock) {
            pdfDocument.mNativeDocPtr = nativeOpenDocument(getNumFd(parcelFileDescriptor), str);
        }
        return pdfDocument;
    }

    public PdfDocument newDocument(byte[] bArr) throws IOException {
        return newDocument(bArr, (String) null);
    }

    public PdfDocument newDocument(byte[] bArr, String str) throws IOException {
        PdfDocument pdfDocument = new PdfDocument();
        synchronized (lock) {
            pdfDocument.mNativeDocPtr = nativeOpenMemDocument(bArr, str);
        }
        return pdfDocument;
    }

    public int getPageCount(PdfDocument pdfDocument) {
        int iNativeGetPageCount;
        synchronized (lock) {
            iNativeGetPageCount = nativeGetPageCount(pdfDocument.mNativeDocPtr);
        }
        return iNativeGetPageCount;
    }

    public long openPage(PdfDocument pdfDocument, int i) {
        long jNativeLoadPage;
        synchronized (lock) {
            jNativeLoadPage = nativeLoadPage(pdfDocument.mNativeDocPtr, i);
            pdfDocument.mNativePagesPtr.put(Integer.valueOf(i), Long.valueOf(jNativeLoadPage));
        }
        return jNativeLoadPage;
    }

    public long[] openPage(PdfDocument pdfDocument, int i, int i2) {
        long[] jArrNativeLoadPages;
        synchronized (lock) {
            jArrNativeLoadPages = nativeLoadPages(pdfDocument.mNativeDocPtr, i, i2);
            for (long j : jArrNativeLoadPages) {
                if (i > i2) {
                    break;
                }
                pdfDocument.mNativePagesPtr.put(Integer.valueOf(i), Long.valueOf(j));
                i++;
            }
        }
        return jArrNativeLoadPages;
    }

    public int getPageWidth(PdfDocument pdfDocument, int i) {
        synchronized (lock) {
            Long l = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i));
            if (l == null) {
                return 0;
            }
            return nativeGetPageWidthPixel(l.longValue(), this.mCurrentDpi);
        }
    }

    public int getPageHeight(PdfDocument pdfDocument, int i) {
        synchronized (lock) {
            Long l = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i));
            if (l == null) {
                return 0;
            }
            return nativeGetPageHeightPixel(l.longValue(), this.mCurrentDpi);
        }
    }

    public int getPageWidthPoint(PdfDocument pdfDocument, int i) {
        synchronized (lock) {
            Long l = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i));
            if (l == null) {
                return 0;
            }
            return nativeGetPageWidthPoint(l.longValue());
        }
    }

    public int getPageHeightPoint(PdfDocument pdfDocument, int i) {
        synchronized (lock) {
            Long l = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i));
            if (l == null) {
                return 0;
            }
            return nativeGetPageHeightPoint(l.longValue());
        }
    }

    public Size getPageSize(PdfDocument pdfDocument, int i) {
        Size sizeNativeGetPageSizeByIndex;
        synchronized (lock) {
            sizeNativeGetPageSizeByIndex = nativeGetPageSizeByIndex(pdfDocument.mNativeDocPtr, i, this.mCurrentDpi);
        }
        return sizeNativeGetPageSizeByIndex;
    }

    public void renderPage(PdfDocument pdfDocument, Surface surface, int i, int i2, int i3, int i4, int i5) throws Throwable {
        renderPage(pdfDocument, surface, i, i2, i3, i4, i5, false);
    }

    public void renderPage(PdfDocument pdfDocument, Surface surface, int i, int i2, int i3, int i4, int i5, boolean z) throws Throwable {
        synchronized (lock) {
            try {
                try {
                } catch (NullPointerException e) {
                    e = e;
                } catch (Exception e2) {
                    e = e2;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
                try {
                    nativeRenderPage(pdfDocument.mNativePagesPtr.get(Integer.valueOf(i)).longValue(), surface, this.mCurrentDpi, i2, i3, i4, i5, z);
                } catch (NullPointerException e3) {
                    e = e3;
                    e.printStackTrace();
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public void renderPageBitmap(PdfDocument pdfDocument, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) throws Throwable {
        renderPageBitmap(pdfDocument, bitmap, i, i2, i3, i4, i5, false);
    }

    public void renderPageBitmap(PdfDocument pdfDocument, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, boolean z) throws Throwable {
        synchronized (lock) {
            try {
                try {
                } catch (NullPointerException e) {
                    e = e;
                } catch (Exception e2) {
                    e = e2;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
                try {
                    nativeRenderPageBitmap(pdfDocument.mNativePagesPtr.get(Integer.valueOf(i)).longValue(), bitmap, this.mCurrentDpi, i2, i3, i4, i5, z);
                } catch (NullPointerException e3) {
                    e = e3;
                    e.printStackTrace();
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public void closeDocument(PdfDocument pdfDocument) {
        synchronized (lock) {
            Iterator<Integer> it = pdfDocument.mNativePagesPtr.keySet().iterator();
            while (it.hasNext()) {
                nativeClosePage(pdfDocument.mNativePagesPtr.get(it.next()).longValue());
            }
            pdfDocument.mNativePagesPtr.clear();
            nativeCloseDocument(pdfDocument.mNativeDocPtr);
            if (pdfDocument.parcelFileDescriptor != null) {
                try {
                    pdfDocument.parcelFileDescriptor.close();
                } catch (IOException unused) {
                }
                pdfDocument.parcelFileDescriptor = null;
            }
        }
    }

    public PdfDocument.Meta getDocumentMeta(PdfDocument pdfDocument) {
        PdfDocument.Meta meta;
        synchronized (lock) {
            meta = new PdfDocument.Meta();
            meta.title = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Title");
            meta.author = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Author");
            meta.subject = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Subject");
            meta.keywords = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Keywords");
            meta.creator = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Creator");
            meta.producer = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "Producer");
            meta.creationDate = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "CreationDate");
            meta.modDate = nativeGetDocumentMetaText(pdfDocument.mNativeDocPtr, "ModDate");
        }
        return meta;
    }

    public List<PdfDocument.Bookmark> getTableOfContents(PdfDocument pdfDocument) {
        ArrayList arrayList;
        synchronized (lock) {
            arrayList = new ArrayList();
            Long lNativeGetFirstChildBookmark = nativeGetFirstChildBookmark(pdfDocument.mNativeDocPtr, null);
            if (lNativeGetFirstChildBookmark != null) {
                recursiveGetBookmark(arrayList, pdfDocument, lNativeGetFirstChildBookmark.longValue());
            }
        }
        return arrayList;
    }

    private void recursiveGetBookmark(List<PdfDocument.Bookmark> list, PdfDocument pdfDocument, long j) {
        while (true) {
            PdfDocument.Bookmark bookmark = new PdfDocument.Bookmark();
            bookmark.mNativePtr = j;
            bookmark.title = nativeGetBookmarkTitle(j);
            bookmark.pageIdx = nativeGetBookmarkDestIndex(pdfDocument.mNativeDocPtr, j);
            list.add(bookmark);
            Long lNativeGetFirstChildBookmark = nativeGetFirstChildBookmark(pdfDocument.mNativeDocPtr, Long.valueOf(j));
            if (lNativeGetFirstChildBookmark != null) {
                recursiveGetBookmark(bookmark.getChildren(), pdfDocument, lNativeGetFirstChildBookmark.longValue());
            }
            Long lNativeGetSiblingBookmark = nativeGetSiblingBookmark(pdfDocument.mNativeDocPtr, j);
            if (lNativeGetSiblingBookmark == null) {
                return;
            } else {
                j = lNativeGetSiblingBookmark.longValue();
            }
        }
    }

    public List<PdfDocument.Link> getPageLinks(PdfDocument pdfDocument, int i) {
        synchronized (lock) {
            ArrayList arrayList = new ArrayList();
            Long l = pdfDocument.mNativePagesPtr.get(Integer.valueOf(i));
            if (l == null) {
                return arrayList;
            }
            for (long j : nativeGetPageLinks(l.longValue())) {
                Integer numNativeGetDestPageIndex = nativeGetDestPageIndex(pdfDocument.mNativeDocPtr, j);
                String strNativeGetLinkURI = nativeGetLinkURI(pdfDocument.mNativeDocPtr, j);
                RectF rectFNativeGetLinkRect = nativeGetLinkRect(j);
                if (rectFNativeGetLinkRect != null && (numNativeGetDestPageIndex != null || strNativeGetLinkURI != null)) {
                    arrayList.add(new PdfDocument.Link(rectFNativeGetLinkRect, numNativeGetDestPageIndex, strNativeGetLinkURI));
                }
            }
            return arrayList;
        }
    }

    public Point mapPageCoordsToDevice(PdfDocument pdfDocument, int i, int i2, int i3, int i4, int i5, int i6, double d, double d2) {
        return nativePageCoordsToDevice(pdfDocument.mNativePagesPtr.get(Integer.valueOf(i)).longValue(), i2, i3, i4, i5, i6, d, d2);
    }

    public RectF mapRectToDevice(PdfDocument pdfDocument, int i, int i2, int i3, int i4, int i5, int i6, RectF rectF) {
        Point pointMapPageCoordsToDevice = mapPageCoordsToDevice(pdfDocument, i, i2, i3, i4, i5, i6, rectF.left, rectF.top);
        Point pointMapPageCoordsToDevice2 = mapPageCoordsToDevice(pdfDocument, i, i2, i3, i4, i5, i6, rectF.right, rectF.bottom);
        return new RectF(pointMapPageCoordsToDevice.x, pointMapPageCoordsToDevice.y, pointMapPageCoordsToDevice2.x, pointMapPageCoordsToDevice2.y);
    }
}
