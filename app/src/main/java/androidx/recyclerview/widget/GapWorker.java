package androidx.recyclerview.widget;

import androidx.core.os.TraceCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class GapWorker implements Runnable {
    long ColorUtils;
    long IsEnabledMessage;
    static final ThreadLocal<GapWorker> IsEnabledMessageCompanion = new ThreadLocal<>();
    static Comparator<Task> FlutterError = new Comparator<Task>() { // from class: androidx.recyclerview.widget.GapWorker.1
        AnonymousClass1() {
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Task task, Task task2) {
            Task task3 = task;
            Task task4 = task2;
            if ((task3.IsEnabledMessageCompanion == null) != (task4.IsEnabledMessageCompanion == null)) {
                return task3.IsEnabledMessageCompanion == null ? 1 : -1;
            }
            if (task3.FlutterError != task4.FlutterError) {
                return task3.FlutterError ? -1 : 1;
            }
            int i = task4.IsEnabledMessage - task3.IsEnabledMessage;
            if (i != 0) {
                return i;
            }
            int i2 = task3.ColorUtilsCompanion - task4.ColorUtilsCompanion;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };
    ArrayList<RecyclerView> ColorUtilsCompanion = new ArrayList<>();
    private ArrayList<Task> ToggleMessage = new ArrayList<>();

    GapWorker() {
    }

    static class Task {
        public int ColorUtils;
        public int ColorUtilsCompanion;
        public boolean FlutterError;
        public int IsEnabledMessage;
        public RecyclerView IsEnabledMessageCompanion;

        Task() {
        }
    }

    static class LayoutPrefetchRegistryImpl implements RecyclerView.LayoutManager.LayoutPrefetchRegistry {
        int ColorUtils;
        int ColorUtilsCompanion;
        int[] FlutterError;
        int IsEnabledMessage;

        LayoutPrefetchRegistryImpl() {
        }

        final void IsEnabledMessageCompanion(RecyclerView recyclerView, boolean z) {
            this.ColorUtilsCompanion = 0;
            int[] iArr = this.FlutterError;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || layoutManager == null || !layoutManager.isItemPrefetchEnabled()) {
                return;
            }
            if (!z) {
                if (!recyclerView.hasPendingAdapterUpdates()) {
                    layoutManager.collectAdjacentPrefetchPositions(this.IsEnabledMessage, this.ColorUtils, recyclerView.mState, this);
                }
            } else if (recyclerView.mAdapterHelper.WakelockPlusApiCompanion.size() <= 0) {
                layoutManager.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
            }
            if (this.ColorUtilsCompanion > layoutManager.mPrefetchMaxCountObserved) {
                layoutManager.mPrefetchMaxCountObserved = this.ColorUtilsCompanion;
                layoutManager.mPrefetchMaxObservedInInitialPrefetch = z;
                recyclerView.mRecycler.IsEnabledMessageCompanion();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.LayoutPrefetchRegistry
        public final void ColorUtils(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.ColorUtilsCompanion;
            int i4 = i3 * 2;
            int[] iArr = this.FlutterError;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.FlutterError = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[i3 * 4];
                this.FlutterError = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.FlutterError;
            iArr4[i4] = i;
            iArr4[i4 + 1] = i2;
            this.ColorUtilsCompanion++;
        }

        final boolean FlutterError(int i) {
            if (this.FlutterError != null) {
                int i2 = this.ColorUtilsCompanion;
                for (int i3 = 0; i3 < i2 * 2; i3 += 2) {
                    if (this.FlutterError[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    final void IsEnabledMessageCompanion(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.IsEnabledMessage == 0) {
            this.IsEnabledMessage = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView.mPrefetchRegistry;
        layoutPrefetchRegistryImpl.IsEnabledMessage = i;
        layoutPrefetchRegistryImpl.ColorUtils = i2;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GapWorker$1 */
    class AnonymousClass1 implements Comparator<Task> {
        AnonymousClass1() {
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Task task, Task task2) {
            Task task3 = task;
            Task task4 = task2;
            if ((task3.IsEnabledMessageCompanion == null) != (task4.IsEnabledMessageCompanion == null)) {
                return task3.IsEnabledMessageCompanion == null ? 1 : -1;
            }
            if (task3.FlutterError != task4.FlutterError) {
                return task3.FlutterError ? -1 : 1;
            }
            int i = task4.IsEnabledMessage - task3.IsEnabledMessage;
            if (i != 0) {
                return i;
            }
            int i2 = task3.ColorUtilsCompanion - task4.ColorUtilsCompanion;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        RecyclerView recyclerView;
        Task task;
        long j = 0;
        try {
            TraceCompat.IsEnabledMessage("RV Prefetch");
        } catch (Throwable th) {
            th = th;
            j = 0;
        }
        if (!this.ColorUtilsCompanion.isEmpty()) {
            int size = this.ColorUtilsCompanion.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                try {
                    RecyclerView recyclerView2 = this.ColorUtilsCompanion.get(i);
                    if (recyclerView2.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView2.getDrawingTime(), jMax);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (jMax != 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(jMax) + this.ColorUtils;
                int size2 = this.ColorUtilsCompanion.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    RecyclerView recyclerView3 = this.ColorUtilsCompanion.get(i3);
                    if (recyclerView3.getWindowVisibility() == 0) {
                        recyclerView3.mPrefetchRegistry.IsEnabledMessageCompanion(recyclerView3, false);
                        i2 += recyclerView3.mPrefetchRegistry.ColorUtilsCompanion;
                    }
                }
                this.ToggleMessage.ensureCapacity(i2);
                int i4 = 0;
                int i5 = 0;
                while (i4 < size2) {
                    RecyclerView recyclerView4 = this.ColorUtilsCompanion.get(i4);
                    if (recyclerView4.getWindowVisibility() == 0) {
                        LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView4.mPrefetchRegistry;
                        int iAbs = Math.abs(layoutPrefetchRegistryImpl.IsEnabledMessage) + Math.abs(layoutPrefetchRegistryImpl.ColorUtils);
                        int i6 = 0;
                        while (i6 < layoutPrefetchRegistryImpl.ColorUtilsCompanion * 2) {
                            if (i5 >= this.ToggleMessage.size()) {
                                task = new Task();
                                this.ToggleMessage.add(task);
                            } else {
                                task = this.ToggleMessage.get(i5);
                            }
                            int i7 = layoutPrefetchRegistryImpl.FlutterError[i6 + 1];
                            task.FlutterError = i7 <= iAbs;
                            task.IsEnabledMessage = iAbs;
                            task.ColorUtilsCompanion = i7;
                            task.IsEnabledMessageCompanion = recyclerView4;
                            task.ColorUtils = layoutPrefetchRegistryImpl.FlutterError[i6];
                            i5++;
                            i6 += 2;
                            j = 0;
                        }
                    }
                    i4++;
                    j = 0;
                }
                Collections.sort(this.ToggleMessage, FlutterError);
                for (int i8 = 0; i8 < this.ToggleMessage.size(); i8++) {
                    Task task2 = this.ToggleMessage.get(i8);
                    if (task2.IsEnabledMessageCompanion == null) {
                        break;
                    }
                    RecyclerView.ViewHolder viewHolderFlutterError = FlutterError(task2.IsEnabledMessageCompanion, task2.ColorUtils, task2.FlutterError ? Long.MAX_VALUE : nanos);
                    if (viewHolderFlutterError != null && viewHolderFlutterError.mNestedRecyclerView != null && viewHolderFlutterError.isBound() && !viewHolderFlutterError.isInvalid() && (recyclerView = viewHolderFlutterError.mNestedRecyclerView.get()) != null) {
                        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.ColorUtilsCompanion.IsEnabledMessageCompanion() != 0) {
                            recyclerView.removeAndRecycleViews();
                        }
                        LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl2 = recyclerView.mPrefetchRegistry;
                        layoutPrefetchRegistryImpl2.IsEnabledMessageCompanion(recyclerView, true);
                        if (layoutPrefetchRegistryImpl2.ColorUtilsCompanion != 0) {
                            try {
                                TraceCompat.IsEnabledMessage("RV Nested Prefetch");
                                RecyclerView.State state = recyclerView.mState;
                                RecyclerView.Adapter adapter = recyclerView.mAdapter;
                                state.ToggleMessage = 1;
                                state.WakelockPlusApiCompanion = adapter.getItemCount();
                                state.ColorUtils = false;
                                state.CoroutineDebuggingKt = false;
                                state.WakelockPlusApi = false;
                                for (int i9 = 0; i9 < layoutPrefetchRegistryImpl2.ColorUtilsCompanion * 2; i9 += 2) {
                                    FlutterError(recyclerView, layoutPrefetchRegistryImpl2.FlutterError[i9], nanos);
                                }
                                TraceCompat.FlutterError();
                            } finally {
                                TraceCompat.FlutterError();
                            }
                        }
                    }
                    task2.FlutterError = false;
                    task2.IsEnabledMessage = 0;
                    task2.ColorUtilsCompanion = 0;
                    task2.IsEnabledMessageCompanion = null;
                    task2.ColorUtils = 0;
                    this.IsEnabledMessage = j;
                    throw th;
                }
                this.IsEnabledMessage = 0L;
            }
        }
        this.IsEnabledMessage = 0L;
    }

    private static RecyclerView.ViewHolder FlutterError(RecyclerView recyclerView, int i, long j) {
        int iIsEnabledMessageCompanion = recyclerView.mChildHelper.ColorUtilsCompanion.IsEnabledMessageCompanion();
        for (int i2 = 0; i2 < iIsEnabledMessageCompanion; i2++) {
            RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.ColorUtilsCompanion.IsEnabledMessageCompanion(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        RecyclerView.Recycler recycler = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.ViewHolder viewHolderIsEnabledMessageCompanion = recycler.IsEnabledMessageCompanion(i, false, j);
            if (viewHolderIsEnabledMessageCompanion != null) {
                if (viewHolderIsEnabledMessageCompanion.isBound() && !viewHolderIsEnabledMessageCompanion.isInvalid()) {
                    recycler.IsEnabledMessage(viewHolderIsEnabledMessageCompanion.itemView);
                } else {
                    recycler.FlutterError(viewHolderIsEnabledMessageCompanion, false);
                }
            }
            return viewHolderIsEnabledMessageCompanion;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }
}
