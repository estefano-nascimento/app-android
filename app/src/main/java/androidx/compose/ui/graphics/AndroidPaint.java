package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.graphics.BlendMode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0013\u0010\b\u001a\u00060\u0004j\u0002`\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u000b\u0010\u0011R'\u0010\b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n8W@WX\u0096\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u000f\u0010\u0014R'\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158W@WX\u0096\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\r\u0010\u0016\"\u0004\b\u000f\u0010\u0017R(\u0010\u000f\u001a\u0004\u0018\u00010\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u00188W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0019\"\u0004\b\u000f\u0010\u001aR'\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001b8W@WX\u0096\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\r\u0010\u0014R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u001e\u0010$\u001a\n\u0018\u00010!j\u0004\u0018\u0001`\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010#R.\u0010'\u001a\u0004\u0018\u00010%2\b\u0010\u0005\u001a\u0004\u0018\u00010%8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(\"\u0004\b\u000f\u0010)R4\u0010,\u001a\n\u0018\u00010!j\u0004\u0018\u0001`\"2\u000e\u0010\u0005\u001a\n\u0018\u00010!j\u0004\u0018\u0001`\"8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010*\"\u0004\b\u0012\u0010+R'\u0010.\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020-8W@WX\u0096\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b$\u0010\u0013\"\u0004\b\b\u0010\u0014R'\u00100\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020/8W@WX\u0096\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u0012\u0010\u0014R$\u00101\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u0010\u0010\"\u0004\b\b\u0010\u0011R$\u00102\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b.\u0010\u0010\"\u0004\b\u0012\u0010\u0011R!\u00104\u001a\u0002032\u0006\u0010\u0005\u001a\u0002038V@WX\u0096\u000eø\u0001\u0000¢\u0006\u0006\"\u0004\b\u000b\u0010\u0014\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/AndroidPaint;", "Landroidx/compose/ui/graphics/Paint;", "<init>", "()V", "Landroid/graphics/Paint;", "p0", "(Landroid/graphics/Paint;)V", "Landroidx/compose/ui/graphics/ColorUtilsCompanion;", "FlutterError", "()Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/BlendMode;", "ColorUtils", "I", "ColorUtilsCompanion", "", "IsEnabledMessage", "()F", "(F)V", "IsEnabledMessageCompanion", "()I", "(I)V", "Landroidx/compose/ui/graphics/Color;", "()J", "(J)V", "Landroidx/compose/ui/graphics/ColorFilter;", "()Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/FilterQuality;", "Messages_gKt", "ToggleMessage", "Landroidx/compose/ui/graphics/ColorFilter;", "Landroid/graphics/Paint;", "ToggleMessageCompanion", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "Landroid/graphics/Shader;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/graphics/PathEffect;", "Landroidx/compose/ui/graphics/PathEffect;", "WakelockPlusApi", "()Landroidx/compose/ui/graphics/PathEffect;", "(Landroidx/compose/ui/graphics/PathEffect;)V", "()Landroid/graphics/Shader;", "(Landroid/graphics/Shader;)V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/graphics/StrokeCap;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/graphics/StrokeJoin;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCodec", "Landroidx/compose/ui/graphics/PaintingStyle;", "_BOUNDARY"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidPaint implements Paint {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Shader WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ColorFilter Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private PathEffect WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private android.graphics.Paint ToggleMessageCompanion;

    public AndroidPaint(android.graphics.Paint paint) {
        this.ToggleMessageCompanion = paint;
        BlendMode.Companion companion = BlendMode.INSTANCE;
        this.ColorUtilsCompanion = BlendMode.Companion.ICustomTabsServiceStub();
    }

    public AndroidPaint() {
        this(AndroidPaint_androidKt.FlutterError());
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final float IsEnabledMessage() {
        return AndroidPaint_androidKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void ColorUtils(float f) {
        AndroidPaint_androidKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion, f);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final long ColorUtilsCompanion() {
        return AndroidPaint_androidKt.IsEnabledMessage(this.ToggleMessageCompanion);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void IsEnabledMessage(long j) {
        AndroidPaint_androidKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion, j);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void IsEnabledMessage(int i) {
        if (BlendMode.IsEnabledMessage(this.ColorUtilsCompanion, i)) {
            return;
        }
        this.ColorUtilsCompanion = i;
        AndroidPaint_androidKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion, i);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void ColorUtils(int i) {
        AndroidPaint_androidKt.IsEnabledMessage(this.ToggleMessageCompanion, i);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final float WakelockPlusApiCompanioncodec2() {
        return AndroidPaint_androidKt.ToggleMessageCompanion(this.ToggleMessageCompanion);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void IsEnabledMessageCompanion(float f) {
        AndroidPaint_androidKt.FlutterError(this.ToggleMessageCompanion, f);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final int WakelockPlusApiCompanion() {
        return AndroidPaint_androidKt.FlutterError(this.ToggleMessageCompanion);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void FlutterError(int i) {
        AndroidPaint_androidKt.ColorUtilsCompanion(this.ToggleMessageCompanion, i);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final int ToggleMessage() {
        return AndroidPaint_androidKt.Messages_gKt(this.ToggleMessageCompanion);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void IsEnabledMessageCompanion(int i) {
        AndroidPaint_androidKt.ColorUtils(this.ToggleMessageCompanion, i);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final float ArtificialStackFrames() {
        return AndroidPaint_androidKt.ToggleMessage(this.ToggleMessageCompanion);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void FlutterError(float f) {
        AndroidPaint_androidKt.ColorUtilsCompanion(this.ToggleMessageCompanion, f);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final int Messages_gKt() {
        return AndroidPaint_androidKt.ColorUtilsCompanion(this.ToggleMessageCompanion);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void ColorUtilsCompanion(int i) {
        AndroidPaint_androidKt.FlutterError(this.ToggleMessageCompanion, i);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void IsEnabledMessageCompanion(Shader shader) {
        this.WakelockPlusApiCompanion = shader;
        AndroidPaint_androidKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion, shader);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void IsEnabledMessage(ColorFilter colorFilter) {
        this.Messages_gKt = colorFilter;
        AndroidPaint_androidKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion, colorFilter);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void IsEnabledMessage(PathEffect pathEffect) {
        AndroidPaint_androidKt.FlutterError(this.ToggleMessageCompanion, pathEffect);
        this.WakelockPlusApi = pathEffect;
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final Shader getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final PathEffect getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final ColorFilter getMessages_gKt() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final android.graphics.Paint getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }
}
