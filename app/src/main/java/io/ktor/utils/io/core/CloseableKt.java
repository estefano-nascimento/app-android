package io.ktor.utils.io.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\u0006\u001a\u00028\u0001\"\f\b\u0000\u0010\u0002*\u00060\u0000j\u0002`\u0001\"\u0004\b\u0001\u0010\u0003*\u00028\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Ljava/io/Closeable;", "Lio/ktor/utils/io/core/FlutterError;", CoreConstants.Wrapper.Type.CORDOVA, CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function1;", "block", "use", "(Ljava/io/Closeable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class CloseableKt {
    public static final <C extends Closeable, R> R use(C c, Function1<? super C, ? extends R> function1) throws IOException {
        Intrinsics.checkNotNullParameter(c, "");
        Intrinsics.checkNotNullParameter(function1, "");
        try {
            R rInvoke = function1.invoke(c);
            InlineMarker.finallyStart(1);
            c.close();
            InlineMarker.finallyEnd(1);
            return rInvoke;
        } finally {
        }
    }
}
