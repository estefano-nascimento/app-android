package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.ImageOnlyUI;
import com.adobe.marketing.mobile.aepcomposeui.UIAction;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.style.AepImageStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.ImageOnlyUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/ImageOnlyUI;", "ui", "Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", "style", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "observer", "", "ImageOnlyCard", "(Lcom/adobe/marketing/mobile/aepcomposeui/ImageOnlyUI;Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ImageOnlyCardKt {
    public static final void ImageOnlyCard(final ImageOnlyUI imageOnlyUI, final ImageOnlyUIStyle imageOnlyUIStyle, final AepUIEventObserver aepUIEventObserver, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(imageOnlyUI, "");
        Intrinsics.checkNotNullParameter(imageOnlyUIStyle, "");
        Composer composerFlutterError = composer.FlutterError(-1221327859);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        final MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel;
        EffectsKt.FlutterError(imageOnlyUI.getTemplate().getId(), new AnonymousClass1(aepUIEventObserver, imageOnlyUI, null), composerFlutterError);
        if (ImageOnlyCard$lambda$1(mutableState)) {
            AepCardKt.AepCard(imageOnlyUIStyle.getCardStyle(), new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.ImageOnlyCardKt.ImageOnlyCard.2
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AepUIEventObserver aepUIEventObserver2 = aepUIEventObserver;
                    if (aepUIEventObserver2 != null) {
                        ImageOnlyUI imageOnlyUI2 = imageOnlyUI;
                        aepUIEventObserver2.onEvent(new UIEvent.Interact(imageOnlyUI2, new UIAction.Click(AepUIConstants.InteractionID.CARD_CLICKED, imageOnlyUI2.getTemplate().getActionUrl())));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            }, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1677440871, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.ImageOnlyCardKt.ImageOnlyCard.3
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
                    final ImageOnlyUI imageOnlyUI2 = imageOnlyUI;
                    ImageOnlyUIStyle imageOnlyUIStyle2 = imageOnlyUIStyle;
                    final MutableState<Boolean> mutableState2 = mutableState;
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
                    AepImage image = imageOnlyUI2.getTemplate().getImage();
                    AepImageStyle imageStyle = imageOnlyUIStyle2.getImageStyle();
                    composer2.IsEnabledMessage(1157296644);
                    boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion(mutableState2);
                    Object objICustomTabsCallback_Parcel2 = composer2.ICustomTabsCallback_Parcel();
                    if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel2 = (Function1) new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.ImageOnlyCardKt$ImageOnlyCard$3$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                invoke2(th);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Throwable th) {
                                Intrinsics.checkNotNullParameter(th, "");
                                ImageOnlyCardKt.ImageOnlyCard$lambda$2(mutableState2, false);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        };
                        composer2.FlutterError(objICustomTabsCallback_Parcel2);
                    }
                    composer2.Messages_gKt();
                    AepAsyncImageKt.AepAsyncImage(image, imageStyle, null, (Function1) objICustomTabsCallback_Parcel2, composer2, 64, 4);
                    AepDismissButtonKt.AepDismissButton(boxScopeInstance.ColorUtils(Modifier.INSTANCE, imageOnlyUIStyle2.getDismissButtonAlignment()), imageOnlyUI2.getTemplate().getDismissBtn(), imageOnlyUIStyle2.getDismissButtonStyle(), new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.ImageOnlyCardKt$ImageOnlyCard$3$1$2
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            AepUIEventObserver aepUIEventObserver3 = aepUIEventObserver2;
                            if (aepUIEventObserver3 != null) {
                                aepUIEventObserver3.onEvent(new UIEvent.Dismiss(imageOnlyUI2));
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
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.ImageOnlyCardKt.ImageOnlyCard.4
                public final void invoke(Composer composer2, int i2) {
                    ImageOnlyCardKt.ImageOnlyCard(imageOnlyUI, imageOnlyUIStyle, aepUIEventObserver, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    private static final boolean ImageOnlyCard$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getIsEnabledMessage().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ImageOnlyCard$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.IsEnabledMessage(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.aepcomposeui.components.ImageOnlyCardKt$ImageOnlyCard$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ImageOnlyCard.kt", FlutterError = "com.adobe.marketing.mobile.aepcomposeui.components.ImageOnlyCardKt$ImageOnlyCard$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AepUIEventObserver $observer;
        final /* synthetic */ ImageOnlyUI $ui;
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
        AnonymousClass1(AepUIEventObserver aepUIEventObserver, ImageOnlyUI imageOnlyUI, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$observer = aepUIEventObserver;
            this.$ui = imageOnlyUI;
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
