package androidx.paging;

import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "ItemKeyedDataSource is deprecated and has been replaced by PagingSource", replaceWith = @ReplaceWith(expression = "PagingSource<Key, Value>", imports = {"androidx.paging.PagingSource"}))
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0004\u0018\u0019\u001a\u001bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0001H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0001H\u0010¢\u0006\u0004\b\n\u0010\tJ'\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0080@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\rJ+\u0010\u0012\u001a\u00020\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0014\u001a\u00020\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000fH&¢\u0006\u0004\b\u0014\u0010\u0013J+\u0010\u0014\u001a\u00020\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016H&¢\u0006\u0004\b\u0014\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/ItemKeyedDataSource;", "", "Key", "Value", "Landroidx/paging/DataSource;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Ljava/lang/Object;", "IsEnabledMessage", "Landroidx/paging/DataSource$Params;", "Landroidx/paging/DataSource$BaseResult;", "(Landroidx/paging/DataSource$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/ItemKeyedDataSource$LoadParams;", "Landroidx/paging/ItemKeyedDataSource$LoadCallback;", "p1", "", "FlutterError", "(Landroidx/paging/ItemKeyedDataSource$LoadParams;Landroidx/paging/ItemKeyedDataSource$LoadCallback;)V", "ColorUtils", "Landroidx/paging/ItemKeyedDataSource$LoadInitialParams;", "Landroidx/paging/ItemKeyedDataSource$LoadInitialCallback;", "(Landroidx/paging/ItemKeyedDataSource$LoadInitialParams;Landroidx/paging/ItemKeyedDataSource$LoadInitialCallback;)V", "LoadCallback", "LoadInitialCallback", "LoadInitialParams", "LoadParams"}, k = 1, mv = {1, 4, 2})
public abstract class ItemKeyedDataSource<Key, Value> extends DataSource<Key, Value> {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/paging/ItemKeyedDataSource$LoadCallback;", "Value", "", "<init>", "()V"}, k = 1, mv = {1, 4, 2})
    public static abstract class LoadCallback<Value> {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/paging/ItemKeyedDataSource$LoadInitialCallback;", "Value", "Landroidx/paging/ItemKeyedDataSource$LoadCallback;", "<init>", "()V"}, k = 1, mv = {1, 4, 2})
    public static abstract class LoadInitialCallback<Value> extends LoadCallback<Value> {
    }

    public abstract void ColorUtils(LoadInitialParams<Key> p0, LoadInitialCallback<Value> p1);

    public abstract void ColorUtils(LoadParams<Key> p0, LoadCallback<Value> p1);

    public abstract void FlutterError(LoadParams<Key> p0, LoadCallback<Value> p1);

    public abstract Key IsEnabledMessageCompanion(Value p0);

    @Override // androidx.paging.DataSource
    public final /* synthetic */ DataSource ColorUtilsCompanion(Function function) {
        Intrinsics.checkNotNullParameter(function, "");
        return new WrapperItemKeyedDataSource(this, function);
    }

    public ItemKeyedDataSource() {
        super(DataSource.KeyType.ITEM_KEYED);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0016\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00018\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/paging/ItemKeyedDataSource$LoadInitialParams;", "", "Key", "p0", "", "p1", "", "p2", "<init>", "(Ljava/lang/Object;IZ)V", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "FlutterError", "I"}, k = 1, mv = {1, 4, 2})
    public static class LoadInitialParams<Key> {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public final Key IsEnabledMessageCompanion;
        public final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public final boolean ColorUtilsCompanion;

        public LoadInitialParams(Key key, int i, boolean z) {
            this.IsEnabledMessageCompanion = key;
            this.FlutterError = i;
            this.ColorUtilsCompanion = z;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00028\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/paging/ItemKeyedDataSource$LoadParams;", "", "Key", "p0", "", "p1", "<init>", "(Ljava/lang/Object;I)V", "FlutterError", "Ljava/lang/Object;", "ColorUtils", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
    public static class LoadParams<Key> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public final int IsEnabledMessageCompanion;
        public final Key FlutterError;

        public LoadParams(Key key, int i) {
            Intrinsics.checkNotNullParameter(key, "");
            this.FlutterError = key;
            this.IsEnabledMessageCompanion = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.paging.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(androidx.paging.DataSource.Params<Key> r7, kotlin.coroutines.Continuation<? super androidx.paging.DataSource.BaseResult<Value>> r8) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.ItemKeyedDataSource.IsEnabledMessageCompanion(androidx.paging.DataSource$Params, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.paging.DataSource
    public final Key IsEnabledMessage(Value p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessageCompanion(p0);
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.APPEND.ordinal()] = 3;
        }
    }
}
