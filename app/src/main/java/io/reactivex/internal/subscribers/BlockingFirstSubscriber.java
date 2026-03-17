package io.reactivex.internal.subscribers;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Method;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;
import o._CREATION;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingFirstSubscriber<T> extends BlockingBaseSubscriber<T> {
    private static final byte[] $$c = {88, ByteSourceJsonBootstrapper.UTF8_BOM_2, -118, -78};
    private static final int $$d = 84;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {125, 60, 78, -16, 44, -44, 43, -11, 3, Ascii.FF, -5, 1, -21, Ascii.SUB, 16, 2, -16, 8, 0, -32, 46, 0, 5, -13, Ascii.SI, -3, 8, 1, 46, -1, 5, 5, -27, 33, -9, 5, 9, -46, 46, 0, 5, -13, Ascii.SI, -3, 8, 1, Ascii.EM, -3, -11, -2, 5};
    private static final int $$b = 108;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private static char IsEnabledMessageCompanion = 23809;
    private static char WakelockPlusApi = 31757;
    private static char ToggleMessage = 26331;
    private static char ToggleMessageCompanion = 26916;
    private static char[] Messages_gKt = {7791, 7738, 7736, 7734, 7734, 7706, 7693, 7729, 7737, 7729, 7726, 7728, 7731, 7723, 7694, 7777, 7685, 7730, 7739, 7742, 7724, 7725, 7715, 7842, 7840, 7860, 7826, 7865, 8028, 8024, 8022, 7861, 7811, 8031, 8031, 7841, 8024, 8029, 7844, 8029, 7719, 7859, 7859, 7867, 7869, 7856, 7862, 7789, 7743, 7737, 7724, 7871, 7861, 7869, 7815, 7866, 7864, 7749, 7692, 7689, 7784, 7790, 7692, 7732, 7737, 7729, 7806, 7706, 8000, 8005, 8016, 8011, 8004, 8026, 8020, 8010, 7823, 8024, 8007, 8024, 8019, 8011, 8014, 8005, 8024, 8011, 8020, 8015, 8020, 7862, 8011, 8016, 8024, 7849, 8000, 8020, 7858, 7823, 7801, 7710, 7708, 7709, 7695, 7786, 7724, 7734, 7743, 7694, 7688, 7729, 7735, 7743, 7739, 7738, 7738, 7731, 7726, 7734, 7689, 7781, 7692, 7726, 7734, 7737, 7701, 7694, 7723, 7731, 7728, 7726, 7729, 7737, 7729, 7693, 7706, 7734, 7734, 7736, 7724, 7720, 7791, 7737, 7737, 7732, 7732, 7733, 7684, 7681, 7729, 7739, 7791, 7729, 7735, 7743, 7739, 7738, 7738, 7731, 7726, 7734, 7689, 7689, 7729, 7735, 7732, 7734, 7732, 7732, 7739, 7795, 7686, 7686, 7686, 7680, 7680, 7686, 7686, 7683, 7683, 7681, 7681, 7686, 7741, 7741, 7686, 7686, 7686, 7681, 7681, 7682, 7740, 7680, 7680, 7897, 7714, 7721, 7712, 7901, 7731, 7725, 7715, 7780, 7729, 7900, 7729, 7720, 7725, 7714, 7729, 7731, 7721, 7724, 7721, 7714, 7712, 7725, 7699, 7705, 7782, 7709, 7742, 7780, 7714, 7712, 7725, 7731, 7780, 7791, 7728, 7725, 7739, 7686, 7743, 7731, 7729, 7731, 7725, 7732, 7729, 7723, 7683, 7681, 7729, 7739, 7709, 7716, 7726, 7721, 7718, 7732, 7740, 7719, 7897, 7734, 7707, 7681, 7719, 7716, 7681, 7688, 7716, 7716, 7726, 7785, 7731, 7725, 7735, 7734, 7791, 7739, 7728, 7779, 7680, 7690, 7718, 7718, 7720, 7717, 7719, 7715, 7728, 7696, 7687, 7719, 7722, 7785, 7731, 7723, 7731, 7743, 7733, 7733, 7743, 7791, 7700, 7701, 7732, 7731, 7724, 7729, 7732, 7724, 7692, 7698, 7731, 7696, 7709, 7683, 7733, 7735, 7738, 7735, 7721, 7726, 7734, 7742, 7738, 7732, 7734, 7725, 7729, 7919, 7914, 7874, 7917, 7917, 7714, 7934, 7919, 7914, 7901, 7920, 7790, 7739, 7729, 7743, 7685, 7743, 7738, 7739, 7737, 7739, 7690, 7686, 7735, 7735, 7695, 7927, 7921, 7923, 7918, 7922, 7924, 7889, 7894, 7921, 7916, 7913, 7922, 7921, 7913, 7881, 7718, 7873, 7916, 7913, 7922, 7916, 7908, 7789, 7738, 7738, 7737, 7739, 7734, 7729, 7739, 7729, 7743, 7685, 7743, 7738, 7739, 7737, 7739, 7684, 7759, 7900, 8029, 8025, 8026, 7843, 8025, 8025, 7869, 7867, 7842, 8029, 8030, 7870, 7860, 8025, 7843, 8031, 8028, 7840, 8025, 7863, 7819, 7850, 8031, 7842, 8029, 7782, 7714, 7900, 7901, 7713, 7732, 7727, 7901, 7791, 7735, 7721, 7739, 7740, 7725, 7726, 7721, 7729, 7686, 7742, 7729, 7739, 7787, 7731, 7698, 7692, 7724, 7732, 7729, 7724, 7731, 7732, 7701, 7700, 7739, 7729, 7725, 7734, 7732, 7738, 7732, 7734, 7739, 7737, 7738, 7738, 7690, 7684, 7739, 7737, 7739, 7738, 7743, 7685, 7778, 7783, 7721, 7726, 7734, 7729, 7726, 7731, 7733, 7735, 7738, 7680, 7910, 7913, 7923, 7917, 7923, 7710, 7896, 7902, 7895, 7897, 7901, 7893, 7902, 7894, 7897, 7897, 7887, 7889, 7891, 7887, 7742, 7757, 7792, 7788};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r5, byte r6, byte r7) {
        /*
            int r7 = r7 + 4
            byte[] r0 = io.reactivex.internal.subscribers.BlockingFirstSubscriber.$$c
            int r6 = r6 * 3
            int r1 = 1 - r6
            int r5 = 107 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L14
            r3 = r6
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            int r7 = r7 + 1
            byte r4 = (byte) r5
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            r3 = r0[r7]
        L26:
            int r5 = r5 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscribers.BlockingFirstSubscriber.$$e(byte, byte, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0022). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 + 67
            byte[] r0 = io.reactivex.internal.subscribers.BlockingFirstSubscriber.$$a
            int r8 = 25 - r8
            int r6 = 51 - r6
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L10
            r3 = r8
            r4 = r2
            goto L22
        L10:
            r3 = r2
        L11:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L20
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L20:
            r3 = r0[r6]
        L22:
            int r7 = r7 + r3
            int r6 = r6 + 1
            int r7 = r7 + (-2)
            r3 = r4
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscribers.BlockingFirstSubscriber.a(int, byte, short, java.lang.Object[]):void");
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.FlutterError == null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 65;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                this.FlutterError = t;
                this.ColorUtils.cancel();
                countDown();
            } else {
                this.FlutterError = t;
                this.ColorUtils.cancel();
                countDown();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (this.FlutterError != null) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            int i4 = WakelockPlusApiCompanioncodec2 + 121;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = WakelockPlusApiCompanion + 61;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            int i7 = i6 % 2;
            this.IsEnabledMessage = th;
        }
        countDown();
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            cArr3[i3] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i4 = $11 + 39;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 58224;
            int i7 = i3;
            while (i7 < 16) {
                int i8 = $11 + 105;
                $10 = i8 % 128;
                int i9 = i8 % 2;
                char c = cArr3[1];
                char c2 = cArr3[i3];
                char[] cArr4 = cArr3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i6) ^ ((c2 << 4) + ((char) (((long) ToggleMessage) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(ToggleMessageCompanion)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) Color.argb(0, 0, 0, 0), 907 - (ViewConfiguration.getEdgeSlop() >> 16), 37 - View.getDefaultSize(0, 0), 418503545, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr4[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr4[0]), Integer.valueOf((cCharValue + i6) ^ ((cCharValue << 4) + ((char) (((long) IsEnabledMessageCompanion) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(WakelockPlusApi)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSize(0, 0), 907 - (Process.myTid() >> 22), (ViewConfiguration.getJumpTapTimeout() >> 16) + 37, 418503545, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i6 -= 40503;
                    i7++;
                    cArr3 = cArr4;
                    i3 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr5 = cArr3;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr5[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr5[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", ""), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 47, 27 - ((Process.getThreadPriority(0) + 20) >> 6), -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            cArr3 = cArr5;
            i3 = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    private static void c(byte[] bArr, int[] iArr, boolean z, Object[] objArr) throws Throwable {
        int i;
        int i2;
        int length;
        char[] cArr;
        int i3;
        int i4 = 2 % 2;
        _CREATION _creation = new _CREATION();
        char c = 0;
        int i5 = iArr[0];
        int i6 = iArr[1];
        int i7 = iArr[2];
        int i8 = iArr[3];
        char[] cArr2 = Messages_gKt;
        long j = 0;
        int i9 = 65427;
        if (cArr2 != null) {
            int i10 = $10 + 9;
            $11 = i10 % 128;
            if (i10 % 2 == 0) {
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
                    Object[] objArr2 = new Object[1];
                    objArr2[c] = Integer.valueOf(cArr2[i3]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        byte b = (byte) 3;
                        byte b2 = (byte) (b - 3);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)) + i9), 3081 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 40 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), -452356506, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE});
                    }
                    cArr[i3] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i3++;
                    c = 0;
                    j = 0;
                    i9 = 65427;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr;
        }
        char[] cArr3 = new char[i6];
        System.arraycopy(cArr2, i5, cArr3, 0, i6);
        if (bArr != null) {
            char[] cArr4 = new char[i6];
            _creation.FlutterError = 0;
            char c2 = 0;
            while (_creation.FlutterError < i6) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i11 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 2;
                        byte b4 = (byte) (b3 - 2);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 981 - Color.green(0), 47 - ((byte) KeyEvent.getModifierMetaStateMask()), 1245306614, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i11] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                } else {
                    int i12 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0), 220 - Color.alpha(0), 27 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i12] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[_creation.FlutterError];
                Object[] objArr5 = {_creation, _creation};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 1;
                    byte b6 = (byte) (b5 - 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 65427), TextUtils.getCapsMode("", 0, 0) + 3080, KeyEvent.keyCodeFromString("") + 40, 1584975169, false, $$e(b5, b6, (byte) (b6 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i8 > 0) {
            char[] cArr5 = new char[i6];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i6);
            int i13 = i6 - i8;
            System.arraycopy(cArr5, 0, cArr3, i13, i8);
            System.arraycopy(cArr5, i8, cArr3, 0, i13);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i6];
            while (true) {
                _creation.FlutterError = i;
                if (_creation.FlutterError >= i6) {
                    break;
                }
                int i14 = $11 + 113;
                $10 = i14 % 128;
                int i15 = i14 % 2;
                cArr6[_creation.FlutterError] = cArr3[(i6 - _creation.FlutterError) - 1];
                i = _creation.FlutterError + 1;
            }
            cArr3 = cArr6;
        }
        if (i7 > 0) {
            _creation.FlutterError = 0;
            while (_creation.FlutterError < i6) {
                int i16 = $10 + 13;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] % iArr[3]);
                    i2 = _creation.FlutterError;
                } else {
                    cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                    i2 = _creation.FlutterError + 1;
                }
                _creation.FlutterError = i2;
                int i17 = $10 + 17;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    int i18 = 3 / 5;
                }
            }
        }
        String str = new String(cArr3);
        int i19 = $11 + 1;
        $10 = i19 % 128;
        if (i19 % 2 != 0) {
            throw null;
        }
        objArr[0] = str;
    }

    /* JADX WARN: Multi-variable search skipped. Vars limit reached: 7695 (expected less than 5000) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v488 */
    /* JADX WARN: Type inference failed for: r10v490 */
    /* JADX WARN: Type inference failed for: r10v498 */
    /* JADX WARN: Type inference failed for: r10v531, types: [java.lang.Object, java.nio.LongBuffer] */
    /* JADX WARN: Type inference failed for: r10v541, types: [java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v557 */
    /* JADX WARN: Type inference failed for: r10v558 */
    /* JADX WARN: Type inference failed for: r10v559 */
    /* JADX WARN: Type inference failed for: r10v560 */
    /* JADX WARN: Type inference failed for: r10v565 */
    /* JADX WARN: Type inference failed for: r10v566 */
    /* JADX WARN: Type inference failed for: r10v568, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v569 */
    /* JADX WARN: Type inference failed for: r10v570 */
    /* JADX WARN: Type inference failed for: r10v574 */
    /* JADX WARN: Type inference failed for: r10v581 */
    /* JADX WARN: Type inference failed for: r10v632 */
    /* JADX WARN: Type inference failed for: r10v633 */
    /* JADX WARN: Type inference failed for: r10v643 */
    /* JADX WARN: Type inference failed for: r10v644 */
    /* JADX WARN: Type inference failed for: r10v645 */
    /* JADX WARN: Type inference failed for: r10v646 */
    /* JADX WARN: Type inference failed for: r10v647 */
    /* JADX WARN: Type inference failed for: r11v435, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v473 */
    /* JADX WARN: Type inference failed for: r11v474, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v477 */
    /* JADX WARN: Type inference failed for: r11v478, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v511, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v743 */
    /* JADX WARN: Type inference failed for: r12v203, types: [java.nio.LongBuffer] */
    /* JADX WARN: Type inference failed for: r14v187 */
    /* JADX WARN: Type inference failed for: r14v188 */
    /* JADX WARN: Type inference failed for: r14v189 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v45, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r14v53, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r14v54, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v95, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v13 */
    /* JADX WARN: Type inference failed for: r28v15 */
    /* JADX WARN: Type inference failed for: r28v16 */
    /* JADX WARN: Type inference failed for: r28v19 */
    /* JADX WARN: Type inference failed for: r28v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v53 */
    /* JADX WARN: Type inference failed for: r28v54 */
    /* JADX WARN: Type inference failed for: r28v55 */
    /* JADX WARN: Type inference failed for: r28v56 */
    /* JADX WARN: Type inference failed for: r28v57 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r28v8 */
    /* JADX WARN: Type inference failed for: r2v162, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v506, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v516 */
    /* JADX WARN: Type inference failed for: r2v525 */
    /* JADX WARN: Type inference failed for: r2v557, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r2v561, types: [java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v825 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v10 */
    /* JADX WARN: Type inference failed for: r31v11 */
    /* JADX WARN: Type inference failed for: r31v13 */
    /* JADX WARN: Type inference failed for: r31v14 */
    /* JADX WARN: Type inference failed for: r31v15 */
    /* JADX WARN: Type inference failed for: r31v22 */
    /* JADX WARN: Type inference failed for: r31v23 */
    /* JADX WARN: Type inference failed for: r31v24 */
    /* JADX WARN: Type inference failed for: r31v25 */
    /* JADX WARN: Type inference failed for: r31v27, types: [int] */
    /* JADX WARN: Type inference failed for: r31v28 */
    /* JADX WARN: Type inference failed for: r31v29 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v30 */
    /* JADX WARN: Type inference failed for: r31v31 */
    /* JADX WARN: Type inference failed for: r31v32 */
    /* JADX WARN: Type inference failed for: r31v33 */
    /* JADX WARN: Type inference failed for: r31v34 */
    /* JADX WARN: Type inference failed for: r31v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r31v8 */
    /* JADX WARN: Type inference failed for: r31v9 */
    /* JADX WARN: Type inference failed for: r32v17 */
    /* JADX WARN: Type inference failed for: r32v18 */
    /* JADX WARN: Type inference failed for: r32v19 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v10 */
    /* JADX WARN: Type inference failed for: r33v11 */
    /* JADX WARN: Type inference failed for: r33v12 */
    /* JADX WARN: Type inference failed for: r33v13 */
    /* JADX WARN: Type inference failed for: r33v14 */
    /* JADX WARN: Type inference failed for: r33v15 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v39 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r33v40 */
    /* JADX WARN: Type inference failed for: r33v41 */
    /* JADX WARN: Type inference failed for: r33v42 */
    /* JADX WARN: Type inference failed for: r33v5 */
    /* JADX WARN: Type inference failed for: r33v7 */
    /* JADX WARN: Type inference failed for: r33v8 */
    /* JADX WARN: Type inference failed for: r33v9 */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1 */
    /* JADX WARN: Type inference failed for: r34v10 */
    /* JADX WARN: Type inference failed for: r34v100 */
    /* JADX WARN: Type inference failed for: r34v101 */
    /* JADX WARN: Type inference failed for: r34v11 */
    /* JADX WARN: Type inference failed for: r34v12 */
    /* JADX WARN: Type inference failed for: r34v13 */
    /* JADX WARN: Type inference failed for: r34v14 */
    /* JADX WARN: Type inference failed for: r34v15 */
    /* JADX WARN: Type inference failed for: r34v17 */
    /* JADX WARN: Type inference failed for: r34v18 */
    /* JADX WARN: Type inference failed for: r34v19 */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r34v20 */
    /* JADX WARN: Type inference failed for: r34v21 */
    /* JADX WARN: Type inference failed for: r34v22 */
    /* JADX WARN: Type inference failed for: r34v23 */
    /* JADX WARN: Type inference failed for: r34v24 */
    /* JADX WARN: Type inference failed for: r34v25 */
    /* JADX WARN: Type inference failed for: r34v26 */
    /* JADX WARN: Type inference failed for: r34v27 */
    /* JADX WARN: Type inference failed for: r34v28 */
    /* JADX WARN: Type inference failed for: r34v29 */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r34v30 */
    /* JADX WARN: Type inference failed for: r34v31 */
    /* JADX WARN: Type inference failed for: r34v32 */
    /* JADX WARN: Type inference failed for: r34v33 */
    /* JADX WARN: Type inference failed for: r34v34 */
    /* JADX WARN: Type inference failed for: r34v35 */
    /* JADX WARN: Type inference failed for: r34v36 */
    /* JADX WARN: Type inference failed for: r34v37 */
    /* JADX WARN: Type inference failed for: r34v38 */
    /* JADX WARN: Type inference failed for: r34v39 */
    /* JADX WARN: Type inference failed for: r34v4 */
    /* JADX WARN: Type inference failed for: r34v40 */
    /* JADX WARN: Type inference failed for: r34v41 */
    /* JADX WARN: Type inference failed for: r34v42 */
    /* JADX WARN: Type inference failed for: r34v43 */
    /* JADX WARN: Type inference failed for: r34v44 */
    /* JADX WARN: Type inference failed for: r34v45 */
    /* JADX WARN: Type inference failed for: r34v46 */
    /* JADX WARN: Type inference failed for: r34v47 */
    /* JADX WARN: Type inference failed for: r34v48 */
    /* JADX WARN: Type inference failed for: r34v49 */
    /* JADX WARN: Type inference failed for: r34v50 */
    /* JADX WARN: Type inference failed for: r34v51 */
    /* JADX WARN: Type inference failed for: r34v52 */
    /* JADX WARN: Type inference failed for: r34v53 */
    /* JADX WARN: Type inference failed for: r34v54 */
    /* JADX WARN: Type inference failed for: r34v55 */
    /* JADX WARN: Type inference failed for: r34v56 */
    /* JADX WARN: Type inference failed for: r34v57 */
    /* JADX WARN: Type inference failed for: r34v58 */
    /* JADX WARN: Type inference failed for: r34v59 */
    /* JADX WARN: Type inference failed for: r34v6 */
    /* JADX WARN: Type inference failed for: r34v60 */
    /* JADX WARN: Type inference failed for: r34v61 */
    /* JADX WARN: Type inference failed for: r34v62 */
    /* JADX WARN: Type inference failed for: r34v63 */
    /* JADX WARN: Type inference failed for: r34v64 */
    /* JADX WARN: Type inference failed for: r34v65 */
    /* JADX WARN: Type inference failed for: r34v66 */
    /* JADX WARN: Type inference failed for: r34v67 */
    /* JADX WARN: Type inference failed for: r34v68 */
    /* JADX WARN: Type inference failed for: r34v69 */
    /* JADX WARN: Type inference failed for: r34v7 */
    /* JADX WARN: Type inference failed for: r34v70 */
    /* JADX WARN: Type inference failed for: r34v71 */
    /* JADX WARN: Type inference failed for: r34v72 */
    /* JADX WARN: Type inference failed for: r34v73 */
    /* JADX WARN: Type inference failed for: r34v74 */
    /* JADX WARN: Type inference failed for: r34v75 */
    /* JADX WARN: Type inference failed for: r34v76 */
    /* JADX WARN: Type inference failed for: r34v77 */
    /* JADX WARN: Type inference failed for: r34v78 */
    /* JADX WARN: Type inference failed for: r34v79 */
    /* JADX WARN: Type inference failed for: r34v8 */
    /* JADX WARN: Type inference failed for: r34v80 */
    /* JADX WARN: Type inference failed for: r34v82, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r34v83 */
    /* JADX WARN: Type inference failed for: r34v84 */
    /* JADX WARN: Type inference failed for: r34v85 */
    /* JADX WARN: Type inference failed for: r34v86 */
    /* JADX WARN: Type inference failed for: r34v87 */
    /* JADX WARN: Type inference failed for: r34v88 */
    /* JADX WARN: Type inference failed for: r34v89 */
    /* JADX WARN: Type inference failed for: r34v90 */
    /* JADX WARN: Type inference failed for: r34v91 */
    /* JADX WARN: Type inference failed for: r34v92 */
    /* JADX WARN: Type inference failed for: r34v93 */
    /* JADX WARN: Type inference failed for: r34v94 */
    /* JADX WARN: Type inference failed for: r34v95 */
    /* JADX WARN: Type inference failed for: r34v96 */
    /* JADX WARN: Type inference failed for: r34v97 */
    /* JADX WARN: Type inference failed for: r34v98 */
    /* JADX WARN: Type inference failed for: r34v99 */
    /* JADX WARN: Type inference failed for: r3v93, types: [int[]] */
    /* JADX WARN: Type inference failed for: r4v121, types: [int] */
    /* JADX WARN: Type inference failed for: r4v123 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [int] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v362 */
    /* JADX WARN: Type inference failed for: r4v371 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v406, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r4v41, types: [int] */
    /* JADX WARN: Type inference failed for: r4v424, types: [java.nio.LongBuffer[]] */
    /* JADX WARN: Type inference failed for: r4v425 */
    /* JADX WARN: Type inference failed for: r4v428 */
    /* JADX WARN: Type inference failed for: r4v429 */
    /* JADX WARN: Type inference failed for: r4v440, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r4v459 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v691 */
    /* JADX WARN: Type inference failed for: r4v692 */
    /* JADX WARN: Type inference failed for: r4v693 */
    /* JADX WARN: Type inference failed for: r4v694 */
    /* JADX WARN: Type inference failed for: r4v697 */
    /* JADX WARN: Type inference failed for: r4v698 */
    /* JADX WARN: Type inference failed for: r4v699 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v77, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v98 */
    /* JADX WARN: Type inference failed for: r5v111, types: [java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v643, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r5v662, types: [android.security.keystore.KeyGenParameterSpec$Builder] */
    /* JADX WARN: Type inference failed for: r6v111, types: [int[]] */
    /* JADX WARN: Type inference failed for: r6v125 */
    /* JADX WARN: Type inference failed for: r6v162 */
    /* JADX WARN: Type inference failed for: r6v163, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v165, types: [int[]] */
    /* JADX WARN: Type inference failed for: r6v167 */
    /* JADX WARN: Type inference failed for: r6v168 */
    /* JADX WARN: Type inference failed for: r6v169, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v28, types: [int[]] */
    /* JADX WARN: Type inference failed for: r6v456 */
    /* JADX WARN: Type inference failed for: r6v504 */
    /* JADX WARN: Type inference failed for: r6v505 */
    /* JADX WARN: Type inference failed for: r6v511 */
    /* JADX WARN: Type inference failed for: r6v512 */
    /* JADX WARN: Type inference failed for: r6v517 */
    /* JADX WARN: Type inference failed for: r6v52, types: [int[]] */
    /* JADX WARN: Type inference failed for: r6v82 */
    /* JADX WARN: Type inference failed for: r6v83 */
    /* JADX WARN: Type inference failed for: r6v856 */
    /* JADX WARN: Type inference failed for: r6v857 */
    /* JADX WARN: Type inference failed for: r6v858 */
    /* JADX WARN: Type inference failed for: r6v859 */
    /* JADX WARN: Type inference failed for: r6v860 */
    /* JADX WARN: Type inference failed for: r6v861 */
    /* JADX WARN: Type inference failed for: r6v862 */
    /* JADX WARN: Type inference failed for: r6v863 */
    /* JADX WARN: Type inference failed for: r6v98 */
    /* JADX WARN: Type inference failed for: r6v99 */
    /* JADX WARN: Type inference failed for: r7v384, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v405, types: [java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v509 */
    /* JADX WARN: Type inference failed for: r7v510, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v511 */
    /* JADX WARN: Type inference failed for: r7v517 */
    /* JADX WARN: Type inference failed for: r7v525, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r7v526 */
    /* JADX WARN: Type inference failed for: r7v528 */
    /* JADX WARN: Type inference failed for: r7v529 */
    /* JADX WARN: Type inference failed for: r7v530, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v554 */
    /* JADX WARN: Type inference failed for: r7v555, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v565 */
    /* JADX WARN: Type inference failed for: r7v596 */
    /* JADX WARN: Type inference failed for: r7v597 */
    /* JADX WARN: Type inference failed for: r7v598 */
    /* JADX WARN: Type inference failed for: r7v599 */
    /* JADX WARN: Type inference failed for: r7v600 */
    /* JADX WARN: Type inference failed for: r7v601 */
    /* JADX WARN: Type inference failed for: r7v72, types: [java.lang.Object, java.nio.LongBuffer] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v220 */
    /* JADX WARN: Type inference failed for: r8v221, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v507 */
    /* JADX WARN: Type inference failed for: r9v245, types: [java.lang.Object, java.nio.LongBuffer] */
    /* JADX WARN: Type inference failed for: r9v247, types: [java.lang.Object, java.nio.LongBuffer] */
    /* JADX WARN: Type inference failed for: r9v31, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v37, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v560 */
    /* JADX WARN: Type inference failed for: r9v65, types: [java.lang.reflect.Method] */
    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1638)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:310)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] IsEnabledMessageCompanion(android.content.Context r63, java.lang.String[] r64, int r65, int r66, int r67) {
        /*
            Method dump skipped, instruction units count: 26988
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.subscribers.BlockingFirstSubscriber.IsEnabledMessageCompanion(android.content.Context, java.lang.String[], int, int, int):java.lang.Object[]");
    }
}
