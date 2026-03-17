package io.ktor.utils.io.core;

import io.ktor.utils.io.core.internal.RequireFailureCapture;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/ktor/utils/io/core/internal/RequireKt$require$m$1;", "Lio/ktor/utils/io/core/internal/RequireFailureCapture;", "", "doFail", "()Ljava/lang/Void;"}, k = 1, mv = {1, 4, 1})
public final class BufferPrimitivesJvmKt$readExact$$inlined$read$lambda$1 extends RequireFailureCapture {
    final /* synthetic */ Function2 $block$inlined;
    final /* synthetic */ String $name$inlined;
    final /* synthetic */ int $size$inlined;
    final /* synthetic */ Ref.ObjectRef $value$inlined;

    public BufferPrimitivesJvmKt$readExact$$inlined$read$lambda$1(int i, String str, Ref.ObjectRef objectRef, Function2 function2) {
        this.$size$inlined = i;
        this.$name$inlined = str;
        this.$value$inlined = objectRef;
        this.$block$inlined = function2;
    }

    @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
    public final Void doFail() throws EOFException {
        StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
        sb.append(this.$name$inlined);
        sb.append(" of size ");
        sb.append(this.$size$inlined);
        sb.append('.');
        throw new EOFException(sb.toString());
    }
}
