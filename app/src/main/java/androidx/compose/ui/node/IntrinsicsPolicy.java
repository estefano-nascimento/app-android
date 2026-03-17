package androidx.compose.ui.node;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.layout.MeasurePolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R/\u0010\u0006\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\t8C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\n\u0010\u000e"}, d2 = {"Landroidx/compose/ui/node/IntrinsicsPolicy;", "", "Landroidx/compose/ui/node/LayoutNode;", "p0", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "IsEnabledMessage", "Landroidx/compose/ui/node/LayoutNode;", "ColorUtils", "Landroidx/compose/ui/layout/MeasurePolicy;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableState;", "FlutterError", "()Landroidx/compose/ui/layout/MeasurePolicy;", "(Landroidx/compose/ui/layout/MeasurePolicy;)V", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IntrinsicsPolicy {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final LayoutNode ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
    private static final Companion Companion = new Companion(null);
    public static final int ColorUtils = 8;

    public IntrinsicsPolicy(LayoutNode layoutNode) {
        this.ColorUtils = layoutNode;
    }

    final MeasurePolicy FlutterError() {
        return (MeasurePolicy) this.IsEnabledMessage.getIsEnabledMessage();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/IntrinsicsPolicy$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    final void IsEnabledMessageCompanion(MeasurePolicy measurePolicy) {
        this.IsEnabledMessage.IsEnabledMessage(measurePolicy);
    }
}
