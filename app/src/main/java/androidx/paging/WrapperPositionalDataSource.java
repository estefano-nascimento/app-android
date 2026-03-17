package androidx.paging;

import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import androidx.paging.PositionalDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0004B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u001e\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0016¢\u0006\u0004\b\u000f\u0010\u0013J%\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\u00188WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR,\u0010\u001c\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d"}, d2 = {"Landroidx/paging/WrapperPositionalDataSource;", "", "A", "B", "Landroidx/paging/PositionalDataSource;", "p0", "Landroidx/arch/core/util/Function;", "", "p1", "<init>", "(Landroidx/paging/PositionalDataSource;Landroidx/arch/core/util/Function;)V", "Landroidx/paging/DataSource$InvalidatedCallback;", "", "IsEnabledMessage", "(Landroidx/paging/DataSource$InvalidatedCallback;)V", "IsEnabledMessageCompanion", "()V", "Landroidx/paging/PositionalDataSource$LoadInitialParams;", "Landroidx/paging/PositionalDataSource$LoadInitialCallback;", "(Landroidx/paging/PositionalDataSource$LoadInitialParams;Landroidx/paging/PositionalDataSource$LoadInitialCallback;)V", "Landroidx/paging/PositionalDataSource$LoadRangeParams;", "Landroidx/paging/PositionalDataSource$LoadRangeCallback;", "FlutterError", "(Landroidx/paging/PositionalDataSource$LoadRangeParams;Landroidx/paging/PositionalDataSource$LoadRangeCallback;)V", "", "ColorUtils", "()Z", "Landroidx/arch/core/util/Function;", "ColorUtilsCompanion", "Landroidx/paging/PositionalDataSource;"}, k = 1, mv = {1, 4, 2})
public final class WrapperPositionalDataSource<A, B> extends PositionalDataSource<B> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function<List<A>, List<B>> ColorUtilsCompanion;
    private final PositionalDataSource<A> IsEnabledMessageCompanion;

    public WrapperPositionalDataSource(PositionalDataSource<A> positionalDataSource, Function<List<A>, List<B>> function) {
        Intrinsics.checkNotNullParameter(positionalDataSource, "");
        Intrinsics.checkNotNullParameter(function, "");
        this.IsEnabledMessageCompanion = positionalDataSource;
        this.ColorUtilsCompanion = function;
    }

    @Override // androidx.paging.DataSource
    public final boolean ColorUtils() {
        return this.IsEnabledMessageCompanion.ColorUtils();
    }

    @Override // androidx.paging.DataSource
    public final void IsEnabledMessage(DataSource.InvalidatedCallback p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
    }

    @Override // androidx.paging.DataSource
    public final void IsEnabledMessageCompanion(DataSource.InvalidatedCallback p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.paging.DataSource
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.paging.PositionalDataSource
    public final void IsEnabledMessageCompanion(PositionalDataSource.LoadInitialParams p0, final PositionalDataSource.LoadInitialCallback<B> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0, new PositionalDataSource.LoadInitialCallback<A>() { // from class: androidx.paging.WrapperPositionalDataSource$loadInitial$1
        });
    }

    @Override // androidx.paging.PositionalDataSource
    public final void FlutterError(PositionalDataSource.LoadRangeParams p0, final PositionalDataSource.LoadRangeCallback<B> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessageCompanion.FlutterError(p0, new PositionalDataSource.LoadRangeCallback<A>() { // from class: androidx.paging.WrapperPositionalDataSource$loadRange$1
        });
    }
}
