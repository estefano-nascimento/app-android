package androidx.camera.core;

import android.util.SparseArray;
import androidx.camera.core.impl.ImageProxyBundle;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class SettableImageProxyBundle implements ImageProxyBundle {
    private final List<Integer> Messages_gKt;
    String WakelockPlusApiCompanion;
    final Object ColorUtils = new Object();
    final SparseArray<CallbackToFutureAdapter.Completer<ImageProxy>> IsEnabledMessageCompanion = new SparseArray<>();
    final SparseArray<ListenableFuture<ImageProxy>> ColorUtilsCompanion = new SparseArray<>();
    final List<ImageProxy> IsEnabledMessage = new ArrayList();
    boolean FlutterError = false;

    SettableImageProxyBundle(List<Integer> list, String str) {
        this.Messages_gKt = list;
        this.WakelockPlusApiCompanion = str;
        FlutterError();
    }

    @Override // androidx.camera.core.impl.ImageProxyBundle
    public final ListenableFuture<ImageProxy> FlutterError(int i) {
        ListenableFuture<ImageProxy> listenableFuture;
        synchronized (this.ColorUtils) {
            if (this.FlutterError) {
                throw new IllegalStateException("ImageProxyBundle already closed.");
            }
            listenableFuture = this.ColorUtilsCompanion.get(i);
            if (listenableFuture == null) {
                StringBuilder sb = new StringBuilder("ImageProxyBundle does not contain this id: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        return listenableFuture;
    }

    @Override // androidx.camera.core.impl.ImageProxyBundle
    public final List<Integer> ColorUtilsCompanion() {
        return Collections.unmodifiableList(this.Messages_gKt);
    }

    final void IsEnabledMessageCompanion() {
        synchronized (this.ColorUtils) {
            if (this.FlutterError) {
                return;
            }
            Iterator<ImageProxy> it = this.IsEnabledMessage.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.IsEnabledMessage.clear();
            this.ColorUtilsCompanion.clear();
            this.IsEnabledMessageCompanion.clear();
            this.FlutterError = true;
        }
    }

    final void FlutterError() {
        synchronized (this.ColorUtils) {
            Iterator<Integer> it = this.Messages_gKt.iterator();
            while (it.hasNext()) {
                final int iIntValue = it.next().intValue();
                this.ColorUtilsCompanion.put(iIntValue, CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver<ImageProxy>() { // from class: androidx.camera.core.SettableImageProxyBundle.1
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                    public Object attachCompleter(CallbackToFutureAdapter.Completer<ImageProxy> completer) {
                        synchronized (SettableImageProxyBundle.this.ColorUtils) {
                            SettableImageProxyBundle.this.IsEnabledMessageCompanion.put(iIntValue, completer);
                        }
                        StringBuilder sb = new StringBuilder("getImageProxy(id: ");
                        sb.append(iIntValue);
                        sb.append(")");
                        return sb.toString();
                    }
                }));
            }
        }
    }
}
