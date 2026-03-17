package io.ktor.utils.io.internal.jvm;

import io.ktor.http.ContentDisposition;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "limitChangeError", "()Ljava/lang/Void;", "", "delta", "negativeShiftError", "(I)Ljava/lang/Void;", ContentDisposition.Parameters.Size, "wrongBufferPositionChangeError", "(II)Ljava/lang/Void;"}, k = 2, mv = {1, 4, 1})
public final class ErrorsKt {
    public static final Void negativeShiftError(int i) {
        StringBuilder sb = new StringBuilder("Wrong buffer position change: negative shift ");
        sb.append(i);
        throw new IllegalStateException(sb.toString());
    }

    public static final Void limitChangeError() {
        throw new IllegalStateException("Limit change is now allowed");
    }

    public static final Void wrongBufferPositionChangeError(int i, int i2) {
        StringBuilder sb = new StringBuilder("Wrong buffer position change: ");
        sb.append(i);
        sb.append(". Position should be moved forward only by at most size bytes (size = ");
        sb.append(i2);
        sb.append(')');
        throw new IllegalStateException(sb.toString());
    }
}
