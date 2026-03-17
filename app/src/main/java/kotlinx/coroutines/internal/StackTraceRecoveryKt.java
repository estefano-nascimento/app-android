package kotlinx.coroutines.internal;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE.CoroutineDebuggingKt;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a!\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0005\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a%\u0010\u0005\u001a\u00020\n*\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00062\u0006\u0010\u0002\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0005\u0010\u000b\"\u0014\u0010\u0005\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0018\u0010\u000f\u001a\u0006*\u00020\t0\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e\"\u0018\u0010\f\u001a\u0006*\u00020\t0\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e*\f\b\u0000\u0010\u0011\"\u00020\u00102\u00020\u0010*\f\b\u0000\u0010\u0005\"\u00020\u00072\u00020\u0007"}, d2 = {"", "E", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "ColorUtilsCompanion", "", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/ColorUtilsCompanion;", "", "", "([Ljava/lang/StackTraceElement;Ljava/lang/String;)I", "ColorUtils", "Ljava/lang/StackTraceElement;", "Ljava/lang/String;", "FlutterError", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "CoroutineStackFrame"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StackTraceRecoveryKt {
    private static final StackTraceElement ColorUtils;
    private static final String ColorUtilsCompanion;
    private static final String IsEnabledMessageCompanion;

    static {
        Object objM1872constructorimpl;
        Object objM1872constructorimpl2;
        new ArtificialStackFrames();
        ColorUtils = ArtificialStackFrames.ColorUtilsCompanion();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(Class.forName("kotlin.coroutines.jvm.internal.BaseContinuationImpl").getCanonicalName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        ColorUtilsCompanion = (String) (Result.m1875exceptionOrNullimpl(objM1872constructorimpl) == null ? objM1872constructorimpl : "kotlin.coroutines.jvm.internal.BaseContinuationImpl");
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM1872constructorimpl2 = Result.m1872constructorimpl(Class.forName("kotlinx.coroutines.internal.StackTraceRecoveryKt").getCanonicalName());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM1872constructorimpl2 = Result.m1872constructorimpl(ResultKt.createFailure(th2));
        }
        IsEnabledMessageCompanion = (String) (Result.m1875exceptionOrNullimpl(objM1872constructorimpl2) == null ? objM1872constructorimpl2 : "kotlinx.coroutines.internal.StackTraceRecoveryKt");
    }

    public static final <E extends Throwable> E IsEnabledMessageCompanion(E e) {
        E e2;
        if (!DebugKt.ColorUtilsCompanion() || (e2 = (E) ExceptionsConstructorKt.IsEnabledMessageCompanion(e)) == null) {
            return e;
        }
        StackTraceElement[] stackTrace = e2.getStackTrace();
        int length = stackTrace.length;
        int length2 = stackTrace.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i = length2 - 1;
                if (!Intrinsics.areEqual(IsEnabledMessageCompanion, stackTrace[length2].getClassName())) {
                    if (i < 0) {
                        break;
                    }
                    length2 = i;
                } else {
                    break;
                }
            }
            length2 = -1;
        } else {
            length2 = -1;
        }
        int iColorUtilsCompanion = ColorUtilsCompanion(stackTrace, ColorUtilsCompanion);
        int i2 = 0;
        int i3 = (length - length2) - (iColorUtilsCompanion == -1 ? 0 : length - iColorUtilsCompanion);
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i3];
        while (i2 < i3) {
            stackTraceElementArr[i2] = i2 == 0 ? ColorUtils : stackTrace[((length2 + 1) + i2) - 1];
            i2++;
        }
        e2.setStackTrace(stackTraceElementArr);
        return e2;
    }

    public static final <E extends Throwable> E ColorUtilsCompanion(E e) {
        E e2 = (E) e.getCause();
        if (e2 != null && Intrinsics.areEqual(e2.getClass(), e.getClass())) {
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (StringsKt.startsWith$default(stackTraceElement.getClassName(), CoroutineDebuggingKt.ColorUtilsCompanion(), false, 2, (Object) null)) {
                    return e2;
                }
            }
        }
        return e;
    }

    private static final int ColorUtilsCompanion(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(str, stackTraceElementArr[i].getClassName())) {
                return i;
            }
        }
        return -1;
    }

    public static final /* synthetic */ Throwable ColorUtilsCompanion(Throwable th, CoroutineStackFrame coroutineStackFrame) {
        Pair pair;
        StackTraceElement[] stackTraceElementArr;
        Throwable cause = th.getCause();
        int i = 0;
        if (cause != null && Intrinsics.areEqual(cause.getClass(), th.getClass())) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            int length = stackTrace.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    pair = TuplesKt.to(th, new StackTraceElement[0]);
                    break;
                }
                if (StringsKt.startsWith$default(stackTrace[i2].getClassName(), CoroutineDebuggingKt.ColorUtilsCompanion(), false, 2, (Object) null)) {
                    pair = TuplesKt.to(cause, stackTrace);
                    break;
                }
                i2++;
            }
        } else {
            pair = TuplesKt.to(th, new StackTraceElement[0]);
        }
        Throwable th2 = (Throwable) pair.component1();
        StackTraceElement[] stackTraceElementArr2 = (StackTraceElement[]) pair.component2();
        Throwable thIsEnabledMessageCompanion = ExceptionsConstructorKt.IsEnabledMessageCompanion(th2);
        if (thIsEnabledMessageCompanion == null) {
            return th;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        StackTraceElement colorUtils = coroutineStackFrame.getColorUtils();
        if (colorUtils != null) {
            arrayDeque.add(colorUtils);
        }
        while (true) {
            if (!(coroutineStackFrame instanceof CoroutineStackFrame)) {
                coroutineStackFrame = null;
            }
            if (coroutineStackFrame == null || (coroutineStackFrame = coroutineStackFrame.getIsEnabledMessage()) == null) {
                break;
            }
            StackTraceElement colorUtils2 = coroutineStackFrame.getColorUtils();
            if (colorUtils2 != null) {
                arrayDeque.add(colorUtils2);
            }
        }
        if (arrayDeque.isEmpty()) {
            return th;
        }
        if (th2 != th) {
            int length2 = stackTraceElementArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    i3 = -1;
                    break;
                }
                if (StringsKt.startsWith$default(stackTraceElementArr2[i3].getClassName(), CoroutineDebuggingKt.ColorUtilsCompanion(), false, 2, (Object) null)) {
                    break;
                }
                i3++;
            }
            int i4 = i3 + 1;
            int length3 = stackTraceElementArr2.length - 1;
            if (i4 <= length3) {
                while (true) {
                    StackTraceElement stackTraceElement = stackTraceElementArr2[length3];
                    StackTraceElement stackTraceElement2 = (StackTraceElement) arrayDeque.getLast();
                    if (stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && Intrinsics.areEqual(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && Intrinsics.areEqual(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && Intrinsics.areEqual(stackTraceElement.getClassName(), stackTraceElement2.getClassName())) {
                        arrayDeque.removeLast();
                    }
                    arrayDeque.addFirst(stackTraceElementArr2[length3]);
                    if (length3 == i4) {
                        break;
                    }
                    length3--;
                }
            }
        }
        arrayDeque.addFirst(ColorUtils);
        StackTraceElement[] stackTrace2 = th2.getStackTrace();
        int iColorUtilsCompanion = ColorUtilsCompanion(stackTrace2, ColorUtilsCompanion);
        if (iColorUtilsCompanion != -1) {
            StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[arrayDeque.size() + iColorUtilsCompanion];
            for (int i5 = 0; i5 < iColorUtilsCompanion; i5++) {
                stackTraceElementArr3[i5] = stackTrace2[i5];
            }
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                stackTraceElementArr3[i + iColorUtilsCompanion] = (StackTraceElement) it.next();
                i++;
            }
            stackTraceElementArr = stackTraceElementArr3;
        } else {
            stackTraceElementArr = (StackTraceElement[]) arrayDeque.toArray(new StackTraceElement[0]);
        }
        thIsEnabledMessageCompanion.setStackTrace(stackTraceElementArr);
        return thIsEnabledMessageCompanion;
    }
}
