package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.compose.ui.R;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.view.Lifecycle;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "p0", "", "ColorUtils", "(Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class WrappedComposition$setContent$1 extends Lambda implements Function1<AndroidComposeView.ViewTreeOwners, Unit> {
    final /* synthetic */ Function2<Composer, Integer, Unit> $IsEnabledMessageCompanion;
    final /* synthetic */ WrappedComposition ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(AndroidComposeView.ViewTreeOwners viewTreeOwners) {
        ColorUtils(viewTreeOwners);
        return Unit.INSTANCE;
    }

    public final void ColorUtils(AndroidComposeView.ViewTreeOwners viewTreeOwners) {
        if (this.ColorUtilsCompanion.ColorUtils) {
            return;
        }
        Lifecycle lifecycle = viewTreeOwners.getIsEnabledMessageCompanion().getLifecycle();
        this.ColorUtilsCompanion.IsEnabledMessage = this.$IsEnabledMessageCompanion;
        if (this.ColorUtilsCompanion.FlutterError == null) {
            this.ColorUtilsCompanion.FlutterError = lifecycle;
            lifecycle.addObserver(this.ColorUtilsCompanion);
        } else if (lifecycle.getState().isAtLeast(Lifecycle.State.CREATED)) {
            Composition toggleMessage = this.ColorUtilsCompanion.getToggleMessage();
            final WrappedComposition wrappedComposition = this.ColorUtilsCompanion;
            final Function2<Composer, Integer, Unit> function2 = this.$IsEnabledMessageCompanion;
            toggleMessage.IsEnabledMessage(ComposableLambdaKt.FlutterError(-2000640158, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessageCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Composer composer, int i) {
                    if ((i & 11) != 2 || !composer.ICustomTabsServiceDefault()) {
                        Object tag = wrappedComposition.getWakelockPlusApi().getTag(R.id.IPostMessageServiceStub);
                        Set set = TypeIntrinsics.isMutableSet(tag) ? (Set) tag : null;
                        if (set == null) {
                            Object parent = wrappedComposition.getWakelockPlusApi().getParent();
                            View view = parent instanceof View ? (View) parent : null;
                            Object tag2 = view != null ? view.getTag(R.id.IPostMessageServiceStub) : null;
                            set = TypeIntrinsics.isMutableSet(tag2) ? (Set) tag2 : null;
                        }
                        if (set != null) {
                            set.add(composer.WakelockPlusApiCompanioncodec2());
                            composer.ColorUtils();
                        }
                        EffectsKt.FlutterError(wrappedComposition.getWakelockPlusApi(), new C00751(wrappedComposition, null), composer);
                        ProvidedValue providedValue = new ProvidedValue(InspectionTablesKt.ColorUtilsCompanion(), set, true);
                        final WrappedComposition wrappedComposition2 = wrappedComposition;
                        final Function2<Composer, Integer, Unit> function22 = function2;
                        CompositionLocalKt.ColorUtilsCompanion(providedValue, ComposableLambdaKt.ColorUtilsCompanion(composer, -1193460702, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition.setContent.1.1.2
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                ColorUtils(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtils(Composer composer2, int i2) {
                                if ((i2 & 11) == 2 && composer2.ICustomTabsServiceDefault()) {
                                    composer2.ICustomTabsCallbackStub();
                                } else {
                                    AndroidCompositionLocals_androidKt.ColorUtilsCompanion(wrappedComposition2.getWakelockPlusApi(), function22, composer2, 8);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }
                        }), composer, 56);
                        return;
                    }
                    composer.ICustomTabsCallbackStub();
                }

                /* JADX INFO: renamed from: androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Wrapper.android.kt", FlutterError = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {136}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class C00751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int ColorUtils;
                    final /* synthetic */ WrappedComposition ColorUtilsCompanion;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.ColorUtils;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            AndroidComposeView wakelockPlusApi = this.ColorUtilsCompanion.getWakelockPlusApi();
                            this.ColorUtils = 1;
                            Object objIsEnabledMessageCompanion = wakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(this);
                            if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                objIsEnabledMessageCompanion = Unit.INSTANCE;
                            }
                            if (objIsEnabledMessageCompanion == coroutine_suspended) {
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
                        return ((C00751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C00751(this.ColorUtilsCompanion, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00751(WrappedComposition wrappedComposition, Continuation<? super C00751> continuation) {
                        super(2, continuation);
                        this.ColorUtilsCompanion = wrappedComposition;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WrappedComposition$setContent$1(WrappedComposition wrappedComposition, Function2<? super Composer, ? super Integer, Unit> function2) {
        super(1);
        this.ColorUtilsCompanion = wrappedComposition;
        this.$IsEnabledMessageCompanion = function2;
    }
}
