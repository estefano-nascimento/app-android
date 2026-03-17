package androidx.compose.runtime.saveable;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [Saveable, Original] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0002\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0003\u001a\u0004\u0018\u00018\u0001*\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0003\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/SaverKt$Saver$1;", "Landroidx/compose/runtime/saveable/Saver;", "p0", "ColorUtils", "(Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/runtime/saveable/SaverScope;", "(Landroidx/compose/runtime/saveable/SaverScope;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SaverKt$Saver$1<Original, Saveable> implements Saver<Original, Saveable> {
    final /* synthetic */ Function2<SaverScope, Original, Saveable> ColorUtils;
    final /* synthetic */ Function1<Saveable, Original> IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    SaverKt$Saver$1(Function2<? super SaverScope, ? super Original, ? extends Saveable> function2, Function1<? super Saveable, ? extends Original> function1) {
        this.ColorUtils = function2;
        this.IsEnabledMessage = function1;
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public final Saveable ColorUtils(SaverScope saverScope, Original original) {
        return this.ColorUtils.invoke(saverScope, original);
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public final Original ColorUtils(Saveable p0) {
        return this.IsEnabledMessage.invoke(p0);
    }
}
