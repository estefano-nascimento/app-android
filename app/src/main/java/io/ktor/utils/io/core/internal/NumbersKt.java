package io.ktor.utils.io.core.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "value", "", "name", "", "failLongToIntConversion", "(JLjava/lang/String;)Ljava/lang/Void;", "", "toIntOrFail", "(JLjava/lang/String;)I"}, k = 2, mv = {1, 4, 1})
public final class NumbersKt {
    public static final int toIntOrFail(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        if (j < 2147483647L) {
            return (int) j;
        }
        failLongToIntConversion(j, str);
        throw new KotlinNothingValueException();
    }

    public static final Void failLongToIntConversion(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder("Long value ");
        sb.append(j);
        sb.append(" of ");
        sb.append(str);
        sb.append(" doesn't fit into 32-bit integer");
        throw new IllegalArgumentException(sb.toString());
    }
}
