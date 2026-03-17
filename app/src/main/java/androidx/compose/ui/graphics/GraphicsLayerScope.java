package androidx.compose.ui.graphics;

import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u00020\u00028&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u0003\u0010\u0004R!\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@WX\u0096\u000eø\u0001\u0000¢\u0006\u0006\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0004R\u0016\u0010\u0011\u001a\u00020\u000e8f@'X¦\u000e¢\u0006\u0006\"\u0004\b\u000f\u0010\u0010R!\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00128V@WX\u0096\u000eø\u0001\u0000¢\u0006\u0006\"\u0004\b\u000b\u0010\u0013R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u00148V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b\u000f\u0010\u0015R\u001c\u0010\b\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\f\"\u0004\b\b\u0010\u0004R\u001c\u0010\u0017\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0017\u0010\u0004R\u001c\u0010\u0003\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0016\u0010\u0004R\u001c\u0010\r\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\f\"\u0004\b\u0018\u0010\u0004R\u001c\u0010\u0019\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\f\"\u0004\b\u0019\u0010\u0004R\u0016\u0010\u0018\u001a\u00020\u00028&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u001a\u0010\u0004R\u0016\u0010\u001a\u001a\u00020\u001b8&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u000b\u0010\u001cR\u0017\u0010\u001f\u001a\u00020\u001d8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\b\u0010\u001eR!\u0010 \u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@WX\u0096\u000eø\u0001\u0000¢\u0006\u0006\"\u0004\b\u0003\u0010\tR\u001f\u0010\"\u001a\u00020!8'@'X¦\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\u0017\u0010\u001e\"\u0004\b\u0016\u0010\tR\u001c\u0010#\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001f\u0010\u0004R\u001c\u0010$\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\f\"\u0004\b \u0010\u0004ø\u0001\u0001\u0082\u0002\n\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Landroidx/compose/ui/unit/Density;", "", "WakelockPlusApiCompanion", "(F)V", "FlutterError", "Landroidx/compose/ui/graphics/Color;", "p0", "ToggleMessage", "(J)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "()F", "Messages_gKt", "", "IsEnabledMessage", "(Z)V", "ColorUtils", "Landroidx/compose/ui/graphics/CompositingStrategy;", "(I)V", "Landroidx/compose/ui/graphics/RenderEffect;", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/ui/graphics/Shape;)V", "Landroidx/compose/ui/geometry/Size;", "()J", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "Landroidx/compose/ui/graphics/TransformOrigin;", "_CREATION", "_BOUNDARY", "ICustomTabsCallbackDefault"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface GraphicsLayerScope extends Density {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    float ArtificialStackFrames();

    void ArtificialStackFrames(float f);

    float FlutterError();

    float IsEnabledMessage();

    void IsEnabledMessage(RenderEffect renderEffect);

    void IsEnabledMessage(boolean z);

    float IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(int i);

    void IsEnabledMessageCompanion(Shape shape);

    float Messages_gKt();

    void Messages_gKt(float f);

    long ToggleMessage();

    void ToggleMessage(float f);

    void ToggleMessage(long j);

    float ToggleMessageCompanion();

    void ToggleMessageCompanion(float f);

    void ToggleMessageCompanion(long j);

    long WakelockPlusApi();

    void WakelockPlusApi(float f);

    void WakelockPlusApiCodec(float f);

    float WakelockPlusApiCompanion();

    void WakelockPlusApiCompanion(float f);

    void WakelockPlusApiCompanion(long j);

    void WakelockPlusApiCompanionExternalSyntheticLambda0(float f);

    float WakelockPlusApiCompanionExternalSyntheticLambda1();

    void WakelockPlusApiCompanionExternalSyntheticLambda1(float f);

    void WakelockPlusApiCompanioncodec2(float f);
}
