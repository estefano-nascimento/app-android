package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.SmallImageUI;
import com.adobe.marketing.mobile.aepcomposeui.UIAction;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.style.AepButtonStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepColumnStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepRowStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.SmallImageUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;", "ui", "Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "style", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "observer", "", "SmallImageCard", "(Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SmallImageCardKt {
    public static final void SmallImageCard(final SmallImageUI smallImageUI, final SmallImageUIStyle smallImageUIStyle, final AepUIEventObserver aepUIEventObserver, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(smallImageUI, "");
        Intrinsics.checkNotNullParameter(smallImageUIStyle, "");
        Composer composerFlutterError = composer.FlutterError(-245622725);
        EffectsKt.FlutterError(smallImageUI.getTemplate().getId(), new AnonymousClass1(aepUIEventObserver, smallImageUI, null), composerFlutterError);
        AepCardKt.AepCard(smallImageUIStyle.getCardStyle(), new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.2
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AepUIEventObserver aepUIEventObserver2 = aepUIEventObserver;
                if (aepUIEventObserver2 != null) {
                    SmallImageUI smallImageUI2 = smallImageUI;
                    aepUIEventObserver2.onEvent(new UIEvent.Interact(smallImageUI2, new UIAction.Click(AepUIConstants.InteractionID.CARD_CLICKED, smallImageUI2.getTemplate().getActionUrl())));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1494472634, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.3
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) throws XmlPullParserException {
                invoke(columnScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope columnScope, Composer composer2, int i2) throws XmlPullParserException {
                Intrinsics.checkNotNullParameter(columnScope, "");
                if ((i2 & 81) == 16 && composer2.ICustomTabsServiceDefault()) {
                    composer2.ICustomTabsCallbackStub();
                    return;
                }
                final SmallImageUIStyle smallImageUIStyle2 = smallImageUIStyle;
                final SmallImageUI smallImageUI2 = smallImageUI;
                final AepUIEventObserver aepUIEventObserver2 = aepUIEventObserver;
                composer2.IsEnabledMessage(733328855);
                Modifier.Companion companion = Modifier.INSTANCE;
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer2);
                composer2.IsEnabledMessage(-1323940314);
                int iFlutterError = ComposablesKt.FlutterError(composer2);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer2.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(companion);
                if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composer2.ICustomTabsServiceStubProxy();
                if (composer2.getICustomTabsCallbackStub()) {
                    composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                } else {
                    composer2.IEngagementSignalsCallback();
                }
                Composer composerColorUtils = Updater.ColorUtils(composer2);
                ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                    composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                    composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                }
                function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                composer2.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                AepRowKt.AepRow(smallImageUIStyle2.getRootRowStyle(), ComposableLambdaKt.ColorUtilsCompanion(composer2, 641533008, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public final /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                        invoke(rowScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope rowScope, Composer composer3, int i3) {
                        Intrinsics.checkNotNullParameter(rowScope, "");
                        if ((i3 & 81) != 16 || !composer3.ICustomTabsServiceDefault()) {
                            AepAsyncImageKt.AepAsyncImage(smallImageUI2.getTemplate().getImage(), smallImageUIStyle2.getImageStyle(), null, null, composer3, 64, 12);
                            AepColumnStyle textColumnStyle = smallImageUIStyle2.getTextColumnStyle();
                            final SmallImageUI smallImageUI3 = smallImageUI2;
                            final SmallImageUIStyle smallImageUIStyle3 = smallImageUIStyle2;
                            final AepUIEventObserver aepUIEventObserver3 = aepUIEventObserver2;
                            AepColumnKt.AepColumn(textColumnStyle, ComposableLambdaKt.ColorUtilsCompanion(composer3, 197087926, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$1.1
                                @Override // kotlin.jvm.functions.Function3
                                public final /* synthetic */ Unit invoke(ColumnScope columnScope2, Composer composer4, Integer num) {
                                    invoke(columnScope2, composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope columnScope2, Composer composer4, int i4) {
                                    Intrinsics.checkNotNullParameter(columnScope2, "");
                                    if ((i4 & 81) != 16 || !composer4.ICustomTabsServiceDefault()) {
                                        composer4.IsEnabledMessage(1834491820);
                                        AepTextKt.AepText(smallImageUI3.getTemplate().getTitle(), smallImageUIStyle3.getTitleTextStyle(), composer4, 64, 0);
                                        composer4.Messages_gKt();
                                        AepText body = smallImageUI3.getTemplate().getBody();
                                        composer4.IsEnabledMessage(1834492051);
                                        if (body != null) {
                                            AepTextKt.AepText(body, smallImageUIStyle3.getBodyTextStyle(), composer4, 64, 0);
                                            Unit unit = Unit.INSTANCE;
                                        }
                                        composer4.Messages_gKt();
                                        List<AepButton> buttons = smallImageUI3.getTemplate().getButtons();
                                        AepButtonStyle[] buttonStyle = smallImageUIStyle3.getButtonStyle();
                                        AepRowStyle buttonRowStyle = smallImageUIStyle3.getButtonRowStyle();
                                        final AepUIEventObserver aepUIEventObserver4 = aepUIEventObserver3;
                                        final SmallImageUI smallImageUI4 = smallImageUI3;
                                        AepButtonRowKt.AepButtonRow(buttons, buttonStyle, buttonRowStyle, new Function1<AepButton, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.3.1.1.1.3
                                            @Override // kotlin.jvm.functions.Function1
                                            public final /* bridge */ /* synthetic */ Unit invoke(AepButton aepButton) {
                                                invoke2(aepButton);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(AepButton aepButton) {
                                                Intrinsics.checkNotNullParameter(aepButton, "");
                                                AepUIEventObserver aepUIEventObserver5 = aepUIEventObserver4;
                                                if (aepUIEventObserver5 != null) {
                                                    aepUIEventObserver5.onEvent(new UIEvent.Interact(smallImageUI4, new UIAction.Click(aepButton.getId(), aepButton.getActionUrl())));
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }
                                        }, composer4, 584, 0);
                                        return;
                                    }
                                    composer4.ICustomTabsCallbackStub();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }
                            }), composer3, 56, 0);
                            return;
                        }
                        composer3.ICustomTabsCallbackStub();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }
                }), composer2, 56, 0);
                AepDismissButtonKt.AepDismissButton(boxScopeInstance.ColorUtils(Modifier.INSTANCE, smallImageUIStyle2.getDismissButtonAlignment()), smallImageUI2.getTemplate().getDismissBtn(), smallImageUIStyle2.getDismissButtonStyle(), new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        AepUIEventObserver aepUIEventObserver3 = aepUIEventObserver2;
                        if (aepUIEventObserver3 != null) {
                            aepUIEventObserver3.onEvent(new UIEvent.Dismiss(smallImageUI2));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                }, composer2, 512, 0);
                composer2.Messages_gKt();
                composer2.ToggleMessageCompanion();
                composer2.Messages_gKt();
                composer2.Messages_gKt();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }), composerFlutterError, 392, 0);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.4
                public final void invoke(Composer composer2, int i2) {
                    SmallImageCardKt.SmallImageCard(smallImageUI, smallImageUIStyle, aepUIEventObserver, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SmallImageCard.kt", FlutterError = "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AepUIEventObserver $observer;
        final /* synthetic */ SmallImageUI $ui;
        int label;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$observer, this.$ui, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AepUIEventObserver aepUIEventObserver, SmallImageUI smallImageUI, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$observer = aepUIEventObserver;
            this.$ui = smallImageUI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AepUIEventObserver aepUIEventObserver = this.$observer;
                if (aepUIEventObserver != null) {
                    aepUIEventObserver.onEvent(new UIEvent.Display(this.$ui));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
