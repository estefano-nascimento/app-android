package androidx.compose.material3;

import androidx.compose.material3.AnchorAlignmentOffsetPosition;
import androidx.compose.material3.WindowAlignmentMarginPosition;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u000fJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\b"}, d2 = {"Landroidx/compose/material3/MenuPosition;", "", "<init>", "()V", "", "p0", "Landroidx/compose/material3/MenuPosition$Vertical;", "IsEnabledMessageCompanion", "(I)Landroidx/compose/material3/MenuPosition$Vertical;", "IsEnabledMessage", "ColorUtilsCompanion", "Landroidx/compose/material3/MenuPosition$Horizontal;", "FlutterError", "(I)Landroidx/compose/material3/MenuPosition$Horizontal;", "ColorUtils", "()Landroidx/compose/material3/MenuPosition$Horizontal;", "Messages_gKt", "ToggleMessage", "Horizontal", "Vertical"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MenuPosition {
    public static final MenuPosition INSTANCE = new MenuPosition();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J2\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/MenuPosition$Horizontal;", "", "Landroidx/compose/ui/unit/IntRect;", "p0", "Landroidx/compose/ui/unit/IntSize;", "p1", "", "p2", "Landroidx/compose/ui/unit/LayoutDirection;", "p3", "IsEnabledMessage", "(Landroidx/compose/ui/unit/IntRect;JILandroidx/compose/ui/unit/LayoutDirection;)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Horizontal {
        int IsEnabledMessage(IntRect p0, long p1, int p2, LayoutDirection p3);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J*\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/MenuPosition$Vertical;", "", "Landroidx/compose/ui/unit/IntRect;", "p0", "Landroidx/compose/ui/unit/IntSize;", "p1", "", "p2", "FlutterError", "(Landroidx/compose/ui/unit/IntRect;JI)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Vertical {
        int FlutterError(IntRect p0, long p1, int p2);
    }

    private MenuPosition() {
    }

    public static Horizontal ColorUtils(int p0) {
        Alignment.Companion companion = Alignment.INSTANCE;
        Alignment.Horizontal horizontalArtificialStackFrames = Alignment.Companion.ArtificialStackFrames();
        Alignment.Companion companion2 = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Horizontal(horizontalArtificialStackFrames, Alignment.Companion.ArtificialStackFrames(), p0);
    }

    public static Horizontal FlutterError(int p0) {
        Alignment.Companion companion = Alignment.INSTANCE;
        Alignment.Horizontal horizontalMessages_gKt = Alignment.Companion.Messages_gKt();
        Alignment.Companion companion2 = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Horizontal(horizontalMessages_gKt, Alignment.Companion.Messages_gKt(), p0);
    }

    public static Horizontal ColorUtils() {
        AbsoluteAlignment absoluteAlignment = AbsoluteAlignment.INSTANCE;
        return new WindowAlignmentMarginPosition.Horizontal(AbsoluteAlignment.ColorUtils(), 0);
    }

    public static Horizontal IsEnabledMessageCompanion() {
        AbsoluteAlignment absoluteAlignment = AbsoluteAlignment.INSTANCE;
        return new WindowAlignmentMarginPosition.Horizontal(AbsoluteAlignment.IsEnabledMessage(), 0);
    }

    public static Vertical Messages_gKt(int p0) {
        Alignment.Companion companion = Alignment.INSTANCE;
        Alignment.Vertical verticalWakelockPlusApiCompanionExternalSyntheticLambda1 = Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1();
        Alignment.Companion companion2 = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Vertical(verticalWakelockPlusApiCompanionExternalSyntheticLambda1, Alignment.Companion.ColorUtils(), p0);
    }

    public static Vertical IsEnabledMessageCompanion(int p0) {
        Alignment.Companion companion = Alignment.INSTANCE;
        Alignment.Vertical verticalColorUtils = Alignment.Companion.ColorUtils();
        Alignment.Companion companion2 = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Vertical(verticalColorUtils, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
    }

    public static Vertical ColorUtilsCompanion(int p0) {
        Alignment.Companion companion = Alignment.INSTANCE;
        Alignment.Vertical verticalToggleMessage = Alignment.Companion.ToggleMessage();
        Alignment.Companion companion2 = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Vertical(verticalToggleMessage, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
    }

    public static Vertical ToggleMessage(int p0) {
        Alignment.Companion companion = Alignment.INSTANCE;
        return new WindowAlignmentMarginPosition.Vertical(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
    }

    public static Vertical IsEnabledMessage(int p0) {
        Alignment.Companion companion = Alignment.INSTANCE;
        return new WindowAlignmentMarginPosition.Vertical(Alignment.Companion.ColorUtils(), p0);
    }
}
