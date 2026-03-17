package com.adobe.marketing.mobile.services.ui.message.mapping;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.FiniteAnimationSpec;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/mapping/MessageAnimationMapper;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "animation", "Landroidx/compose/animation/EnterTransition;", "getEnterTransitionFor", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;)Landroidx/compose/animation/EnterTransition;", "Landroidx/compose/animation/ExitTransition;", "getExitTransitionFor", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;)Landroidx/compose/animation/ExitTransition;", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "gesture", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;)Landroidx/compose/animation/ExitTransition;", "", "DEFAULT_ANIMATION_DURATION_MS", "I", "", "enterAnimationMap", "Ljava/util/Map;", "exitAnimationMap", "gestureAnimationMap"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MessageAnimationMapper {
    private static final int DEFAULT_ANIMATION_DURATION_MS = 300;
    public static final MessageAnimationMapper INSTANCE = new MessageAnimationMapper();
    private static final Map<InAppMessageSettings.MessageAnimation, EnterTransition> enterAnimationMap = MapsKt.mapOf(TuplesKt.to(InAppMessageSettings.MessageAnimation.LEFT, EnterExitTransitionKt.ColorUtilsCompanion(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$enterAnimationMap$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.RIGHT, EnterExitTransitionKt.ColorUtilsCompanion(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$enterAnimationMap$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.TOP, EnterExitTransitionKt.FlutterError(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$enterAnimationMap$3
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.BOTTOM, EnterExitTransitionKt.FlutterError(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$enterAnimationMap$4
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.FADE, EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), 0.0f, 2)));
    private static final Map<InAppMessageSettings.MessageAnimation, ExitTransition> exitAnimationMap = MapsKt.mapOf(TuplesKt.to(InAppMessageSettings.MessageAnimation.LEFT, EnterExitTransitionKt.IsEnabledMessage(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$exitAnimationMap$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.RIGHT, EnterExitTransitionKt.IsEnabledMessage(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$exitAnimationMap$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.TOP, EnterExitTransitionKt.ColorUtils(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$exitAnimationMap$3
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.BOTTOM, EnterExitTransitionKt.ColorUtils(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$exitAnimationMap$4
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.FADE, EnterExitTransitionKt.ColorUtils(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), 2)));
    private static final Map<InAppMessageSettings.MessageGesture, ExitTransition> gestureAnimationMap = MapsKt.mapOf(TuplesKt.to(InAppMessageSettings.MessageGesture.SWIPE_UP, EnterExitTransitionKt.ColorUtils(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$gestureAnimationMap$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageGesture.SWIPE_DOWN, EnterExitTransitionKt.ColorUtils(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$gestureAnimationMap$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageGesture.SWIPE_LEFT, EnterExitTransitionKt.IsEnabledMessage(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$gestureAnimationMap$3
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageGesture.SWIPE_RIGHT, EnterExitTransitionKt.IsEnabledMessage(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$gestureAnimationMap$4
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageGesture.TAP_BACKGROUND, EnterExitTransitionKt.ColorUtils(AnimationSpecKt.ColorUtilsCompanion(300, 0, (Easing) null, 6), 2)));

    private MessageAnimationMapper() {
    }

    public final EnterTransition getEnterTransitionFor(InAppMessageSettings.MessageAnimation animation) {
        Intrinsics.checkNotNullParameter(animation, "");
        EnterTransition enterTransition = enterAnimationMap.get(animation);
        if (enterTransition != null) {
            return enterTransition;
        }
        EnterTransition.Companion companion = EnterTransition.INSTANCE;
        return EnterTransition.Companion.ColorUtils();
    }

    public final ExitTransition getExitTransitionFor(InAppMessageSettings.MessageAnimation animation) {
        Intrinsics.checkNotNullParameter(animation, "");
        ExitTransition exitTransition = exitAnimationMap.get(animation);
        if (exitTransition != null) {
            return exitTransition;
        }
        ExitTransition.Companion companion = ExitTransition.INSTANCE;
        return ExitTransition.Companion.IsEnabledMessage();
    }

    public final ExitTransition getExitTransitionFor(InAppMessageSettings.MessageGesture gesture) {
        Intrinsics.checkNotNullParameter(gesture, "");
        ExitTransition exitTransition = gestureAnimationMap.get(gesture);
        if (exitTransition != null) {
            return exitTransition;
        }
        ExitTransition.Companion companion = ExitTransition.INSTANCE;
        return ExitTransition.Companion.IsEnabledMessage();
    }
}
