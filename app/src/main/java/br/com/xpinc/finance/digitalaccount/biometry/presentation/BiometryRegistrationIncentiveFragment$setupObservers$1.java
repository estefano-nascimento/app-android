package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveCommand;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveState;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveFragment.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$setupObservers$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveFragment$setupObservers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private /* synthetic */ Object ColorUtils;
    final /* synthetic */ BiometryRegistrationIncentiveFragment FlutterError;
    int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$setupObservers$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveFragment.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$setupObservers$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {82}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        final /* synthetic */ BiometryRegistrationIncentiveFragment ColorUtilsCompanion;
        int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$setupObservers$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        final /* synthetic */ class C01371 implements FlowCollector, FunctionAdapter {
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;
            final /* synthetic */ BiometryRegistrationIncentiveFragment FlutterError;

            private Object ColorUtils(BiometryRegistrationIncentiveState biometryRegistrationIncentiveState, Continuation<? super Unit> continuation) {
                int i = 2 % 2;
                int i2 = ColorUtils + 125;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Object objIsEnabledMessage = AnonymousClass1.IsEnabledMessage(this.FlutterError, biometryRegistrationIncentiveState);
                if (objIsEnabledMessage != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return Unit.INSTANCE;
                }
                int i4 = IsEnabledMessageCompanion + 105;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 98 / 0;
                }
                return objIsEnabledMessage;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
                int i = 2 % 2;
                int i2 = ColorUtils + 85;
                IsEnabledMessageCompanion = i2 % 128;
                BiometryRegistrationIncentiveState biometryRegistrationIncentiveState = (BiometryRegistrationIncentiveState) obj;
                if (i2 % 2 != 0) {
                    ColorUtils(biometryRegistrationIncentiveState, continuation);
                    throw null;
                }
                Object objColorUtils = ColorUtils(biometryRegistrationIncentiveState, continuation);
                int i3 = ColorUtils + 97;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 / 0;
                }
                return objColorUtils;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtils + 99;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    getFunctionDelegate().hashCode();
                    throw null;
                }
                int iHashCode = getFunctionDelegate().hashCode();
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return iHashCode;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                int i = 2 % 2;
                AdaptedFunctionReference adaptedFunctionReference = new AdaptedFunctionReference(2, this.FlutterError, BiometryRegistrationIncentiveFragment.class, "onState", "onState(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveState;)V", 4);
                int i2 = IsEnabledMessageCompanion + 71;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return adaptedFunctionReference;
            }

            public final boolean equals(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 43;
                int i3 = i2 % 128;
                ColorUtils = i3;
                if (i2 % 2 == 0) {
                    if (!(obj instanceof FlowCollector)) {
                        return false;
                    }
                } else if (!(obj instanceof FlowCollector)) {
                    return false;
                }
                if (!(obj instanceof FunctionAdapter)) {
                    return false;
                }
                int i4 = i3 + 107;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }

            C01371(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment) {
                this.FlutterError = biometryRegistrationIncentiveFragment;
            }
        }

        private static final /* synthetic */ Object FlutterError(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment, BiometryRegistrationIncentiveState biometryRegistrationIncentiveState) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            BiometryRegistrationIncentiveFragment.ColorUtilsCompanion(biometryRegistrationIncentiveFragment, biometryRegistrationIncentiveState);
            Unit unit = Unit.INSTANCE;
            int i4 = IsEnabledMessage + 59;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.IsEnabledMessageCompanion;
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                this.IsEnabledMessageCompanion = 1;
                if (BiometryRegistrationIncentiveFragment.IsEnabledMessage(this.ColorUtilsCompanion).ColorUtils().collect(new C01371(this.ColorUtilsCompanion), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = IsEnabledMessage + 69;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = ColorUtils + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object objInvokeSuspend = ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            int i4 = IsEnabledMessage + 45;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 20 / 0;
            }
            return objInvokeSuspend;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 79;
            ColorUtils = i2 % 128;
            CoroutineScope coroutineScope2 = coroutineScope;
            Continuation<? super Unit> continuation2 = continuation;
            if (i2 % 2 != 0) {
                IsEnabledMessageCompanion(coroutineScope2, continuation2);
                throw null;
            }
            Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope2, continuation2);
            int i3 = IsEnabledMessage + 49;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return objIsEnabledMessageCompanion;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int i = 2 % 2;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.ColorUtilsCompanion, continuation);
            int i2 = IsEnabledMessage + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return anonymousClass1;
        }

        public static final /* synthetic */ Object IsEnabledMessage(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment, BiometryRegistrationIncentiveState biometryRegistrationIncentiveState) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Object objFlutterError = FlutterError(biometryRegistrationIncentiveFragment, biometryRegistrationIncentiveState);
            int i4 = ColorUtils + 85;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return objFlutterError;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtilsCompanion = biometryRegistrationIncentiveFragment;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$setupObservers$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveFragment.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$setupObservers$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {83}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        int ColorUtilsCompanion;
        final /* synthetic */ BiometryRegistrationIncentiveFragment FlutterError;

        /* JADX INFO: renamed from: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$setupObservers$1$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        final /* synthetic */ class AnonymousClass1 implements FlowCollector, FunctionAdapter {
            private static int ColorUtils = 1;
            private static int FlutterError;
            final /* synthetic */ BiometryRegistrationIncentiveFragment IsEnabledMessage;

            private Object ColorUtilsCompanion(BiometryRegistrationIncentiveCommand biometryRegistrationIncentiveCommand, Continuation<? super Unit> continuation) {
                int i = 2 % 2;
                Object objColorUtils = AnonymousClass2.ColorUtils(this.IsEnabledMessage, biometryRegistrationIncentiveCommand);
                if (objColorUtils != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    Unit unit = Unit.INSTANCE;
                    int i2 = FlutterError + 35;
                    ColorUtils = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 20 / 0;
                    }
                    return unit;
                }
                int i4 = FlutterError + 15;
                int i5 = i4 % 128;
                ColorUtils = i5;
                Object obj = null;
                if (i4 % 2 == 0) {
                    throw null;
                }
                int i6 = i5 + 9;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    return objColorUtils;
                }
                obj.hashCode();
                throw null;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
                int i = 2 % 2;
                int i2 = ColorUtils + 29;
                FlutterError = i2 % 128;
                Object obj2 = null;
                BiometryRegistrationIncentiveCommand biometryRegistrationIncentiveCommand = (BiometryRegistrationIncentiveCommand) obj;
                if (i2 % 2 != 0) {
                    ColorUtilsCompanion(biometryRegistrationIncentiveCommand, continuation);
                    obj2.hashCode();
                    throw null;
                }
                Object objColorUtilsCompanion = ColorUtilsCompanion(biometryRegistrationIncentiveCommand, continuation);
                int i3 = FlutterError + 13;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return objColorUtilsCompanion;
                }
                throw null;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = FlutterError + 23;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    iHashCode = getFunctionDelegate().hashCode();
                    int i3 = 95 / 0;
                } else {
                    iHashCode = getFunctionDelegate().hashCode();
                }
                int i4 = ColorUtils + 77;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 82 / 0;
                }
                return iHashCode;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                int i = 2 % 2;
                AdaptedFunctionReference adaptedFunctionReference = new AdaptedFunctionReference(2, this.IsEnabledMessage, BiometryRegistrationIncentiveFragment.class, "onCommand", "onCommand(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand;)V", 4);
                int i2 = FlutterError + 33;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return adaptedFunctionReference;
                }
                throw null;
            }

            public final boolean equals(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 67;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                if (!(obj instanceof FlowCollector) || (!(obj instanceof FunctionAdapter))) {
                    return false;
                }
                boolean zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                int i4 = FlutterError + 125;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return zAreEqual;
            }

            AnonymousClass1(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment) {
                this.IsEnabledMessage = biometryRegistrationIncentiveFragment;
            }
        }

        private static final /* synthetic */ Object ColorUtilsCompanion(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment, BiometryRegistrationIncentiveCommand biometryRegistrationIncentiveCommand) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            BiometryRegistrationIncentiveFragment.IsEnabledMessageCompanion(biometryRegistrationIncentiveFragment, biometryRegistrationIncentiveCommand);
            Unit unit = Unit.INSTANCE;
            int i4 = ColorUtils + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.ColorUtilsCompanion;
            if (i4 != 0) {
                int i5 = IsEnabledMessageCompanion + 29;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                this.ColorUtilsCompanion = 1;
                if (BiometryRegistrationIncentiveFragment.IsEnabledMessage(this.FlutterError).FlutterError().collect(new AnonymousClass1(this.FlutterError), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }

        private Object ColorUtilsCompanion(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(coroutineScope, continuation);
            if (i3 != 0) {
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }
            anonymousClass2.invokeSuspend(Unit.INSTANCE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = ColorUtils + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtilsCompanion = ColorUtilsCompanion(coroutineScope, continuation);
            if (i3 == 0) {
                int i4 = 57 / 0;
            }
            return objColorUtilsCompanion;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int i = 2 % 2;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.FlutterError, continuation);
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return anonymousClass2;
        }

        public static final /* synthetic */ Object ColorUtils(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment, BiometryRegistrationIncentiveCommand biometryRegistrationIncentiveCommand) {
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtilsCompanion = ColorUtilsCompanion(biometryRegistrationIncentiveFragment, biometryRegistrationIncentiveCommand);
            if (i3 == 0) {
                int i4 = 17 / 0;
            }
            return objColorUtilsCompanion;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.FlutterError = biometryRegistrationIncentiveFragment;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.IsEnabledMessageCompanion != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.ColorUtils;
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new AnonymousClass1(this.FlutterError, null), 3, null);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new AnonymousClass2(this.FlutterError, null), 3, null);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private Object IsEnabledMessage(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveFragment$setupObservers$1 biometryRegistrationIncentiveFragment$setupObservers$1 = (BiometryRegistrationIncentiveFragment$setupObservers$1) create(coroutineScope, continuation);
        if (i3 != 0) {
            return biometryRegistrationIncentiveFragment$setupObservers$1.invokeSuspend(Unit.INSTANCE);
        }
        biometryRegistrationIncentiveFragment$setupObservers$1.invokeSuspend(Unit.INSTANCE);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Unit> continuation2 = continuation;
        if (i2 % 2 == 0) {
            IsEnabledMessage(coroutineScope2, continuation2);
            throw null;
        }
        Object objIsEnabledMessage = IsEnabledMessage(coroutineScope2, continuation2);
        int i3 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return objIsEnabledMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveFragment$setupObservers$1 biometryRegistrationIncentiveFragment$setupObservers$1 = new BiometryRegistrationIncentiveFragment$setupObservers$1(this.FlutterError, continuation);
        biometryRegistrationIncentiveFragment$setupObservers$1.ColorUtils = obj;
        BiometryRegistrationIncentiveFragment$setupObservers$1 biometryRegistrationIncentiveFragment$setupObservers$12 = biometryRegistrationIncentiveFragment$setupObservers$1;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return biometryRegistrationIncentiveFragment$setupObservers$12;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveFragment$setupObservers$1(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment, Continuation<? super BiometryRegistrationIncentiveFragment$setupObservers$1> continuation) {
        super(2, continuation);
        this.FlutterError = biometryRegistrationIncentiveFragment;
    }
}
