package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u009b\u0001\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010%\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b!\u0010(R\u001a\u0010&\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010*\u001a\u0004\b%\u0010+R \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b)\u0010-R\u001d\u0010#\u001a\u00020\u00078\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b)\u0010.\u001a\u0004\b&\u0010 R\u001c\u00101\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b0\u0010$R\u001a\u00102\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b/\u0010(R\u001d\u00100\u001a\u00020\u00108\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b1\u0010 R\u001d\u00103\u001a\u00020\u00128\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b2\u0010 R\u001a\u0010/\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b3\u0010(R\u001a\u00105\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b5\u0010(R\u001a\u00107\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010'\u001a\u0004\b7\u0010(R\u001a\u00108\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010'\u001a\u0004\b6\u0010(R\u001a\u00104\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010'\u001a\u0004\b4\u0010(\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorPath;", "Landroidx/compose/ui/graphics/vector/VectorNode;", "", "p0", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "p1", "Landroidx/compose/ui/graphics/PathFillType;", "p2", "Landroidx/compose/ui/graphics/Brush;", "p3", "", "p4", "p5", "p6", "p7", "Landroidx/compose/ui/graphics/StrokeCap;", "p8", "Landroidx/compose/ui/graphics/StrokeJoin;", "p9", "p10", "p11", "p12", "p13", "<init>", "(Ljava/lang/String;Ljava/util/List;ILandroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Brush;FFIIFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/Brush;", "ColorUtilsCompanion", "()Landroidx/compose/ui/graphics/Brush;", "IsEnabledMessage", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtils", "Ljava/lang/String;", "()Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "I", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "WakelockPlusApi", "ToggleMessage", "Messages_gKt", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorPath extends VectorNode {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<PathNode> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Brush IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final float ToggleMessage;
    private final float WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Brush WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final float ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX WARN: Multi-variable type inference failed */
    private VectorPath(String str, List<? extends PathNode> list, int i, Brush brush, float f, Brush brush2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        super(null);
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = list;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = brush;
        this.ColorUtils = f;
        this.WakelockPlusApi = brush2;
        this.ToggleMessage = f2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f3;
        this.ToggleMessageCompanion = i2;
        this.Messages_gKt = i3;
        this.WakelockPlusApiCompanion = f4;
        this.ArtificialStackFrames = f5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f6;
        this.WakelockPlusApiCodec = f7;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 != null && getClass() == p0.getClass()) {
            VectorPath vectorPath = (VectorPath) p0;
            return Intrinsics.areEqual(this.FlutterError, vectorPath.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, vectorPath.IsEnabledMessage) && this.ColorUtils == vectorPath.ColorUtils && Intrinsics.areEqual(this.WakelockPlusApi, vectorPath.WakelockPlusApi) && this.ToggleMessage == vectorPath.ToggleMessage && this.WakelockPlusApiCompanionExternalSyntheticLambda1 == vectorPath.WakelockPlusApiCompanionExternalSyntheticLambda1 && StrokeCap.FlutterError(this.ToggleMessageCompanion, vectorPath.ToggleMessageCompanion) && StrokeJoin.ColorUtils(this.Messages_gKt, vectorPath.Messages_gKt) && this.WakelockPlusApiCompanion == vectorPath.WakelockPlusApiCompanion && this.ArtificialStackFrames == vectorPath.ArtificialStackFrames && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == vectorPath.WakelockPlusApiCompanionExternalSyntheticLambda0 && this.WakelockPlusApiCodec == vectorPath.WakelockPlusApiCodec && PathFillType.IsEnabledMessageCompanion(this.ColorUtilsCompanion, vectorPath.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, vectorPath.IsEnabledMessageCompanion);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
        Brush brush = this.IsEnabledMessage;
        int iHashCode3 = brush != null ? brush.hashCode() : 0;
        int iFloatToIntBits = Float.floatToIntBits(this.ColorUtils);
        Brush brush2 = this.WakelockPlusApi;
        int iHashCode4 = brush2 != null ? brush2.hashCode() : 0;
        int iFloatToIntBits2 = Float.floatToIntBits(this.ToggleMessage);
        int iFloatToIntBits3 = Float.floatToIntBits(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int iColorUtilsCompanion = StrokeCap.ColorUtilsCompanion(this.ToggleMessageCompanion);
        int iFlutterError = StrokeJoin.FlutterError(this.Messages_gKt);
        int iFloatToIntBits4 = Float.floatToIntBits(this.WakelockPlusApiCompanion);
        int iFloatToIntBits5 = Float.floatToIntBits(this.ArtificialStackFrames);
        return (((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iFloatToIntBits) * 31) + iHashCode4) * 31) + iFloatToIntBits2) * 31) + iFloatToIntBits3) * 31) + iColorUtilsCompanion) * 31) + iFlutterError) * 31) + iFloatToIntBits4) * 31) + iFloatToIntBits5) * 31) + Float.floatToIntBits(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) * 31) + Float.floatToIntBits(this.WakelockPlusApiCodec)) * 31) + PathFillType.FlutterError(this.ColorUtilsCompanion);
    }

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final float getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final float getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final float getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final float getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final float getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final int getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final float getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final Brush getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final List<PathNode> ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Brush getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public /* synthetic */ VectorPath(String str, List list, int i, Brush brush, float f, Brush brush2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, i, brush, f, brush2, f2, f3, i2, i3, f4, f5, f6, f7);
    }
}
