package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncListDiffer<T> {
    private static final Executor ToggleMessageCompanion = new MainThreadExecutor();
    int ColorUtils;
    Executor ColorUtilsCompanion;
    List<T> FlutterError;
    final AsyncDifferConfig<T> IsEnabledMessage;
    final List<ListListener<T>> IsEnabledMessageCompanion;
    public List<T> Messages_gKt;
    final ListUpdateCallback WakelockPlusApi;

    public interface ListListener<T> {
    }

    static class MainThreadExecutor implements Executor {
        final Handler ColorUtils = new Handler(Looper.getMainLooper());

        MainThreadExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.ColorUtils.post(runnable);
        }
    }

    public AsyncListDiffer(RecyclerView.Adapter adapter, DiffUtil.ItemCallback<T> itemCallback) {
        this(new AdapterListUpdateCallback(adapter), new AsyncDifferConfig.Builder(itemCallback).IsEnabledMessageCompanion());
    }

    public AsyncListDiffer(ListUpdateCallback listUpdateCallback, AsyncDifferConfig<T> asyncDifferConfig) {
        this.IsEnabledMessageCompanion = new CopyOnWriteArrayList();
        this.Messages_gKt = Collections.emptyList();
        this.WakelockPlusApi = listUpdateCallback;
        this.IsEnabledMessage = asyncDifferConfig;
        this.ColorUtilsCompanion = asyncDifferConfig.IsEnabledMessage != null ? asyncDifferConfig.IsEnabledMessage : ToggleMessageCompanion;
    }

    public final void IsEnabledMessage(List<T> list) {
        int i = this.ColorUtils + 1;
        this.ColorUtils = i;
        List<T> list2 = this.FlutterError;
        if (list != list2) {
            if (list == null) {
                int size = list2.size();
                this.FlutterError = null;
                this.Messages_gKt = Collections.emptyList();
                this.WakelockPlusApi.ColorUtilsCompanion(0, size);
                IsEnabledMessageCompanion(null);
                return;
            }
            if (list2 == null) {
                this.FlutterError = list;
                this.Messages_gKt = Collections.unmodifiableList(list);
                this.WakelockPlusApi.FlutterError(0, list.size());
                IsEnabledMessageCompanion(null);
                return;
            }
            this.IsEnabledMessage.FlutterError.execute(new Runnable(list2, list, i, null) { // from class: androidx.recyclerview.widget.AsyncListDiffer.1
                final /* synthetic */ List ColorUtils;
                final /* synthetic */ List ColorUtilsCompanion;
                final /* synthetic */ Runnable IsEnabledMessage = null;
                final /* synthetic */ int IsEnabledMessageCompanion;

                AnonymousClass1(List list22, List list3, int i2, Runnable runnable) {
                    this.ColorUtils = list22;
                    this.ColorUtilsCompanion = list3;
                    this.IsEnabledMessageCompanion = i2;
                }

                /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListDiffer$1$1 */
                class C00881 extends DiffUtil.Callback {
                    C00881() {
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public int getOldListSize() {
                        return AnonymousClass1.this.ColorUtils.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public int getNewListSize() {
                        return AnonymousClass1.this.ColorUtilsCompanion.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public boolean areItemsTheSame(int i, int i2) {
                        Object obj = AnonymousClass1.this.ColorUtils.get(i);
                        Object obj2 = AnonymousClass1.this.ColorUtilsCompanion.get(i2);
                        if (obj == null || obj2 == null) {
                            return obj == null && obj2 == null;
                        }
                        return AsyncListDiffer.this.IsEnabledMessage.ColorUtilsCompanion.areItemsTheSame((T) obj, (T) obj2);
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public boolean areContentsTheSame(int i, int i2) {
                        Object obj = AnonymousClass1.this.ColorUtils.get(i);
                        Object obj2 = AnonymousClass1.this.ColorUtilsCompanion.get(i2);
                        if (obj != null && obj2 != null) {
                            return AsyncListDiffer.this.IsEnabledMessage.ColorUtilsCompanion.areContentsTheSame((T) obj, (T) obj2);
                        }
                        if (obj == null && obj2 == null) {
                            return true;
                        }
                        throw new AssertionError();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public Object getChangePayload(int i, int i2) {
                        Object obj = AnonymousClass1.this.ColorUtils.get(i);
                        Object obj2 = AnonymousClass1.this.ColorUtilsCompanion.get(i2);
                        if (obj != null && obj2 != null) {
                            return AsyncListDiffer.this.IsEnabledMessage.ColorUtilsCompanion.getChangePayload((T) obj, (T) obj2);
                        }
                        throw new AssertionError();
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    AsyncListDiffer.this.ColorUtilsCompanion.execute(new Runnable() { // from class: androidx.recyclerview.widget.AsyncListDiffer.1.2
                        final /* synthetic */ DiffUtil.DiffResult ColorUtilsCompanion;

                        AnonymousClass2(DiffUtil.DiffResult diffResult) {
                            diffResult = diffResult;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (AsyncListDiffer.this.ColorUtils == AnonymousClass1.this.IsEnabledMessageCompanion) {
                                AsyncListDiffer asyncListDiffer = AsyncListDiffer.this;
                                List<T> list3 = AnonymousClass1.this.ColorUtilsCompanion;
                                DiffUtil.DiffResult diffResult = diffResult;
                                Runnable runnable = AnonymousClass1.this.IsEnabledMessage;
                                List<T> list4 = asyncListDiffer.Messages_gKt;
                                asyncListDiffer.FlutterError = list3;
                                asyncListDiffer.Messages_gKt = Collections.unmodifiableList(list3);
                                diffResult.IsEnabledMessage(asyncListDiffer.WakelockPlusApi);
                                asyncListDiffer.IsEnabledMessageCompanion(runnable);
                            }
                        }
                    });
                }

                /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListDiffer$1$2 */
                class AnonymousClass2 implements Runnable {
                    final /* synthetic */ DiffUtil.DiffResult ColorUtilsCompanion;

                    AnonymousClass2(DiffUtil.DiffResult diffResult) {
                        diffResult = diffResult;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (AsyncListDiffer.this.ColorUtils == AnonymousClass1.this.IsEnabledMessageCompanion) {
                            AsyncListDiffer asyncListDiffer = AsyncListDiffer.this;
                            List<T> list3 = AnonymousClass1.this.ColorUtilsCompanion;
                            DiffUtil.DiffResult diffResult = diffResult;
                            Runnable runnable = AnonymousClass1.this.IsEnabledMessage;
                            List<T> list4 = asyncListDiffer.Messages_gKt;
                            asyncListDiffer.FlutterError = list3;
                            asyncListDiffer.Messages_gKt = Collections.unmodifiableList(list3);
                            diffResult.IsEnabledMessage(asyncListDiffer.WakelockPlusApi);
                            asyncListDiffer.IsEnabledMessageCompanion(runnable);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListDiffer$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ List ColorUtils;
        final /* synthetic */ List ColorUtilsCompanion;
        final /* synthetic */ Runnable IsEnabledMessage = null;
        final /* synthetic */ int IsEnabledMessageCompanion;

        AnonymousClass1(List list22, List list3, int i2, Runnable runnable) {
            this.ColorUtils = list22;
            this.ColorUtilsCompanion = list3;
            this.IsEnabledMessageCompanion = i2;
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListDiffer$1$1 */
        class C00881 extends DiffUtil.Callback {
            C00881() {
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getOldListSize() {
                return AnonymousClass1.this.ColorUtils.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getNewListSize() {
                return AnonymousClass1.this.ColorUtilsCompanion.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areItemsTheSame(int i, int i2) {
                Object obj = AnonymousClass1.this.ColorUtils.get(i);
                Object obj2 = AnonymousClass1.this.ColorUtilsCompanion.get(i2);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return AsyncListDiffer.this.IsEnabledMessage.ColorUtilsCompanion.areItemsTheSame((T) obj, (T) obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areContentsTheSame(int i, int i2) {
                Object obj = AnonymousClass1.this.ColorUtils.get(i);
                Object obj2 = AnonymousClass1.this.ColorUtilsCompanion.get(i2);
                if (obj != null && obj2 != null) {
                    return AsyncListDiffer.this.IsEnabledMessage.ColorUtilsCompanion.areContentsTheSame((T) obj, (T) obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public Object getChangePayload(int i, int i2) {
                Object obj = AnonymousClass1.this.ColorUtils.get(i);
                Object obj2 = AnonymousClass1.this.ColorUtilsCompanion.get(i2);
                if (obj != null && obj2 != null) {
                    return AsyncListDiffer.this.IsEnabledMessage.ColorUtilsCompanion.getChangePayload((T) obj, (T) obj2);
                }
                throw new AssertionError();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            AsyncListDiffer.this.ColorUtilsCompanion.execute(new Runnable() { // from class: androidx.recyclerview.widget.AsyncListDiffer.1.2
                final /* synthetic */ DiffUtil.DiffResult ColorUtilsCompanion;

                AnonymousClass2(DiffUtil.DiffResult diffResult) {
                    diffResult = diffResult;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (AsyncListDiffer.this.ColorUtils == AnonymousClass1.this.IsEnabledMessageCompanion) {
                        AsyncListDiffer asyncListDiffer = AsyncListDiffer.this;
                        List<T> list3 = AnonymousClass1.this.ColorUtilsCompanion;
                        DiffUtil.DiffResult diffResult = diffResult;
                        Runnable runnable = AnonymousClass1.this.IsEnabledMessage;
                        List<T> list4 = asyncListDiffer.Messages_gKt;
                        asyncListDiffer.FlutterError = list3;
                        asyncListDiffer.Messages_gKt = Collections.unmodifiableList(list3);
                        diffResult.IsEnabledMessage(asyncListDiffer.WakelockPlusApi);
                        asyncListDiffer.IsEnabledMessageCompanion(runnable);
                    }
                }
            });
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListDiffer$1$2 */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ DiffUtil.DiffResult ColorUtilsCompanion;

            AnonymousClass2(DiffUtil.DiffResult diffResult) {
                diffResult = diffResult;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AsyncListDiffer.this.ColorUtils == AnonymousClass1.this.IsEnabledMessageCompanion) {
                    AsyncListDiffer asyncListDiffer = AsyncListDiffer.this;
                    List<T> list3 = AnonymousClass1.this.ColorUtilsCompanion;
                    DiffUtil.DiffResult diffResult = diffResult;
                    Runnable runnable = AnonymousClass1.this.IsEnabledMessage;
                    List<T> list4 = asyncListDiffer.Messages_gKt;
                    asyncListDiffer.FlutterError = list3;
                    asyncListDiffer.Messages_gKt = Collections.unmodifiableList(list3);
                    diffResult.IsEnabledMessage(asyncListDiffer.WakelockPlusApi);
                    asyncListDiffer.IsEnabledMessageCompanion(runnable);
                }
            }
        }
    }

    final void IsEnabledMessageCompanion(Runnable runnable) {
        for (ListListener<T> listListener : this.IsEnabledMessageCompanion) {
        }
        if (runnable != null) {
            runnable.run();
        }
    }
}
