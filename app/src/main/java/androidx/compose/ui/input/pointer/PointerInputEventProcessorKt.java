package androidx.compose.ui.input.pointer;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "p0", "p1", "Landroidx/compose/ui/input/pointer/ProcessResult;", "FlutterError", "(ZZ)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PointerInputEventProcessorKt {
    public static final int FlutterError(boolean z, boolean z2) {
        return ProcessResult.IsEnabledMessageCompanion((z ? 1 : 0) | (z2 ? 2 : 0));
    }
}
