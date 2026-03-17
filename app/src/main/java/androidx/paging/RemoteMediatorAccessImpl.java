package androidx.paging;

import androidx.paging.AccessorState;
import androidx.paging.LoadState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000  *\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001 B#\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u000e2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001a\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/RemoteMediatorAccessImpl;", "", "Key", "Value", "Landroidx/paging/RemoteMediatorAccessor;", "Lkotlinx/coroutines/CoroutineScope;", "p0", "Landroidx/paging/RemoteMediator;", "p1", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Landroidx/paging/RemoteMediator;)V", "Landroidx/paging/RemoteMediator$InitializeAction;", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/LoadType;", "Landroidx/paging/PagingState;", "", "FlutterError", "(Landroidx/paging/LoadType;Landroidx/paging/PagingState;)V", "ColorUtils", "(Landroidx/paging/PagingState;)V", "Landroidx/paging/AccessorStateHolder;", "Landroidx/paging/AccessorStateHolder;", "Landroidx/paging/SingleRunner;", "Landroidx/paging/SingleRunner;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/paging/RemoteMediator;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/flow/StateFlow;", "Landroidx/paging/LoadStates;", "()Lkotlinx/coroutines/flow/StateFlow;", "Companion"}, k = 1, mv = {1, 4, 2})
final class RemoteMediatorAccessImpl<Key, Value> implements RemoteMediatorAccessor<Key, Value> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteMediator<Key, Value> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleRunner IsEnabledMessageCompanion;
    private final AccessorStateHolder<Key, Value> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CoroutineScope ColorUtilsCompanion;

    public RemoteMediatorAccessImpl(CoroutineScope coroutineScope, RemoteMediator<Key, Value> remoteMediator) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(remoteMediator, "");
        this.ColorUtilsCompanion = coroutineScope;
        this.FlutterError = remoteMediator;
        this.IsEnabledMessage = new AccessorStateHolder<>();
        this.IsEnabledMessageCompanion = new SingleRunner(false);
    }

    @Override // androidx.paging.RemoteMediatorAccessor
    public final StateFlow<LoadStates> IsEnabledMessage() {
        return this.IsEnabledMessage.FlutterError;
    }

    @Override // androidx.paging.RemoteMediatorConnection
    public final void FlutterError(final LoadType p0, final PagingState<Key, Value> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (((Boolean) this.IsEnabledMessage.FlutterError(new Function1<AccessorState<Key, Value>, Boolean>() { // from class: androidx.paging.RemoteMediatorAccessImpl$requestLoad$newRequest$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(Object obj) {
                return Boolean.valueOf(ColorUtils((AccessorState) obj));
            }

            public final boolean ColorUtils(AccessorState<Key, Value> accessorState) {
                AccessorState.PendingRequest<Key, Value> next;
                Intrinsics.checkNotNullParameter(accessorState, "");
                LoadType loadType = p0;
                PagingState<Key, Value> pagingState = p1;
                Intrinsics.checkNotNullParameter(loadType, "");
                Intrinsics.checkNotNullParameter(pagingState, "");
                Iterator<AccessorState.PendingRequest<Key, Value>> it = accessorState.FlutterError.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.getIsEnabledMessage() == loadType) {
                        break;
                    }
                }
                AccessorState.PendingRequest<Key, Value> pendingRequest = next;
                if (pendingRequest == null) {
                    AccessorState.BlockState blockState = accessorState.IsEnabledMessageCompanion[loadType.ordinal()];
                    if (blockState == AccessorState.BlockState.REQUIRES_REFRESH && loadType != LoadType.REFRESH) {
                        accessorState.FlutterError.add(new AccessorState.PendingRequest<>(loadType, pagingState));
                        return false;
                    }
                    if (blockState != AccessorState.BlockState.UNBLOCKED && loadType != LoadType.REFRESH) {
                        return false;
                    }
                    if (loadType == LoadType.REFRESH) {
                        LoadType loadType2 = LoadType.REFRESH;
                        Intrinsics.checkNotNullParameter(loadType2, "");
                        accessorState.IsEnabledMessage[loadType2.ordinal()] = null;
                    }
                    if (accessorState.IsEnabledMessage[loadType.ordinal()] == null) {
                        return accessorState.FlutterError.add(new AccessorState.PendingRequest<>(loadType, pagingState));
                    }
                    return false;
                }
                Intrinsics.checkNotNullParameter(pagingState, "");
                pendingRequest.IsEnabledMessageCompanion = pagingState;
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        })).booleanValue()) {
            if (WhenMappings.$EnumSwitchMapping$0[p0.ordinal()] != 1) {
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtilsCompanion, null, null, new RemoteMediatorAccessImpl$launchBoundary$1(this, null), 3, null);
            } else {
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtilsCompanion, null, null, new RemoteMediatorAccessImpl$launchRefresh$1(this, null), 3, null);
            }
        }
    }

    @Override // androidx.paging.RemoteMediatorConnection
    public final void ColorUtils(PagingState<Key, Value> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        final ArrayList arrayList = new ArrayList();
        this.IsEnabledMessage.FlutterError(new Function1<AccessorState<Key, Value>, Unit>() { // from class: androidx.paging.RemoteMediatorAccessImpl$retryFailed$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Object obj) {
                IsEnabledMessage((AccessorState) obj);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(AccessorState<Key, Value> accessorState) {
                Intrinsics.checkNotNullParameter(accessorState, "");
                LoadStates loadStatesFlutterError = accessorState.FlutterError();
                boolean z = loadStatesFlutterError.getFlutterError() instanceof LoadState.Error;
                int length = accessorState.IsEnabledMessage.length;
                for (int i = 0; i < length; i++) {
                    accessorState.IsEnabledMessage[i] = null;
                }
                if (z) {
                    arrayList.add(LoadType.REFRESH);
                    LoadType loadType = LoadType.REFRESH;
                    AccessorState.BlockState blockState = AccessorState.BlockState.UNBLOCKED;
                    Intrinsics.checkNotNullParameter(loadType, "");
                    Intrinsics.checkNotNullParameter(blockState, "");
                    accessorState.IsEnabledMessageCompanion[loadType.ordinal()] = blockState;
                }
                if (loadStatesFlutterError.getIsEnabledMessageCompanion() instanceof LoadState.Error) {
                    if (!z) {
                        arrayList.add(LoadType.APPEND);
                    }
                    LoadType loadType2 = LoadType.APPEND;
                    Intrinsics.checkNotNullParameter(loadType2, "");
                    CollectionsKt.removeAll((List) accessorState.FlutterError, (Function1) new AccessorState$clearPendingRequest$1(loadType2));
                }
                if (loadStatesFlutterError.getColorUtils() instanceof LoadState.Error) {
                    if (!z) {
                        arrayList.add(LoadType.PREPEND);
                    }
                    LoadType loadType3 = LoadType.PREPEND;
                    Intrinsics.checkNotNullParameter(loadType3, "");
                    CollectionsKt.removeAll((List) accessorState.FlutterError, (Function1) new AccessorState$clearPendingRequest$1(loadType3));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FlutterError((LoadType) it.next(), p0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.paging.RemoteMediatorAccessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super androidx.paging.RemoteMediator.InitializeAction> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.paging.RemoteMediatorAccessImpl$initialize$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.paging.RemoteMediatorAccessImpl$initialize$1 r0 = (androidx.paging.RemoteMediatorAccessImpl$initialize$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.ColorUtils
            int r5 = r5 + r2
            r0.ColorUtils = r5
            goto L19
        L14:
            androidx.paging.RemoteMediatorAccessImpl$initialize$1 r0 = new androidx.paging.RemoteMediatorAccessImpl$initialize$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.IsEnabledMessageCompanion
            androidx.paging.RemoteMediatorAccessImpl r0 = (androidx.paging.RemoteMediatorAccessImpl) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L45
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.IsEnabledMessageCompanion = r4
            r0.ColorUtils = r3
            java.lang.Object r5 = androidx.paging.RemoteMediator.IsEnabledMessageCompanion()
            if (r5 != r1) goto L44
            return r1
        L44:
            r0 = r4
        L45:
            r1 = r5
            androidx.paging.RemoteMediator$InitializeAction r1 = (androidx.paging.RemoteMediator.InitializeAction) r1
            androidx.paging.RemoteMediator$InitializeAction r2 = androidx.paging.RemoteMediator.InitializeAction.LAUNCH_INITIAL_REFRESH
            if (r1 != r2) goto L55
            androidx.paging.AccessorStateHolder<Key, Value> r0 = r0.IsEnabledMessage
            androidx.paging.RemoteMediatorAccessImpl$initialize$2$1 r1 = new kotlin.jvm.functions.Function1<androidx.paging.AccessorState<Key, Value>, kotlin.Unit>() { // from class: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ kotlin.Unit invoke(java.lang.Object r1) {
                    /*
                        r0 = this;
                        androidx.paging.AccessorState r1 = (androidx.paging.AccessorState) r1
                        r0.IsEnabledMessage(r1)
                        kotlin.Unit r1 = kotlin.Unit.INSTANCE
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.invoke(java.lang.Object):java.lang.Object");
                }

                public final void IsEnabledMessage(androidx.paging.AccessorState<Key, Value> r5) {
                    /*
                        r4 = this;
                        java.lang.String r0 = ""
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        androidx.paging.LoadType r1 = androidx.paging.LoadType.APPEND
                        androidx.paging.AccessorState$BlockState r2 = androidx.paging.AccessorState.BlockState.REQUIRES_REFRESH
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        androidx.paging.AccessorState$BlockState[] r3 = r5.IsEnabledMessageCompanion
                        int r1 = r1.ordinal()
                        r3[r1] = r2
                        androidx.paging.LoadType r1 = androidx.paging.LoadType.PREPEND
                        androidx.paging.AccessorState$BlockState r2 = androidx.paging.AccessorState.BlockState.REQUIRES_REFRESH
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        androidx.paging.AccessorState$BlockState[] r5 = r5.IsEnabledMessageCompanion
                        int r0 = r1.ordinal()
                        r5[r0] = r2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.IsEnabledMessage(androidx.paging.AccessorState):void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.<init>():void");
                }

                static {
                    /*
                        androidx.paging.RemoteMediatorAccessImpl$initialize$2$1 r0 = new androidx.paging.RemoteMediatorAccessImpl$initialize$2$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:androidx.paging.RemoteMediatorAccessImpl$initialize$2$1) androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.FlutterError androidx.paging.RemoteMediatorAccessImpl$initialize$2$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.<clinit>():void");
                }
            }
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.FlutterError(r1)
        L55:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LoadType.REFRESH.ordinal()] = 1;
        }
    }
}
