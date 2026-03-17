package androidx.window.core;

import com.google.common.base.Ascii;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000 \u0012*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\n\u0010\u000bJ6\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/window/core/SpecificationComputer;", "", "T", "<init>", "()V", "compute", "()Ljava/lang/Object;", "value", "", "message", "createMessage", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "condition", "require", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/window/core/SpecificationComputer;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class SpecificationComputer<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public abstract T compute();

    public abstract SpecificationComputer<T> require(String message, Function1<? super T, Boolean> condition);

    protected final String createMessage(Object value, String message) {
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(message, "");
        StringBuilder sb = new StringBuilder();
        sb.append(message);
        sb.append(" value: ");
        sb.append(value);
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\u0004*\u00020\u0001*\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/window/core/SpecificationComputer$Companion;", "", "<init>", "()V", "T", "", "tag", "Landroidx/window/core/VerificationMode;", "verificationMode", "Landroidx/window/core/Logger;", "logger", "Landroidx/window/core/SpecificationComputer;", "startSpecification", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/window/core/VerificationMode;Landroidx/window/core/Logger;)Landroidx/window/core/SpecificationComputer;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private static final byte[] $$a = {Ascii.US, 10, 97, -60, -13, 10, -14, 3, 6, 5, -20, 74, -73, Ascii.SO, -5, 10, -11, -8, 73, -53, -12, -3, Ascii.CR, 55, -20, -51, Ascii.FF, -3, 8, 33, -44, 1, 8, -3, 2, -5, -5, -1, 19, -13, Ascii.VT, -2, 2, -15, Ascii.RS, -15, -13, 9, 3, -3, 6, 2, -19, Ascii.VT, -6, 1, 33, -34, Ascii.VT, -1};
        private static final int $$b = 197;

        /* JADX WARN: Removed duplicated region for block: B:20:0x001b  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0023  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:23:0x002b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void a(int r6, int r7, byte r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 + 4
                int r6 = r6 * 6
                int r6 = r6 + 73
                int r7 = r7 + 8
                byte[] r0 = androidx.window.core.SpecificationComputer.Companion.$$a
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L13
                r6 = r7
                r3 = r8
                r4 = r2
                goto L2b
            L13:
                r3 = r2
            L14:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L23:
                int r8 = r8 + 1
                r4 = r0[r8]
                r5 = r3
                r3 = r8
                r8 = r4
                r4 = r5
            L2b:
                int r8 = -r8
                int r6 = r6 + r8
                r8 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.window.core.SpecificationComputer.Companion.a(int, int, byte, java.lang.Object[]):void");
        }

        private Companion() {
        }

        public static /* synthetic */ SpecificationComputer startSpecification$default(Companion companion, Object obj, String str, VerificationMode verificationMode, Logger logger, int i, Object obj2) throws Throwable {
            if ((i & 2) != 0) {
                int i2 = $$b;
                byte b = (byte) 24;
                byte[] bArr = $$a;
                Object[] objArr = new Object[1];
                a((byte) (i2 & 30), b, bArr[37], objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                byte b2 = (byte) (bArr[31] - 1);
                Object[] objArr2 = new Object[1];
                a(b2, b2, bArr[44], objArr2);
                Object obj3 = cls.getField((String) objArr2[0]).get(null);
                try {
                    Object[] objArr3 = new Object[1];
                    a((byte) (i2 & 30), b, bArr[37], objArr3);
                    Class<?> cls2 = Class.forName((String) objArr3[0]);
                    Object[] objArr4 = new Object[1];
                    a(bArr[9], bArr[40], (byte) 37, objArr4);
                    verificationMode = (VerificationMode) cls2.getMethod((String) objArr4[0], null).invoke(obj3, null);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            if ((i & 4) != 0) {
                logger = AndroidLogger.INSTANCE;
            }
            return companion.startSpecification(obj, str, verificationMode, logger);
        }

        public final <T> SpecificationComputer<T> startSpecification(T t, String str, VerificationMode verificationMode, Logger logger) {
            Intrinsics.checkNotNullParameter(t, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(verificationMode, "");
            Intrinsics.checkNotNullParameter(logger, "");
            return new ValidSpecification(t, str, verificationMode, logger);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
