package br.com.xpinc.mobile.commons.extensions;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016j\u0002\b\u0015j\u0002\b\u0012j\u0002\b\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/extensions/SpringAnimationType;", "", "", "p0", "p1", "p2", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "p3", "<init>", "(Ljava/lang/String;IFLandroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;)V", "WakelockPlusApiCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "()F", "ToggleMessage", "IsEnabledMessageCompanion", "Messages_gKt", "ColorUtils", "FlutterError", "ToggleMessageCompanion", "Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;", "IsEnabledMessage", "()Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SpringAnimationType {
    private static final /* synthetic */ EnumEntries ColorUtils;
    public static final SpringAnimationType ColorUtilsCompanion;
    public static final SpringAnimationType FlutterError;
    public static final SpringAnimationType IsEnabledMessage;
    private static final /* synthetic */ SpringAnimationType[] IsEnabledMessageCompanion;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final DynamicAnimation.ViewProperty ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final float ColorUtilsCompanion = 50.0f;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion = 0.88f;

    private SpringAnimationType(String str, int i, float f, DynamicAnimation.ViewProperty viewProperty) {
        this.FlutterError = f;
        this.ColorUtils = viewProperty;
    }

    static {
        DynamicAnimation.ViewProperty viewProperty = SpringAnimation.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty, "");
        IsEnabledMessage = new SpringAnimationType("SLIDE", 0, 0.5f, viewProperty);
        DynamicAnimation.ViewProperty viewProperty2 = SpringAnimation.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty2, "");
        FlutterError = new SpringAnimationType("SCALE_X", 1, 0.5f, viewProperty2);
        DynamicAnimation.ViewProperty viewProperty3 = SpringAnimation.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(viewProperty3, "");
        ColorUtilsCompanion = new SpringAnimationType("ROTATE", 2, 1.0f, viewProperty3);
        SpringAnimationType[] springAnimationTypeArrFlutterError = FlutterError();
        IsEnabledMessageCompanion = springAnimationTypeArrFlutterError;
        ColorUtils = EnumEntriesKt.enumEntries(springAnimationTypeArrFlutterError);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public static SpringAnimationType valueOf(String str) {
        SpringAnimationType springAnimationType;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            springAnimationType = (SpringAnimationType) Enum.valueOf(SpringAnimationType.class, str);
            int i3 = 89 / 0;
        } else {
            springAnimationType = (SpringAnimationType) Enum.valueOf(SpringAnimationType.class, str);
        }
        int i4 = WakelockPlusApiCodec + 87;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return springAnimationType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SpringAnimationType[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return (SpringAnimationType[]) IsEnabledMessageCompanion.clone();
        }
        throw null;
    }

    public final float ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 53;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        float f = this.FlutterError;
        int i5 = i3 + 117;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 39;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        float f = this.ColorUtilsCompanion;
        int i5 = i2 + 21;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final DynamicAnimation.ViewProperty IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 89;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        DynamicAnimation.ViewProperty viewProperty = this.ColorUtils;
        int i5 = i2 + 3;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 78 / 0;
        }
        return viewProperty;
    }

    public final float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 59;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        float f = this.IsEnabledMessageCompanion;
        int i5 = i2 + 79;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 19 / 0;
        }
        return f;
    }

    private static final /* synthetic */ SpringAnimationType[] FlutterError() {
        SpringAnimationType[] springAnimationTypeArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 69;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            springAnimationTypeArr = new SpringAnimationType[5];
            springAnimationTypeArr[1] = IsEnabledMessage;
            springAnimationTypeArr[0] = FlutterError;
            springAnimationTypeArr[4] = ColorUtilsCompanion;
        } else {
            springAnimationTypeArr = new SpringAnimationType[]{IsEnabledMessage, FlutterError, ColorUtilsCompanion};
        }
        int i4 = i2 + 43;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return springAnimationTypeArr;
    }
}
