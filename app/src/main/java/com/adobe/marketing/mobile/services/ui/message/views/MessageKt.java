package com.adobe.marketing.mobile.services.ui.message.views;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.WebView;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWindowProvider;
import androidx.compose.ui.window.SecureFlagPolicy;
import androidx.view.compose.BackHandlerKt;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.common.PresentationStateManager;
import com.adobe.marketing.mobile.services.ui.message.GestureTracker;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a]\u0010\u000e\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001ac\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/compose/animation/core/MutableTransitionState;", "", "isVisible", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "inAppMessageSettings", "Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;", "gestureTracker", "Lkotlin/Function1;", "Landroid/webkit/WebView;", "", "onCreated", "Lkotlin/Function0;", "onDisposed", "onBackPressed", "Message", "(Landroidx/compose/animation/core/MutableTransitionState;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "presentationStateManager", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "onGestureDetected", "MessageScreen", "(Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MessageKt {
    public static final void MessageScreen(final PresentationStateManager presentationStateManager, final InAppMessageSettings inAppMessageSettings, final Function1<? super WebView, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super InAppMessageSettings.MessageGesture, Unit> function12, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(presentationStateManager, "");
        Intrinsics.checkNotNullParameter(inAppMessageSettings, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function02, "");
        Intrinsics.checkNotNullParameter(function12, "");
        Composer composerFlutterError = composer.FlutterError(119985709);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            GestureTracker gestureTracker = new GestureTracker(MessageAnimationMapper.INSTANCE.getExitTransitionFor(inAppMessageSettings.getDismissAnimation()), inAppMessageSettings.getGestureMap().keySet(), new Function1<InAppMessageSettings.MessageGesture, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageKt$MessageScreen$gestureTracker$1$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(InAppMessageSettings.MessageGesture messageGesture) {
                    invoke2(messageGesture);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(InAppMessageSettings.MessageGesture messageGesture) {
                    Intrinsics.checkNotNullParameter(messageGesture, "");
                    function12.invoke(messageGesture);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            });
            composerFlutterError.FlutterError(gestureTracker);
            objICustomTabsCallback_Parcel = gestureTracker;
        }
        composerFlutterError.Messages_gKt();
        GestureTracker gestureTracker2 = (GestureTracker) objICustomTabsCallback_Parcel;
        boolean z = presentationStateManager.getPresentableState().getIsEnabledMessage() == Presentable.State.VISIBLE;
        composerFlutterError.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(function02);
        Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageKt$MessageScreen$1$1
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    function02.invoke();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composerFlutterError.Messages_gKt();
        BackHandlerKt.IsEnabledMessageCompanion(z, (Function0) objICustomTabsCallback_Parcel2, composerFlutterError, 0, 0);
        MutableTransitionState<Boolean> visibilityState = presentationStateManager.getVisibilityState();
        composerFlutterError.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(function1);
        Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel3 = (Function1) new Function1<WebView, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageKt$MessageScreen$2$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(WebView webView) {
                    invoke2(webView);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(WebView webView) {
                    Intrinsics.checkNotNullParameter(webView, "");
                    function1.invoke(webView);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            };
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
        }
        composerFlutterError.Messages_gKt();
        Function1 function13 = (Function1) objICustomTabsCallback_Parcel3;
        composerFlutterError.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(function0);
        Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion3 || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel4 = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageKt$MessageScreen$3$1
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    function0.invoke();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
        }
        composerFlutterError.Messages_gKt();
        Message(visibilityState, inAppMessageSettings, gestureTracker2, function13, (Function0) objICustomTabsCallback_Parcel4, function02, composerFlutterError, MutableTransitionState.FlutterError | 576 | ((i << 3) & 458752));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageKt.MessageScreen.4
                public final void invoke(Composer composer2, int i2) {
                    MessageKt.MessageScreen(presentationStateManager, inAppMessageSettings, function1, function0, function02, function12, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public static final void Message(final MutableTransitionState<Boolean> mutableTransitionState, final InAppMessageSettings inAppMessageSettings, final GestureTracker gestureTracker, final Function1<? super WebView, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(mutableTransitionState, "");
        Intrinsics.checkNotNullParameter(inAppMessageSettings, "");
        Intrinsics.checkNotNullParameter(gestureTracker, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function02, "");
        Composer composerFlutterError = composer.FlutterError(-509574427);
        if (inAppMessageSettings.getShouldTakeOverUi()) {
            composerFlutterError.IsEnabledMessage(1613314286);
            Context context = (Context) composerFlutterError.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion());
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = null;
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo;
                    if (applicationInfo != null) {
                        objICustomTabsCallback_Parcel = Integer.valueOf(applicationInfo.targetSdkVersion);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            final Integer num = (Integer) objICustomTabsCallback_Parcel;
            DialogProperties dialogProperties = new DialogProperties(true, false, (SecureFlagPolicy) null, 4, (DefaultConstructorMarker) null);
            composerFlutterError.IsEnabledMessage(1157296644);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(function02);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageKt$Message$1$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        function02.invoke();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composerFlutterError.Messages_gKt();
            AndroidDialog_androidKt.FlutterError((Function0) objICustomTabsCallback_Parcel2, dialogProperties, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 264536819, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageKt.Message.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num2) {
                    invoke(composer2, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    if ((i2 & 11) != 2 || !composer2.ICustomTabsServiceDefault()) {
                        ViewParent parent = ((View) composer2.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.ToggleMessage())).getParent();
                        DialogWindowProvider dialogWindowProvider = parent instanceof DialogWindowProvider ? (DialogWindowProvider) parent : null;
                        Window isEnabledMessage = dialogWindowProvider != null ? dialogWindowProvider.getIsEnabledMessage() : null;
                        if (isEnabledMessage != null) {
                            Integer num2 = num;
                            isEnabledMessage.setDimAmount(0.0f);
                            isEnabledMessage.setWindowAnimations(-1);
                            isEnabledMessage.addFlags(Integer.MIN_VALUE);
                            isEnabledMessage.setLayout(-1, -1);
                            if (Build.VERSION.SDK_INT >= 35 && num2 != null && num2.intValue() >= 35) {
                                isEnabledMessage.getAttributes().setFitInsetsTypes(0);
                                isEnabledMessage.getAttributes().setFitInsetsSides(0);
                            }
                        }
                        MessageBackdropKt.MessageBackdrop(mutableTransitionState, inAppMessageSettings, gestureTracker, composer2, MutableTransitionState.FlutterError | 576 | (i & 14));
                        MutableTransitionState<Boolean> mutableTransitionState2 = mutableTransitionState;
                        InAppMessageSettings inAppMessageSettings2 = inAppMessageSettings;
                        GestureTracker gestureTracker2 = gestureTracker;
                        Function1<WebView, Unit> function12 = function1;
                        Function0<Unit> function03 = function0;
                        int i3 = MutableTransitionState.FlutterError;
                        int i4 = i;
                        MessageFrameKt.MessageFrame(mutableTransitionState2, inAppMessageSettings2, gestureTracker2, function12, function03, composer2, i3 | 576 | (i4 & 14) | (i4 & 7168) | (i4 & 57344));
                        return;
                    }
                    composer2.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composerFlutterError, 432, 0);
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.IsEnabledMessage(1613317521);
            MessageFrameKt.MessageFrame(mutableTransitionState, inAppMessageSettings, gestureTracker, function1, function0, composerFlutterError, MutableTransitionState.FlutterError | 576 | (i & 14) | (i & 7168) | (57344 & i));
            composerFlutterError.Messages_gKt();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageKt.Message.3
                public final void invoke(Composer composer2, int i2) {
                    MessageKt.Message(mutableTransitionState, inAppMessageSettings, gestureTracker, function1, function0, function02, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num2) {
                    invoke(composer2, num2.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }
}
