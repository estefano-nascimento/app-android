package androidx.compose.material;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R.\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0086\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u0018\u0010\u001aR.\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019\"\u0004\b\u001d\u0010\u001aR+\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8G@AX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b\u0016\u0010 R.\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001b\u0010\u001aR.\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019\"\u0004\b\u001c\u0010\u001aR.\u0010\"\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u0016\u0010\u001aR.\u0010#\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b\"\u0010\u0017\u001a\u0004\b!\u0010\u0019\"\u0004\b!\u0010\u001aR.\u0010%\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001aR.\u0010!\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b%\u0010\u0017\u001a\u0004\b%\u0010\u0019\"\u0004\b$\u0010\u001aR.\u0010$\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001aR.\u0010&\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b#\u0010\u0019\"\u0004\b\"\u0010\u001aR.\u0010(\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b&\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001aR.\u0010)\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b)\u0010\u0017\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/Colors;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "", "p12", "<init>", "(JJJJJJJJJJJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "ColorUtilsCompanion", "()J", "(J)V", "IsEnabledMessage", "FlutterError", "IsEnabledMessageCompanion", "ArtificialStackFrames", "()Z", "(Z)V", "ToggleMessage", "Messages_gKt", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Colors {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final MutableState WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableState ColorUtils;
    private final MutableState FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableState ColorUtilsCompanion;
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableState WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableState Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableState ToggleMessage;
    private final MutableState WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableState ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableState WakelockPlusApiCodec;
    private final MutableState WakelockPlusApiCompanionExternalSyntheticLambda1;

    private Colors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, boolean z) {
        this.ToggleMessage = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.WakelockPlusApi = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j2), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j3), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.WakelockPlusApiCodec = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j4), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.IsEnabledMessage = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j5), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j6), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.FlutterError = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j7), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.Messages_gKt = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j8), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.WakelockPlusApiCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j9), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.ColorUtils = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j10), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.ToggleMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j11), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.ColorUtilsCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j12), (SnapshotMutationPolicy<Color>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.IsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Boolean.valueOf(z), (SnapshotMutationPolicy<Boolean>) SnapshotStateKt.WakelockPlusApiCompanion());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long ToggleMessageCompanion() {
        return ((Color) this.ToggleMessage.IsEnabledMessage()).Messages_gKt;
    }

    public final void WakelockPlusApi(long j) {
        this.ToggleMessage.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long Messages_gKt() {
        return ((Color) this.WakelockPlusApi.IsEnabledMessage()).Messages_gKt;
    }

    public final void WakelockPlusApiCompanion(long j) {
        this.WakelockPlusApi.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    public final void Messages_gKt(long j) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long WakelockPlusApiCompanion() {
        return ((Color) this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage()).Messages_gKt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return ((Color) this.WakelockPlusApiCodec.IsEnabledMessage()).Messages_gKt;
    }

    public final void WakelockPlusApiCompanioncodec2(long j) {
        this.WakelockPlusApiCodec.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long ColorUtilsCompanion() {
        return ((Color) this.IsEnabledMessage.IsEnabledMessage()).Messages_gKt;
    }

    public final void ColorUtilsCompanion(long j) {
        this.IsEnabledMessage.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long WakelockPlusApiCodec() {
        return ((Color) this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage()).Messages_gKt;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1(long j) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long IsEnabledMessage() {
        return ((Color) this.FlutterError.IsEnabledMessage()).Messages_gKt;
    }

    public final void IsEnabledMessageCompanion(long j) {
        this.FlutterError.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    public final void ColorUtils(long j) {
        this.Messages_gKt.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long IsEnabledMessageCompanion() {
        return ((Color) this.Messages_gKt.IsEnabledMessage()).Messages_gKt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long ToggleMessage() {
        return ((Color) this.WakelockPlusApiCompanion.IsEnabledMessage()).Messages_gKt;
    }

    public final void ToggleMessage(long j) {
        this.WakelockPlusApiCompanion.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long FlutterError() {
        return ((Color) this.ColorUtils.IsEnabledMessage()).Messages_gKt;
    }

    public final void IsEnabledMessage(long j) {
        this.ColorUtils.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    public final void ToggleMessageCompanion(long j) {
        this.ToggleMessageCompanion.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long WakelockPlusApi() {
        return ((Color) this.ToggleMessageCompanion.IsEnabledMessage()).Messages_gKt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long ColorUtils() {
        return ((Color) this.ColorUtilsCompanion.IsEnabledMessage()).Messages_gKt;
    }

    public final void FlutterError(long j) {
        this.ColorUtilsCompanion.IsEnabledMessage(Color.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ArtificialStackFrames() {
        return ((Boolean) this.IsEnabledMessageCompanion.IsEnabledMessage()).booleanValue();
    }

    public static /* synthetic */ Colors FlutterError(Colors colors) {
        return new Colors(colors.ToggleMessageCompanion(), colors.Messages_gKt(), colors.WakelockPlusApiCompanion(), colors.WakelockPlusApiCompanionExternalSyntheticLambda0(), colors.ColorUtilsCompanion(), colors.WakelockPlusApiCodec(), colors.IsEnabledMessage(), colors.IsEnabledMessageCompanion(), colors.ToggleMessage(), colors.FlutterError(), colors.WakelockPlusApi(), colors.ColorUtils(), colors.ArtificialStackFrames(), null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Colors(primary=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(ToggleMessageCompanion()));
        sb.append(", primaryVariant=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(Messages_gKt()));
        sb.append(", secondary=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(WakelockPlusApiCompanion()));
        sb.append(", secondaryVariant=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(WakelockPlusApiCompanionExternalSyntheticLambda0()));
        sb.append(", background=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(ColorUtilsCompanion()));
        sb.append(", surface=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(WakelockPlusApiCodec()));
        sb.append(", error=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(IsEnabledMessage()));
        sb.append(", onPrimary=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(IsEnabledMessageCompanion()));
        sb.append(", onSecondary=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(ToggleMessage()));
        sb.append(", onBackground=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(FlutterError()));
        sb.append(", onSurface=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(WakelockPlusApi()));
        sb.append(", onError=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(ColorUtils()));
        sb.append(", isLight=");
        sb.append(ArtificialStackFrames());
        sb.append(')');
        return sb.toString();
    }

    public final void ColorUtils(boolean z) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    public /* synthetic */ Colors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, z);
    }
}
