package androidx.paging;

import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "PositionalDataSource is deprecated and has been replaced by PagingSource", replaceWith = @ReplaceWith(expression = "PagingSource<Int, T>", imports = {"androidx.paging.PagingSource"}))
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u0015*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003:\u0005\u0015\u0016\u0017\u0018\u0019B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0080@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\n\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH&¢\u0006\u0004\b\n\u0010\u0010J%\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/PositionalDataSource;", "", "T", "Landroidx/paging/DataSource;", "", "<init>", "()V", "Landroidx/paging/DataSource$Params;", "p0", "Landroidx/paging/DataSource$BaseResult;", "IsEnabledMessageCompanion", "(Landroidx/paging/DataSource$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/PositionalDataSource$LoadInitialParams;", "Landroidx/paging/PositionalDataSource$LoadInitialCallback;", "p1", "", "(Landroidx/paging/PositionalDataSource$LoadInitialParams;Landroidx/paging/PositionalDataSource$LoadInitialCallback;)V", "Landroidx/paging/PositionalDataSource$LoadRangeParams;", "Landroidx/paging/PositionalDataSource$LoadRangeCallback;", "FlutterError", "(Landroidx/paging/PositionalDataSource$LoadRangeParams;Landroidx/paging/PositionalDataSource$LoadRangeCallback;)V", "Companion_", "LoadInitialCallback", "LoadInitialParams", "LoadRangeCallback", "LoadRangeParams"}, k = 1, mv = {1, 4, 2})
public abstract class PositionalDataSource<T> extends DataSource<Integer, T> {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/paging/PositionalDataSource$LoadInitialCallback;", "T", "", "<init>", "()V"}, k = 1, mv = {1, 4, 2})
    public static abstract class LoadInitialCallback<T> {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/paging/PositionalDataSource$LoadRangeCallback;", "T", "", "<init>", "()V"}, k = 1, mv = {1, 4, 2})
    public static abstract class LoadRangeCallback<T> {
    }

    public abstract void FlutterError(LoadRangeParams p0, LoadRangeCallback<T> p1);

    public abstract void IsEnabledMessageCompanion(LoadInitialParams p0, LoadInitialCallback<T> p1);

    public PositionalDataSource() {
        super(DataSource.KeyType.POSITIONAL);
    }

    @Override // androidx.paging.DataSource
    public final /* synthetic */ DataSource ColorUtilsCompanion(Function function) {
        Intrinsics.checkNotNullParameter(function, "");
        return new WrapperPositionalDataSource(this, function);
    }

    @Override // androidx.paging.DataSource
    public final /* synthetic */ Integer IsEnabledMessage(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "");
        throw new IllegalStateException("Cannot get key by item in positionalDataSource");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u000b"}, d2 = {"Landroidx/paging/PositionalDataSource$LoadInitialParams;", "", "", "p0", "p1", "p2", "", "p3", "<init>", "(IIIZ)V", "FlutterError", "I", "ColorUtils", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
    public static class LoadInitialParams {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public final int ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public final boolean ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public final int FlutterError;

        public LoadInitialParams(int i, int i2, int i3, boolean z) {
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = i2;
            this.ColorUtils = i3;
            this.ColorUtilsCompanion = z;
            if (i < 0) {
                StringBuilder sb = new StringBuilder("invalid start position: ");
                sb.append(i);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (i2 < 0) {
                StringBuilder sb2 = new StringBuilder("invalid load size: ");
                sb2.append(i2);
                throw new IllegalStateException(sb2.toString().toString());
            }
            if (i3 >= 0) {
                return;
            }
            StringBuilder sb3 = new StringBuilder("invalid page size: ");
            sb3.append(i3);
            throw new IllegalStateException(sb3.toString().toString());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\b"}, d2 = {"Landroidx/paging/PositionalDataSource$LoadRangeParams;", "", "", "p0", "p1", "<init>", "(II)V", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
    public static class LoadRangeParams {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public final int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public final int ColorUtilsCompanion;

        public LoadRangeParams(int i, int i2) {
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = i2;
        }
    }

    @Override // androidx.paging.DataSource
    public final Object IsEnabledMessageCompanion(DataSource.Params<Integer> params, Continuation<? super DataSource.BaseResult<T>> continuation) {
        if (params.getColorUtilsCompanion() == LoadType.REFRESH) {
            int colorUtils = params.getColorUtils();
            int iMax = 0;
            if (params.ColorUtilsCompanion() != null) {
                int iIntValue = params.ColorUtilsCompanion().intValue();
                if (params.getIsEnabledMessageCompanion()) {
                    colorUtils = Math.max(colorUtils / params.getIsEnabledMessage(), 2) * params.getIsEnabledMessage();
                    iMax = Math.max(0, ((iIntValue - (colorUtils / 2)) / params.getIsEnabledMessage()) * params.getIsEnabledMessage());
                } else {
                    iMax = Math.max(0, iIntValue - (colorUtils / 2));
                }
            }
            final LoadInitialParams loadInitialParams = new LoadInitialParams(iMax, colorUtils, params.getIsEnabledMessage(), params.getIsEnabledMessageCompanion());
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.WakelockPlusApi();
            final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
            IsEnabledMessageCompanion(loadInitialParams, new LoadInitialCallback<T>() { // from class: androidx.paging.PositionalDataSource$loadInitial$$inlined$suspendCancellableCoroutine$lambda$1
            });
            Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
            if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objToggleMessageCompanion;
        }
        Integer numColorUtilsCompanion = params.ColorUtilsCompanion();
        Intrinsics.checkNotNull(numColorUtilsCompanion);
        int iIntValue2 = numColorUtilsCompanion.intValue();
        int isEnabledMessage = params.getIsEnabledMessage();
        if (params.getColorUtilsCompanion() == LoadType.PREPEND) {
            isEnabledMessage = Math.min(isEnabledMessage, iIntValue2);
            iIntValue2 -= isEnabledMessage;
        }
        final LoadRangeParams loadRangeParams = new LoadRangeParams(iIntValue2, isEnabledMessage);
        CancellableContinuationImpl cancellableContinuationImpl3 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl3.WakelockPlusApi();
        final CancellableContinuationImpl cancellableContinuationImpl4 = cancellableContinuationImpl3;
        FlutterError(loadRangeParams, new LoadRangeCallback<T>() { // from class: androidx.paging.PositionalDataSource$loadRange$$inlined$suspendCancellableCoroutine$lambda$1
        });
        Object objToggleMessageCompanion2 = cancellableContinuationImpl3.ToggleMessageCompanion();
        if (objToggleMessageCompanion2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion2;
    }
}
