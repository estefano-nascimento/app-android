package br.com.xp.shared.legacy.extensions;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0010\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000e\u0010\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\fj\u0002\b\u0019j\u0002\b\u000ej\u0002\b\u0013j\u0002\b\u0010j\u0002\b\u001aj\u0002\b\u0011"}, d2 = {"Lbr/com/xp/shared/legacy/extensions/SpringAnimationType;", "", "", "p0", "p1", "p2", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "p3", "<init>", "(Ljava/lang/String;IFFFLandroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "ColorUtils", "WakelockPlusApiCodec", "FlutterError", "IsEnabledMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ColorUtilsCompanion", "ArtificialStackFrames", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "()Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "ToggleMessageCompanion", "WakelockPlusApi", "Messages_gKt", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SpringAnimationType {
    public static final SpringAnimationType ColorUtils;
    public static final SpringAnimationType ColorUtilsCompanion;
    public static final SpringAnimationType FlutterError;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 1;
    public static final SpringAnimationType IsEnabledMessage;
    public static final SpringAnimationType IsEnabledMessageCompanion;
    public static final SpringAnimationType Messages_gKt;
    private static final /* synthetic */ EnumEntries ToggleMessage;
    public static final SpringAnimationType ToggleMessageCompanion;
    public static final SpringAnimationType WakelockPlusApi;
    public static final SpringAnimationType WakelockPlusApiCompanion;
    private static final /* synthetic */ SpringAnimationType[] WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final DynamicAnimation.ViewProperty FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final float ColorUtils;

    private SpringAnimationType(String str, int i, float f, float f2, float f3, DynamicAnimation.ViewProperty viewProperty) {
        this.ColorUtils = f;
        this.IsEnabledMessageCompanion = f2;
        this.ColorUtilsCompanion = f3;
        this.FlutterError = viewProperty;
    }

    static {
        DynamicAnimation.ViewProperty viewProperty = SpringAnimation.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty, "");
        ToggleMessageCompanion = new SpringAnimationType("SLIDE", 0, 50.0f, 0.88f, 0.5f, viewProperty);
        DynamicAnimation.ViewProperty viewProperty2 = SpringAnimation.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(viewProperty2, "");
        WakelockPlusApi = new SpringAnimationType("SLIDE_X", 1, 50.0f, 0.88f, 3.0f, viewProperty2);
        DynamicAnimation.ViewProperty viewProperty3 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty3, "");
        IsEnabledMessage = new SpringAnimationType("SCALE_X", 2, 50.0f, 0.88f, 0.5f, viewProperty3);
        DynamicAnimation.ViewProperty viewProperty4 = SpringAnimation.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty4, "");
        Messages_gKt = new SpringAnimationType("SCALE_Y", 3, 50.0f, 0.88f, 3.0f, viewProperty4);
        DynamicAnimation.ViewProperty viewProperty5 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty5, "");
        ColorUtils = new SpringAnimationType("SCALE_FAST_X", 4, 1500.0f, 1.1f, 5.0f, viewProperty5);
        DynamicAnimation.ViewProperty viewProperty6 = SpringAnimation.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty6, "");
        ColorUtilsCompanion = new SpringAnimationType("SCALE_FAST_Y", 5, 1500.0f, 1.1f, 5.0f, viewProperty6);
        DynamicAnimation.ViewProperty viewProperty7 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty7, "");
        FlutterError = new SpringAnimationType("SCALE_X_WITHOU_BOUNCE", 6, 50.0f, 1.0f, 3.0f, viewProperty7);
        DynamicAnimation.ViewProperty viewProperty8 = SpringAnimation.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty8, "");
        WakelockPlusApiCompanion = new SpringAnimationType("SCALE_Y_WITHOU_BOUNCE", 7, 50.0f, 1.0f, 3.0f, viewProperty8);
        DynamicAnimation.ViewProperty viewProperty9 = SpringAnimation.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty9, "");
        IsEnabledMessageCompanion = new SpringAnimationType("ROTATE", 8, 50.0f, 0.88f, 1.0f, viewProperty9);
        SpringAnimationType[] springAnimationTypeArrColorUtilsCompanion = ColorUtilsCompanion();
        WakelockPlusApiCompanioncodec2 = springAnimationTypeArrColorUtilsCompanion;
        ToggleMessage = EnumEntriesKt.enumEntries(springAnimationTypeArrColorUtilsCompanion);
        int i = _CREATION + 125;
        _BOUNDARY = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SpringAnimationType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 65;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SpringAnimationType springAnimationType = (SpringAnimationType) Enum.valueOf(SpringAnimationType.class, str);
        int i4 = ICustomTabsCallbackDefault + 83;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return springAnimationType;
    }

    public static SpringAnimationType[] values() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 49;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        SpringAnimationType[] springAnimationTypeArr = (SpringAnimationType[]) WakelockPlusApiCompanioncodec2.clone();
        int i4 = ICustomTabsCallback + 123;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return springAnimationTypeArr;
    }

    public final float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 65;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        float f = this.ColorUtilsCompanion;
        int i5 = i3 + 1;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
        return f;
    }

    public final float IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 9;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        float f = this.ColorUtils;
        int i5 = i3 + 107;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final DynamicAnimation.ViewProperty ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 107;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        DynamicAnimation.ViewProperty viewProperty = this.FlutterError;
        int i5 = i3 + 21;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return viewProperty;
    }

    public final float FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 39;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    private static final /* synthetic */ SpringAnimationType[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 31;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        SpringAnimationType[] springAnimationTypeArr = {ToggleMessageCompanion, WakelockPlusApi, IsEnabledMessage, Messages_gKt, ColorUtils, ColorUtilsCompanion, FlutterError, WakelockPlusApiCompanion, IsEnabledMessageCompanion};
        int i5 = i2 + 89;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return springAnimationTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
