package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u000b\u001a\u00020\u00068'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001f\u0010\u0007\u001a\u00020\f8'@'X¦\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u0007\u0010\u000fR\u001f\u0010\u0004\u001a\u00020\u00108'@'X¦\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\u000b\u0010\u0011\"\u0004\b\u0007\u0010\u0012R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00138'@'X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u0007\u0010\u0015R\u001f\u0010\r\u001a\u00020\u00168'@'X¦\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u000b\u0010\u000fR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00188'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u0007\u0010\u001bR$\u0010!\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e8'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001f\"\u0004\b\r\u0010 R\u001f\u0010\u0019\u001a\u00020\"8'@'X¦\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b!\u0010\u000e\"\u0004\b\u0004\u0010\u000fR\u001f\u0010\u0017\u001a\u00020#8'@'X¦\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b$\u0010\u000e\"\u0004\b\r\u0010\u000fR\u001c\u0010$\u001a\u00020\u00068'@'X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010\b\"\u0004\b\u0004\u0010\nR\u001c\u0010&\u001a\u00020\u00068'@'X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\b\"\u0004\b\r\u0010\nR\u0019\u0010(\u001a\u00020'8&@'X¦\u000eø\u0001\u0000¢\u0006\u0006\"\u0004\b\t\u0010\u000fø\u0001\u0001\u0082\u0002\n\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/Paint;", "", "Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/ColorUtilsCompanion;", "FlutterError", "()Landroid/graphics/Paint;", "", "IsEnabledMessage", "()F", "ColorUtils", "(F)V", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/BlendMode;", "IsEnabledMessageCompanion", "()I", "(I)V", "Landroidx/compose/ui/graphics/Color;", "()J", "(J)V", "Landroidx/compose/ui/graphics/ColorFilter;", "()Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/FilterQuality;", "Messages_gKt", "Landroidx/compose/ui/graphics/PathEffect;", "WakelockPlusApi", "()Landroidx/compose/ui/graphics/PathEffect;", "(Landroidx/compose/ui/graphics/PathEffect;)V", "ToggleMessageCompanion", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "()Landroid/graphics/Shader;", "(Landroid/graphics/Shader;)V", "WakelockPlusApiCompanion", "Landroidx/compose/ui/graphics/StrokeCap;", "Landroidx/compose/ui/graphics/StrokeJoin;", "ToggleMessage", "ArtificialStackFrames", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/graphics/PaintingStyle;", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Paint {
    float ArtificialStackFrames();

    ColorFilter ColorUtils();

    void ColorUtils(float f);

    void ColorUtils(int i);

    long ColorUtilsCompanion();

    void ColorUtilsCompanion(int i);

    android.graphics.Paint FlutterError();

    void FlutterError(float f);

    void FlutterError(int i);

    float IsEnabledMessage();

    void IsEnabledMessage(int i);

    void IsEnabledMessage(long j);

    void IsEnabledMessage(ColorFilter colorFilter);

    void IsEnabledMessage(PathEffect pathEffect);

    int IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(float f);

    void IsEnabledMessageCompanion(int i);

    void IsEnabledMessageCompanion(Shader shader);

    int Messages_gKt();

    int ToggleMessage();

    Shader ToggleMessageCompanion();

    PathEffect WakelockPlusApi();

    int WakelockPlusApiCompanion();

    float WakelockPlusApiCompanioncodec2();
}
