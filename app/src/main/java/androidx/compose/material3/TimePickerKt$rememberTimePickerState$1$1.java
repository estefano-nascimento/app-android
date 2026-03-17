package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/TimePickerState;", "ColorUtils", "()Landroidx/compose/material3/TimePickerState;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class TimePickerKt$rememberTimePickerState$1$1 extends Lambda implements Function0<TimePickerState> {
    final /* synthetic */ int $ColorUtils;
    final /* synthetic */ int $ColorUtilsCompanion;
    final /* synthetic */ boolean $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final TimePickerState invoke() {
        return new TimePickerState(this.$ColorUtils, this.$ColorUtilsCompanion, this.$IsEnabledMessageCompanion);
    }
}
