package androidx.compose.ui;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAbsoluteAlignment;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\b\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0017\u0010\t\u001a\u00020\u000b8\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\b\u0010\u000eR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006"}, d2 = {"Landroidx/compose/ui/AbsoluteAlignment;", "", "<init>", "()V", "Landroidx/compose/ui/Alignment;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/Alignment;", "ColorUtilsCompanion", "IsEnabledMessage", "ColorUtils", "FlutterError", "Landroidx/compose/ui/Alignment$Horizontal;", "ToggleMessage", "Landroidx/compose/ui/Alignment$Horizontal;", "()Landroidx/compose/ui/Alignment$Horizontal;", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AbsoluteAlignment {
    public static final AbsoluteAlignment INSTANCE = new AbsoluteAlignment();

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final Alignment ToggleMessage = new BiasAbsoluteAlignment(-1.0f, -1.0f);
    private static final Alignment Messages_gKt = new BiasAbsoluteAlignment(1.0f, -1.0f);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final Alignment ColorUtilsCompanion = new BiasAbsoluteAlignment(-1.0f, 0.0f);
    private static final Alignment FlutterError = new BiasAbsoluteAlignment(1.0f, 0.0f);
    private static final Alignment IsEnabledMessageCompanion = new BiasAbsoluteAlignment(-1.0f, 1.0f);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final Alignment IsEnabledMessage = new BiasAbsoluteAlignment(1.0f, 1.0f);

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final Alignment.Horizontal ColorUtils = new BiasAbsoluteAlignment.Horizontal(-1.0f);

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final Alignment.Horizontal WakelockPlusApiCompanion = new BiasAbsoluteAlignment.Horizontal(1.0f);

    private AbsoluteAlignment() {
    }

    public static Alignment.Horizontal IsEnabledMessage() {
        return WakelockPlusApiCompanion;
    }

    public static Alignment.Horizontal ColorUtils() {
        return ColorUtils;
    }
}
