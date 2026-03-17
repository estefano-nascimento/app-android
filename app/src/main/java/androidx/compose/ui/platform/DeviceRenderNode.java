package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RenderEffect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000bH&¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\fJ5\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00020\u0011H&¢\u0006\u0004\b\u0003\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\r\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\r\u0010\u0019J/\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH&¢\u0006\u0004\b\u0007\u0010\u001bR\u001c\u0010\u001f\u001a\u00020\u001c8'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u001d\"\u0004\b\r\u0010\u001eR\u0016\u0010\r\u001a\u00020\u000b8&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u001f\u0010\fR\u0014\u0010\u0003\u001a\u00020\u000b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010 R\u0016\u0010\u0016\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u0003\u0010\u001eR\u001c\u0010\u0007\u001a\u00020\u00158'@'X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010!\"\u0004\b\u0007\u0010\"R\u001c\u0010#\u001a\u00020\u00158'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010!\"\u0004\b\u001f\u0010\"R\u0019\u0010%\u001a\u00020$8&@'X¦\u000eø\u0001\u0000¢\u0006\u0006\"\u0004\b\u0016\u0010\fR\u001c\u0010&\u001a\u00020\u001c8'@'X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u001d\"\u0004\b\u0007\u0010\u001eR\u0014\u0010'\u001a\u00020\u00158'X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0014\u0010(\u001a\u00020\u000b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010 R\u0014\u0010)\u001a\u00020\u000b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010 R\u0016\u0010*\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u0016\u0010\u001eR\u0016\u0010+\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u001f\u0010\u001eR\u0018\u0010.\u001a\u0004\u0018\u00010,8&@'X¦\u000e¢\u0006\u0006\"\u0004\b\r\u0010-R\u0014\u0010/\u001a\u00020\u000b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010 R\u0016\u00100\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b#\u0010\u001eR\u0016\u00101\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b&\u0010\u001eR\u0016\u00102\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b'\u0010\u001eR\u0016\u00103\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b(\u0010\u001eR\u0016\u00104\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b%\u0010\u001eR\u0016\u00105\u001a\u00020\u000b8&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u0003\u0010\fR\u0014\u00106\u001a\u00020\u000b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010 R\u0016\u00107\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b+\u0010\u001eR\u0016\u00108\u001a\u00020\u001c8&@'X¦\u000e¢\u0006\u0006\"\u0004\b)\u0010\u001eR\u0014\u00109\u001a\u00020\u000b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010 ø\u0001\u0001\u0082\u0002\n\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/DeviceRenderNode;", "", "", "ColorUtilsCompanion", "()V", "Landroid/graphics/Canvas;", "p0", "ColorUtils", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Matrix;", "(Landroid/graphics/Matrix;)V", "", "(I)V", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/CanvasHolder;", "Landroidx/compose/ui/graphics/Path;", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "p2", "(Landroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/Path;Lkotlin/jvm/functions/Function1;)V", "", "IsEnabledMessage", "(Z)Z", "Landroid/graphics/Outline;", "(Landroid/graphics/Outline;)V", "p3", "(IIII)Z", "", "()F", "(F)V", "FlutterError", "()I", "()Z", "(Z)V", "ToggleMessageCompanion", "Landroidx/compose/ui/graphics/CompositingStrategy;", "ToggleMessage", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "WakelockPlusApiCodec", "Landroidx/compose/ui/graphics/RenderEffect;", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "_CREATION", "_BOUNDARY", "CoroutineDebuggingKt", "ICustomTabsCallback", "ICustomTabsCallbackDefault", "ICustomTabsCallbackStub", "ICustomTabsService", "ICustomTabsServiceDefault", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStubProxy"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface DeviceRenderNode {
    int ColorUtils();

    void ColorUtils(float f);

    void ColorUtils(int p0);

    void ColorUtils(Canvas p0);

    void ColorUtils(Matrix p0);

    void ColorUtils(boolean z);

    boolean ColorUtils(int p0, int p1, int p2, int p3);

    void ColorUtilsCompanion();

    void ColorUtilsCompanion(float f);

    void ColorUtilsCompanion(int i);

    void ColorUtilsCompanion(CanvasHolder p0, Path p1, Function1<? super androidx.compose.ui.graphics.Canvas, Unit> p2);

    void FlutterError(float f);

    void FlutterError(int i);

    void FlutterError(boolean z);

    boolean FlutterError();

    float IsEnabledMessage();

    void IsEnabledMessage(float f);

    void IsEnabledMessage(int i);

    boolean IsEnabledMessage(boolean p0);

    void IsEnabledMessageCompanion(float f);

    void IsEnabledMessageCompanion(int p0);

    void IsEnabledMessageCompanion(Outline p0);

    void IsEnabledMessageCompanion(RenderEffect renderEffect);

    boolean IsEnabledMessageCompanion();

    int Messages_gKt();

    void Messages_gKt(float f);

    int ToggleMessage();

    void ToggleMessage(float f);

    void ToggleMessageCompanion(float f);

    boolean ToggleMessageCompanion();

    float WakelockPlusApi();

    void WakelockPlusApi(float f);

    int WakelockPlusApiCodec();

    void WakelockPlusApiCodec(float f);

    int WakelockPlusApiCompanion();

    void WakelockPlusApiCompanion(float f);

    void WakelockPlusApiCompanionExternalSyntheticLambda0(float f);

    int WakelockPlusApiCompanionExternalSyntheticLambda1();
}
