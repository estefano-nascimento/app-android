package androidx.paging;

import androidx.paging.PagedList;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KFunction;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "AsyncPagedListDiffer is deprecated and has been replaced by AsyncPagingDataDiffer", replaceWith = @ReplaceWith(expression = "AsyncPagingDataDiffer<T>", imports = {"androidx.paging.AsyncPagingDataDiffer"}))
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002'(R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR0\u0010\u0013\u001a\u001e\u0012\t\u0012\u00070\u000e¢\u0006\u0002\b\u000f\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\u000f\u0012\u0004\u0012\u00020\u00110\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R2\u0010\u0019\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00150\u00148\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0016\u0010\n\u001a\u00020\u001a8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001c8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010\u0004\u001a\u00020\"8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010$\u001a\u00020%8\u0001@\u0000X\u0081,¢\u0006\u0006\n\u0004\b!\u0010&"}, d2 = {"Landroidx/paging/AsyncPagedListDiffer;", "", "T", "Landroidx/recyclerview/widget/AsyncDifferConfig;", "WakelockPlusApi", "Landroidx/recyclerview/widget/AsyncDifferConfig;", "FlutterError", "()Landroidx/recyclerview/widget/AsyncDifferConfig;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/paging/AsyncPagedListDiffer$PagedListListener;", "IsEnabledMessage", "Ljava/util/concurrent/CopyOnWriteArrayList;", "ColorUtilsCompanion", "Lkotlin/reflect/KFunction2;", "Landroidx/paging/LoadType;", "Lkotlin/ParameterName;", "Landroidx/paging/LoadState;", "", "Lkotlin/reflect/KFunction;", "IsEnabledMessageCompanion", "", "Lkotlin/Function2;", "ToggleMessageCompanion", "Ljava/util/List;", "()Ljava/util/List;", "ColorUtils", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "", "I", "Messages_gKt", "Landroidx/paging/PagedList;", "Landroidx/paging/PagedList;", "WakelockPlusApiCompanion", "Landroidx/paging/PagedList$Callback;", "Landroidx/paging/PagedList$Callback;", "ToggleMessage", "Landroidx/recyclerview/widget/ListUpdateCallback;", "Landroidx/recyclerview/widget/ListUpdateCallback;", "OnCurrentListChangedWrapper", "PagedListListener"}, k = 1, mv = {1, 4, 2})
public class AsyncPagedListDiffer<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Executor IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final KFunction<Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final CopyOnWriteArrayList<PagedListListener<T>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    PagedList<T> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final PagedList.Callback WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    PagedList<T> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final List<Function2<LoadType, LoadState, Unit>> ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final AsyncDifferConfig<T> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public ListUpdateCallback ToggleMessage;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0001J/\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/paging/AsyncPagedListDiffer$PagedListListener;", "", "T", "Landroidx/paging/PagedList;", "p0", "p1", "", "ColorUtilsCompanion", "(Landroidx/paging/PagedList;Landroidx/paging/PagedList;)V"}, k = 1, mv = {1, 4, 2})
    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData")
    public interface PagedListListener<T> {
        void ColorUtilsCompanion(PagedList<T> p0, PagedList<T> p1);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003J/\u0010\b\u001a\u00020\u00072\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR<\u0010\u000f\u001a$\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/paging/AsyncPagedListDiffer$OnCurrentListChangedWrapper;", "", "T", "Landroidx/paging/AsyncPagedListDiffer$PagedListListener;", "Landroidx/paging/PagedList;", "p0", "p1", "", "ColorUtilsCompanion", "(Landroidx/paging/PagedList;Landroidx/paging/PagedList;)V", "Lkotlin/Function2;", "ColorUtils", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessage", "()Lkotlin/jvm/functions/Function2;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
    static final class OnCurrentListChangedWrapper<T> implements PagedListListener<T> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Function2<PagedList<T>, PagedList<T>, Unit> IsEnabledMessageCompanion;

        @Override // androidx.paging.AsyncPagedListDiffer.PagedListListener
        public final void ColorUtilsCompanion(PagedList<T> p0, PagedList<T> p1) {
            this.IsEnabledMessageCompanion.invoke(p0, p1);
        }

        public final Function2<PagedList<T>, PagedList<T>, Unit> IsEnabledMessage() {
            return this.IsEnabledMessageCompanion;
        }
    }

    public final List<Function2<LoadType, LoadState, Unit>> IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }

    public final AsyncDifferConfig<T> FlutterError() {
        return this.FlutterError;
    }
}
