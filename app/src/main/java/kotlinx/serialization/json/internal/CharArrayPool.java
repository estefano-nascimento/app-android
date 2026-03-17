package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\r"}, d2 = {"Lkotlinx/serialization/json/internal/CharArrayPool;", "", "<init>", "()V", "", "p0", "", "ColorUtils", "([C)V", "IsEnabledMessageCompanion", "()[C", "", "FlutterError", "I", "IsEnabledMessage", "Lkotlin/collections/ArrayDeque;", "ColorUtilsCompanion", "Lkotlin/collections/ArrayDeque;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CharArrayPool {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final int IsEnabledMessage;
    public static final CharArrayPool INSTANCE = new CharArrayPool();
    private static final ArrayDeque<char[]> ColorUtilsCompanion = new ArrayDeque<>();

    private CharArrayPool() {
    }

    static {
        Object objM1872constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            Intrinsics.checkNotNullExpressionValue(property, "");
            objM1872constructorimpl = Result.m1872constructorimpl(StringsKt.toIntOrNull(property));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = null;
        }
        Integer num = (Integer) objM1872constructorimpl;
        IsEnabledMessage = num != null ? num.intValue() : 1048576;
    }

    public final char[] IsEnabledMessageCompanion() {
        char[] cArrRemoveLastOrNull;
        synchronized (this) {
            cArrRemoveLastOrNull = ColorUtilsCompanion.removeLastOrNull();
            if (cArrRemoveLastOrNull != null) {
                FlutterError -= cArrRemoveLastOrNull.length;
            } else {
                cArrRemoveLastOrNull = null;
            }
        }
        return cArrRemoveLastOrNull == null ? new char[128] : cArrRemoveLastOrNull;
    }

    public final void ColorUtils(char[] p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        synchronized (this) {
            int i = FlutterError;
            if (p0.length + i < IsEnabledMessage) {
                FlutterError = i + p0.length;
                ColorUtilsCompanion.addLast(p0);
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
