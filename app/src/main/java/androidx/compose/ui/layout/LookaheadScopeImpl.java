package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/LookaheadScopeImpl;", "Landroidx/compose/ui/layout/LookaheadScope;", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "p0", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "FlutterError", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LookaheadScopeImpl implements LookaheadScope {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Function0<? extends LayoutCoordinates> IsEnabledMessage;

    public LookaheadScopeImpl(Function0<? extends LayoutCoordinates> function0) {
        this.IsEnabledMessage = function0;
    }

    public /* synthetic */ LookaheadScopeImpl(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function0);
    }

    public LookaheadScopeImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
