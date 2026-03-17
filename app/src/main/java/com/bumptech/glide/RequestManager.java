package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.manager.TargetTracker;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class RequestManager implements ComponentCallbacks2, LifecycleListener, ModelTypes<RequestBuilder<Drawable>> {
    private static final RequestOptions ToggleMessage;
    private static final RequestOptions ToggleMessageCompanion;
    private static final RequestOptions WakelockPlusApiCompanion;
    private final ConnectivityMonitor ArtificialStackFrames;
    final CopyOnWriteArrayList<RequestListener<Object>> ColorUtils;
    protected final Glide ColorUtilsCompanion;
    final RequestTracker FlutterError;
    final Lifecycle IsEnabledMessage;
    protected final Context IsEnabledMessageCompanion;
    final TargetTracker Messages_gKt;
    private final Runnable WakelockPlusApi;
    private RequestOptions WakelockPlusApiCodec;
    private final RequestManagerTreeNode WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Handler WakelockPlusApiCompanioncodec2;

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    static {
        RequestOptions requestOptionsIsEnabledMessage = RequestOptions.IsEnabledMessage(Bitmap.class);
        requestOptionsIsEnabledMessage.WakelockPlusApiCodec = true;
        ToggleMessageCompanion = requestOptionsIsEnabledMessage;
        RequestOptions requestOptionsIsEnabledMessage2 = RequestOptions.IsEnabledMessage(GifDrawable.class);
        requestOptionsIsEnabledMessage2.WakelockPlusApiCodec = true;
        WakelockPlusApiCompanion = requestOptionsIsEnabledMessage2;
        ToggleMessage = RequestOptions.IsEnabledMessageCompanion(DiskCacheStrategy.IsEnabledMessageCompanion).ColorUtils(Priority.LOW).WakelockPlusApiCompanioncodec2();
    }

    public RequestManager(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context) {
        this(glide, lifecycle, requestManagerTreeNode, new RequestTracker(), glide.IsEnabledMessageCompanion, context);
    }

    private RequestManager(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, RequestTracker requestTracker, ConnectivityMonitorFactory connectivityMonitorFactory, Context context) {
        this.Messages_gKt = new TargetTracker();
        Runnable runnable = new Runnable() { // from class: com.bumptech.glide.RequestManager.1
            @Override // java.lang.Runnable
            public void run() {
                RequestManager.this.IsEnabledMessage.IsEnabledMessage(RequestManager.this);
            }
        };
        this.WakelockPlusApi = runnable;
        Handler handler = new Handler(Looper.getMainLooper());
        this.WakelockPlusApiCompanioncodec2 = handler;
        this.ColorUtilsCompanion = glide;
        this.IsEnabledMessage = lifecycle;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = requestManagerTreeNode;
        this.FlutterError = requestTracker;
        this.IsEnabledMessageCompanion = context;
        ConnectivityMonitor connectivityMonitorFlutterError = connectivityMonitorFactory.FlutterError(context.getApplicationContext(), new RequestManagerConnectivityListener(requestTracker));
        this.ArtificialStackFrames = connectivityMonitorFlutterError;
        if (Util.ColorUtils()) {
            handler.post(runnable);
        } else {
            lifecycle.IsEnabledMessage(this);
        }
        lifecycle.IsEnabledMessage(connectivityMonitorFlutterError);
        this.ColorUtils = new CopyOnWriteArrayList<>(glide.ColorUtilsCompanion.IsEnabledMessage);
        RequestOptions requestOptionsColorUtilsCompanion = glide.ColorUtilsCompanion.ColorUtilsCompanion();
        synchronized (this) {
            RequestOptions requestOptionsIsEnabledMessage = requestOptionsColorUtilsCompanion.clone();
            if (requestOptionsIsEnabledMessage.WakelockPlusApiCodec && !requestOptionsIsEnabledMessage.WakelockPlusApiCompanioncodec2) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            requestOptionsIsEnabledMessage.WakelockPlusApiCompanioncodec2 = true;
            requestOptionsIsEnabledMessage.WakelockPlusApiCodec = true;
            RequestOptions requestOptions = requestOptionsIsEnabledMessage;
            this.WakelockPlusApiCodec = requestOptionsIsEnabledMessage;
        }
        synchronized (glide.FlutterError) {
            if (glide.FlutterError.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            glide.FlutterError.add(this);
        }
    }

    private void WakelockPlusApi() {
        synchronized (this) {
            RequestTracker requestTracker = this.FlutterError;
            requestTracker.ColorUtils = true;
            for (Request request : Util.IsEnabledMessageCompanion(requestTracker.IsEnabledMessageCompanion)) {
                if (request.Messages_gKt() || request.WakelockPlusApi()) {
                    request.ColorUtils();
                    requestTracker.IsEnabledMessage.add(request);
                }
            }
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void IsEnabledMessage() {
        synchronized (this) {
            synchronized (this) {
                RequestTracker requestTracker = this.FlutterError;
                requestTracker.ColorUtils = false;
                for (Request request : Util.IsEnabledMessageCompanion(requestTracker.IsEnabledMessageCompanion)) {
                    if (!request.WakelockPlusApi() && !request.Messages_gKt()) {
                        request.FlutterError();
                    }
                }
                requestTracker.IsEnabledMessage.clear();
            }
        }
        this.Messages_gKt.IsEnabledMessage();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void FlutterError() {
        synchronized (this) {
            synchronized (this) {
                RequestTracker requestTracker = this.FlutterError;
                requestTracker.ColorUtils = true;
                for (Request request : Util.IsEnabledMessageCompanion(requestTracker.IsEnabledMessageCompanion)) {
                    if (request.Messages_gKt()) {
                        request.ToggleMessageCompanion();
                        requestTracker.IsEnabledMessage.add(request);
                    }
                }
            }
        }
        this.Messages_gKt.FlutterError();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void ColorUtils() {
        synchronized (this) {
            this.Messages_gKt.ColorUtils();
            for (Target<?> target : Util.IsEnabledMessageCompanion(this.Messages_gKt.IsEnabledMessageCompanion)) {
                if (target != null) {
                    FlutterError(target);
                }
            }
            this.Messages_gKt.IsEnabledMessageCompanion.clear();
            RequestTracker requestTracker = this.FlutterError;
            Iterator it = Util.IsEnabledMessageCompanion(requestTracker.IsEnabledMessageCompanion).iterator();
            while (it.hasNext()) {
                requestTracker.IsEnabledMessageCompanion((Request) it.next());
            }
            requestTracker.IsEnabledMessage.clear();
            this.IsEnabledMessage.IsEnabledMessageCompanion(this);
            this.IsEnabledMessage.IsEnabledMessageCompanion(this.ArtificialStackFrames);
            this.WakelockPlusApiCompanioncodec2.removeCallbacks(this.WakelockPlusApi);
            Glide glide = this.ColorUtilsCompanion;
            synchronized (glide.FlutterError) {
                if (!glide.FlutterError.contains(this)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                glide.FlutterError.remove(this);
            }
        }
    }

    public final RequestBuilder<Bitmap> ColorUtilsCompanion() {
        return new RequestBuilder(this.ColorUtilsCompanion, this, Bitmap.class, this.IsEnabledMessageCompanion).IsEnabledMessageCompanion(ToggleMessageCompanion);
    }

    public final void ColorUtils(Target<?> target) {
        if (target == null) {
            return;
        }
        FlutterError(target);
    }

    private void FlutterError(Target<?> target) {
        boolean zIsEnabledMessage = IsEnabledMessage(target);
        Request requestColorUtilsCompanion = target.ColorUtilsCompanion();
        if (zIsEnabledMessage || this.ColorUtilsCompanion.IsEnabledMessageCompanion(target) || requestColorUtilsCompanion == null) {
            return;
        }
        target.IsEnabledMessageCompanion(null);
        requestColorUtilsCompanion.ColorUtils();
    }

    final boolean IsEnabledMessage(Target<?> target) {
        synchronized (this) {
            Request requestColorUtilsCompanion = target.ColorUtilsCompanion();
            if (requestColorUtilsCompanion == null) {
                return true;
            }
            if (!this.FlutterError.IsEnabledMessageCompanion(requestColorUtilsCompanion)) {
                return false;
            }
            this.Messages_gKt.IsEnabledMessageCompanion.remove(target);
            target.IsEnabledMessageCompanion(null);
            return true;
        }
    }

    final RequestOptions IsEnabledMessageCompanion() {
        RequestOptions requestOptions;
        synchronized (this) {
            requestOptions = this.WakelockPlusApiCodec;
        }
        return requestOptions;
    }

    public String toString() {
        String string;
        synchronized (this) {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append("{tracker=");
            sb.append(this.FlutterError);
            sb.append(", treeNode=");
            sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            sb.append("}");
            string = sb.toString();
        }
        return string;
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            synchronized (this) {
                WakelockPlusApi();
                Iterator<RequestManager> it = this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError().iterator();
                while (it.hasNext()) {
                    it.next().WakelockPlusApi();
                }
            }
        }
    }

    class RequestManagerConnectivityListener implements ConnectivityMonitor.ConnectivityListener {
        private final RequestTracker ColorUtils;

        RequestManagerConnectivityListener(RequestTracker requestTracker) {
            this.ColorUtils = requestTracker;
        }

        @Override // com.bumptech.glide.manager.ConnectivityMonitor.ConnectivityListener
        public final void ColorUtils(boolean z) {
            if (z) {
                synchronized (RequestManager.this) {
                    RequestTracker requestTracker = this.ColorUtils;
                    for (Request request : Util.IsEnabledMessageCompanion(requestTracker.IsEnabledMessageCompanion)) {
                        if (!request.WakelockPlusApi() && !request.IsEnabledMessageCompanion()) {
                            request.ColorUtils();
                            if (!requestTracker.ColorUtils) {
                                request.FlutterError();
                            } else {
                                requestTracker.IsEnabledMessage.add(request);
                            }
                        }
                    }
                }
            }
        }
    }

    public static class ClearTarget extends CustomViewTarget<View, Object> {
        @Override // com.bumptech.glide.request.target.Target
        public final void ColorUtilsCompanion(Object obj, Transition<? super Object> transition) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void IsEnabledMessage(Drawable drawable) {
        }

        public ClearTarget(View view) {
            super(view);
        }
    }

    final <T> TransitionOptions<?, T> ColorUtilsCompanion(Class<T> cls) {
        GlideContext glideContext = this.ColorUtilsCompanion.ColorUtilsCompanion;
        TransitionOptions<?, T> transitionOptions = (TransitionOptions) glideContext.FlutterError.get(cls);
        if (transitionOptions == null) {
            for (Map.Entry<Class<?>, TransitionOptions<?, ?>> entry : glideContext.FlutterError.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    transitionOptions = (TransitionOptions) entry.getValue();
                }
            }
        }
        return transitionOptions == null ? (TransitionOptions<?, T>) GlideContext.ColorUtilsCompanion : transitionOptions;
    }

    public final RequestBuilder<Drawable> IsEnabledMessageCompanion(String str) {
        RequestBuilder<Drawable> requestBuilder = new RequestBuilder<>(this.ColorUtilsCompanion, this, Drawable.class, this.IsEnabledMessageCompanion);
        requestBuilder.ColorUtilsCompanion = str;
        requestBuilder.ColorUtils = true;
        return requestBuilder;
    }
}
