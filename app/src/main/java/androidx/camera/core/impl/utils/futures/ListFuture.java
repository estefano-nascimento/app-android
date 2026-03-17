package androidx.camera.core.impl.utils.futures;

import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
class ListFuture<V> implements ListenableFuture<List<V>> {
    List<? extends ListenableFuture<? extends V>> ColorUtils;
    CallbackToFutureAdapter.Completer<List<V>> ColorUtilsCompanion;
    List<V> FlutterError;
    final AtomicInteger IsEnabledMessage;
    final boolean IsEnabledMessageCompanion;
    private final ListenableFuture<List<V>> ToggleMessageCompanion = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver<List<V>>() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.1
        AnonymousClass1() {
        }

        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
        public Object attachCompleter(CallbackToFutureAdapter.Completer<List<V>> completer) {
            Preconditions.IsEnabledMessage(ListFuture.this.ColorUtilsCompanion == null, "The result can only set once!");
            ListFuture.this.ColorUtilsCompanion = completer;
            StringBuilder sb = new StringBuilder("ListFuture[");
            sb.append(this);
            sb.append("]");
            return sb.toString();
        }
    });

    @Override // java.util.concurrent.Future
    public /* bridge */ /* synthetic */ Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.ToggleMessageCompanion.get(j, timeUnit);
    }

    ListFuture(List<? extends ListenableFuture<? extends V>> list, boolean z, Executor executor) {
        this.ColorUtils = (List) Preconditions.IsEnabledMessage(list);
        this.FlutterError = new ArrayList(list.size());
        this.IsEnabledMessageCompanion = z;
        this.IsEnabledMessage = new AtomicInteger(list.size());
        addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.2
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ListFuture.this.FlutterError = null;
                ListFuture.this.ColorUtils = null;
            }
        }, CameraXExecutors.FlutterError());
        if (this.ColorUtils.isEmpty()) {
            this.ColorUtilsCompanion.FlutterError(new ArrayList(this.FlutterError));
            return;
        }
        for (int i = 0; i < this.ColorUtils.size(); i++) {
            this.FlutterError.add(null);
        }
        List<? extends ListenableFuture<? extends V>> list2 = this.ColorUtils;
        for (int i2 = 0; i2 < list2.size(); i2++) {
            ListenableFuture<? extends V> listenableFuture = list2.get(i2);
            listenableFuture.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.3
                final /* synthetic */ ListenableFuture FlutterError;
                final /* synthetic */ int IsEnabledMessage;

                AnonymousClass3(int i22, ListenableFuture listenableFuture2) {
                    i = i22;
                    listenableFuture = listenableFuture2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    CallbackToFutureAdapter.Completer<List<V>> completer;
                    ArrayList arrayList;
                    int iDecrementAndGet;
                    ListFuture listFuture = ListFuture.this;
                    int i3 = i;
                    ListenableFuture listenableFuture2 = listenableFuture;
                    List<V> list3 = listFuture.FlutterError;
                    if (listFuture.isDone() || list3 == null) {
                        Preconditions.IsEnabledMessage(listFuture.IsEnabledMessageCompanion, "Future was done before all dependencies completed");
                        return;
                    }
                    try {
                        try {
                            try {
                                Preconditions.IsEnabledMessage(listenableFuture2.isDone(), "Tried to set value from future which is not done");
                                list3.set(i3, (V) Futures.ColorUtilsCompanion((Future) listenableFuture2));
                                iDecrementAndGet = listFuture.IsEnabledMessage.decrementAndGet();
                                Preconditions.IsEnabledMessage(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            } catch (Error e) {
                                listFuture.ColorUtilsCompanion.FlutterError(e);
                                int iDecrementAndGet2 = listFuture.IsEnabledMessage.decrementAndGet();
                                Preconditions.IsEnabledMessage(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                                if (iDecrementAndGet2 == 0) {
                                    List<V> list4 = listFuture.FlutterError;
                                    if (list4 != null) {
                                        completer = listFuture.ColorUtilsCompanion;
                                        arrayList = new ArrayList(list4);
                                    }
                                    Preconditions.ColorUtilsCompanion(listFuture.isDone());
                                }
                                return;
                            } catch (RuntimeException e2) {
                                if (listFuture.IsEnabledMessageCompanion) {
                                    listFuture.ColorUtilsCompanion.FlutterError(e2);
                                }
                                int iDecrementAndGet3 = listFuture.IsEnabledMessage.decrementAndGet();
                                Preconditions.IsEnabledMessage(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                                if (iDecrementAndGet3 == 0) {
                                    List<V> list5 = listFuture.FlutterError;
                                    if (list5 != null) {
                                        completer = listFuture.ColorUtilsCompanion;
                                        arrayList = new ArrayList(list5);
                                    }
                                    Preconditions.ColorUtilsCompanion(listFuture.isDone());
                                }
                                return;
                            }
                        } catch (CancellationException unused) {
                            if (listFuture.IsEnabledMessageCompanion) {
                                listFuture.cancel(false);
                            }
                            int iDecrementAndGet4 = listFuture.IsEnabledMessage.decrementAndGet();
                            Preconditions.IsEnabledMessage(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet4 == 0) {
                                List<V> list6 = listFuture.FlutterError;
                                if (list6 != null) {
                                    completer = listFuture.ColorUtilsCompanion;
                                    arrayList = new ArrayList(list6);
                                }
                                Preconditions.ColorUtilsCompanion(listFuture.isDone());
                            }
                            return;
                        } catch (ExecutionException e3) {
                            if (listFuture.IsEnabledMessageCompanion) {
                                listFuture.ColorUtilsCompanion.FlutterError(e3.getCause());
                            }
                            int iDecrementAndGet5 = listFuture.IsEnabledMessage.decrementAndGet();
                            Preconditions.IsEnabledMessage(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet5 == 0) {
                                List<V> list7 = listFuture.FlutterError;
                                if (list7 != null) {
                                    completer = listFuture.ColorUtilsCompanion;
                                    arrayList = new ArrayList(list7);
                                }
                                Preconditions.ColorUtilsCompanion(listFuture.isDone());
                            }
                            return;
                        }
                        if (iDecrementAndGet == 0) {
                            List<V> list8 = listFuture.FlutterError;
                            if (list8 != null) {
                                completer = listFuture.ColorUtilsCompanion;
                                arrayList = new ArrayList(list8);
                                completer.FlutterError(arrayList);
                                return;
                            }
                            Preconditions.ColorUtilsCompanion(listFuture.isDone());
                        }
                    } catch (Throwable th) {
                        int iDecrementAndGet6 = listFuture.IsEnabledMessage.decrementAndGet();
                        Preconditions.IsEnabledMessage(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet6 == 0) {
                            List<V> list9 = listFuture.FlutterError;
                            if (list9 != null) {
                                listFuture.ColorUtilsCompanion.FlutterError(new ArrayList(list9));
                            } else {
                                Preconditions.ColorUtilsCompanion(listFuture.isDone());
                            }
                        }
                        throw th;
                    }
                }
            }, executor);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.impl.utils.futures.ListFuture$1 */
    class AnonymousClass1 implements CallbackToFutureAdapter.Resolver<List<V>> {
        AnonymousClass1() {
        }

        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
        public Object attachCompleter(CallbackToFutureAdapter.Completer<List<V>> completer) {
            Preconditions.IsEnabledMessage(ListFuture.this.ColorUtilsCompanion == null, "The result can only set once!");
            ListFuture.this.ColorUtilsCompanion = completer;
            StringBuilder sb = new StringBuilder("ListFuture[");
            sb.append(this);
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.impl.utils.futures.ListFuture$2 */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListFuture.this.FlutterError = null;
            ListFuture.this.ColorUtils = null;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.impl.utils.futures.ListFuture$3 */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ ListenableFuture FlutterError;
        final /* synthetic */ int IsEnabledMessage;

        AnonymousClass3(int i22, ListenableFuture listenableFuture2) {
            i = i22;
            listenableFuture = listenableFuture2;
        }

        @Override // java.lang.Runnable
        public void run() {
            CallbackToFutureAdapter.Completer<List<V>> completer;
            ArrayList arrayList;
            int iDecrementAndGet;
            ListFuture listFuture = ListFuture.this;
            int i3 = i;
            ListenableFuture listenableFuture2 = listenableFuture;
            List<V> list3 = listFuture.FlutterError;
            if (listFuture.isDone() || list3 == null) {
                Preconditions.IsEnabledMessage(listFuture.IsEnabledMessageCompanion, "Future was done before all dependencies completed");
                return;
            }
            try {
                try {
                    try {
                        Preconditions.IsEnabledMessage(listenableFuture2.isDone(), "Tried to set value from future which is not done");
                        list3.set(i3, (V) Futures.ColorUtilsCompanion((Future) listenableFuture2));
                        iDecrementAndGet = listFuture.IsEnabledMessage.decrementAndGet();
                        Preconditions.IsEnabledMessage(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                    } catch (Error e) {
                        listFuture.ColorUtilsCompanion.FlutterError(e);
                        int iDecrementAndGet2 = listFuture.IsEnabledMessage.decrementAndGet();
                        Preconditions.IsEnabledMessage(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet2 == 0) {
                            List<V> list4 = listFuture.FlutterError;
                            if (list4 != null) {
                                completer = listFuture.ColorUtilsCompanion;
                                arrayList = new ArrayList(list4);
                            }
                            Preconditions.ColorUtilsCompanion(listFuture.isDone());
                        }
                        return;
                    } catch (RuntimeException e2) {
                        if (listFuture.IsEnabledMessageCompanion) {
                            listFuture.ColorUtilsCompanion.FlutterError(e2);
                        }
                        int iDecrementAndGet3 = listFuture.IsEnabledMessage.decrementAndGet();
                        Preconditions.IsEnabledMessage(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List<V> list5 = listFuture.FlutterError;
                            if (list5 != null) {
                                completer = listFuture.ColorUtilsCompanion;
                                arrayList = new ArrayList(list5);
                            }
                            Preconditions.ColorUtilsCompanion(listFuture.isDone());
                        }
                        return;
                    }
                } catch (CancellationException unused) {
                    if (listFuture.IsEnabledMessageCompanion) {
                        listFuture.cancel(false);
                    }
                    int iDecrementAndGet4 = listFuture.IsEnabledMessage.decrementAndGet();
                    Preconditions.IsEnabledMessage(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List<V> list6 = listFuture.FlutterError;
                        if (list6 != null) {
                            completer = listFuture.ColorUtilsCompanion;
                            arrayList = new ArrayList(list6);
                        }
                        Preconditions.ColorUtilsCompanion(listFuture.isDone());
                    }
                    return;
                } catch (ExecutionException e3) {
                    if (listFuture.IsEnabledMessageCompanion) {
                        listFuture.ColorUtilsCompanion.FlutterError(e3.getCause());
                    }
                    int iDecrementAndGet5 = listFuture.IsEnabledMessage.decrementAndGet();
                    Preconditions.IsEnabledMessage(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet5 == 0) {
                        List<V> list7 = listFuture.FlutterError;
                        if (list7 != null) {
                            completer = listFuture.ColorUtilsCompanion;
                            arrayList = new ArrayList(list7);
                        }
                        Preconditions.ColorUtilsCompanion(listFuture.isDone());
                    }
                    return;
                }
                if (iDecrementAndGet == 0) {
                    List<V> list8 = listFuture.FlutterError;
                    if (list8 != null) {
                        completer = listFuture.ColorUtilsCompanion;
                        arrayList = new ArrayList(list8);
                        completer.FlutterError(arrayList);
                        return;
                    }
                    Preconditions.ColorUtilsCompanion(listFuture.isDone());
                }
            } catch (Throwable th) {
                int iDecrementAndGet6 = listFuture.IsEnabledMessage.decrementAndGet();
                Preconditions.IsEnabledMessage(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet6 == 0) {
                    List<V> list9 = listFuture.FlutterError;
                    if (list9 != null) {
                        listFuture.ColorUtilsCompanion.FlutterError(new ArrayList(list9));
                    } else {
                        Preconditions.ColorUtilsCompanion(listFuture.isDone());
                    }
                }
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.ToggleMessageCompanion.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        List<? extends ListenableFuture<? extends V>> list = this.ColorUtils;
        if (list != null) {
            Iterator<? extends ListenableFuture<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z);
            }
        }
        return this.ToggleMessageCompanion.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.ToggleMessageCompanion.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.ToggleMessageCompanion.isDone();
    }

    @Override // java.util.concurrent.Future
    public /* synthetic */ Object get() throws ExecutionException, InterruptedException {
        List<? extends ListenableFuture<? extends V>> list = this.ColorUtils;
        if (list != null && !isDone()) {
            loop0: for (ListenableFuture<? extends V> listenableFuture : list) {
                while (!listenableFuture.isDone()) {
                    try {
                        listenableFuture.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e2) {
                        throw e2;
                    } catch (Throwable unused) {
                        if (this.IsEnabledMessageCompanion) {
                            return this.ToggleMessageCompanion.get();
                        }
                    }
                }
            }
        }
        return this.ToggleMessageCompanion.get();
    }
}
