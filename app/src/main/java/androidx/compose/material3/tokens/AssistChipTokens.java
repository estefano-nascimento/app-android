package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0005\u0010\u0011R\u001a\u0010\r\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011R\u001d\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0015\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0015\u0010\u0011R\u001d\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001a\u0010\u0019\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0016\u0010\u0011R\u001d\u0010\u0017\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u0018\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u001d\u0010\u001b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u001d\u0010\u001a\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u001d\u0010\u001e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u001f\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001a\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0010R\u001a\u0010 \u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0010\u001a\u0004\b\u0019\u0010\u0011R\u001d\u0010\u001d\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0014\u0010\"\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0010R\u0014\u0010!\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0010R\u0014\u0010#\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0010R\u0014\u0010%\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0010R\u001a\u0010$\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0010\u001a\u0004\b \u0010\u0011R\u001d\u0010'\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001a\u0010)\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u0010\u001a\u0004\b\u001f\u0010\u0011R\u001a\u0010&\u001a\u00020*8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001c\u0010-R\u0014\u0010(\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0010R\u0014\u0010+\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0010\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/AssistChipTokens;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "IsEnabledMessage", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ColorUtils", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "FlutterError", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "WakelockPlusApi", "ToggleMessageCompanion", "Messages_gKt", "ToggleMessage", "WakelockPlusApiCompanion", "ArtificialStackFrames", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "CoroutineDebuggingKt", "ICustomTabsCallbackDefault", "ICustomTabsCallback", "_BOUNDARY", "_CREATION", "ICustomTabsCallbackStub", "ICustomTabsServiceDefault", "ICustomTabsCallbackStubProxy", "ICustomTabsService", "ICustomTabsCallback_Parcel", "ICustomTabsServiceStubProxy", "IEngagementSignalsCallback", "ICustomTabsServiceStub", "IEngagementSignalsCallbackDefault", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "ICustomTabsService_Parcel", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;", "IEngagementSignalsCallback_Parcel"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AssistChipTokens {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private static final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private static final float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private static final float ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private static final float ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsCallbackStub;
    private static final ColorSchemeKeyTokens ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsCallbackStubProxy;
    private static final ColorSchemeKeyTokens ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private static final TypographyKeyTokens ICustomTabsServiceStubProxy;
    private static final float IEngagementSignalsCallback;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsServiceStub;

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApiCompanion;
    private static final ColorSchemeKeyTokens ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final float Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final float WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private static final float ArtificialStackFrames;
    private static final float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens CoroutineDebuggingKt;
    private static final ColorSchemeKeyTokens _CREATION;
    public static final AssistChipTokens INSTANCE = new AssistChipTokens();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final float IsEnabledMessage = Dp.FlutterError(32.0f);
    private static final ShapeKeyTokens ColorUtils = ShapeKeyTokens.CornerSmall;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtilsCompanion = ColorSchemeKeyTokens.SurfaceTint;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlutterError = ColorSchemeKeyTokens.OnSurface;

    private AssistChipTokens() {
    }

    static {
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        Messages_gKt = ElevationTokens.ColorUtils();
        WakelockPlusApiCompanion = ColorSchemeKeyTokens.OnSurface;
        WakelockPlusApi = ColorSchemeKeyTokens.Surface;
        ElevationTokens elevationTokens2 = ElevationTokens.INSTANCE;
        ToggleMessageCompanion = ElevationTokens.IsEnabledMessageCompanion();
        WakelockPlusApiCompanionExternalSyntheticLambda1 = ColorSchemeKeyTokens.OnSurface;
        ElevationTokens elevationTokens3 = ElevationTokens.INSTANCE;
        ArtificialStackFrames = ElevationTokens.IsEnabledMessage();
        ElevationTokens elevationTokens4 = ElevationTokens.INSTANCE;
        WakelockPlusApiCodec = ElevationTokens.IsEnabledMessageCompanion();
        ElevationTokens elevationTokens5 = ElevationTokens.INSTANCE;
        WakelockPlusApiCompanioncodec2 = ElevationTokens.FlutterError();
        ElevationTokens elevationTokens6 = ElevationTokens.INSTANCE;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = ElevationTokens.IsEnabledMessageCompanion();
        ElevationTokens elevationTokens7 = ElevationTokens.INSTANCE;
        ICustomTabsCallback = ElevationTokens.IsEnabledMessage();
        _BOUNDARY = ColorSchemeKeyTokens.OnSurface;
        CoroutineDebuggingKt = ColorSchemeKeyTokens.OnSurface;
        _CREATION = ColorSchemeKeyTokens.Outline;
        ICustomTabsCallbackDefault = Dp.FlutterError(1.0f);
        ICustomTabsCallbackStub = ColorSchemeKeyTokens.OnSurface;
        ICustomTabsCallback_Parcel = ColorSchemeKeyTokens.OnSurface;
        IEngagementSignalsCallbackDefault = ColorSchemeKeyTokens.OnSurface;
        ICustomTabsServiceStubProxy = TypographyKeyTokens.LabelLarge;
        ICustomTabsService_Parcel = ColorSchemeKeyTokens.OnSurface;
        IsEnabledMessageCompanion = ColorSchemeKeyTokens.OnSurface;
        ToggleMessage = ColorSchemeKeyTokens.Primary;
        ICustomTabsServiceDefault = ColorSchemeKeyTokens.Primary;
        ICustomTabsCallbackStubProxy = ColorSchemeKeyTokens.Primary;
        ICustomTabsService = ColorSchemeKeyTokens.Primary;
        IEngagementSignalsCallback = Dp.FlutterError(18.0f);
        ICustomTabsServiceStub = ColorSchemeKeyTokens.Primary;
    }

    public static TypographyKeyTokens CoroutineDebuggingKt() {
        return ICustomTabsServiceStubProxy;
    }

    public static ColorSchemeKeyTokens _BOUNDARY() {
        return IEngagementSignalsCallbackDefault;
    }

    public static float ICustomTabsCallback() {
        return IEngagementSignalsCallback;
    }

    public static ColorSchemeKeyTokens _CREATION() {
        return ICustomTabsService;
    }

    public static float ICustomTabsCallbackDefault() {
        return ICustomTabsCallbackDefault;
    }

    public static ColorSchemeKeyTokens WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return _CREATION;
    }

    public static ColorSchemeKeyTokens WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return _BOUNDARY;
    }

    public static float WakelockPlusApiCodec() {
        return ICustomTabsCallback;
    }

    public static float ArtificialStackFrames() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static float WakelockPlusApiCompanioncodec2() {
        return WakelockPlusApiCompanioncodec2;
    }

    public static float ToggleMessageCompanion() {
        return WakelockPlusApiCodec;
    }

    public static float Messages_gKt() {
        return ArtificialStackFrames;
    }

    public static ColorSchemeKeyTokens WakelockPlusApiCompanion() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static float WakelockPlusApi() {
        return ToggleMessageCompanion;
    }

    public static ColorSchemeKeyTokens ToggleMessage() {
        return WakelockPlusApi;
    }

    public static float IsEnabledMessage() {
        return Messages_gKt;
    }

    public static ColorSchemeKeyTokens ColorUtils() {
        return FlutterError;
    }

    public static ColorSchemeKeyTokens ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static ShapeKeyTokens FlutterError() {
        return ColorUtils;
    }

    public static float IsEnabledMessageCompanion() {
        return IsEnabledMessage;
    }
}
