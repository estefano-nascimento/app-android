package androidx.window.core;

import androidx.window.extensions.WindowExtensionsProvider;
import com.google.common.base.Ascii;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/window/core/ExtensionsUtil;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "getSafeVendorApiLevel", "()I", "safeVendorApiLevel"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ExtensionsUtil {
    private static final byte[] $$a = {83, 112, 69, 120, Ascii.CR, -10, Ascii.SO, -3, -6, -5, Ascii.DC4, -74, 73, -14, 5, -10, Ascii.VT, 8, -73, 53, Ascii.FF, 3, -13, -55, Ascii.DC4, 51, -12, 3, -8, -33, 44, -1, -8, 3, -2, 5, 5, 1, -19, Ascii.CR, -11, 2, -2, Ascii.SI, -30, Ascii.SI, Ascii.CR, -9, -3, 3, -6, -2, 19, -11, 6, -1, -33, 34, -11, 1};
    private static final int $$b = 133;
    public static final ExtensionsUtil INSTANCE = new ExtensionsUtil();
    private static final String TAG = Reflection.getOrCreateKotlinClass(ExtensionsUtil.class).getSimpleName();

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 6
            int r6 = 103 - r6
            byte[] r0 = androidx.window.core.ExtensionsUtil.$$a
            int r8 = r8 + 8
            int r7 = r7 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r6
            r6 = r8
            r4 = r2
            goto L27
        L13:
            r3 = r2
        L14:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r3 = r0[r7]
        L27:
            int r6 = r6 + r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.core.ExtensionsUtil.a(int, byte, int, java.lang.Object[]):void");
    }

    private ExtensionsUtil() {
    }

    public final int getSafeVendorApiLevel() throws Throwable {
        try {
            try {
                return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
            } catch (NoClassDefFoundError unused) {
                byte[] bArr = $$a;
                byte b = bArr[37];
                byte b2 = bArr[31];
                Object[] objArr = new Object[1];
                a(b, b2, (byte) (b2 & Ascii.CAN), objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                a(bArr[14], (byte) (-bArr[44]), (byte) (bArr[37] - 1), objArr2);
                Object obj = cls.getField((String) objArr2[0]).get(null);
                byte b3 = bArr[37];
                byte b4 = bArr[31];
                Object[] objArr3 = new Object[1];
                a(b3, b4, (byte) (b4 & Ascii.CAN), objArr3);
                Class<?> cls2 = Class.forName((String) objArr3[0]);
                byte b5 = (byte) (bArr[37] - 1);
                Object[] objArr4 = new Object[1];
                a(b5, (byte) (b5 | 37), bArr[16], objArr4);
                cls2.getMethod((String) objArr4[0], null).invoke(obj, null);
                VerificationMode verificationMode = VerificationMode.LOG;
                return 0;
            } catch (UnsupportedOperationException unused2) {
                byte[] bArr2 = $$a;
                byte b6 = bArr2[37];
                byte b7 = bArr2[31];
                Object[] objArr5 = new Object[1];
                a(b6, b7, (byte) (b7 & Ascii.CAN), objArr5);
                Class<?> cls3 = Class.forName((String) objArr5[0]);
                Object[] objArr6 = new Object[1];
                a(bArr2[14], (byte) (-bArr2[44]), (byte) (bArr2[37] - 1), objArr6);
                Object obj2 = cls3.getField((String) objArr6[0]).get(null);
                byte b8 = bArr2[37];
                byte b9 = bArr2[31];
                Object[] objArr7 = new Object[1];
                a(b8, b9, (byte) (b9 & Ascii.CAN), objArr7);
                Class<?> cls4 = Class.forName((String) objArr7[0]);
                byte b10 = (byte) (bArr2[37] - 1);
                Object[] objArr8 = new Object[1];
                a(b10, (byte) (b10 | 37), bArr2[16], objArr8);
                cls4.getMethod((String) objArr8[0], null).invoke(obj2, null);
                VerificationMode verificationMode2 = VerificationMode.LOG;
                return 0;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }
}
