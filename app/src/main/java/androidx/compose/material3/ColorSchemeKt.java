package androidx.compose.material3;

import androidx.compose.material3.tokens.ColorLightTokens;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a&\u0010\u0007\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001c\u0010\t\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\t\u0010\f\u001a\u001c\u0010\r\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\" \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0010\"\u0018\u0010\u0002\u001a\u00020\u0000*\u00020\u000b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "p0", "FlutterError", "(JLandroidx/compose/runtime/Composer;)J", "Landroidx/compose/material3/ColorScheme;", "Landroidx/compose/ui/unit/Dp;", "p1", "ColorUtils", "(Landroidx/compose/material3/ColorScheme;JFLandroidx/compose/runtime/Composer;)J", "ColorUtilsCompanion", "(Landroidx/compose/material3/ColorScheme;J)J", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;)J", "IsEnabledMessage", "(Landroidx/compose/material3/ColorScheme;F)J", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "(Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;Landroidx/compose/runtime/Composer;)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ColorSchemeKt {
    private static final ProvidableCompositionLocal<ColorScheme> IsEnabledMessage = CompositionLocalKt.IsEnabledMessage(new Function0<ColorScheme>() { // from class: androidx.compose.material3.ColorSchemeKt$LocalColorScheme$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final ColorScheme invoke() {
            return ColorSchemeKt.IsEnabledMessage(0L, 0L, 0L, 0L, -1, 15, null);
        }
    });
    private static final ProvidableCompositionLocal<Boolean> FlutterError = CompositionLocalKt.IsEnabledMessage(new Function0<Boolean>() { // from class: androidx.compose.material3.ColorSchemeKt$LocalTonalElevationEnabled$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    });

    public static final long ColorUtilsCompanion(ColorSchemeKeyTokens colorSchemeKeyTokens, Composer composer) {
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        return ColorUtilsCompanion(MaterialTheme.FlutterError(composer), colorSchemeKeyTokens);
    }

    public static /* synthetic */ ColorScheme IsEnabledMessage(long j, long j2, long j3, long j4, int i, int i2, Object obj) {
        ColorLightTokens colorLightTokens = ColorLightTokens.INSTANCE;
        long j_BOUNDARY = ColorLightTokens._BOUNDARY();
        ColorLightTokens colorLightTokens2 = ColorLightTokens.INSTANCE;
        long jToggleMessageCompanion = ColorLightTokens.ToggleMessageCompanion();
        ColorLightTokens colorLightTokens3 = ColorLightTokens.INSTANCE;
        long jICustomTabsCallbackStubProxy = ColorLightTokens.ICustomTabsCallbackStubProxy();
        ColorLightTokens colorLightTokens4 = ColorLightTokens.INSTANCE;
        long jWakelockPlusApiCompanionExternalSyntheticLambda0 = ColorLightTokens.WakelockPlusApiCompanionExternalSyntheticLambda0();
        ColorLightTokens colorLightTokens5 = ColorLightTokens.INSTANCE;
        long jColorUtilsCompanion = ColorLightTokens.ColorUtilsCompanion();
        ColorLightTokens colorLightTokens6 = ColorLightTokens.INSTANCE;
        long jICustomTabsCallbackStub = ColorLightTokens.ICustomTabsCallbackStub();
        ColorLightTokens colorLightTokens7 = ColorLightTokens.INSTANCE;
        long jWakelockPlusApiCompanioncodec2 = ColorLightTokens.WakelockPlusApiCompanioncodec2();
        ColorLightTokens colorLightTokens8 = ColorLightTokens.INSTANCE;
        long jICustomTabsCallback_Parcel = ColorLightTokens.ICustomTabsCallback_Parcel();
        ColorLightTokens colorLightTokens9 = ColorLightTokens.INSTANCE;
        long jWakelockPlusApiCompanionExternalSyntheticLambda1 = ColorLightTokens.WakelockPlusApiCompanionExternalSyntheticLambda1();
        ColorLightTokens colorLightTokens10 = ColorLightTokens.INSTANCE;
        long jIPostMessageService = ColorLightTokens.IPostMessageService();
        ColorLightTokens colorLightTokens11 = ColorLightTokens.INSTANCE;
        long jCoroutineDebuggingKt = ColorLightTokens.CoroutineDebuggingKt();
        ColorLightTokens colorLightTokens12 = ColorLightTokens.INSTANCE;
        long jIEngagementSignalsCallbackStub = ColorLightTokens.IEngagementSignalsCallbackStub();
        ColorLightTokens colorLightTokens13 = ColorLightTokens.INSTANCE;
        long jICustomTabsCallback = ColorLightTokens.ICustomTabsCallback();
        ColorLightTokens colorLightTokens14 = ColorLightTokens.INSTANCE;
        long jFlutterError = ColorLightTokens.FlutterError();
        ColorLightTokens colorLightTokens15 = ColorLightTokens.INSTANCE;
        long jMessages_gKt = ColorLightTokens.Messages_gKt();
        ColorLightTokens colorLightTokens16 = ColorLightTokens.INSTANCE;
        long jICustomTabsService = ColorLightTokens.ICustomTabsService();
        ColorLightTokens colorLightTokens17 = ColorLightTokens.INSTANCE;
        long jWakelockPlusApiCodec = ColorLightTokens.WakelockPlusApiCodec();
        ColorLightTokens colorLightTokens18 = ColorLightTokens.INSTANCE;
        long jIEngagementSignalsCallbackStubProxy = ColorLightTokens.IEngagementSignalsCallbackStubProxy();
        ColorLightTokens colorLightTokens19 = ColorLightTokens.INSTANCE;
        long jArtificialStackFrames = ColorLightTokens.ArtificialStackFrames();
        ColorLightTokens colorLightTokens20 = ColorLightTokens.INSTANCE;
        long jWakelockPlusApi = ColorLightTokens.WakelockPlusApi();
        ColorLightTokens colorLightTokens21 = ColorLightTokens.INSTANCE;
        long jIsEnabledMessage = ColorLightTokens.IsEnabledMessage();
        ColorLightTokens colorLightTokens22 = ColorLightTokens.INSTANCE;
        long jColorUtils = ColorLightTokens.ColorUtils();
        ColorLightTokens colorLightTokens23 = ColorLightTokens.INSTANCE;
        long jWakelockPlusApiCompanion = ColorLightTokens.WakelockPlusApiCompanion();
        ColorLightTokens colorLightTokens24 = ColorLightTokens.INSTANCE;
        long jIsEnabledMessageCompanion = ColorLightTokens.IsEnabledMessageCompanion();
        ColorLightTokens colorLightTokens25 = ColorLightTokens.INSTANCE;
        long jToggleMessage = ColorLightTokens.ToggleMessage();
        ColorLightTokens colorLightTokens26 = ColorLightTokens.INSTANCE;
        long j_CREATION = ColorLightTokens._CREATION();
        ColorLightTokens colorLightTokens27 = ColorLightTokens.INSTANCE;
        long jICustomTabsCallbackDefault = ColorLightTokens.ICustomTabsCallbackDefault();
        ColorLightTokens colorLightTokens28 = ColorLightTokens.INSTANCE;
        long jICustomTabsServiceDefault = ColorLightTokens.ICustomTabsServiceDefault();
        ColorLightTokens colorLightTokens29 = ColorLightTokens.INSTANCE;
        long jIEngagementSignalsCallback = ColorLightTokens.IEngagementSignalsCallback();
        ColorLightTokens colorLightTokens30 = ColorLightTokens.INSTANCE;
        long jICustomTabsServiceStubProxy = ColorLightTokens.ICustomTabsServiceStubProxy();
        ColorLightTokens colorLightTokens31 = ColorLightTokens.INSTANCE;
        long jICustomTabsServiceStub = ColorLightTokens.ICustomTabsServiceStub();
        ColorLightTokens colorLightTokens32 = ColorLightTokens.INSTANCE;
        long jICustomTabsService_Parcel = ColorLightTokens.ICustomTabsService_Parcel();
        ColorLightTokens colorLightTokens33 = ColorLightTokens.INSTANCE;
        long jIEngagementSignalsCallbackDefault = ColorLightTokens.IEngagementSignalsCallbackDefault();
        ColorLightTokens colorLightTokens34 = ColorLightTokens.INSTANCE;
        long jIPostMessageServiceDefault = ColorLightTokens.IPostMessageServiceDefault();
        ColorLightTokens colorLightTokens35 = ColorLightTokens.INSTANCE;
        return new ColorScheme(j_BOUNDARY, jToggleMessageCompanion, jICustomTabsCallbackStubProxy, jWakelockPlusApiCompanionExternalSyntheticLambda0, jColorUtilsCompanion, jICustomTabsCallbackStub, jWakelockPlusApiCompanioncodec2, jICustomTabsCallback_Parcel, jWakelockPlusApiCompanionExternalSyntheticLambda1, jIPostMessageService, jCoroutineDebuggingKt, jIEngagementSignalsCallbackStub, jICustomTabsCallback, jFlutterError, jMessages_gKt, jICustomTabsService, jWakelockPlusApiCodec, jIEngagementSignalsCallbackStubProxy, jArtificialStackFrames, j_BOUNDARY, jWakelockPlusApi, jIsEnabledMessage, jColorUtils, jWakelockPlusApiCompanion, jIsEnabledMessageCompanion, jToggleMessage, j_CREATION, jICustomTabsCallbackDefault, jICustomTabsServiceDefault, jIEngagementSignalsCallback, ColorLightTokens.IEngagementSignalsCallback_Parcel(), jICustomTabsServiceStubProxy, jICustomTabsServiceStub, jICustomTabsService_Parcel, jIEngagementSignalsCallbackDefault, jIPostMessageServiceDefault, null);
    }

    public static final long ColorUtilsCompanion(ColorScheme colorScheme, long j) {
        if (Color.ColorUtils(j, colorScheme.getINotificationSideChannel_Parcel())) {
            return colorScheme.getITrustedWebActivityCallbackStubProxy();
        }
        if (Color.ColorUtils(j, colorScheme.getAudioAttributesCompatParcelizer())) {
            return colorScheme.getITrustedWebActivityCallbackStub();
        }
        if (Color.ColorUtils(j, colorScheme.getMediaBrowserCompatCustomActionResultReceiver())) {
            return colorScheme.getITrustedWebActivityServiceStub();
        }
        if (Color.ColorUtils(j, colorScheme.getFlutterError())) {
            return colorScheme.getIPostMessageServiceStubProxy();
        }
        if (Color.ColorUtils(j, colorScheme.getIPostMessageService())) {
            return colorScheme.getITrustedWebActivityService();
        }
        if (Color.ColorUtils(j, colorScheme.getINotificationSideChannelStubProxy())) {
            return colorScheme.getITrustedWebActivityCallback_Parcel();
        }
        if (Color.ColorUtils(j, colorScheme.getAudioAttributesImplApi26Parcelizer())) {
            return colorScheme.getITrustedWebActivityService_Parcel();
        }
        if (Color.ColorUtils(j, colorScheme.getMediaBrowserCompatCustomActionCallback())) {
            return colorScheme.getINotificationSideChannel();
        }
        if (Color.ColorUtils(j, colorScheme.getIPostMessageServiceStub())) {
            return colorScheme.getITrustedWebActivityServiceDefault();
        }
        if (Color.ColorUtils(j, colorScheme.getIPostMessageService_Parcel())) {
            return colorScheme.getITrustedWebActivityCallbackDefault();
        }
        if (Color.ColorUtils(j, colorScheme.getWrite())) {
            return colorScheme.getITrustedWebActivityServiceStubProxy();
        }
        if (Color.ColorUtils(j, colorScheme.getMediaBrowserCompatConnectionCallbackConnectionCallbackInternal())) {
            return colorScheme.getINotificationSideChannelDefault();
        }
        if (!Color.ColorUtils(j, colorScheme.getIconCompatParcelizer()) && !Color.ColorUtils(j, colorScheme.getAudioAttributesImplApi21Parcelizer()) && !Color.ColorUtils(j, colorScheme.getMediaBrowserCompatApi21Impl()) && !Color.ColorUtils(j, colorScheme.getMediaBrowserCompatCallbackHandler()) && !Color.ColorUtils(j, colorScheme.getAudioAttributesImplBaseParcelizer()) && !Color.ColorUtils(j, colorScheme.getMediaBrowserCompatConnectionCallback())) {
            Color.Companion companion = Color.INSTANCE;
            return Color.Companion.FlutterError();
        }
        return colorScheme.getITrustedWebActivityServiceStubProxy();
    }

    public static final long ColorUtils(ColorScheme colorScheme, long j, float f, Composer composer) {
        return (Color.ColorUtils(j, colorScheme.getWrite()) && ((Boolean) composer.IsEnabledMessage((CompositionLocal) FlutterError)).booleanValue()) ? IsEnabledMessage(colorScheme, f) : j;
    }

    public static final long ColorUtilsCompanion(ColorScheme colorScheme, ColorSchemeKeyTokens colorSchemeKeyTokens) {
        switch (WhenMappings.$EnumSwitchMapping$0[colorSchemeKeyTokens.ordinal()]) {
            case 1:
                return colorScheme.getFlutterError();
            case 2:
                return colorScheme.getIPostMessageService();
            case 3:
                return colorScheme.getIPostMessageServiceStub();
            case 4:
                return colorScheme.getITrustedWebActivityCallbackDefault();
            case 5:
                return colorScheme.getITrustedWebActivityCallback();
            case 6:
                return colorScheme.getIPostMessageService_Parcel();
            case 7:
                return colorScheme.getIPostMessageServiceStubProxy();
            case 8:
                return colorScheme.getITrustedWebActivityService();
            case 9:
                return colorScheme.getITrustedWebActivityServiceDefault();
            case 10:
                return colorScheme.getITrustedWebActivityCallbackStubProxy();
            case 11:
                return colorScheme.getITrustedWebActivityCallback_Parcel();
            case 12:
                return colorScheme.getITrustedWebActivityCallbackStub();
            case 13:
                return colorScheme.getITrustedWebActivityService_Parcel();
            case 14:
                return colorScheme.getITrustedWebActivityServiceStubProxy();
            case 15:
                return colorScheme.getINotificationSideChannelDefault();
            case 16:
                return colorScheme.getMediaBrowserCompatConnectionCallbackConnectionCallbackApi21();
            case 17:
                return colorScheme.getITrustedWebActivityServiceStub();
            case 18:
                return colorScheme.getINotificationSideChannel();
            case 19:
                return colorScheme.getRemoteActionCompatParcelizer();
            case 20:
                return colorScheme.getRead();
            case 21:
                return colorScheme.getINotificationSideChannel_Parcel();
            case 22:
                return colorScheme.getINotificationSideChannelStubProxy();
            case 23:
                return colorScheme.getINotificationSideChannelStub();
            case 24:
                return colorScheme.getAudioAttributesCompatParcelizer();
            case 25:
                return colorScheme.getAudioAttributesImplApi26Parcelizer();
            case 26:
                return colorScheme.getWrite();
            case 27:
                return colorScheme.getMediaBrowserCompatConnectionCallbackConnectionCallbackInternal();
            case 28:
                return colorScheme.getIconCompatParcelizer();
            case 29:
                return colorScheme.getAudioAttributesImplApi21Parcelizer();
            case 30:
                return colorScheme.getMediaBrowserCompatApi21Impl();
            case 31:
                return colorScheme.getMediaBrowserCompatCallbackHandler();
            case 32:
                return colorScheme.getAudioAttributesImplBaseParcelizer();
            case 33:
                return colorScheme.getMediaBrowserCompatConnectionCallback();
            case 34:
                return colorScheme.getMediaBrowserCompat();
            case 35:
                return colorScheme.getMediaBrowserCompatCustomActionResultReceiver();
            case 36:
                return colorScheme.getMediaBrowserCompatCustomActionCallback();
            default:
                Color.Companion companion = Color.INSTANCE;
                return Color.Companion.FlutterError();
        }
    }

    public static final long FlutterError(long j, Composer composer) {
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jColorUtilsCompanion = ColorUtilsCompanion(MaterialTheme.FlutterError(composer), j);
        Color.Companion companion = Color.INSTANCE;
        return jColorUtilsCompanion == Color.Companion.FlutterError() ? ((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt : jColorUtilsCompanion;
    }

    public static final long IsEnabledMessage(ColorScheme colorScheme, float f) {
        if (Dp.ColorUtils(f, Dp.FlutterError(0.0f))) {
            return colorScheme.getWrite();
        }
        return ColorKt.FlutterError(Color.FlutterError(colorScheme.getMediaBrowserCompatConnectionCallbackConnectionCallbackApi21(), ((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f), colorScheme.getWrite());
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ColorSchemeKeyTokens.values().length];
            try {
                iArr[ColorSchemeKeyTokens.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorSchemeKeyTokens.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ColorSchemeKeyTokens.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ColorSchemeKeyTokens.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ColorSchemeKeyTokens.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[ColorSchemeKeyTokens.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[ColorSchemeKeyTokens.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ProvidableCompositionLocal<ColorScheme> IsEnabledMessageCompanion() {
        return IsEnabledMessage;
    }
}
