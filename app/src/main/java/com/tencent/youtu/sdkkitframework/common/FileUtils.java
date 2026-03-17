package com.tencent.youtu.sdkkitframework.common;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.common.base.Ascii;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes10.dex */
public class FileUtils {
    public static String TAG = "FileUtils";
    private static final byte[] $$d = {67, 42, 120, -124, 37, -10, -4, -4, -36, Ascii.CAN, -18, -4, 0};
    private static final int $$e = 78;
    private static final byte[] $$a = {46, -25, -75, 77, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 41, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 42, 38, 3, -4, 10, -2, 3, Ascii.DC4, -29, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, 3, Ascii.DC4, -44, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, PSSSigner.TRAILER_IMPLICIT};
    private static final int $$b = 124;
    public static Map<String, String> mLoadedLibrary = new HashMap();

    public FileUtils() {
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 2
            int r0 = r6 + 10
            byte[] r1 = com.tencent.youtu.sdkkitframework.common.FileUtils.$$d
            int r7 = r7 * 4
            int r7 = r7 + 4
            int r8 = r8 * 4
            int r8 = 67 - r8
            byte[] r0 = new byte[r0]
            int r6 = r6 + 9
            r2 = 0
            if (r1 != 0) goto L19
            r3 = r6
            r8 = r7
            r4 = r2
            goto L31
        L19:
            r3 = r2
        L1a:
            r5 = r8
            r8 = r7
            r7 = r5
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L2c
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L2c:
            r3 = r1[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L31:
            int r7 = r7 + 1
            int r8 = r8 + r3
            int r8 = r8 + 7
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.common.FileUtils.a(short, byte, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.tencent.youtu.sdkkitframework.common.FileUtils.$$a
            int r6 = 108 - r6
            int r1 = r7 + 10
            int r8 = r8 + 4
            byte[] r1 = new byte[r1]
            int r7 = r7 + 9
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r8
            r4 = r2
            goto L29
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L20
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L20:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L29:
            int r8 = r8 + r6
            int r6 = r3 + 1
            int r8 = r8 + (-5)
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.common.FileUtils.b(short, int, byte, java.lang.Object[]):void");
    }

    public static boolean copyAsset(AssetManager assetManager, String str, String str2) {
        try {
            InputStream inputStreamOpen = assetManager.open(str);
            new File(str2).createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            copyFile(inputStreamOpen, fileOutputStream);
            inputStreamOpen.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static File createFile(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        sb.append(File.separator);
        sb.append(str2);
        sb.append(File.separator);
        File file = new File(sb.toString());
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file.getPath());
        sb2.append(File.separator);
        sb2.append(str);
        File file2 = new File(sb2.toString());
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return file2;
    }

    public static void loadLibrary(String str) throws Throwable {
        if (mLoadedLibrary.get(str) == null) {
            String str2 = TAG;
            StringBuilder sb = new StringBuilder("[YTUtils.loadLibrary] ");
            sb.append(System.getProperty("java.library.path"));
            YtLogger.i(str2, sb.toString());
            ClassLoader classLoader = FileUtils.class.getClassLoader();
            try {
                Object[] objArr = {-814379782};
                Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getCapsMode("", 0, 0), (ViewConfiguration.getTouchSlop() >> 8) + 1392, 32 - TextUtils.indexOf((CharSequence) "", '0'), -1455413996, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr2 = {str, classLoader, false, 506210233, ((Constructor) objColorUtils).newInstance(objArr), 506210233};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                if (objColorUtils2 == null) {
                    char threadPriority = (char) (49854 - ((Process.getThreadPriority(0) + 20) >> 6));
                    int i = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1252;
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 38;
                    byte b = $$d[12];
                    byte b2 = b;
                    Object[] objArr3 = new Object[1];
                    a(b, b2, b2, objArr3);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, i, iMakeMeasureSpec, -216771030, false, (String) objArr3[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.green(0), 456 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), KeyEvent.getDeadChar(0, 0) + 58), Integer.TYPE});
                }
                Object[] objArr4 = (Object[]) ((Method) objColorUtils2).invoke(null, objArr2);
                if (((int[]) objArr4[0])[0] != ((int[]) objArr4[1])[0]) {
                    ArrayList arrayList = new ArrayList();
                    String[] strArr = (String[]) objArr4[2];
                    if (strArr != null) {
                        for (String str3 : strArr) {
                            arrayList.add(str3);
                        }
                    }
                }
                try {
                    byte[] bArr = $$a;
                    byte b3 = (byte) (-bArr[11]);
                    byte b4 = (byte) 0;
                    Object[] objArr5 = new Object[1];
                    b(b3, (byte) (b3 + 5), b4, objArr5);
                    Class<?> cls = Class.forName((String) objArr5[0]);
                    Object[] objArr6 = new Object[1];
                    b((byte) (-bArr[11]), bArr[16], (byte) (-bArr[6]), objArr6);
                    Class<?> cls2 = Class.forName((String) objArr6[0]);
                    byte b5 = (byte) (-bArr[11]);
                    byte b6 = bArr[38];
                    int i2 = $$b;
                    Object[] objArr7 = new Object[1];
                    b(b5, b6, (byte) (i2 & 167), objArr7);
                    Class<?> cls3 = Class.forName((String) objArr7[0]);
                    byte b7 = bArr[33];
                    byte b8 = (byte) (b7 - 5);
                    Object[] objArr8 = new Object[1];
                    b(b7, b8, (byte) (b8 | 51), objArr8);
                    Object objInvoke = cls.getMethod((String) objArr8[0], new Class[0]).invoke(null, new Object[0]);
                    byte b9 = (byte) (i2 & 191);
                    Object[] objArr9 = new Object[1];
                    b((byte) (-bArr[11]), bArr[33], b9, objArr9);
                    Class<?> cls4 = Class.forName((String) objArr9[0]);
                    Object[] objArr10 = new Object[1];
                    b(bArr[33], (byte) (-bArr[4]), (byte) 74, objArr10);
                    Object objInvoke2 = cls4.getMethod((String) objArr10[0], new Class[0]).invoke(FileUtils.class, new Object[0]);
                    if (Build.VERSION.SDK_INT <= 24) {
                        byte b10 = (byte) (b4 + 1);
                        Object[] objArr11 = new Object[1];
                        b(b4, b10, (byte) (b10 | 86), objArr11);
                        Method declaredMethod = cls.getDeclaredMethod((String) objArr11[0], cls3, cls2);
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(objInvoke, str, objInvoke2);
                    } else {
                        Object[] objArr12 = new Object[1];
                        b(b4, (byte) (-bArr[11]), (byte) 97, objArr12);
                        Method declaredMethod2 = cls.getDeclaredMethod((String) objArr12[0], cls2, cls3);
                        declaredMethod2.setAccessible(true);
                        declaredMethod2.invoke(objInvoke, objInvoke2, str);
                    }
                    mLoadedLibrary.put(str, "loaded");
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
        }
    }

    public static StringBuilder readAssetFile(Context context, String str) throws Throwable {
        IOException e;
        Throwable th;
        StringBuilder sb = new StringBuilder("");
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open(str)));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            try {
                                bufferedReader2.close();
                                return sb;
                            } catch (IOException e2) {
                                throw new RuntimeException("IOException occurred. ", e2);
                            }
                        }
                        if (!sb.toString().equals("")) {
                            sb.append("\r\n");
                        }
                        sb.append(line);
                    } catch (IOException e3) {
                        e = e3;
                        throw new RuntimeException("IOException occurred. ", e);
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                throw new RuntimeException("IOException occurred. ", e4);
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static StringBuilder readFile(String str) throws Throwable {
        BufferedReader bufferedReader;
        File file = new File(str);
        StringBuilder sb = new StringBuilder("");
        BufferedReader bufferedReader2 = null;
        if (!file.isFile()) {
            return null;
        }
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            try {
                                bufferedReader.close();
                                return sb;
                            } catch (IOException e) {
                                throw new RuntimeException("IOException occurred. ", e);
                            }
                        }
                        if (!sb.toString().equals("")) {
                            sb.append("\r\n");
                        }
                        sb.append(line);
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader2 = bufferedReader;
                        throw new RuntimeException("IOException occurred. ", e);
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                throw new RuntimeException("IOException occurred. ", e3);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
            }
        } catch (IOException e4) {
            e = e4;
        }
    }

    public static void writeFile(File file, String str) throws Throwable {
        PrintWriter printWriter;
        PrintWriter printWriter2 = null;
        try {
            try {
                printWriter = new PrintWriter(new BufferedWriter(new FileWriter(file, true)));
                try {
                    printWriter.println(str);
                    printWriter.flush();
                    printWriter.close();
                } catch (Exception e) {
                    e = e;
                    printWriter2 = printWriter;
                    e.printStackTrace();
                    if (printWriter2 != null) {
                        printWriter2.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (printWriter != null) {
                        printWriter.close();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            printWriter = printWriter2;
        }
    }

    public static void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }
}
