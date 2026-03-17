package androidx.compose.ui.text.platform;

import androidx.compose.runtime.State;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/text/platform/ImmutableBool;", "Landroidx/compose/runtime/State;", "", "p0", "<init>", "(Z)V", "IsEnabledMessageCompanion", "Z", "ColorUtils", "()Ljava/lang/Boolean;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ImmutableBool implements State<Boolean> {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    public ImmutableBool(boolean z) {
        this.ColorUtilsCompanion = z;
    }

    @Override // androidx.compose.runtime.State
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final Boolean IsEnabledMessage() {
        return Boolean.valueOf(this.ColorUtilsCompanion);
    }
}
