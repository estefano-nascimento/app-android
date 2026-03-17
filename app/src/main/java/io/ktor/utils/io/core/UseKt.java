package io.ktor.utils.io.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\u0005\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\u0005\u001a\u00028\u0001\"\b\b\u0000\u0010\b*\u00020\u0007\"\u0004\b\u0001\u0010\u0002*\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lio/ktor/utils/io/core/Input;", "I", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function1;", "block", "use", "(Lio/ktor/utils/io/core/Input;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/Output;", "O", "(Lio/ktor/utils/io/core/Output;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class UseKt {
    public static final <I extends Input, R> R use(I i, Function1<? super I, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(i, "");
        Intrinsics.checkNotNullParameter(function1, "");
        try {
            return function1.invoke(i);
        } finally {
            InlineMarker.finallyStart(1);
            i.close();
            InlineMarker.finallyEnd(1);
        }
    }

    public static final <O extends Output, R> R use(O o2, Function1<? super O, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(o2, "");
        Intrinsics.checkNotNullParameter(function1, "");
        try {
            return function1.invoke(o2);
        } finally {
            InlineMarker.finallyStart(1);
            o2.close();
            InlineMarker.finallyEnd(1);
        }
    }
}
