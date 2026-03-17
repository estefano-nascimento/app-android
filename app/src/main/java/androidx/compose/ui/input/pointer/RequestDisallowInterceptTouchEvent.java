package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;", "Lkotlin/Function1;", "", "", "<init>", "()V", "Landroidx/compose/ui/input/pointer/PointerInteropFilter;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/input/pointer/PointerInteropFilter;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RequestDisallowInterceptTouchEvent implements Function1<Boolean, Unit> {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    PointerInteropFilter ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        PointerInteropFilter pointerInteropFilter = this.ColorUtils;
        if (pointerInteropFilter != null) {
            pointerInteropFilter.ColorUtilsCompanion = zBooleanValue;
        }
        return Unit.INSTANCE;
    }
}
