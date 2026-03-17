package androidx.compose.runtime.changelist;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\n"}, d2 = {"Landroidx/compose/runtime/changelist/FixupList;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "<init>", "()V", "", "p0", "FlutterError", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operations;", "ColorUtilsCompanion", "Landroidx/compose/runtime/changelist/Operations;", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FixupList implements OperationsDebugStringFormattable {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Operations ColorUtils = new Operations();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Operations IsEnabledMessage = new Operations();

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public final String FlutterError(String p0) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("FixupList instance containing ");
        sb2.append(this.ColorUtils.Messages_gKt);
        sb2.append(" operations");
        sb.append(sb2.toString());
        if (sb.length() > 0) {
            StringBuilder sb3 = new StringBuilder(":\n");
            sb3.append(this.ColorUtils.FlutterError(p0));
            sb.append(sb3.toString());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }
}
