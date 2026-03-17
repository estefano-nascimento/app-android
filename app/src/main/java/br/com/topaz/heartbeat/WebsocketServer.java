package br.com.topaz.heartbeat;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes2.dex */
public class WebsocketServer {
    private static final byte[] $$a;
    private static final int $$b;
    private static final byte[] $$d;
    private static final int $$e;
    private static Thread b;
    private final Context a;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(byte r5, short r6, int r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = br.com.topaz.heartbeat.WebsocketServer.$$a
            int r1 = r6 + 6
            int r7 = 105 - r7
            int r5 = 108 - r5
            byte[] r1 = new byte[r1]
            int r6 = r6 + 5
            r2 = -1
            if (r0 != 0) goto L12
            r3 = r6
            r5 = r7
            goto L29
        L12:
            r4 = r7
            r7 = r5
            r5 = r4
        L15:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r1[r2] = r3
            if (r2 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            r8[r6] = r5
            return
        L25:
            int r5 = r5 + 1
            r3 = r0[r5]
        L29:
            int r3 = -r3
            int r7 = r7 + r3
            int r7 = r7 + (-5)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.WebsocketServer.c(byte, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void d(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 2
            int r6 = 67 - r6
            int r7 = r7 * 2
            int r0 = 10 - r7
            byte[] r1 = br.com.topaz.heartbeat.WebsocketServer.$$d
            int r8 = r8 * 4
            int r8 = r8 + 4
            byte[] r0 = new byte[r0]
            int r7 = 9 - r7
            r2 = 0
            if (r1 != 0) goto L18
            r3 = r8
            r4 = r2
            goto L2f
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2f:
            int r8 = r8 + r6
            int r6 = r8 + 7
            int r8 = r3 + 1
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.WebsocketServer.d(short, int, short, java.lang.Object[]):void");
    }

    private static native void function10923(String str, String str2);

    private static native void function10924();

    static {
        byte[] bArr = {33, -77, 82, -64, 37, -10, -4, -4, -36, Ascii.CAN, -18, -4, 0};
        $$d = bArr;
        $$e = 227;
        $$a = new byte[]{Ascii.US, 10, 97, -60, 44, -2, -11, -48, 40, 4, -26, 16, 46, -67, 6, -18, 2, 52, -41, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, 4, -26, 16, 46, -67, 6, -18, 2, 52, -42, -38, -3, 4, -10, 2, -3, -20, Ascii.GS, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, -3, -20, 44, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, 68};
        $$b = 167;
        byte b2 = (byte) 0;
        try {
            Object[] objArr = new Object[1];
            c((byte) (167 & 31), b2, (byte) (b2 | 102), objArr);
            String str = (String) objArr[0];
            ClassLoader classLoader = WebsocketServer.class.getClassLoader();
            try {
                Object[] objArr2 = {-814379782};
                Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) View.getDefaultSize(0, 0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1392, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 32, -1455413996, false, null, new Class[]{Integer.TYPE});
                }
                try {
                    Object[] objArr3 = {str, classLoader, false, -320386600, ((Constructor) objColorUtils).newInstance(objArr2), -320386600};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                    if (objColorUtils2 == null) {
                        char c = (char) (49854 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                        int i = 1252 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 38;
                        byte b3 = bArr[12];
                        byte b4 = b3;
                        Object[] objArr4 = new Object[1];
                        d(b3, b4, b4, objArr4);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, i, iResolveOpacity, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 455, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 58), Integer.TYPE});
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
                        byte[] bArr2 = $$a;
                        Object[] objArr6 = new Object[1];
                        c(bArr2[16], (byte) (-bArr2[6]), bArr2[2], objArr6);
                        Class<?> cls = Class.forName((String) objArr6[0]);
                        byte b5 = bArr2[16];
                        Object[] objArr7 = new Object[1];
                        c(b5, (byte) (b5 | Ascii.CR), (byte) 81, objArr7);
                        Class<?> cls2 = Class.forName((String) objArr7[0]);
                        Object[] objArr8 = new Object[1];
                        c(bArr2[16], bArr2[1], (byte) 61, objArr8);
                        Class<?> cls3 = Class.forName((String) objArr8[0]);
                        Object[] objArr9 = new Object[1];
                        c((byte) (-bArr2[38]), bArr2[9], bArr2[12], objArr9);
                        Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                        Object[] objArr10 = new Object[1];
                        c(bArr2[16], bArr2[41], (byte) ($$b & 125), objArr10);
                        Class<?> cls4 = Class.forName((String) objArr10[0]);
                        Object[] objArr11 = new Object[1];
                        c((byte) (-bArr2[38]), (byte) (-bArr2[42]), (byte) (-bArr2[37]), objArr11);
                        Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(WebsocketServer.class, new Object[0]);
                        if (Build.VERSION.SDK_INT <= 24) {
                            Object[] objArr12 = new Object[1];
                            c(b2, (byte) (-bArr2[38]), bArr2[1], objArr12);
                            Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls3, cls2);
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(objInvoke, str, objInvoke2);
                            return;
                        }
                        Object[] objArr13 = new Object[1];
                        c(b2, bArr2[14], b2, objArr13);
                        Method declaredMethod2 = cls.getDeclaredMethod((String) objArr13[0], cls2, cls3);
                        declaredMethod2.setAccessible(true);
                        declaredMethod2.invoke(objInvoke, objInvoke2, str);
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
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public void b() {
        function10924();
    }

    public void a() {
        b(this.a);
    }

    private static void b(final Context context) {
        try {
            Thread thread = b;
            if (thread == null || !thread.isAlive()) {
                Thread thread2 = new Thread(new Runnable() { // from class: br.com.topaz.heartbeat.WebsocketServer$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebsocketServer.a(context);
                    }
                });
                b = thread2;
                thread2.setName("371a48512ca0b514afc5d7b40cdeec0b");
                b.start();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir().getAbsolutePath());
            sb.append("/8f0e5496b5e9151736447ba94ef8fc18");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.getFilesDir().getAbsolutePath());
            sb2.append("/80b54012ae57c2952f58ffce86714dcd");
            function10923(string, sb2.toString());
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public WebsocketServer(Context context) {
        this.a = context;
    }
}
