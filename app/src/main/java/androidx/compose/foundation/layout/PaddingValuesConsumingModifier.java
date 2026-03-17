package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesConsumingModifier;", "Landroidx/compose/foundation/layout/InsetsConsumingModifier;", "Landroidx/compose/foundation/layout/PaddingValues;", "p0", "<init>", "(Landroidx/compose/foundation/layout/PaddingValues;)V", "Landroidx/compose/foundation/layout/WindowInsets;", "FlutterError", "(Landroidx/compose/foundation/layout/WindowInsets;)Landroidx/compose/foundation/layout/WindowInsets;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtilsCompanion", "Landroidx/compose/foundation/layout/PaddingValues;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PaddingValuesConsumingModifier extends InsetsConsumingModifier {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PaddingValues IsEnabledMessage;

    public PaddingValuesConsumingModifier(PaddingValues paddingValues) {
        super(null);
        this.IsEnabledMessage = paddingValues;
    }

    @Override // androidx.compose.foundation.layout.InsetsConsumingModifier
    public final WindowInsets FlutterError(WindowInsets p0) {
        return WindowInsetsKt.ColorUtils(WindowInsetsKt.IsEnabledMessageCompanion(this.IsEnabledMessage), p0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 instanceof PaddingValuesConsumingModifier) {
            return Intrinsics.areEqual(((PaddingValuesConsumingModifier) p0).IsEnabledMessage, this.IsEnabledMessage);
        }
        return false;
    }

    public final int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }
}
