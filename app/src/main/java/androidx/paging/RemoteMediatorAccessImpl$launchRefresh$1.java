package androidx.paging;

import androidx.paging.AccessorState;
import androidx.paging.LoadState;
import androidx.paging.RemoteMediator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "RemoteMediatorAccessor.kt", FlutterError = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {265}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"launchAppendPrepend"})
final class RemoteMediatorAccessImpl$launchRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtilsCompanion;
    final /* synthetic */ RemoteMediatorAccessImpl FlutterError;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            booleanRef2.element = false;
            SingleRunner singleRunner = this.FlutterError.IsEnabledMessageCompanion;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(booleanRef2, null);
            this.IsEnabledMessageCompanion = booleanRef2;
            this.ColorUtilsCompanion = 1;
            if (singleRunner.IsEnabledMessage(2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else if (i == 1) {
            booleanRef = (Ref.BooleanRef) this.IsEnabledMessageCompanion;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (booleanRef.element) {
            RemoteMediatorAccessImpl remoteMediatorAccessImpl = this.FlutterError;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(remoteMediatorAccessImpl.ColorUtilsCompanion, null, null, new RemoteMediatorAccessImpl$launchBoundary$1(remoteMediatorAccessImpl, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "RemoteMediatorAccessor.kt", FlutterError = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {270}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $ColorUtilsCompanion;
        int IsEnabledMessage;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean zBooleanValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.IsEnabledMessage;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (((PagingState) RemoteMediatorAccessImpl$launchRefresh$1.this.FlutterError.IsEnabledMessage.FlutterError(new Function1<AccessorState<Key, Value>, PagingState<Key, Value>>() { // from class: androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1$pendingPagingState$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                    public final PagingState<Key, Value> invoke(AccessorState<Key, Value> accessorState) {
                        AccessorState.PendingRequest<Key, Value> next;
                        Intrinsics.checkNotNullParameter(accessorState, "");
                        Iterator<AccessorState.PendingRequest<Key, Value>> it = accessorState.FlutterError.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (next.getIsEnabledMessage() == LoadType.REFRESH) {
                                break;
                            }
                        }
                        AccessorState.PendingRequest<Key, Value> pendingRequest = next;
                        if (pendingRequest != null) {
                            return pendingRequest.IsEnabledMessageCompanion;
                        }
                        return null;
                    }
                })) != null) {
                    RemoteMediator remoteMediator = RemoteMediatorAccessImpl$launchRefresh$1.this.FlutterError.FlutterError;
                    LoadType loadType = LoadType.REFRESH;
                    this.IsEnabledMessage = 1;
                    obj = remoteMediator.IsEnabledMessage();
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            final RemoteMediator.MediatorResult mediatorResult = (RemoteMediator.MediatorResult) obj;
            Ref.BooleanRef booleanRef = this.$ColorUtilsCompanion;
            if (mediatorResult instanceof RemoteMediator.MediatorResult.Success) {
                zBooleanValue = ((Boolean) RemoteMediatorAccessImpl$launchRefresh$1.this.FlutterError.IsEnabledMessage.FlutterError(new Function1<AccessorState<Key, Value>, Boolean>() { // from class: androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Boolean invoke(Object obj2) {
                        return Boolean.valueOf(ColorUtils((AccessorState) obj2));
                    }

                    public final boolean ColorUtils(AccessorState<Key, Value> accessorState) {
                        Intrinsics.checkNotNullParameter(accessorState, "");
                        LoadType loadType2 = LoadType.REFRESH;
                        Intrinsics.checkNotNullParameter(loadType2, "");
                        CollectionsKt.removeAll((List) accessorState.FlutterError, (Function1) new AccessorState$clearPendingRequest$1(loadType2));
                        if (((RemoteMediator.MediatorResult.Success) mediatorResult).getColorUtils()) {
                            LoadType loadType3 = LoadType.REFRESH;
                            AccessorState.BlockState blockState = AccessorState.BlockState.COMPLETED;
                            Intrinsics.checkNotNullParameter(loadType3, "");
                            Intrinsics.checkNotNullParameter(blockState, "");
                            accessorState.IsEnabledMessageCompanion[loadType3.ordinal()] = blockState;
                            LoadType loadType4 = LoadType.PREPEND;
                            AccessorState.BlockState blockState2 = AccessorState.BlockState.COMPLETED;
                            Intrinsics.checkNotNullParameter(loadType4, "");
                            Intrinsics.checkNotNullParameter(blockState2, "");
                            accessorState.IsEnabledMessageCompanion[loadType4.ordinal()] = blockState2;
                            LoadType loadType5 = LoadType.APPEND;
                            AccessorState.BlockState blockState3 = AccessorState.BlockState.COMPLETED;
                            Intrinsics.checkNotNullParameter(loadType5, "");
                            Intrinsics.checkNotNullParameter(blockState3, "");
                            accessorState.IsEnabledMessageCompanion[loadType5.ordinal()] = blockState3;
                            accessorState.FlutterError.clear();
                        } else {
                            LoadType loadType6 = LoadType.PREPEND;
                            AccessorState.BlockState blockState4 = AccessorState.BlockState.UNBLOCKED;
                            Intrinsics.checkNotNullParameter(loadType6, "");
                            Intrinsics.checkNotNullParameter(blockState4, "");
                            accessorState.IsEnabledMessageCompanion[loadType6.ordinal()] = blockState4;
                            LoadType loadType7 = LoadType.APPEND;
                            AccessorState.BlockState blockState5 = AccessorState.BlockState.UNBLOCKED;
                            Intrinsics.checkNotNullParameter(loadType7, "");
                            Intrinsics.checkNotNullParameter(blockState5, "");
                            accessorState.IsEnabledMessageCompanion[loadType7.ordinal()] = blockState5;
                        }
                        LoadType loadType8 = LoadType.PREPEND;
                        Intrinsics.checkNotNullParameter(loadType8, "");
                        accessorState.IsEnabledMessage[loadType8.ordinal()] = null;
                        LoadType loadType9 = LoadType.APPEND;
                        Intrinsics.checkNotNullParameter(loadType9, "");
                        accessorState.IsEnabledMessage[loadType9.ordinal()] = null;
                        return accessorState.IsEnabledMessageCompanion() != null;
                    }

                    {
                        super(1);
                    }
                })).booleanValue();
            } else {
                if (!(mediatorResult instanceof RemoteMediator.MediatorResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                zBooleanValue = ((Boolean) RemoteMediatorAccessImpl$launchRefresh$1.this.FlutterError.IsEnabledMessage.FlutterError(new Function1<AccessorState<Key, Value>, Boolean>() { // from class: androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1$1$2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Boolean invoke(Object obj2) {
                        return Boolean.valueOf(IsEnabledMessage((AccessorState) obj2));
                    }

                    public final boolean IsEnabledMessage(AccessorState<Key, Value> accessorState) {
                        Intrinsics.checkNotNullParameter(accessorState, "");
                        LoadType loadType2 = LoadType.REFRESH;
                        Intrinsics.checkNotNullParameter(loadType2, "");
                        CollectionsKt.removeAll((List) accessorState.FlutterError, (Function1) new AccessorState$clearPendingRequest$1(loadType2));
                        LoadType loadType3 = LoadType.REFRESH;
                        LoadState.Error error = new LoadState.Error(((RemoteMediator.MediatorResult.Error) mediatorResult).getFlutterError());
                        Intrinsics.checkNotNullParameter(loadType3, "");
                        accessorState.IsEnabledMessage[loadType3.ordinal()] = error;
                        return accessorState.IsEnabledMessageCompanion() != null;
                    }

                    {
                        super(1);
                    }
                })).booleanValue();
            }
            booleanRef.element = zBooleanValue;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            return RemoteMediatorAccessImpl$launchRefresh$1.this.new AnonymousClass1(this.$ColorUtilsCompanion, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.BooleanRef booleanRef, Continuation continuation) {
            super(1, continuation);
            this.$ColorUtilsCompanion = booleanRef;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RemoteMediatorAccessImpl$launchRefresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new RemoteMediatorAccessImpl$launchRefresh$1(this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteMediatorAccessImpl$launchRefresh$1(RemoteMediatorAccessImpl remoteMediatorAccessImpl, Continuation continuation) {
        super(2, continuation);
        this.FlutterError = remoteMediatorAccessImpl;
    }
}
