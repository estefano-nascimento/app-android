package androidx.paging;

import androidx.arch.core.util.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [Value, ToValue] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0006\u0010\u0005\u001a\u0006*\u00028\u00008\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\n\u0010\u0004\u001a\u0006*\u00028\u00028\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "ToValue", "Key", "Value", "p0", "FlutterError", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
final class DataSource$map$2<I, O, ToValue, Value> implements Function<Value, ToValue> {
    final /* synthetic */ Function1 $FlutterError;

    @Override // androidx.arch.core.util.Function
    public final ToValue FlutterError(Value value) {
        Function1 function1 = this.$FlutterError;
        Intrinsics.checkNotNullExpressionValue(value, "");
        return (ToValue) function1.invoke(value);
    }
}
