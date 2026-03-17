package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public final class DeferrableSurfaces {
    private DeferrableSurfaces() {
    }

    public static ListenableFuture<List<Surface>> ColorUtilsCompanion(Collection<DeferrableSurface> collection, final long j, final Executor executor, final ScheduledExecutorService scheduledExecutorService) {
        final ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().IsEnabledMessage());
        }
        final boolean z = false;
        return CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver(arrayList, scheduledExecutorService, executor, j, z) { // from class: androidx.camera.core.impl.DeferrableSurfaces$$ExternalSyntheticLambda3
            public final /* synthetic */ List ColorUtils;
            public final /* synthetic */ ScheduledExecutorService ColorUtilsCompanion;
            public final /* synthetic */ long FlutterError;
            public final /* synthetic */ boolean IsEnabledMessage = false;
            public final /* synthetic */ Executor IsEnabledMessageCompanion;

            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return DeferrableSurfaces.FlutterError(this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, this.IsEnabledMessage, completer);
            }
        });
    }

    static /* synthetic */ Object FlutterError(List list, ScheduledExecutorService scheduledExecutorService, final Executor executor, final long j, final boolean z, final CallbackToFutureAdapter.Completer completer) throws Exception {
        final ListenableFuture listenableFutureFlutterError = Futures.FlutterError(list);
        final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: androidx.camera.core.impl.DeferrableSurfaces$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.DeferrableSurfaces$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DeferrableSurfaces.IsEnabledMessage(listenableFuture, completer, j);
                    }
                });
            }
        }, j, TimeUnit.MILLISECONDS);
        Runnable runnable = new Runnable() { // from class: androidx.camera.core.impl.DeferrableSurfaces$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                listenableFutureFlutterError.cancel(true);
            }
        };
        ResolvableFuture<Void> resolvableFuture = completer.IsEnabledMessage;
        if (resolvableFuture != null) {
            resolvableFuture.addListener(runnable, executor);
        }
        Futures.ColorUtils(listenableFutureFlutterError, new FutureCallback<List<Surface>>() { // from class: androidx.camera.core.impl.DeferrableSurfaces.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* synthetic */ void IsEnabledMessageCompanion(List<Surface> list2) {
                ArrayList arrayList = new ArrayList(list2);
                if (z) {
                    arrayList.removeAll(Collections.singleton(null));
                }
                completer.FlutterError(arrayList);
                scheduledFutureSchedule.cancel(true);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
                completer.FlutterError(Collections.unmodifiableList(Collections.emptyList()));
                scheduledFutureSchedule.cancel(true);
            }
        }, executor);
        return "surfaceList";
    }

    static /* synthetic */ void IsEnabledMessage(ListenableFuture listenableFuture, CallbackToFutureAdapter.Completer completer, long j) {
        if (listenableFuture.isDone()) {
            return;
        }
        StringBuilder sb = new StringBuilder("Cannot complete surfaceList within ");
        sb.append(j);
        completer.FlutterError((Throwable) new TimeoutException(sb.toString()));
        listenableFuture.cancel(true);
    }

    public static void ColorUtilsCompanion(List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        if (list.isEmpty()) {
            return;
        }
        int i = 0;
        do {
            try {
                list.get(i).WakelockPlusApiCompanion();
                i++;
            } catch (DeferrableSurface.SurfaceClosedException e) {
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    list.get(i2).FlutterError();
                }
                throw e;
            }
        } while (i < list.size());
    }

    public static void FlutterError(List<DeferrableSurface> list) {
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().FlutterError();
        }
    }
}
