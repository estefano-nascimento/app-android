package androidx.compose.material3.tokens;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0015\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0017\u0010\t\u001a\u00020\r8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\t\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0007\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0018\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001c\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u000fR\u0014\u0010\u001e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u000fR\u0017\u0010\u001a\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001e\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u000fR\u0014\u0010 \u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u000fR\u0017\u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b!\u0010\u0006R\u0014\u0010\"\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u000fR\u0014\u0010#\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u000fR\u0017\u0010!\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b$\u0010\u0006R\u001a\u0010%\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010R\u0017\u0010$\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b&\u0010\u0006R\u0014\u0010(\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\u000fR\u0014\u0010'\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u000fR\u0017\u0010&\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b)\u0010\u0006R\u0014\u0010+\u001a\u00020*8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001d\u0010/\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b\f\u0010.R\u001a\u0010-\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u000f\u001a\u0004\b\u0005\u0010\u0010R\u0017\u0010)\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b0\u0010\u0006R\u0014\u00100\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\u000fR\u0017\u00103\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b2\u0010\u0006R\u0014\u00104\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010\u000fR\u0017\u00102\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b4\u0010\u0006R\u0014\u00101\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010\u000fR\u0014\u00105\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\u000fR\u0017\u00108\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b7\u0010\u0006R\u0014\u00106\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\u000fR\u0017\u00107\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b9\u0010\u0006R\u0014\u00109\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010\u000fR\u0017\u0010:\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b;\u0010\u0006R\u001a\u0010=\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010>\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b>\u0010\u0006R\u0014\u0010<\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u0010\u000fR\u0017\u0010;\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b?\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/CheckboxTokens;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ColorUtilsCompanion", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ColorUtils", "IsEnabledMessage", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "WakelockPlusApi", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ToggleMessage", "Messages_gKt", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "_CREATION", "ICustomTabsCallbackDefault", "ICustomTabsCallback", "CoroutineDebuggingKt", "_BOUNDARY", "ICustomTabsServiceDefault", "ICustomTabsService", "ICustomTabsCallbackStub", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStubProxy", "IEngagementSignalsCallbackDefault", "ICustomTabsServiceStub", "ICustomTabsService_Parcel", "IEngagementSignalsCallback", "ICustomTabsServiceStubProxy", "IEngagementSignalsCallbackStubProxy", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "IEngagementSignalsCallbackStub", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "IPostMessageServiceDefault", "()F", "IPostMessageService", "IEngagementSignalsCallback_Parcel", "IPostMessageServiceStubProxy", "IPostMessageServiceStub", "IPostMessageService_Parcel", "ITrustedWebActivityCallback", "ITrustedWebActivityCallbackDefault", "ITrustedWebActivityServiceDefault", "ITrustedWebActivityService", "ITrustedWebActivityCallback_Parcel", "ITrustedWebActivityCallbackStubProxy", "ITrustedWebActivityCallbackStub", "INotificationSideChannel", "ITrustedWebActivityServiceStubProxy", "ITrustedWebActivityServiceStub", "INotificationSideChannelDefault", "ITrustedWebActivityService_Parcel"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CheckboxTokens {
    public static final CheckboxTokens INSTANCE = new CheckboxTokens();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final float FlutterError = Dp.FlutterError(18.0f);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final RoundedCornerShape ColorUtils = RoundedCornerShapeKt.ColorUtilsCompanion(Dp.FlutterError(2.0f));

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(18.0f);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final float IsEnabledMessage = Dp.FlutterError(18.0f);

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtilsCompanion = ColorSchemeKeyTokens.Primary;
    private static final ColorSchemeKeyTokens ToggleMessage = ColorSchemeKeyTokens.OnSurface;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final float WakelockPlusApiCompanion = Dp.FlutterError(0.0f);

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApi = ColorSchemeKeyTokens.Surface;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens Messages_gKt = ColorSchemeKeyTokens.Error;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ToggleMessageCompanion = ColorSchemeKeyTokens.Error;
    private static final ColorSchemeKeyTokens WakelockPlusApiCompanionExternalSyntheticLambda1 = ColorSchemeKeyTokens.OnError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private static final float WakelockPlusApiCompanionExternalSyntheticLambda0 = Dp.FlutterError(0.0f);

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApiCodec = ColorSchemeKeyTokens.Error;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ArtificialStackFrames = ColorSchemeKeyTokens.OnError;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private static final float WakelockPlusApiCompanioncodec2 = Dp.FlutterError(0.0f);

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsCallback = ColorSchemeKeyTokens.OnError;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsCallbackDefault = ColorSchemeKeyTokens.Error;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens _BOUNDARY = ColorSchemeKeyTokens.OnError;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private static final float _CREATION = Dp.FlutterError(0.0f);

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens CoroutineDebuggingKt = ColorSchemeKeyTokens.Primary;
    private static final ColorSchemeKeyTokens ICustomTabsService = ColorSchemeKeyTokens.OnPrimary;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private static final float ICustomTabsServiceDefault = Dp.FlutterError(0.0f);
    private static final ColorSchemeKeyTokens ICustomTabsCallback_Parcel = ColorSchemeKeyTokens.Primary;
    private static final ColorSchemeKeyTokens ICustomTabsCallbackStubProxy = ColorSchemeKeyTokens.OnPrimary;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private static final float ICustomTabsCallbackStub = Dp.FlutterError(0.0f);
    private static final ColorSchemeKeyTokens ICustomTabsServiceStub = ColorSchemeKeyTokens.OnPrimary;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private static final float IEngagementSignalsCallbackDefault = Dp.FlutterError(0.0f);

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ICustomTabsServiceStubProxy = ColorSchemeKeyTokens.Primary;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IEngagementSignalsCallback = ColorSchemeKeyTokens.OnPrimary;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    private static final float ICustomTabsService_Parcel = Dp.FlutterError(0.0f);
    private static final ShapeKeyTokens IEngagementSignalsCallbackStub = ShapeKeyTokens.CornerFull;

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from kotlin metadata */
    private static final float IPostMessageService = Dp.FlutterError(40.0f);

    /* JADX INFO: renamed from: IPostMessageService, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IPostMessageServiceDefault = ColorSchemeKeyTokens.OnSurface;

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    private static final float IEngagementSignalsCallbackStubProxy = Dp.FlutterError(2.0f);

    /* JADX INFO: renamed from: IPostMessageServiceStubProxy, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IEngagementSignalsCallback_Parcel = ColorSchemeKeyTokens.Error;

    /* JADX INFO: renamed from: IPostMessageServiceStub, reason: from kotlin metadata */
    private static final float IPostMessageService_Parcel = Dp.FlutterError(2.0f);

    /* JADX INFO: renamed from: IPostMessageService_Parcel, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ITrustedWebActivityCallback = ColorSchemeKeyTokens.Error;

    /* JADX INFO: renamed from: ITrustedWebActivityCallback, reason: from kotlin metadata */
    private static final float IPostMessageServiceStub = Dp.FlutterError(2.0f);

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackDefault, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IPostMessageServiceStubProxy = ColorSchemeKeyTokens.Error;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceDefault, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ITrustedWebActivityCallbackDefault = ColorSchemeKeyTokens.Error;

    /* JADX INFO: renamed from: ITrustedWebActivityService, reason: from kotlin metadata */
    private static final float ITrustedWebActivityCallback_Parcel = Dp.FlutterError(2.0f);

    /* JADX INFO: renamed from: ITrustedWebActivityCallback_Parcel, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ITrustedWebActivityServiceDefault = ColorSchemeKeyTokens.OnSurface;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStubProxy, reason: from kotlin metadata */
    private static final float ITrustedWebActivityService = Dp.FlutterError(2.0f);

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStub, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ITrustedWebActivityCallbackStubProxy = ColorSchemeKeyTokens.OnSurface;

    /* JADX INFO: renamed from: INotificationSideChannel, reason: from kotlin metadata */
    private static final float ITrustedWebActivityCallbackStub = Dp.FlutterError(2.0f);

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStubProxy, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ITrustedWebActivityServiceStub = ColorSchemeKeyTokens.OnSurfaceVariant;
    private static final float INotificationSideChannelDefault = Dp.FlutterError(2.0f);

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStub, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ITrustedWebActivityServiceStubProxy = ColorSchemeKeyTokens.OnSurface;

    /* JADX INFO: renamed from: ITrustedWebActivityService_Parcel, reason: from kotlin metadata */
    private static final float INotificationSideChannel = Dp.FlutterError(2.0f);

    private CheckboxTokens() {
    }

    public static ColorSchemeKeyTokens WakelockPlusApi() {
        return ITrustedWebActivityServiceStub;
    }

    public static ColorSchemeKeyTokens IsEnabledMessageCompanion() {
        return IPostMessageServiceDefault;
    }

    public static float IsEnabledMessage() {
        return IPostMessageService;
    }

    public static ColorSchemeKeyTokens ColorUtils() {
        return ICustomTabsServiceStub;
    }

    public static ColorSchemeKeyTokens FlutterError() {
        return ToggleMessage;
    }

    public static ColorSchemeKeyTokens ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }
}
