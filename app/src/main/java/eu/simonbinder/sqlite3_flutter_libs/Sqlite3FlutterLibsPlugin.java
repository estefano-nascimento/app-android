package eu.simonbinder.sqlite3_flutter_libs;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes10.dex */
public class Sqlite3FlutterLibsPlugin implements FlutterPlugin {
    private MethodChannel IsEnabledMessageCompanion;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "sqlite3_flutter_libs");
        this.IsEnabledMessageCompanion = methodChannel;
        methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: eu.simonbinder.sqlite3_flutter_libs.Sqlite3FlutterLibsPlugin.1
            private static final byte[] $$d = {96, 93, 69, 125, -37, 10, 4, 4, 36, -24, Ascii.DC2, 4, 0};
            private static final int $$e = PsExtractor.VIDEO_STREAM_MASK;
            private static final byte[] $$a = {1, -118, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.DC4, 3, 0, 2, 16, -10, -45, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 41, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 42, 38, 3, -4, 10, -2, 3, Ascii.DC4, -29, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, 3, Ascii.DC4, -44, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, PSSSigner.TRAILER_IMPLICIT};
            private static final int $$b = 106;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void a(short r5, byte r6, int r7, java.lang.Object[] r8) {
                /*
                    byte[] r0 = eu.simonbinder.sqlite3_flutter_libs.Sqlite3FlutterLibsPlugin.AnonymousClass1.$$a
                    int r7 = r7 + 4
                    int r6 = r6 + 103
                    int r1 = r5 + 7
                    byte[] r1 = new byte[r1]
                    int r5 = r5 + 6
                    r2 = 0
                    if (r0 != 0) goto L12
                    r4 = r5
                    r3 = r2
                    goto L24
                L12:
                    r3 = r2
                L13:
                    byte r4 = (byte) r6
                    r1[r3] = r4
                    if (r3 != r5) goto L20
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r1, r2)
                    r8[r2] = r5
                    return
                L20:
                    int r3 = r3 + 1
                    r4 = r0[r7]
                L24:
                    int r6 = r6 + r4
                    int r7 = r7 + 1
                    int r6 = r6 + (-5)
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: eu.simonbinder.sqlite3_flutter_libs.Sqlite3FlutterLibsPlugin.AnonymousClass1.a(short, byte, int, java.lang.Object[]):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002e). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void b(int r6, short r7, short r8, java.lang.Object[] r9) {
                /*
                    int r6 = r6 + 4
                    int r8 = r8 * 3
                    int r0 = r8 + 10
                    int r7 = r7 * 3
                    int r7 = 67 - r7
                    byte[] r1 = eu.simonbinder.sqlite3_flutter_libs.Sqlite3FlutterLibsPlugin.AnonymousClass1.$$d
                    byte[] r0 = new byte[r0]
                    int r8 = r8 + 9
                    r2 = 0
                    if (r1 != 0) goto L16
                    r3 = r8
                    r4 = r2
                    goto L2e
                L16:
                    r3 = r2
                L17:
                    int r6 = r6 + 1
                    byte r4 = (byte) r7
                    r0[r3] = r4
                    if (r3 != r8) goto L26
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r0, r2)
                    r9[r2] = r6
                    return
                L26:
                    int r3 = r3 + 1
                    r4 = r1[r6]
                    r5 = r3
                    r3 = r7
                    r7 = r4
                    r4 = r5
                L2e:
                    int r7 = -r7
                    int r3 = r3 + r7
                    int r7 = r3 + 7
                    r3 = r4
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: eu.simonbinder.sqlite3_flutter_libs.Sqlite3FlutterLibsPlugin.AnonymousClass1.b(int, short, short, java.lang.Object[]):void");
            }

            @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
            public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                try {
                    byte b = $$a[5];
                    Object[] objArr = new Object[1];
                    a(b, r3[106], b, objArr);
                    String str = (String) objArr[0];
                    ClassLoader classLoader = AnonymousClass1.class.getClassLoader();
                    try {
                        Object[] objArr2 = {-814379782};
                        Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                        if (objColorUtils == null) {
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTouchSlop() >> 8), ((Process.getThreadPriority(0) + 20) >> 6) + 1392, 32 - ExpandableListView.getPackedPositionChild(0L), -1455413996, false, null, new Class[]{Integer.TYPE});
                        }
                        try {
                            Object[] objArr3 = {str, classLoader, false, 1118997517, ((Constructor) objColorUtils).newInstance(objArr2), 1118997517};
                            Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                            if (objColorUtils2 == null) {
                                char size = (char) (49854 - View.MeasureSpec.getSize(0));
                                int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 1253;
                                int i = 38 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                                byte b2 = $$d[12];
                                byte b3 = (byte) (b2 - 1);
                                byte b4 = b2;
                                Object[] objArr4 = new Object[1];
                                b(b3, b4, b4, objArr4);
                                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(size, touchSlop, i, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), View.resolveSize(0, 0) + 455, 57 - MotionEvent.axisFromString("")), Integer.TYPE});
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
                                byte[] bArr = $$a;
                                Object[] objArr6 = new Object[1];
                                a(bArr[59], bArr[4], bArr[44], objArr6);
                                Class<?> cls = Class.forName((String) objArr6[0]);
                                Object[] objArr7 = new Object[1];
                                a((byte) 14, bArr[4], bArr[105], objArr7);
                                Class<?> cls2 = Class.forName((String) objArr7[0]);
                                Object[] objArr8 = new Object[1];
                                a(bArr[24], bArr[4], bArr[55], objArr8);
                                Class<?> cls3 = Class.forName((String) objArr8[0]);
                                byte b5 = bArr[4];
                                byte b6 = bArr[5];
                                Object[] objArr9 = new Object[1];
                                a(b5, b6, (byte) (b6 | 57), objArr9);
                                Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                                Object[] objArr10 = new Object[1];
                                a(bArr[43], bArr[4], (byte) ($$b & 471), objArr10);
                                Class<?> cls4 = Class.forName((String) objArr10[0]);
                                byte b7 = (byte) (bArr[43] - 1);
                                byte b8 = bArr[5];
                                Object[] objArr11 = new Object[1];
                                a(b7, b8, (byte) (b8 | 80), objArr11);
                                Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(AnonymousClass1.class, new Object[0]);
                                if (Build.VERSION.SDK_INT <= 24) {
                                    byte b9 = (byte) (-bArr[10]);
                                    byte b10 = bArr[39];
                                    Object[] objArr12 = new Object[1];
                                    a(b9, b10, (byte) (b10 | 88), objArr12);
                                    Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls3, cls2);
                                    declaredMethod.setAccessible(true);
                                    declaredMethod.invoke(objInvoke, str, objInvoke2);
                                } else {
                                    byte b11 = bArr[39];
                                    byte b12 = b11;
                                    Object[] objArr13 = new Object[1];
                                    a(b11, b12, (byte) (b12 | 98), objArr13);
                                    Method declaredMethod2 = cls.getDeclaredMethod((String) objArr13[0], cls2, cls3);
                                    declaredMethod2.setAccessible(true);
                                    declaredMethod2.invoke(objInvoke, objInvoke2, str);
                                }
                                result.success(null);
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
                } catch (Throwable th3) {
                    result.error(th3.toString(), null, null);
                }
            }
        });
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.IsEnabledMessageCompanion;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
            this.IsEnabledMessageCompanion = null;
        }
    }
}
