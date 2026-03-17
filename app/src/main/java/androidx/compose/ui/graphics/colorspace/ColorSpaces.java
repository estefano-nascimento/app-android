package androidx.compose.ui.graphics.colorspace;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\f\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\f\u0010\u0011R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00148\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016R\u001a\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u001a\u0010\u0018\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0014\u0010\u0017\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001c\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001a\u0010#\u001a\u00020\u001f8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0017\u0010\"R\u001a\u0010$\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u000f\u001a\u0004\b%\u0010\u0011R\u001a\u0010%\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b$\u0010\bR\u001a\u0010 \u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b#\u0010\bR\u001a\u0010\u001e\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b \u0010\bR\u001a\u0010(\u001a\u00020\u001f8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b\u001e\u0010\"R\u0014\u0010'\u001a\u00020\u001b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001dR\u001a\u0010*\u001a\u00020\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b&\u0010\b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorSpaces;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/Rgb;", "IsEnabledMessage", "Landroidx/compose/ui/graphics/colorspace/Rgb;", "ColorUtils", "()Landroidx/compose/ui/graphics/colorspace/Rgb;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "FlutterError", "ToggleMessage", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "Messages_gKt", "()Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "WakelockPlusApi", "ToggleMessageCompanion", "", "[Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "()[Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "ICustomTabsCallbackDefault", "", "ICustomTabsCallback", "[F", "()[F", "CoroutineDebuggingKt", "_BOUNDARY", "_CREATION", "ICustomTabsCallbackStubProxy", "ICustomTabsService", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStub", "ICustomTabsServiceDefault"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ColorSpaces {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private static final Rgb Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final Rgb ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final Rgb IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private static final Rgb ICustomTabsCallback;
    private static final Rgb FlutterError;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private static final float[] CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private static final Rgb WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private static final TransferParameters ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private static final Rgb ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private static final Rgb ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private static final float[] ICustomTabsCallback_Parcel;
    public static final ColorSpaces INSTANCE = new ColorSpaces();
    private static final Rgb IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final ColorSpace[] WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final Rgb ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final Rgb WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final ColorSpace ToggleMessageCompanion;
    private static final Rgb WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final ColorSpace ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final TransferParameters ArtificialStackFrames;
    private static final Rgb WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final Rgb WakelockPlusApiCompanioncodec2;
    private static final ColorSpace _BOUNDARY;
    private static final Rgb _CREATION;

    private ColorSpaces() {
    }

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        ICustomTabsCallback_Parcel = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        CoroutineDebuggingKt = fArr2;
        TransferParameters transferParameters = new TransferParameters(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 96, null);
        ICustomTabsService = transferParameters;
        TransferParameters transferParameters2 = new TransferParameters(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 96, null);
        ArtificialStackFrames = transferParameters2;
        Illuminant illuminant = Illuminant.INSTANCE;
        Rgb rgb = new Rgb("sRGB IEC61966-2.1", fArr, Illuminant.FlutterError(), transferParameters, 0);
        ICustomTabsCallbackDefault = rgb;
        Illuminant illuminant2 = Illuminant.INSTANCE;
        Rgb rgb2 = new Rgb("sRGB IEC61966-2.1 (Linear)", fArr, Illuminant.FlutterError(), 1.0d, 0.0f, 1.0f, 1);
        WakelockPlusApiCompanioncodec2 = rgb2;
        Illuminant illuminant3 = Illuminant.INSTANCE;
        Rgb rgb3 = new Rgb("scRGB-nl IEC 61966-2-2:2003", fArr, Illuminant.FlutterError(), null, new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.ColorSpaces$$ExternalSyntheticLambda0
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d) {
                return ColorSpaceKt.FlutterError(d);
            }
        }, new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.ColorSpaces$$ExternalSyntheticLambda1
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d) {
                return ColorSpaceKt.IsEnabledMessage(d);
            }
        }, -0.799f, 2.399f, transferParameters, 2);
        WakelockPlusApiCompanionExternalSyntheticLambda1 = rgb3;
        Illuminant illuminant4 = Illuminant.INSTANCE;
        Rgb rgb4 = new Rgb("scRGB IEC 61966-2-2:2003", fArr, Illuminant.FlutterError(), 1.0d, -0.5f, 7.499f, 3);
        WakelockPlusApiCodec = rgb4;
        Illuminant illuminant5 = Illuminant.INSTANCE;
        Rgb rgb5 = new Rgb("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, Illuminant.FlutterError(), new TransferParameters(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 96, null), 4);
        ColorUtils = rgb5;
        Illuminant illuminant6 = Illuminant.INSTANCE;
        Rgb rgb6 = new Rgb("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, Illuminant.FlutterError(), new TransferParameters(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 96, null), 5);
        ColorUtilsCompanion = rgb6;
        Rgb rgb7 = new Rgb("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new WhitePoint(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        WakelockPlusApi = rgb7;
        Illuminant illuminant7 = Illuminant.INSTANCE;
        Rgb rgb8 = new Rgb("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, Illuminant.FlutterError(), transferParameters, 7);
        Messages_gKt = rgb8;
        Illuminant illuminant8 = Illuminant.INSTANCE;
        Rgb rgb9 = new Rgb("NTSC (1953)", fArr2, Illuminant.IsEnabledMessage(), new TransferParameters(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 96, null), 8);
        WakelockPlusApiCompanionExternalSyntheticLambda0 = rgb9;
        Illuminant illuminant9 = Illuminant.INSTANCE;
        Rgb rgb10 = new Rgb("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, Illuminant.FlutterError(), new TransferParameters(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 96, null), 9);
        ICustomTabsCallback = rgb10;
        Illuminant illuminant10 = Illuminant.INSTANCE;
        Rgb rgb11 = new Rgb("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, Illuminant.FlutterError(), 2.2d, 0.0f, 1.0f, 10);
        FlutterError = rgb11;
        Illuminant illuminant11 = Illuminant.INSTANCE;
        Rgb rgb12 = new Rgb("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, Illuminant.ColorUtilsCompanion(), new TransferParameters(1.8d, 1.0d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0.0625d, 0.031248d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 96, null), 11);
        _CREATION = rgb12;
        Illuminant illuminant12 = Illuminant.INSTANCE;
        Rgb rgb13 = new Rgb("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, Illuminant.IsEnabledMessageCompanion(), 1.0d, -65504.0f, 65504.0f, 12);
        IsEnabledMessage = rgb13;
        Illuminant illuminant13 = Illuminant.INSTANCE;
        Rgb rgb14 = new Rgb("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, Illuminant.IsEnabledMessageCompanion(), 1.0d, -65504.0f, 65504.0f, 13);
        IsEnabledMessageCompanion = rgb14;
        Xyz xyz = new Xyz("Generic XYZ");
        ToggleMessageCompanion = xyz;
        Lab lab = new Lab("Generic L*a*b*");
        ToggleMessage = lab;
        Illuminant illuminant14 = Illuminant.INSTANCE;
        Rgb rgb15 = new Rgb(CoreConstants.Wrapper.Name.NONE, fArr, Illuminant.FlutterError(), transferParameters2, 16);
        ICustomTabsServiceDefault = rgb15;
        Oklab oklab = new Oklab("Oklab");
        _BOUNDARY = oklab;
        WakelockPlusApiCompanion = new ColorSpace[]{rgb, rgb2, rgb3, rgb4, rgb5, rgb6, rgb7, rgb8, rgb9, rgb10, rgb11, rgb12, rgb13, rgb14, xyz, lab, rgb15, oklab};
    }

    public static Rgb ICustomTabsCallbackStubProxy() {
        return ICustomTabsServiceDefault;
    }

    public static float[] ICustomTabsCallbackDefault() {
        return ICustomTabsCallback_Parcel;
    }

    public static Rgb ICustomTabsCallback() {
        return ICustomTabsCallbackDefault;
    }

    public static Rgb CoroutineDebuggingKt() {
        return ICustomTabsCallback;
    }

    public static Rgb _BOUNDARY() {
        return _CREATION;
    }

    public static ColorSpace _CREATION() {
        return _BOUNDARY;
    }

    public static float[] ArtificialStackFrames() {
        return CoroutineDebuggingKt;
    }

    public static Rgb WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static Rgb WakelockPlusApiCompanioncodec2() {
        return WakelockPlusApiCompanioncodec2;
    }

    public static Rgb WakelockPlusApiCodec() {
        return WakelockPlusApiCodec;
    }

    public static Rgb WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static Rgb ToggleMessageCompanion() {
        return Messages_gKt;
    }

    public static Rgb WakelockPlusApiCompanion() {
        return WakelockPlusApi;
    }

    public static ColorSpace[] WakelockPlusApi() {
        return WakelockPlusApiCompanion;
    }

    public static ColorSpace ToggleMessage() {
        return ToggleMessageCompanion;
    }

    public static ColorSpace Messages_gKt() {
        return ToggleMessage;
    }

    public static Rgb IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static Rgb FlutterError() {
        return ColorUtilsCompanion;
    }

    public static Rgb IsEnabledMessage() {
        return FlutterError;
    }

    public static Rgb ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static Rgb ColorUtils() {
        return IsEnabledMessage;
    }
}
