package androidx.paging;

import androidx.paging.LoadState;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f\u0018\u00010\u000e¢\u0006\u0004\b\f\u0010\u0010R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R&\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/paging/AccessorState;", "", "Key", "Value", "<init>", "()V", "Landroidx/paging/LoadStates;", "FlutterError", "()Landroidx/paging/LoadStates;", "Landroidx/paging/LoadType;", "p0", "Landroidx/paging/LoadState;", "IsEnabledMessageCompanion", "(Landroidx/paging/LoadType;)Landroidx/paging/LoadState;", "Lkotlin/Pair;", "Landroidx/paging/PagingState;", "()Lkotlin/Pair;", "", "Landroidx/paging/AccessorState$BlockState;", "IsEnabledMessage", "[Landroidx/paging/AccessorState$BlockState;", "Landroidx/paging/LoadState$Error;", "ColorUtils", "[Landroidx/paging/LoadState$Error;", "Lkotlin/collections/ArrayDeque;", "Landroidx/paging/AccessorState$PendingRequest;", "ColorUtilsCompanion", "Lkotlin/collections/ArrayDeque;", "BlockState", "PendingRequest"}, k = 1, mv = {1, 4, 2})
final class AccessorState<Key, Value> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final LoadState.Error[] IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final ArrayDeque<PendingRequest<Key, Value>> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final BlockState[] IsEnabledMessageCompanion;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Landroidx/paging/AccessorState$BlockState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {1, 4, 2})
    public enum BlockState {
        UNBLOCKED,
        COMPLETED,
        REQUIRES_REFRESH
    }

    public AccessorState() {
        int length = LoadType.values().length;
        BlockState[] blockStateArr = new BlockState[length];
        for (int i = 0; i < length; i++) {
            blockStateArr[i] = BlockState.UNBLOCKED;
        }
        this.IsEnabledMessageCompanion = blockStateArr;
        int length2 = LoadType.values().length;
        LoadState.Error[] errorArr = new LoadState.Error[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            errorArr[i2] = null;
        }
        this.IsEnabledMessage = errorArr;
        this.FlutterError = new ArrayDeque<>();
    }

    public final LoadStates FlutterError() {
        return new LoadStates(IsEnabledMessageCompanion(LoadType.REFRESH), IsEnabledMessageCompanion(LoadType.PREPEND), IsEnabledMessageCompanion(LoadType.APPEND));
    }

    private final LoadState IsEnabledMessageCompanion(LoadType p0) {
        BlockState blockState = this.IsEnabledMessageCompanion[p0.ordinal()];
        ArrayDeque<PendingRequest<Key, Value>> arrayDeque = this.FlutterError;
        if (!(arrayDeque instanceof Collection) || !arrayDeque.isEmpty()) {
            Iterator<PendingRequest<Key, Value>> it = arrayDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().getIsEnabledMessage() == p0) {
                    if (blockState != BlockState.REQUIRES_REFRESH) {
                        return LoadState.Loading.INSTANCE;
                    }
                }
            }
        }
        LoadState.Error error = this.IsEnabledMessage[p0.ordinal()];
        if (error != null) {
            return error;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[blockState.ordinal()];
        if (i == 1) {
            LoadState.NotLoading.Companion companion = LoadState.NotLoading.INSTANCE;
            return LoadState.NotLoading.Companion.IsEnabledMessageCompanion();
        }
        if (i == 2) {
            LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.INSTANCE;
            return LoadState.NotLoading.Companion.IsEnabledMessage();
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        LoadState.NotLoading.Companion companion3 = LoadState.NotLoading.INSTANCE;
        return LoadState.NotLoading.Companion.IsEnabledMessage();
    }

    public final Pair<LoadType, PagingState<Key, Value>> IsEnabledMessageCompanion() {
        PendingRequest<Key, Value> next;
        Iterator<PendingRequest<Key, Value>> it = this.FlutterError.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PendingRequest<Key, Value> pendingRequest = next;
            if (pendingRequest.getIsEnabledMessage() != LoadType.REFRESH && this.IsEnabledMessageCompanion[pendingRequest.getIsEnabledMessage().ordinal()] == BlockState.UNBLOCKED) {
                break;
            }
        }
        PendingRequest<Key, Value> pendingRequest2 = next;
        if (pendingRequest2 != null) {
            return TuplesKt.to(pendingRequest2.getIsEnabledMessage(), pendingRequest2.IsEnabledMessageCompanion);
        }
        return null;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\f\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00068\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\f\u0010\u000e"}, d2 = {"Landroidx/paging/AccessorState$PendingRequest;", "", "Key", "Value", "Landroidx/paging/LoadType;", "p0", "Landroidx/paging/PagingState;", "p1", "<init>", "(Landroidx/paging/LoadType;Landroidx/paging/PagingState;)V", "ColorUtilsCompanion", "Landroidx/paging/LoadType;", "IsEnabledMessage", "()Landroidx/paging/LoadType;", "Landroidx/paging/PagingState;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
    public static final class PendingRequest<Key, Value> {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final LoadType IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        PagingState<Key, Value> IsEnabledMessageCompanion;

        public PendingRequest(LoadType loadType, PagingState<Key, Value> pagingState) {
            Intrinsics.checkNotNullParameter(loadType, "");
            Intrinsics.checkNotNullParameter(pagingState, "");
            this.IsEnabledMessage = loadType;
            this.IsEnabledMessageCompanion = pagingState;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final LoadType getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BlockState.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[BlockState.COMPLETED.ordinal()] = 1;
            iArr[BlockState.REQUIRES_REFRESH.ordinal()] = 2;
            iArr[BlockState.UNBLOCKED.ordinal()] = 3;
        }
    }
}
