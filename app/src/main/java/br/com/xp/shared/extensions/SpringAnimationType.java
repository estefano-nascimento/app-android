package br.com.xp.shared.extensions;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0010j\u0002\b\u0019j\u0002\b\u000ej\u0002\b\u0012j\u0002\b\fj\u0002\b\u001aj\u0002\b\u0015"}, d2 = {"Lbr/com/xp/shared/extensions/SpringAnimationType;", "", "", "p0", "p1", "p2", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "p3", "<init>", "(Ljava/lang/String;IFFFLandroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "ColorUtils", "WakelockPlusApiCompanioncodec2", "IsEnabledMessageCompanion", "ArtificialStackFrames", "ColorUtilsCompanion", "WakelockPlusApiCodec", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "FlutterError", "()Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "WakelockPlusApiCompanion", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SpringAnimationType extends Enum<SpringAnimationType> {
    public static final SpringAnimationType ColorUtils;
    public static final SpringAnimationType ColorUtilsCompanion;
    public static final SpringAnimationType FlutterError;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault = 0;
    public static final SpringAnimationType IsEnabledMessage;
    public static final SpringAnimationType IsEnabledMessageCompanion;
    private static final /* synthetic */ EnumEntries Messages_gKt;
    public static final SpringAnimationType ToggleMessage;
    public static final SpringAnimationType ToggleMessageCompanion;
    public static final SpringAnimationType WakelockPlusApi;
    public static final SpringAnimationType WakelockPlusApiCompanion;
    private static final /* synthetic */ SpringAnimationType[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int _BOUNDARY = 1;
    private static int _CREATION;

    /* JADX INFO: renamed from: ArtificialStackFrames */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final DynamicAnimation.ViewProperty ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1 */
    private final float ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2 */
    private final float IsEnabledMessageCompanion;

    private SpringAnimationType(String str, int i, float f, float f2, float f3, DynamicAnimation.ViewProperty viewProperty) {
        super(str, i);
        this.ColorUtils = f;
        this.IsEnabledMessageCompanion = f2;
        this.IsEnabledMessage = f3;
        this.ColorUtilsCompanion = viewProperty;
    }

    static {
        DynamicAnimation.ViewProperty viewProperty = SpringAnimation.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty, "");
        WakelockPlusApiCompanion = new SpringAnimationType("SLIDE", 0, 50.0f, 0.88f, 0.5f, viewProperty);
        DynamicAnimation.ViewProperty viewProperty2 = SpringAnimation.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(viewProperty2, "");
        ToggleMessage = new SpringAnimationType("SLIDE_X", 1, 50.0f, 0.88f, 3.0f, viewProperty2);
        DynamicAnimation.ViewProperty viewProperty3 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty3, "");
        IsEnabledMessageCompanion = new SpringAnimationType("SCALE_X", 2, 50.0f, 0.88f, 0.5f, viewProperty3);
        DynamicAnimation.ViewProperty viewProperty4 = SpringAnimation.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty4, "");
        ToggleMessageCompanion = new SpringAnimationType("SCALE_Y", 3, 50.0f, 0.88f, 3.0f, viewProperty4);
        DynamicAnimation.ViewProperty viewProperty5 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty5, "");
        ColorUtils = new SpringAnimationType("SCALE_FAST_X", 4, 1500.0f, 1.1f, 5.0f, viewProperty5);
        DynamicAnimation.ViewProperty viewProperty6 = SpringAnimation.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty6, "");
        ColorUtilsCompanion = new SpringAnimationType("SCALE_FAST_Y", 5, 1500.0f, 1.1f, 5.0f, viewProperty6);
        DynamicAnimation.ViewProperty viewProperty7 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty7, "");
        IsEnabledMessage = new SpringAnimationType("SCALE_X_WITHOU_BOUNCE", 6, 50.0f, 1.0f, 3.0f, viewProperty7);
        DynamicAnimation.ViewProperty viewProperty8 = SpringAnimation.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty8, "");
        WakelockPlusApi = new SpringAnimationType("SCALE_Y_WITHOU_BOUNCE", 7, 50.0f, 1.0f, 3.0f, viewProperty8);
        DynamicAnimation.ViewProperty viewProperty9 = SpringAnimation.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty9, "");
        FlutterError = new SpringAnimationType("ROTATE", 8, 50.0f, 0.88f, 1.0f, viewProperty9);
        SpringAnimationType[] springAnimationTypeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        WakelockPlusApiCompanionExternalSyntheticLambda0 = springAnimationTypeArrIsEnabledMessageCompanion;
        Messages_gKt = EnumEntriesKt.enumEntries(springAnimationTypeArrIsEnabledMessageCompanion);
        int i = ICustomTabsCallbackDefault + 41;
        _BOUNDARY = i % 128;
        if (i % 2 == 0) {
            int i2 = 52 / 0;
        }
    }

    public static SpringAnimationType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 123;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            return (SpringAnimationType) Enum.valueOf(SpringAnimationType.class, str);
        }
        throw null;
    }

    public static SpringAnimationType[] values() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 75;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        SpringAnimationType[] springAnimationTypeArr = (SpringAnimationType[]) WakelockPlusApiCompanionExternalSyntheticLambda0.clone();
        int i4 = _CREATION + 87;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return springAnimationTypeArr;
    }

    public final float ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION + 99;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        float f = this.IsEnabledMessage;
        int i5 = i3 + 29;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _CREATION + 51;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        float f = this.ColorUtils;
        int i4 = i3 + 87;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final DynamicAnimation.ViewProperty FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 81;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        DynamicAnimation.ViewProperty viewProperty = this.ColorUtilsCompanion;
        int i5 = i3 + 3;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return viewProperty;
    }

    public final float ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 65;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        float f = this.IsEnabledMessageCompanion;
        int i5 = i2 + 45;
        _CREATION = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        throw null;
    }

    private static final /* synthetic */ SpringAnimationType[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 105;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        SpringAnimationType[] springAnimationTypeArr = {WakelockPlusApiCompanion, ToggleMessage, IsEnabledMessageCompanion, ToggleMessageCompanion, ColorUtils, ColorUtilsCompanion, IsEnabledMessage, WakelockPlusApi, FlutterError};
        int i5 = i3 + 73;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return springAnimationTypeArr;
    }
}
