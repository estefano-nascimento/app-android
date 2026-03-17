package androidx.paging;

import androidx.paging.PageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u0012*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0012B%\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR&\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\n\u001a\u00020\u00068\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/paging/PagingData;", "", "T", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PageEvent;", "p0", "Landroidx/paging/UiReceiver;", "p1", "<init>", "(Lkotlinx/coroutines/flow/Flow;Landroidx/paging/UiReceiver;)V", "IsEnabledMessage", "Lkotlinx/coroutines/flow/Flow;", "FlutterError", "()Lkotlinx/coroutines/flow/Flow;", "ColorUtils", "Landroidx/paging/UiReceiver;", "ColorUtilsCompanion", "()Landroidx/paging/UiReceiver;", "Companion"}, k = 1, mv = {1, 4, 2})
public final class PagingData<T> {
    private static final PagingData<Object> FlutterError;
    private static final UiReceiver IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final UiReceiver IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Flow<PageEvent<T>> ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    public PagingData(Flow<? extends PageEvent<T>> flow, UiReceiver uiReceiver) {
        Intrinsics.checkNotNullParameter(flow, "");
        Intrinsics.checkNotNullParameter(uiReceiver, "");
        this.ColorUtils = flow;
        this.IsEnabledMessage = uiReceiver;
    }

    static {
        UiReceiver uiReceiver = new UiReceiver() { // from class: androidx.paging.PagingData$Companion$NOOP_RECEIVER$1
            @Override // androidx.paging.UiReceiver
            public final void ColorUtilsCompanion(ViewportHint p0) {
                Intrinsics.checkNotNullParameter(p0, "");
            }
        };
        IsEnabledMessageCompanion = uiReceiver;
        PageEvent.Insert.Companion companion = PageEvent.Insert.INSTANCE;
        FlutterError = new PagingData<>(FlowKt.IsEnabledMessage(PageEvent.Insert.Companion.FlutterError()), uiReceiver);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final UiReceiver getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final Flow<PageEvent<T>> FlutterError() {
        return this.ColorUtils;
    }
}
