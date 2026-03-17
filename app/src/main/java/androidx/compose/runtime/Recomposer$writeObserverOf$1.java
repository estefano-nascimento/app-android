package androidx.compose.runtime;

import androidx.compose.runtime.collection.IdentityArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "IsEnabledMessage", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class Recomposer$writeObserverOf$1 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ IdentityArraySet<Object> $ColorUtilsCompanion;
    final /* synthetic */ ControlledComposition $FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Object obj) {
        IsEnabledMessage(obj);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(Object obj) {
        this.$FlutterError.IsEnabledMessageCompanion(obj);
        IdentityArraySet<Object> identityArraySet = this.$ColorUtilsCompanion;
        if (identityArraySet != null) {
            identityArraySet.add(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Recomposer$writeObserverOf$1(ControlledComposition controlledComposition, IdentityArraySet<Object> identityArraySet) {
        super(1);
        this.$FlutterError = controlledComposition;
        this.$ColorUtilsCompanion = identityArraySet;
    }
}
