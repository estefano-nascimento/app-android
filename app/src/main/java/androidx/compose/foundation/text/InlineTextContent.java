package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.text.Placeholder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001R(\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\r\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/foundation/text/InlineTextContent;", "", "Lkotlin/Function1;", "", "", "Landroidx/compose/runtime/Composable;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "IsEnabledMessage", "Landroidx/compose/ui/text/Placeholder;", "ColorUtils", "Landroidx/compose/ui/text/Placeholder;", "FlutterError", "()Landroidx/compose/ui/text/Placeholder;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InlineTextContent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Placeholder FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function3<String, Composer, Integer, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Placeholder getFlutterError() {
        return this.FlutterError;
    }

    public final Function3<String, Composer, Integer, Unit> IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
