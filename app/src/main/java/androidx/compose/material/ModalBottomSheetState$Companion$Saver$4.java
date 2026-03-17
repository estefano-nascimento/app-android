package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material/ModalBottomSheetValue;", "p0", "Landroidx/compose/material/ModalBottomSheetState;", "IsEnabledMessageCompanion", "(Landroidx/compose/material/ModalBottomSheetValue;)Landroidx/compose/material/ModalBottomSheetState;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class ModalBottomSheetState$Companion$Saver$4 extends Lambda implements Function1<ModalBottomSheetValue, ModalBottomSheetState> {
    final /* synthetic */ Function1<ModalBottomSheetValue, Boolean> $ColorUtils;
    final /* synthetic */ boolean $ColorUtilsCompanion;
    final /* synthetic */ AnimationSpec<Float> $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final ModalBottomSheetState invoke(ModalBottomSheetValue modalBottomSheetValue) {
        return ModalBottomSheetKt.ColorUtils(modalBottomSheetValue, this.$IsEnabledMessageCompanion, this.$ColorUtils, this.$ColorUtilsCompanion);
    }
}
