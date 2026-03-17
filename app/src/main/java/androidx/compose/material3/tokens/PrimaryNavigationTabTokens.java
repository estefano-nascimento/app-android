package androidx.compose.material3.tokens;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0011\u0010\b\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\rR\u001d\u0010\u0012\u001a\u00020\u000e8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0007\u0010\u0011R\u001a\u0010\u000f\u001a\u00020\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\b\u0010\u0016R\u001a\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\n\u0010\rR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u001a\u0010\u0017\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\t\u0010\rR\u0017\u0010\u001a\u001a\u00020\u000e8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010R\u001d\u0010\u001b\u001a\u00020\u000e8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001d\u001a\u00020\u000e8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001f\u0010\u0010R\u0017\u0010!\u001a\u00020\u000e8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b \u0010\u0010R\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0006R\u0014\u0010 \u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0006R\u0014\u0010%\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0006R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0006R\u0014\u0010$\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0006R\u0014\u0010&\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0006R\u0014\u0010'\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0006R\u001a\u0010*\u001a\u00020)8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u0014\u0010,\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/PrimaryNavigationTabTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "FlutterError", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "WakelockPlusApiCompanion", "ToggleMessage", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "Landroidx/compose/ui/unit/Dp;", "ToggleMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "Messages_gKt", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "WakelockPlusApi", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "_BOUNDARY", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ICustomTabsCallback", "ICustomTabsCallbackDefault", "CoroutineDebuggingKt", "_CREATION", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStubProxy", "ICustomTabsServiceDefault", "ICustomTabsService", "ICustomTabsCallbackStub", "IEngagementSignalsCallback", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "ICustomTabsServiceStub", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PrimaryNavigationTabTokens {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final ColorSchemeKeyTokens ColorUtilsCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsCallbackDefault;
    private static final ColorSchemeKeyTokens FlutterError;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private static final float _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private static final float CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsService;
    private static final TypographyKeyTokens ICustomTabsServiceStub;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsCallbackStub;
    private static final ColorSchemeKeyTokens IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final float WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApiCompanion;
    private static final float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private static final ShapeKeyTokens ArtificialStackFrames;
    private static final ColorSchemeKeyTokens _CREATION;
    public static final PrimaryNavigationTabTokens INSTANCE = new PrimaryNavigationTabTokens();
    private static final ColorSchemeKeyTokens ToggleMessage = ColorSchemeKeyTokens.Primary;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final float Messages_gKt = Dp.FlutterError(3.0f);

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final RoundedCornerShape ToggleMessageCompanion = RoundedCornerShapeKt.ColorUtilsCompanion(Dp.FlutterError(3.0f));

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApiCompanionExternalSyntheticLambda1 = ColorSchemeKeyTokens.Surface;

    private PrimaryNavigationTabTokens() {
    }

    static {
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        WakelockPlusApiCodec = ElevationTokens.IsEnabledMessage();
        WakelockPlusApiCompanioncodec2 = Dp.FlutterError(48.0f);
        ArtificialStackFrames = ShapeKeyTokens.CornerNone;
        FlutterError = ColorSchemeKeyTokens.Primary;
        IsEnabledMessage = ColorSchemeKeyTokens.Primary;
        IsEnabledMessageCompanion = ColorSchemeKeyTokens.Primary;
        WakelockPlusApiCompanion = ColorSchemeKeyTokens.Primary;
        _BOUNDARY = Dp.FlutterError(64.0f);
        CoroutineDebuggingKt = Dp.FlutterError(24.0f);
        _CREATION = ColorSchemeKeyTokens.OnSurface;
        ICustomTabsCallback = ColorSchemeKeyTokens.OnSurface;
        ICustomTabsCallback_Parcel = ColorSchemeKeyTokens.OnSurfaceVariant;
        ICustomTabsService = ColorSchemeKeyTokens.OnSurface;
        ColorUtilsCompanion = ColorSchemeKeyTokens.Primary;
        ColorUtils = ColorSchemeKeyTokens.Primary;
        WakelockPlusApi = ColorSchemeKeyTokens.Primary;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = ColorSchemeKeyTokens.Primary;
        ICustomTabsCallbackDefault = ColorSchemeKeyTokens.OnSurface;
        ICustomTabsServiceDefault = ColorSchemeKeyTokens.OnSurface;
        ICustomTabsCallbackStubProxy = ColorSchemeKeyTokens.OnSurfaceVariant;
        ICustomTabsCallbackStub = ColorSchemeKeyTokens.OnSurface;
        ICustomTabsServiceStub = TypographyKeyTokens.TitleSmall;
    }

    public static TypographyKeyTokens WakelockPlusApi() {
        return ICustomTabsServiceStub;
    }

    public static float WakelockPlusApiCompanion() {
        return WakelockPlusApiCompanioncodec2;
    }

    public static ColorSchemeKeyTokens IsEnabledMessageCompanion() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static ColorSchemeKeyTokens ColorUtils() {
        return WakelockPlusApi;
    }

    public static RoundedCornerShape IsEnabledMessage() {
        return ToggleMessageCompanion;
    }

    public static float ColorUtilsCompanion() {
        return Messages_gKt;
    }

    public static ColorSchemeKeyTokens FlutterError() {
        return ToggleMessage;
    }
}
