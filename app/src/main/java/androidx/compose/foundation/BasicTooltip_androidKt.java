package androidx.compose.foundation;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aa\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u000f\u001a@\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0015\u001a,\u0010\u0016\u001a\u00020\n*\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\u001c\u0010\u001a\u001a\u00020\n*\u00020\n2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u001b"}, d2 = {"BasicTooltipBox", "", "positionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "tooltip", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "state", "Landroidx/compose/foundation/BasicTooltipState;", "modifier", "Landroidx/compose/ui/Modifier;", "focusable", "", "enableUserInput", "content", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/BasicTooltipState;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TooltipPopup", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroidx/compose/ui/window/PopupPositionProvider;Landroidx/compose/foundation/BasicTooltipState;Lkotlinx/coroutines/CoroutineScope;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "WrappedAnchor", "(ZLandroidx/compose/foundation/BasicTooltipState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "anchorSemantics", "label", "", "enabled", "handleGestures", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BasicTooltip_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessageCompanion(final androidx.compose.ui.window.PopupPositionProvider r18, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r19, final androidx.compose.foundation.BasicTooltipState r20, androidx.compose.ui.Modifier r21, boolean r22, boolean r23, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instruction units count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.BasicTooltip_androidKt.IsEnabledMessageCompanion(androidx.compose.ui.window.PopupPositionProvider, kotlin.jvm.functions.Function2, androidx.compose.foundation.BasicTooltipState, androidx.compose.ui.Modifier, boolean, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtils(final boolean z, final BasicTooltipState basicTooltipState, Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(1712976033);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerFlutterError.FlutterError(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(basicTooltipState) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(modifier) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function2) ? 2048 : 1024;
        }
        if ((i3 & 5851) != 1170 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            composerFlutterError.IsEnabledMessage(773894976);
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composerFlutterError));
                composerFlutterError.FlutterError(compositionScopedCoroutineScopeCanceller);
                objICustomTabsCallback_Parcel = compositionScopedCoroutineScopeCanceller;
            }
            composerFlutterError.Messages_gKt();
            final CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel).getColorUtilsCompanion();
            composerFlutterError.Messages_gKt();
            final String strFlutterError = StringResources_androidKt.FlutterError(R.string.IsEnabledMessageCompanion, composerFlutterError);
            Modifier modifierIsEnabledMessageCompanion = IsEnabledMessageCompanion(modifier, z, basicTooltipState);
            if (z) {
                modifierIsEnabledMessageCompanion = SemanticsModifierKt.IsEnabledMessage(modifierIsEnabledMessageCompanion, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        FlutterError(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        String str = strFlutterError;
                        final CoroutineScope coroutineScope = colorUtilsCompanion;
                        final BasicTooltipState basicTooltipState2 = basicTooltipState;
                        SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, str, new Function0<Boolean>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1.1

                            /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1$1$1, reason: invalid class name and collision with other inner class name */
                            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BasicTooltip.android.kt", FlutterError = "androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {216}, ToggleMessage = {}, ToggleMessageCompanion = {})
                            static final class C00051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                int FlutterError;
                                final /* synthetic */ BasicTooltipState IsEnabledMessage;

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i = this.FlutterError;
                                    if (i == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        this.FlutterError = 1;
                                        if (this.IsEnabledMessage.ColorUtilsCompanion(MutatePriority.Default, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } else {
                                        if (i != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj);
                                    }
                                    return Unit.INSTANCE;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return ((C00051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new C00051(this.IsEnabledMessage, continuation);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C00051(BasicTooltipState basicTooltipState, Continuation<? super C00051> continuation) {
                                    super(2, continuation);
                                    this.IsEnabledMessage = basicTooltipState;
                                }
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke() {
                                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new C00051(basicTooltipState2, null), 3, null);
                                return Boolean.TRUE;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                });
            }
            composerFlutterError.IsEnabledMessage(733328855);
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessageCompanion);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            function2.invoke(composerFlutterError, Integer.valueOf((i3 >> 9) & 14));
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$WrappedAnchor$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    BasicTooltip_androidKt.ColorUtils(z, basicTooltipState, modifier2, (Function2<? super Composer, ? super Integer, Unit>) function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FlutterError(final PopupPositionProvider popupPositionProvider, final BasicTooltipState basicTooltipState, final CoroutineScope coroutineScope, final boolean z, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-73658727);
        final String strFlutterError = StringResources_androidKt.FlutterError(R.string.ColorUtilsCompanion, composerFlutterError);
        AndroidPopup_androidKt.FlutterError(popupPositionProvider, new Function0<Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BasicTooltip.android.kt", FlutterError = "androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BasicTooltipState ColorUtilsCompanion;
                int FlutterError;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.FlutterError != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.ColorUtilsCompanion, continuation);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(BasicTooltipState basicTooltipState, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.ColorUtilsCompanion = basicTooltipState;
                }
            }

            public final void IsEnabledMessage() {
                if (basicTooltipState.ColorUtils()) {
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new AnonymousClass1(basicTooltipState, null), 3, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, new PopupProperties(z, false, false, null, false, false, 62, null), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1147839433, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$2
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                ColorUtilsCompanion(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Composer composer2, int i2) {
                if ((i2 & 11) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    composer2.IsEnabledMessage(428358658);
                    boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion((Object) strFlutterError);
                    final String str = strFlutterError;
                    Object objICustomTabsCallback_Parcel = composer2.ICustomTabsCallback_Parcel();
                    if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$2$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ColorUtilsCompanion(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                LiveRegionMode.Companion companion2 = LiveRegionMode.INSTANCE;
                                SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, LiveRegionMode.Companion.FlutterError());
                                SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, str);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        };
                        composer2.FlutterError(objICustomTabsCallback_Parcel);
                    }
                    composer2.Messages_gKt();
                    Modifier modifierFlutterError = companion.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel));
                    Function2<Composer, Integer, Unit> function22 = function2;
                    composer2.IsEnabledMessage(733328855);
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer2);
                    composer2.IsEnabledMessage(-1323940314);
                    int iFlutterError = ComposablesKt.FlutterError(composer2);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer2.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError);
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
                    function22.invoke(composer2, 0);
                    composer2.Messages_gKt();
                    composer2.ToggleMessageCompanion();
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                    return;
                }
                composer2.ICustomTabsCallbackStub();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }
        }), composerFlutterError, (i & 14) | 3072, 0);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    BasicTooltip_androidKt.FlutterError(popupPositionProvider, basicTooltipState, coroutineScope, z, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    private static final Modifier IsEnabledMessageCompanion(Modifier modifier, boolean z, BasicTooltipState basicTooltipState) {
        return z ? SuspendingPointerInputFilterKt.ColorUtils(SuspendingPointerInputFilterKt.ColorUtils(modifier, basicTooltipState, new BasicTooltip_androidKt$handleGestures$1(basicTooltipState, null)), basicTooltipState, new BasicTooltip_androidKt$handleGestures$2(basicTooltipState, null)) : modifier;
    }
}
