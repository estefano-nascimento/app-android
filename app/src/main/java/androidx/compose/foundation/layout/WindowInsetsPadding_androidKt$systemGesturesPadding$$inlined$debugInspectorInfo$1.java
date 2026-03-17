package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.InspectorInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "IsEnabledMessage", "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class WindowInsetsPadding_androidKt$systemGesturesPadding$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<InspectorInfo, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
        IsEnabledMessage(inspectorInfo);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
        inspectorInfo.ColorUtilsCompanion = "systemGesturesPadding";
    }

    public WindowInsetsPadding_androidKt$systemGesturesPadding$$inlined$debugInspectorInfo$1() {
        super(1);
    }
}
