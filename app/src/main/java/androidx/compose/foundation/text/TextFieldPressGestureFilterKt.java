package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p0", "", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "", "p2", "FlutterError", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldPressGestureFilterKt {
    public static final Modifier FlutterError(Modifier modifier, final MutableInteractionSource mutableInteractionSource, boolean z, final Function1<? super Offset, Unit> function1) {
        return z ? modifier.FlutterError(new ComposedModifier(InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return ColorUtilsCompanion(modifier2, composer, num.intValue());
            }

            public final Modifier ColorUtilsCompanion(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(-102778667);
                composer.IsEnabledMessage(773894976);
                composer.IsEnabledMessage(-492369756);
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composer));
                    composer.FlutterError(compositionScopedCoroutineScopeCanceller);
                    objICustomTabsCallback_Parcel = compositionScopedCoroutineScopeCanceller;
                }
                composer.Messages_gKt();
                CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel).getColorUtilsCompanion();
                composer.Messages_gKt();
                composer.IsEnabledMessage(-492369756);
                Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
                if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel2 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
                    composer.FlutterError(objICustomTabsCallback_Parcel2);
                }
                composer.Messages_gKt();
                final MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel2;
                State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(function1, composer, 0);
                MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                composer.IsEnabledMessage(922652220);
                boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(mutableState);
                boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(mutableInteractionSource);
                final MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource;
                Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
                if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel3 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$1$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final MutableState<PressInteraction.Press> mutableState2 = mutableState;
                            final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$1$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public final void dispose() {
                                    PressInteraction.Press press = (PressInteraction.Press) mutableState2.getIsEnabledMessage();
                                    if (press != null) {
                                        PressInteraction.Cancel cancel = new PressInteraction.Cancel(press);
                                        MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource4;
                                        if (mutableInteractionSource5 != null) {
                                            mutableInteractionSource5.FlutterError(cancel);
                                        }
                                        mutableState2.IsEnabledMessage(null);
                                    }
                                }
                            };
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    composer.FlutterError(objICustomTabsCallback_Parcel3);
                }
                composer.Messages_gKt();
                EffectsKt.IsEnabledMessageCompanion(mutableInteractionSource2, (Function1) objICustomTabsCallback_Parcel3, composer);
                Modifier modifierColorUtils = SuspendingPointerInputFilterKt.ColorUtils(Modifier.INSTANCE, mutableInteractionSource, new AnonymousClass2(colorUtilsCompanion, mutableState, mutableInteractionSource, stateIsEnabledMessageCompanion, null));
                composer.Messages_gKt();
                return modifierColorUtils;
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldPressGestureFilter.kt", FlutterError = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {54}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ MutableState<PressInteraction.Press> ColorUtils;
                int ColorUtilsCompanion;
                final /* synthetic */ MutableInteractionSource FlutterError;
                final /* synthetic */ State<Function1<Offset, Unit>> IsEnabledMessage;
                final /* synthetic */ CoroutineScope IsEnabledMessageCompanion;
                private /* synthetic */ Object WakelockPlusApi;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.ColorUtilsCompanion;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        PointerInputScope pointerInputScope = (PointerInputScope) this.WakelockPlusApi;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessageCompanion, this.ColorUtils, this.FlutterError, null);
                        final State<Function1<Offset, Unit>> state = this.IsEnabledMessage;
                        this.ColorUtilsCompanion = 1;
                        if (TapGestureDetectorKt.IsEnabledMessageCompanion(pointerInputScope, anonymousClass1, new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.2
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Offset offset) {
                                ColorUtilsCompanion(offset.ColorUtils);
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtilsCompanion(long j) {
                                state.getIsEnabledMessage().invoke(Offset.ColorUtilsCompanion(j));
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }
                        }, this) == coroutine_suspended) {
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

                /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/geometry/Offset;", "it", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldPressGestureFilter.kt", FlutterError = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {67}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
                    final /* synthetic */ MutableInteractionSource ColorUtils;
                    int ColorUtilsCompanion;
                    final /* synthetic */ MutableState<PressInteraction.Press> FlutterError;
                    /* synthetic */ long IsEnabledMessage;
                    final /* synthetic */ CoroutineScope IsEnabledMessageCompanion;
                    private /* synthetic */ Object ToggleMessageCompanion;

                    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1, reason: invalid class name and collision with other inner class name */
                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldPressGestureFilter.kt", FlutterError = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", IsEnabledMessage = {1}, IsEnabledMessageCompanion = {60, 64}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"interaction"})
                    static final class C00291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        Object ColorUtils;
                        final /* synthetic */ long ColorUtilsCompanion;
                        final /* synthetic */ MutableState<PressInteraction.Press> FlutterError;
                        final /* synthetic */ MutableInteractionSource IsEnabledMessage;
                        int IsEnabledMessageCompanion;

                        /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                            /*
                                r7 = this;
                                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r1 = r7.IsEnabledMessageCompanion
                                r2 = 2
                                r3 = 0
                                r4 = 1
                                if (r1 == 0) goto L27
                                if (r1 == r4) goto L1f
                                if (r1 != r2) goto L17
                                java.lang.Object r0 = r7.ColorUtils
                                androidx.compose.foundation.interaction.PressInteraction$Press r0 = (androidx.compose.foundation.interaction.PressInteraction.Press) r0
                                kotlin.ResultKt.throwOnFailure(r8)
                                goto L6e
                            L17:
                                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r8.<init>(r0)
                                throw r8
                            L1f:
                                java.lang.Object r1 = r7.ColorUtils
                                androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
                                kotlin.ResultKt.throwOnFailure(r8)
                                goto L4d
                            L27:
                                kotlin.ResultKt.throwOnFailure(r8)
                                androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r8 = r7.FlutterError
                                java.lang.Object r8 = r8.getIsEnabledMessage()
                                androidx.compose.foundation.interaction.PressInteraction$Press r8 = (androidx.compose.foundation.interaction.PressInteraction.Press) r8
                                if (r8 == 0) goto L51
                                androidx.compose.foundation.interaction.MutableInteractionSource r1 = r7.IsEnabledMessage
                                androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r5 = r7.FlutterError
                                androidx.compose.foundation.interaction.PressInteraction$Cancel r6 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
                                r6.<init>(r8)
                                if (r1 == 0) goto L4e
                                androidx.compose.foundation.interaction.Interaction r6 = (androidx.compose.foundation.interaction.Interaction) r6
                                r7.ColorUtils = r5
                                r7.IsEnabledMessageCompanion = r4
                                java.lang.Object r8 = r1.IsEnabledMessage(r6, r7)
                                if (r8 != r0) goto L4c
                                return r0
                            L4c:
                                r1 = r5
                            L4d:
                                r5 = r1
                            L4e:
                                r5.IsEnabledMessage(r3)
                            L51:
                                androidx.compose.foundation.interaction.PressInteraction$Press r8 = new androidx.compose.foundation.interaction.PressInteraction$Press
                                long r4 = r7.ColorUtilsCompanion
                                r8.<init>(r4, r3)
                                androidx.compose.foundation.interaction.MutableInteractionSource r1 = r7.IsEnabledMessage
                                if (r1 == 0) goto L6f
                                r3 = r8
                                androidx.compose.foundation.interaction.Interaction r3 = (androidx.compose.foundation.interaction.Interaction) r3
                                r4 = r7
                                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                                r7.ColorUtils = r8
                                r7.IsEnabledMessageCompanion = r2
                                java.lang.Object r1 = r1.IsEnabledMessage(r3, r4)
                                if (r1 != r0) goto L6d
                                return r0
                            L6d:
                                r0 = r8
                            L6e:
                                r8 = r0
                            L6f:
                                androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r0 = r7.FlutterError
                                r0.IsEnabledMessage(r8)
                                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                                return r8
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1.AnonymousClass2.AnonymousClass1.C00291.invokeSuspend(java.lang.Object):java.lang.Object");
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((C00291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C00291(this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C00291(MutableState<PressInteraction.Press> mutableState, long j, MutableInteractionSource mutableInteractionSource, Continuation<? super C00291> continuation) {
                            super(2, continuation);
                            this.FlutterError = mutableState;
                            this.ColorUtilsCompanion = j;
                            this.IsEnabledMessage = mutableInteractionSource;
                        }
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.ColorUtilsCompanion;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            PressGestureScope pressGestureScope = (PressGestureScope) this.ToggleMessageCompanion;
                            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessageCompanion, null, null, new C00291(this.FlutterError, this.IsEnabledMessage, this.ColorUtils, null), 3, null);
                            this.ColorUtilsCompanion = 1;
                            obj = pressGestureScope.IsEnabledMessage(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessageCompanion, null, null, new C00302(this.FlutterError, ((Boolean) obj).booleanValue(), this.ColorUtils, null), 3, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$2, reason: invalid class name and collision with other inner class name */
                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldPressGestureFilter.kt", FlutterError = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {76}, ToggleMessage = {}, ToggleMessageCompanion = {})
                    static final class C00302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ MutableState<PressInteraction.Press> ColorUtils;
                        int ColorUtilsCompanion;
                        final /* synthetic */ boolean FlutterError;
                        Object IsEnabledMessage;
                        final /* synthetic */ MutableInteractionSource IsEnabledMessageCompanion;

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            MutableState<PressInteraction.Press> mutableState;
                            PressInteraction.Cancel cancel;
                            MutableState<PressInteraction.Press> mutableState2;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.ColorUtilsCompanion;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                PressInteraction.Press isEnabledMessage = this.ColorUtils.getIsEnabledMessage();
                                if (isEnabledMessage != null) {
                                    boolean z = this.FlutterError;
                                    MutableInteractionSource mutableInteractionSource = this.IsEnabledMessageCompanion;
                                    mutableState = this.ColorUtils;
                                    if (z) {
                                        cancel = new PressInteraction.Release(isEnabledMessage);
                                    } else {
                                        cancel = new PressInteraction.Cancel(isEnabledMessage);
                                    }
                                    if (mutableInteractionSource != null) {
                                        this.IsEnabledMessage = mutableState;
                                        this.ColorUtilsCompanion = 1;
                                        if (mutableInteractionSource.IsEnabledMessage(cancel, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        mutableState2 = mutableState;
                                    }
                                    mutableState.IsEnabledMessage(null);
                                }
                                return Unit.INSTANCE;
                            }
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutableState2 = (MutableState) this.IsEnabledMessage;
                            ResultKt.throwOnFailure(obj);
                            mutableState = mutableState2;
                            mutableState.IsEnabledMessage(null);
                            return Unit.INSTANCE;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((C00302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C00302(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion, continuation);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C00302(MutableState<PressInteraction.Press> mutableState, boolean z, MutableInteractionSource mutableInteractionSource, Continuation<? super C00302> continuation) {
                            super(2, continuation);
                            this.ColorUtils = mutableState;
                            this.FlutterError = z;
                            this.IsEnabledMessageCompanion = mutableInteractionSource;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final /* synthetic */ Object invoke(PressGestureScope pressGestureScope, Offset offset, Continuation<? super Unit> continuation) {
                        long j = offset.ColorUtils;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessageCompanion, this.FlutterError, this.ColorUtils, continuation);
                        anonymousClass1.ToggleMessageCompanion = pressGestureScope;
                        anonymousClass1.IsEnabledMessage = j;
                        return anonymousClass1.invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(CoroutineScope coroutineScope, MutableState<PressInteraction.Press> mutableState, MutableInteractionSource mutableInteractionSource, Continuation<? super AnonymousClass1> continuation) {
                        super(3, continuation);
                        this.IsEnabledMessageCompanion = coroutineScope;
                        this.FlutterError = mutableState;
                        this.ColorUtils = mutableInteractionSource;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.IsEnabledMessageCompanion, this.ColorUtils, this.FlutterError, this.IsEnabledMessage, continuation);
                    anonymousClass2.WakelockPlusApi = obj;
                    return anonymousClass2;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass2(CoroutineScope coroutineScope, MutableState<PressInteraction.Press> mutableState, MutableInteractionSource mutableInteractionSource, State<? extends Function1<? super Offset, Unit>> state, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.IsEnabledMessageCompanion = coroutineScope;
                    this.ColorUtils = mutableState;
                    this.FlutterError = mutableInteractionSource;
                    this.IsEnabledMessage = state;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }
        })) : modifier;
    }
}
