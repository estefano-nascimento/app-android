package kotlin;

import io.ktor.http.ContentDisposition;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001c\u0010\u000b\u001a\u00020\u00052\n\u0010\b\u001a\u00020\u0005\"\u00020\u0003H\u0086\b¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"", ContentDisposition.Parameters.Size, "Lkotlin/Function1;", "Lkotlin/ULong;", "init", "Lkotlin/ULongArray;", "ULongArray", "(ILkotlin/jvm/functions/Function1;)[J", "elements", "ulongArrayOf-QwZRm1k", "([J)[J", "ulongArrayOf"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ULongArrayKt {
    private static final long[] ULongArray(int i, Function1<? super Integer, ULong> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        long[] jArr = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            jArr[i2] = function1.invoke(Integer.valueOf(i2)).getData();
        }
        return ULongArray.m2105constructorimpl(jArr);
    }

    /* JADX INFO: renamed from: ulongArrayOf-QwZRm1k, reason: not valid java name */
    private static final long[] m2121ulongArrayOfQwZRm1k(long... jArr) {
        Intrinsics.checkNotNullParameter(jArr, "");
        return jArr;
    }
}
