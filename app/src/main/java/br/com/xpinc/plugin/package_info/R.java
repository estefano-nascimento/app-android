package br.com.xpinc.plugin.package_info;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import o.ICustomTabsCallback;
import o.ICustomTabsService;
import o._BOUNDARY;

/* JADX INFO: loaded from: classes3.dex */
public final class R {

    public static final class string {
        private static final byte[] $$c = {97, 91, 47, 88};
        private static final int $$d = PsExtractor.PRIVATE_STREAM_1;
        private static int $10 = 0;
        private static int $11 = 1;
        private static final byte[] $$a = {66, -19, -32, -78, Ascii.DC2, 9, 2, -18, 10};
        private static final int $$b = PsExtractor.VIDEO_STREAM_MASK;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private static int IsEnabledMessage = -1358414397;
        private static int[] ColorUtilsCompanion = {1575303026, 1589300538, 1734624835, -1406991981, 1414149438, -859052533, 1010347826, 781690636, -1326167092, 467273122, 1484556518, -663176646, -1687056835, -1772598009, 752930772, -1785051449, -1592607998, 529831970};

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(short r5, byte r6, short r7) {
            /*
                int r5 = r5 + 70
                int r7 = r7 * 3
                int r0 = 1 - r7
                int r6 = r6 + 4
                byte[] r1 = br.com.xpinc.plugin.package_info.R.string.$$c
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L14
                r4 = r7
                r3 = r2
                goto L26
            L14:
                r3 = r2
            L15:
                int r6 = r6 + 1
                byte r4 = (byte) r5
                r0[r3] = r4
                if (r3 != r7) goto L22
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L22:
                r4 = r1[r6]
                int r3 = r3 + 1
            L26:
                int r5 = r5 + r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.package_info.R.string.$$e(short, byte, short):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void c(int r6, short r7, int r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 32
                int r6 = 114 - r6
                int r0 = 4 - r8
                int r7 = r7 * 3
                int r7 = r7 + 4
                byte[] r1 = br.com.xpinc.plugin.package_info.R.string.$$a
                byte[] r0 = new byte[r0]
                int r8 = 3 - r8
                r2 = 0
                if (r1 != 0) goto L17
                r6 = r7
                r4 = r8
                r3 = r2
                goto L2c
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L25:
                r4 = r1[r7]
                int r3 = r3 + 1
                r5 = r7
                r7 = r6
                r6 = r5
            L2c:
                int r4 = -r4
                int r7 = r7 + r4
                int r6 = r6 + 1
                int r7 = r7 + 5
                r5 = r7
                r7 = r6
                r6 = r5
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.package_info.R.string.c(int, short, int, java.lang.Object[]):void");
        }

        private static void a(int i, boolean z, int i2, int i3, char[] cArr, Object[] objArr) throws Throwable {
            int i4;
            float f;
            Object obj;
            char[] cArr2;
            Object obj2;
            int i5 = 2 % 2;
            _BOUNDARY _boundary = new _BOUNDARY();
            char[] cArr3 = new char[i];
            _boundary.FlutterError = 0;
            while (true) {
                i4 = 1215721483;
                f = 0.0f;
                obj = null;
                if (_boundary.FlutterError >= i) {
                    break;
                }
                _boundary.IsEnabledMessageCompanion = cArr[_boundary.FlutterError];
                cArr3[_boundary.FlutterError] = (char) (i3 + _boundary.IsEnabledMessageCompanion);
                int i6 = _boundary.FlutterError;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i6]), Integer.valueOf(IsEnabledMessage)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-328836394);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2516, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 40, 399886098, false, "z", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    try {
                        Object[] objArr3 = {_boundary, _boundary};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1215721483);
                        if (objColorUtils2 == null) {
                            byte b = (byte) 0;
                            byte b2 = (byte) (b - 1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.normalizeMetaState(0), 2348 - View.MeasureSpec.makeMeasureSpec(0, 0), 42 - TextUtils.getTrimmedLength(""), -1278874161, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objColorUtils2).invoke(null, objArr3);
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
            }
            if (i2 > 0) {
                int i7 = $10 + 13;
                $11 = i7 % 128;
                int i8 = i7 % 2;
                _boundary.ColorUtils = i2;
                char[] cArr4 = new char[i];
                System.arraycopy(cArr3, 0, cArr4, 0, i);
                System.arraycopy(cArr4, 0, cArr3, i - _boundary.ColorUtils, _boundary.ColorUtils);
                System.arraycopy(cArr4, _boundary.ColorUtils, cArr3, 0, i - _boundary.ColorUtils);
            }
            if (z) {
                int i9 = $10 + 73;
                $11 = i9 % 128;
                if (i9 % 2 == 0) {
                    cArr2 = new char[i];
                    _boundary.FlutterError = 1;
                } else {
                    cArr2 = new char[i];
                    _boundary.FlutterError = 0;
                }
                while (_boundary.FlutterError < i) {
                    int i10 = $10 + 9;
                    $11 = i10 % 128;
                    if (i10 % 2 == 0) {
                        cArr2[_boundary.FlutterError] = cArr3[_boundary.FlutterError + i];
                        try {
                            Object[] objArr4 = {_boundary, _boundary};
                            Object objColorUtils3 = ICustomTabsService.ColorUtils(i4);
                            if (objColorUtils3 == null) {
                                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                                int jumpTapTimeout = 2348 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                                int i11 = 42 - (PointF.length(f, f) > f ? 1 : (PointF.length(f, f) == f ? 0 : -1));
                                byte b3 = (byte) 0;
                                byte b4 = (byte) (b3 - 1);
                                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, jumpTapTimeout, i11, -1278874161, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                            }
                            ((Method) objColorUtils3).invoke(obj, objArr4);
                            obj2 = obj;
                        } catch (Throwable th3) {
                            Throwable cause3 = th3.getCause();
                            if (cause3 == null) {
                                throw th3;
                            }
                            throw cause3;
                        }
                    } else {
                        cArr2[_boundary.FlutterError] = cArr3[(i - _boundary.FlutterError) - 1];
                        Object[] objArr5 = {_boundary, _boundary};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(1215721483);
                        if (objColorUtils4 == null) {
                            byte b5 = (byte) 0;
                            byte b6 = (byte) (b5 - 1);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 2348 - View.combineMeasuredStates(0, 0), TextUtils.indexOf("", "") + 42, -1278874161, false, $$e(b5, b6, (byte) (b6 + 1)), new Class[]{Object.class, Object.class});
                        }
                        obj2 = null;
                        ((Method) objColorUtils4).invoke(null, objArr5);
                    }
                    int i12 = $10 + 37;
                    $11 = i12 % 128;
                    if (i12 % 2 == 0) {
                        int i13 = 4 / 2;
                    }
                    obj = obj2;
                    i4 = 1215721483;
                    f = 0.0f;
                }
                cArr3 = cArr2;
            }
            objArr[0] = new String(cArr3);
        }

        private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
            int length;
            int[] iArr2;
            int[] iArr3;
            int i2 = 2;
            int i3 = 2 % 2;
            ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr4 = ColorUtilsCompanion;
            int i4 = 503835884;
            int i5 = 16;
            int i6 = 1;
            char c = 0;
            if (iArr4 != null) {
                int length2 = iArr4.length;
                int[] iArr5 = new int[length2];
                int i7 = 0;
                while (i7 < length2) {
                    int i8 = $10 + 103;
                    $11 = i8 % 128;
                    if (i8 % i2 == 0) {
                        try {
                            Object[] objArr2 = new Object[1];
                            objArr2[c] = Integer.valueOf(iArr4[i7]);
                            Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                            if (objColorUtils == null) {
                                byte b = (byte) (-1);
                                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTapTimeout() >> i5), (ViewConfiguration.getFadingEdgeLength() >> 16) + 2885, 41 - TextUtils.indexOf("", ""), -441159384, false, $$e((byte) ($$d & 99), b, (byte) (b + 1)), new Class[]{Integer.TYPE});
                            }
                            iArr5[i7] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                            i7 %= 0;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    } else {
                        Object[] objArr3 = {Integer.valueOf(iArr4[i7])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                        if (objColorUtils2 == null) {
                            byte b2 = (byte) (-1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 2885 - View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.getMode(0) + 41, -441159384, false, $$e((byte) ($$d & 99), b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
                        }
                        iArr5[i7] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                        i7++;
                    }
                    i2 = 2;
                    i4 = 503835884;
                    i5 = 16;
                    c = 0;
                }
                iArr4 = iArr5;
            }
            int length3 = iArr4.length;
            int[] iArr6 = new int[length3];
            int[] iArr7 = ColorUtilsCompanion;
            if (iArr7 != null) {
                int i9 = $11 + 35;
                $10 = i9 % 128;
                if (i9 % 2 != 0) {
                    length = iArr7.length;
                    iArr2 = new int[length];
                } else {
                    length = iArr7.length;
                    iArr2 = new int[length];
                }
                int i10 = 0;
                while (i10 < length) {
                    Object[] objArr4 = new Object[i6];
                    objArr4[0] = Integer.valueOf(iArr7[i10]);
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(503835884);
                    if (objColorUtils3 == null) {
                        iArr3 = iArr7;
                        byte b3 = (byte) (-1);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getWindowTouchSlop() >> 8), 2885 - TextUtils.indexOf("", "", 0, 0), 42 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), -441159384, false, $$e((byte) ($$d & 99), b3, (byte) (b3 + 1)), new Class[]{Integer.TYPE});
                    } else {
                        iArr3 = iArr7;
                    }
                    iArr2[i10] = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                    i10++;
                    iArr7 = iArr3;
                    i6 = 1;
                }
                int i11 = $10 + 67;
                $11 = i11 % 128;
                int i12 = i11 % 2;
                iArr7 = iArr2;
            }
            System.arraycopy(iArr7, 0, iArr6, 0, length3);
            iCustomTabsCallback.ColorUtilsCompanion = 0;
            while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
                int i13 = $10 + 55;
                $11 = i13 % 128;
                int i14 = i13 % 2;
                cArr[0] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
                cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
                cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
                cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
                iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
                iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
                ICustomTabsCallback.IsEnabledMessageCompanion(iArr6);
                int i15 = 0;
                for (int i16 = 16; i15 < i16; i16 = 16) {
                    int i17 = $10 + 83;
                    $11 = i17 % 128;
                    int i18 = i17 % 2;
                    iCustomTabsCallback.FlutterError ^= iArr6[i15];
                    try {
                        Object[] objArr5 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(1963206936);
                        if (objColorUtils4 == null) {
                            byte b4 = (byte) (-1);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetAfter("", 0), 3547 - Color.argb(0, 0, 0, 0), 21 - (ViewConfiguration.getDoubleTapTimeout() >> 16), -1900563236, false, $$e((byte) ($$d & 107), b4, (byte) (b4 + 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                        iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                        iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                        i15++;
                        int i19 = $11 + 31;
                        $10 = i19 % 128;
                        int i20 = i19 % 2;
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                }
                int i21 = iCustomTabsCallback.FlutterError;
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = i21;
                iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr6[16];
                iCustomTabsCallback.FlutterError ^= iArr6[17];
                int i22 = iCustomTabsCallback.FlutterError;
                int i23 = iCustomTabsCallback.IsEnabledMessageCompanion;
                cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
                cArr[1] = (char) iCustomTabsCallback.FlutterError;
                cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
                cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
                ICustomTabsCallback.IsEnabledMessageCompanion(iArr6);
                cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
                cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
                cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
                cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
                Object[] objArr6 = {iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1478229478);
                if (objColorUtils5 == null) {
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", ""), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 131, 23 - ((byte) KeyEvent.getModifierMetaStateMask()), 1549246430, false, "n", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
            }
            objArr[0] = new String(cArr2, 0, i);
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1638)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:310)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] IsEnabledMessage$4d75375(int r68, java.lang.Object r69) {
            /*
                Method dump skipped, instruction units count: 18822
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.package_info.R.string.IsEnabledMessage$4d75375(int, java.lang.Object):java.lang.Object[]");
        }

        private string() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class styleable {
        private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
        public static final int[] ColorUtilsCompanion = {br.com.rico.mobile.R.attr.activityAction, br.com.rico.mobile.R.attr.activityName};
        public static final int[] ColorUtils = {br.com.rico.mobile.R.attr.alwaysExpand, br.com.rico.mobile.R.attr.tag};
        public static final int[] IsEnabledMessage = {br.com.rico.mobile.R.attr.queryPatterns, br.com.rico.mobile.R.attr.shortcutMatchRequired};
        public static final int[] IsEnabledMessageCompanion = {android.R.attr.color, android.R.attr.alpha, android.R.attr.lStar, br.com.rico.mobile.R.attr.alpha, br.com.rico.mobile.R.attr.lStar};
        public static final int[] FlutterError = {br.com.rico.mobile.R.attr.fontProviderAuthority, br.com.rico.mobile.R.attr.fontProviderCerts, br.com.rico.mobile.R.attr.fontProviderFetchStrategy, br.com.rico.mobile.R.attr.fontProviderFetchTimeout, br.com.rico.mobile.R.attr.fontProviderPackage, br.com.rico.mobile.R.attr.fontProviderQuery, br.com.rico.mobile.R.attr.fontProviderSystemFontFamily};
        public static final int[] WakelockPlusApiCompanion = {android.R.attr.font, android.R.attr.fontWeight, android.R.attr.fontStyle, android.R.attr.ttcIndex, android.R.attr.fontVariationSettings, br.com.rico.mobile.R.attr.font, br.com.rico.mobile.R.attr.fontStyle, br.com.rico.mobile.R.attr.fontVariationSettings, br.com.rico.mobile.R.attr.fontWeight, br.com.rico.mobile.R.attr.ttcIndex};
        public static final int[] Messages_gKt = {android.R.attr.name, android.R.attr.id, android.R.attr.tag};
        public static final int[] ToggleMessage = {android.R.attr.name, android.R.attr.tag};
        public static final int[] ToggleMessageCompanion = {android.R.attr.startColor, android.R.attr.endColor, android.R.attr.type, android.R.attr.centerX, android.R.attr.centerY, android.R.attr.gradientRadius, android.R.attr.tileMode, android.R.attr.centerColor, android.R.attr.startX, android.R.attr.startY, android.R.attr.endX, android.R.attr.endY};
        public static final int[] WakelockPlusApi = {android.R.attr.color, android.R.attr.offset};
        public static final int[] ArtificialStackFrames = {br.com.rico.mobile.R.attr.primaryActivityName, br.com.rico.mobile.R.attr.secondaryActivityAction, br.com.rico.mobile.R.attr.secondaryActivityName};
        public static final int[] WakelockPlusApiCompanioncodec2 = {br.com.rico.mobile.R.attr.animationBackgroundColor, br.com.rico.mobile.R.attr.clearTop, br.com.rico.mobile.R.attr.finishPrimaryWithSecondary, br.com.rico.mobile.R.attr.finishSecondaryWithPrimary, br.com.rico.mobile.R.attr.splitLayoutDirection, br.com.rico.mobile.R.attr.splitMaxAspectRatioInLandscape, br.com.rico.mobile.R.attr.splitMaxAspectRatioInPortrait, br.com.rico.mobile.R.attr.splitMinHeightDp, br.com.rico.mobile.R.attr.splitMinSmallestWidthDp, br.com.rico.mobile.R.attr.splitMinWidthDp, br.com.rico.mobile.R.attr.splitRatio, br.com.rico.mobile.R.attr.tag};
        public static final int[] WakelockPlusApiCodec = {br.com.rico.mobile.R.attr.animationBackgroundColor, br.com.rico.mobile.R.attr.finishPrimaryWithPlaceholder, br.com.rico.mobile.R.attr.placeholderActivityName, br.com.rico.mobile.R.attr.splitLayoutDirection, br.com.rico.mobile.R.attr.splitMaxAspectRatioInLandscape, br.com.rico.mobile.R.attr.splitMaxAspectRatioInPortrait, br.com.rico.mobile.R.attr.splitMinHeightDp, br.com.rico.mobile.R.attr.splitMinSmallestWidthDp, br.com.rico.mobile.R.attr.splitMinWidthDp, br.com.rico.mobile.R.attr.splitRatio, br.com.rico.mobile.R.attr.stickyPlaceholder, br.com.rico.mobile.R.attr.tag};
        private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 57 % 128;

        private styleable() {
        }

        static {
            if (57 % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class anim {
        private anim() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class animator {
        private animator() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class attr {
        private attr() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class color {
        private color() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class dimen {
        private dimen() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class drawable {
        private drawable() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class id {
        private id() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class integer {
        private integer() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class layout {
        private layout() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class style {
        private style() {
        }
    }

    private R() {
    }
}
