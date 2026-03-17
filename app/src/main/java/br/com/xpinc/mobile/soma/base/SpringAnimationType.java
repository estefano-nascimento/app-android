package br.com.xpinc.mobile.soma.base;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012j\u0002\b\u0010j\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/mobile/soma/base/SpringAnimationType;", "", "", "p0", "p1", "p2", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "p3", "<init>", "(Ljava/lang/String;IFLandroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;)V", "Messages_gKt", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "ToggleMessage", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SpringAnimationType {
    private static final /* synthetic */ SpringAnimationType[] ColorUtils;
    public static final SpringAnimationType ColorUtilsCompanion;
    public static final SpringAnimationType FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final DynamicAnimation.ViewProperty ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float IsEnabledMessage = 50.0f;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float FlutterError = 0.88f;

    private SpringAnimationType(String str, int i, float f, DynamicAnimation.ViewProperty viewProperty) {
        this.ColorUtilsCompanion = f;
        this.ColorUtils = viewProperty;
    }

    static {
        DynamicAnimation.ViewProperty viewProperty = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty, "");
        ColorUtilsCompanion = new SpringAnimationType("SCALE_X", 0, 0.5f, viewProperty);
        DynamicAnimation.ViewProperty viewProperty2 = SpringAnimation.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty2, "");
        FlutterError = new SpringAnimationType("ROTATE", 1, 1.0f, viewProperty2);
        SpringAnimationType[] springAnimationTypeArrFlutterError = FlutterError();
        ColorUtils = springAnimationTypeArrFlutterError;
        IsEnabledMessage = EnumEntriesKt.enumEntries(springAnimationTypeArrFlutterError);
        int i = WakelockPlusApiCodec + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        int i2 = i % 2;
    }

    public static SpringAnimationType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SpringAnimationType springAnimationType = (SpringAnimationType) Enum.valueOf(SpringAnimationType.class, str);
        int i4 = ToggleMessageCompanion + 63;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return springAnimationType;
    }

    public static SpringAnimationType[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SpringAnimationType[] springAnimationTypeArr = (SpringAnimationType[]) ColorUtils.clone();
        int i4 = WakelockPlusApi + 43;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
        return springAnimationTypeArr;
    }

    private static final /* synthetic */ SpringAnimationType[] FlutterError() {
        SpringAnimationType[] springAnimationTypeArr;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 != 0) {
            springAnimationTypeArr = new SpringAnimationType[5];
            springAnimationTypeArr[1] = ColorUtilsCompanion;
            springAnimationTypeArr[1] = FlutterError;
        } else {
            springAnimationTypeArr = new SpringAnimationType[]{ColorUtilsCompanion, FlutterError};
        }
        int i4 = i3 + 43;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return springAnimationTypeArr;
    }
}
