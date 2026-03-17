package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "", "Landroidx/compose/ui/layout/LayoutCoordinates;", "p0", "Landroidx/compose/ui/text/TextLayoutResult;", "p1", "<init>", "(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/text/TextLayoutResult;)V", "ColorUtils", "Landroidx/compose/ui/layout/LayoutCoordinates;", "IsEnabledMessage", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/TextLayoutResult;", "FlutterError", "()Landroidx/compose/ui/text/TextLayoutResult;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class StaticTextSelectionParams {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LayoutCoordinates ColorUtilsCompanion;
    final TextLayoutResult IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessage = 8;
    private static final StaticTextSelectionParams FlutterError = new StaticTextSelectionParams(null, null);

    private StaticTextSelectionParams(LayoutCoordinates layoutCoordinates, TextLayoutResult textLayoutResult) {
        this.ColorUtilsCompanion = layoutCoordinates;
        this.IsEnabledMessageCompanion = textLayoutResult;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "FlutterError", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "ColorUtils", "()Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static StaticTextSelectionParams ColorUtils() {
            return StaticTextSelectionParams.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ StaticTextSelectionParams IsEnabledMessage(StaticTextSelectionParams staticTextSelectionParams, LayoutCoordinates layoutCoordinates, TextLayoutResult textLayoutResult, int i) {
        if ((i & 1) != 0) {
            layoutCoordinates = staticTextSelectionParams.ColorUtilsCompanion;
        }
        if ((i & 2) != 0) {
            textLayoutResult = staticTextSelectionParams.IsEnabledMessageCompanion;
        }
        return new StaticTextSelectionParams(layoutCoordinates, textLayoutResult);
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final TextLayoutResult getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final LayoutCoordinates getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
