package androidx.paging;

import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import java.util.IdentityHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0002H\u0010¢\u0006\u0004\b\u000e\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0090@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0015J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00168WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR,\u0010\u0011\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001e\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/WrapperDataSource;", "", "Key", "ValueFrom", "ValueTo", "Landroidx/paging/DataSource;", "p0", "Landroidx/arch/core/util/Function;", "", "p1", "<init>", "(Landroidx/paging/DataSource;Landroidx/arch/core/util/Function;)V", "Landroidx/paging/DataSource$InvalidatedCallback;", "", "IsEnabledMessage", "(Landroidx/paging/DataSource$InvalidatedCallback;)V", "(Ljava/lang/Object;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "()V", "Landroidx/paging/DataSource$Params;", "Landroidx/paging/DataSource$BaseResult;", "(Landroidx/paging/DataSource$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ColorUtils", "()Z", "ColorUtilsCompanion", "Ljava/util/IdentityHashMap;", "Ljava/util/IdentityHashMap;", "FlutterError", "Landroidx/arch/core/util/Function;", "Landroidx/paging/DataSource;"}, k = 1, mv = {1, 4, 2})
public class WrapperDataSource<Key, ValueFrom, ValueTo> extends DataSource<Key, ValueTo> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IdentityHashMap<ValueTo, Key> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function<List<ValueFrom>, List<ValueTo>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final DataSource<Key, ValueFrom> FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperDataSource(DataSource<Key, ValueFrom> dataSource, Function<List<ValueFrom>, List<ValueTo>> function) {
        super(dataSource.getToggleMessageCompanion());
        Intrinsics.checkNotNullParameter(dataSource, "");
        Intrinsics.checkNotNullParameter(function, "");
        this.FlutterError = dataSource;
        this.IsEnabledMessageCompanion = function;
        this.ColorUtils = WhenMappings.$EnumSwitchMapping$0[dataSource.getToggleMessageCompanion().ordinal()] != 1 ? null : new IdentityHashMap<>();
    }

    @Override // androidx.paging.DataSource
    public final void IsEnabledMessage(DataSource.InvalidatedCallback p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.IsEnabledMessage(p0);
    }

    @Override // androidx.paging.DataSource
    public final void IsEnabledMessageCompanion(DataSource.InvalidatedCallback p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.paging.DataSource
    public final void IsEnabledMessageCompanion() {
        this.FlutterError.IsEnabledMessageCompanion();
    }

    @Override // androidx.paging.DataSource
    public final boolean ColorUtils() {
        return this.FlutterError.ColorUtils();
    }

    @Override // androidx.paging.DataSource
    public final Key IsEnabledMessage(ValueTo p0) {
        Key key;
        Intrinsics.checkNotNullParameter(p0, "");
        IdentityHashMap<ValueTo, Key> identityHashMap = this.ColorUtils;
        if (identityHashMap != null) {
            synchronized (identityHashMap) {
                key = this.ColorUtils.get(p0);
                Intrinsics.checkNotNull(key);
            }
            return key;
        }
        throw new IllegalStateException("Cannot get key by item in non-item keyed DataSource");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ java.lang.Object ColorUtils(androidx.paging.WrapperDataSource r8, androidx.paging.DataSource.Params r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof androidx.paging.WrapperDataSource$load$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.paging.WrapperDataSource$load$1 r0 = (androidx.paging.WrapperDataSource$load$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.FlutterError
            int r10 = r10 + r2
            r0.FlutterError = r10
            goto L19
        L14:
            androidx.paging.WrapperDataSource$load$1 r0 = new androidx.paging.WrapperDataSource$load$1
            r0.<init>(r8, r10)
        L19:
            java.lang.Object r10 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r8 = r0.ColorUtils
            androidx.paging.WrapperDataSource r8 = (androidx.paging.WrapperDataSource) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L46
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.paging.DataSource<Key, ValueFrom> r10 = r8.FlutterError
            r0.ColorUtils = r8
            r0.FlutterError = r3
            java.lang.Object r10 = r10.IsEnabledMessageCompanion(r9, r0)
            if (r10 != r1) goto L46
            return r1
        L46:
            androidx.paging.DataSource$BaseResult r10 = (androidx.paging.DataSource.BaseResult) r10
            androidx.paging.DataSource$BaseResult$Companion r9 = androidx.paging.DataSource.BaseResult.INSTANCE
            androidx.arch.core.util.Function<java.util.List<ValueFrom>, java.util.List<ValueTo>> r9 = r8.IsEnabledMessageCompanion
            androidx.paging.DataSource$BaseResult r9 = androidx.paging.DataSource.BaseResult.Companion.FlutterError(r10, r9)
            java.util.List<Value> r10 = r10.IsEnabledMessageCompanion
            java.util.List<Value> r0 = r9.IsEnabledMessageCompanion
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.util.IdentityHashMap<ValueTo, Key> r1 = r8.ColorUtils
            if (r1 == 0) goto L98
            monitor-enter(r1)
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L95
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L95
            r3 = 0
        L6b:
            if (r3 >= r2) goto L91
            java.util.IdentityHashMap<ValueTo, Key> r4 = r8.ColorUtils     // Catch: java.lang.Throwable -> L95
            java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Throwable -> L95
            java.lang.Object r5 = r0.get(r3)     // Catch: java.lang.Throwable -> L95
            androidx.paging.DataSource<Key, ValueFrom> r6 = r8.FlutterError     // Catch: java.lang.Throwable -> L95
            if (r6 == 0) goto L89
            androidx.paging.ItemKeyedDataSource r6 = (androidx.paging.ItemKeyedDataSource) r6     // Catch: java.lang.Throwable -> L95
            java.lang.Object r7 = r10.get(r3)     // Catch: java.lang.Throwable -> L95
            java.lang.Object r6 = r6.IsEnabledMessageCompanion(r7)     // Catch: java.lang.Throwable -> L95
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L95
            int r3 = r3 + 1
            goto L6b
        L89:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L95
            java.lang.String r9 = "null cannot be cast to non-null type androidx.paging.ItemKeyedDataSource<Key, ValueFrom>"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L95
            throw r8     // Catch: java.lang.Throwable -> L95
        L91:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L95
            monitor-exit(r1)
            goto L98
        L95:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        L98:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.WrapperDataSource.ColorUtils(androidx.paging.WrapperDataSource, androidx.paging.DataSource$Params, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataSource.KeyType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[DataSource.KeyType.ITEM_KEYED.ordinal()] = 1;
        }
    }

    @Override // androidx.paging.DataSource
    public final Object IsEnabledMessageCompanion(DataSource.Params<Key> params, Continuation<? super DataSource.BaseResult<ValueTo>> continuation) {
        return ColorUtils(this, params, continuation);
    }
}
