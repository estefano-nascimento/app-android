package br.com.xpinc.stock.commons.extensions;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0012\u0010\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u000fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u001aj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/stock/commons/extensions/SpringAnimationType;", "", "", "p0", "p1", "p2", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "p3", "<init>", "(Ljava/lang/String;IFFFLandroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "WakelockPlusApiCompanioncodec2", "ColorUtils", "ArtificialStackFrames", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "WakelockPlusApiCodec", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "()Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "ToggleMessageCompanion", "ToggleMessage", "IsEnabledMessage", "WakelockPlusApi", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SpringAnimationType {
    public static final SpringAnimationType ColorUtils;
    public static final SpringAnimationType ColorUtilsCompanion;
    private static int CoroutineDebuggingKt = 0;
    public static final SpringAnimationType FlutterError;
    private static int ICustomTabsCallback = 1;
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

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final DynamicAnimation.ViewProperty IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final float ColorUtils;

    private SpringAnimationType(String str, int i, float f, float f2, float f3, DynamicAnimation.ViewProperty viewProperty) {
        this.FlutterError = f;
        this.ColorUtils = f2;
        this.ColorUtilsCompanion = f3;
        this.IsEnabledMessageCompanion = viewProperty;
    }

    static {
        DynamicAnimation.ViewProperty viewProperty = SpringAnimation.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty, "");
        ToggleMessageCompanion = new SpringAnimationType("SLIDE", 0, 50.0f, 0.88f, 0.5f, viewProperty);
        DynamicAnimation.ViewProperty viewProperty2 = SpringAnimation.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(viewProperty2, "");
        ToggleMessage = new SpringAnimationType("SLIDE_X", 1, 50.0f, 0.88f, 3.0f, viewProperty2);
        DynamicAnimation.ViewProperty viewProperty3 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty3, "");
        IsEnabledMessage = new SpringAnimationType("SCALE_X", 2, 50.0f, 0.88f, 0.5f, viewProperty3);
        DynamicAnimation.ViewProperty viewProperty4 = SpringAnimation.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty4, "");
        WakelockPlusApi = new SpringAnimationType("SCALE_Y", 3, 50.0f, 0.88f, 3.0f, viewProperty4);
        DynamicAnimation.ViewProperty viewProperty5 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty5, "");
        ColorUtils = new SpringAnimationType("SCALE_FAST_X", 4, 1500.0f, 1.1f, 5.0f, viewProperty5);
        DynamicAnimation.ViewProperty viewProperty6 = SpringAnimation.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty6, "");
        IsEnabledMessageCompanion = new SpringAnimationType("SCALE_FAST_Y", 5, 1500.0f, 1.1f, 5.0f, viewProperty6);
        DynamicAnimation.ViewProperty viewProperty7 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty7, "");
        ColorUtilsCompanion = new SpringAnimationType("SCALE_X_WITHOU_BOUNCE", 6, 50.0f, 1.0f, 3.0f, viewProperty7);
        DynamicAnimation.ViewProperty viewProperty8 = SpringAnimation.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty8, "");
        WakelockPlusApiCompanion = new SpringAnimationType("SCALE_Y_WITHOU_BOUNCE", 7, 50.0f, 1.0f, 3.0f, viewProperty8);
        DynamicAnimation.ViewProperty viewProperty9 = SpringAnimation.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty9, "");
        FlutterError = new SpringAnimationType("ROTATE", 8, 50.0f, 0.88f, 1.0f, viewProperty9);
        SpringAnimationType[] springAnimationTypeArrIsEnabledMessage = IsEnabledMessage();
        WakelockPlusApiCompanionExternalSyntheticLambda0 = springAnimationTypeArrIsEnabledMessage;
        Messages_gKt = EnumEntriesKt.enumEntries(springAnimationTypeArrIsEnabledMessage);
        int i = _CREATION + 5;
        _BOUNDARY = i % 128;
        int i2 = i % 2;
    }

    public static SpringAnimationType valueOf(String str) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 79;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return (SpringAnimationType) Enum.valueOf(SpringAnimationType.class, str);
        }
        int i3 = 97 / 0;
        return (SpringAnimationType) Enum.valueOf(SpringAnimationType.class, str);
    }

    public static SpringAnimationType[] values() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 125;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        SpringAnimationType[] springAnimationTypeArr = (SpringAnimationType[]) WakelockPlusApiCompanionExternalSyntheticLambda0.clone();
        int i4 = CoroutineDebuggingKt + 71;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return springAnimationTypeArr;
        }
        throw null;
    }

    public final float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 57;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        float f = this.ColorUtilsCompanion;
        int i5 = i2 + 107;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float FlutterError() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 51;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final DynamicAnimation.ViewProperty ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 75;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    public final float ColorUtils() {
        float f;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 109;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            f = this.ColorUtils;
            int i4 = 25 / 0;
        } else {
            f = this.ColorUtils;
        }
        int i5 = i2 + 121;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    private static final /* synthetic */ SpringAnimationType[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 61;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        SpringAnimationType[] springAnimationTypeArr = {ToggleMessageCompanion, ToggleMessage, IsEnabledMessage, WakelockPlusApi, ColorUtils, IsEnabledMessageCompanion, ColorUtilsCompanion, WakelockPlusApiCompanion, FlutterError};
        int i5 = i2 + 89;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return springAnimationTypeArr;
    }
}
