package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class SingleRequest<R> implements Request, SizeReadyCallback, ResourceCallback {
    private static final boolean ColorUtils = Log.isLoggable("Request", 2);
    private Engine.LoadStatus ArtificialStackFrames;
    private final Context ColorUtilsCompanion;
    private final RequestCoordinator CoroutineDebuggingKt;
    private volatile Engine FlutterError;
    private final BaseRequestOptions<?> ICustomTabsCallback;
    private final Object ICustomTabsCallbackDefault;
    private Status ICustomTabsCallbackStub;
    private RuntimeException ICustomTabsCallbackStubProxy;
    private long ICustomTabsCallback_Parcel;
    private final StateVerifier ICustomTabsService;
    private Resource<R> ICustomTabsServiceDefault;
    private final String ICustomTabsServiceStub;
    private final Class<R> ICustomTabsServiceStubProxy;
    private int ICustomTabsService_Parcel;
    private final RequestListener<R> IEngagementSignalsCallback;
    private final Target<R> IEngagementSignalsCallbackDefault;
    private final TransitionFactory<? super R> IsEnabledMessage;
    private final Executor IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private int ToggleMessage;
    private final GlideContext ToggleMessageCompanion;
    private Drawable WakelockPlusApi;
    private Drawable WakelockPlusApiCodec;
    private Drawable WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Object WakelockPlusApiCompanioncodec2;
    private final Priority _BOUNDARY;
    private final List<RequestListener<R>> _CREATION;

    enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public static <R> SingleRequest<R> ColorUtils(Context context, GlideContext glideContext, Object obj, Object obj2, Class<R> cls, BaseRequestOptions<?> baseRequestOptions, int i, int i2, Priority priority, Target<R> target, RequestListener<R> requestListener, List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine engine, TransitionFactory<? super R> transitionFactory, Executor executor) {
        return new SingleRequest<>(context, glideContext, obj, obj2, cls, baseRequestOptions, i, i2, priority, target, requestListener, list, requestCoordinator, engine, transitionFactory, executor);
    }

    private SingleRequest(Context context, GlideContext glideContext, Object obj, Object obj2, Class<R> cls, BaseRequestOptions<?> baseRequestOptions, int i, int i2, Priority priority, Target<R> target, RequestListener<R> requestListener, List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine engine, TransitionFactory<? super R> transitionFactory, Executor executor) {
        this.ICustomTabsServiceStub = ColorUtils ? String.valueOf(super.hashCode()) : null;
        this.ICustomTabsService = StateVerifier.IsEnabledMessage();
        this.ICustomTabsCallbackDefault = obj;
        this.ColorUtilsCompanion = context;
        this.ToggleMessageCompanion = glideContext;
        this.WakelockPlusApiCompanioncodec2 = obj2;
        this.ICustomTabsServiceStubProxy = cls;
        this.ICustomTabsCallback = baseRequestOptions;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
        this._BOUNDARY = priority;
        this.IEngagementSignalsCallbackDefault = target;
        this.IEngagementSignalsCallback = requestListener;
        this._CREATION = list;
        this.CoroutineDebuggingKt = requestCoordinator;
        this.FlutterError = engine;
        this.IsEnabledMessage = transitionFactory;
        this.IsEnabledMessageCompanion = executor;
        this.ICustomTabsCallbackStub = Status.PENDING;
        if (this.ICustomTabsCallbackStubProxy == null && glideContext.WakelockPlusApiCompanion) {
            this.ICustomTabsCallbackStubProxy = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // com.bumptech.glide.request.Request
    public final void FlutterError() {
        RequestCoordinator requestCoordinator;
        synchronized (this.ICustomTabsCallbackDefault) {
            if (!this.Messages_gKt) {
                this.ICustomTabsService.IsEnabledMessageCompanion();
                this.ICustomTabsCallback_Parcel = LogTime.FlutterError();
                if (this.WakelockPlusApiCompanioncodec2 == null) {
                    if (Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
                        this.ICustomTabsService_Parcel = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        this.ToggleMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    }
                    ColorUtilsCompanion(new GlideException("Received null model"), ToggleMessage() == null ? 5 : 3);
                    return;
                }
                if (this.ICustomTabsCallbackStub == Status.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (this.ICustomTabsCallbackStub == Status.COMPLETE) {
                    IsEnabledMessage(this.ICustomTabsServiceDefault, DataSource.MEMORY_CACHE);
                    return;
                }
                this.ICustomTabsCallbackStub = Status.WAITING_FOR_SIZE;
                if (Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
                    ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                } else {
                    this.IEngagementSignalsCallbackDefault.ColorUtilsCompanion(this);
                }
                if ((this.ICustomTabsCallbackStub == Status.RUNNING || this.ICustomTabsCallbackStub == Status.WAITING_FOR_SIZE) && ((requestCoordinator = this.CoroutineDebuggingKt) == null || requestCoordinator.IsEnabledMessageCompanion(this))) {
                    this.IEngagementSignalsCallbackDefault.ColorUtilsCompanion(WakelockPlusApiCompanion());
                }
                if (ColorUtils) {
                    LogTime.IsEnabledMessage(this.ICustomTabsCallback_Parcel);
                }
                return;
            }
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.bumptech.glide.request.Request
    public final void ColorUtils() {
        synchronized (this.ICustomTabsCallbackDefault) {
            if (!this.Messages_gKt) {
                this.ICustomTabsService.IsEnabledMessageCompanion();
                if (this.ICustomTabsCallbackStub == Status.CLEARED) {
                    return;
                }
                if (!this.Messages_gKt) {
                    this.ICustomTabsService.IsEnabledMessageCompanion();
                    this.IEngagementSignalsCallbackDefault.ColorUtils(this);
                    Engine.LoadStatus loadStatus = this.ArtificialStackFrames;
                    Resource<R> resource = null;
                    if (loadStatus != null) {
                        synchronized (Engine.this) {
                            loadStatus.FlutterError.ColorUtilsCompanion(loadStatus.IsEnabledMessageCompanion);
                        }
                        this.ArtificialStackFrames = null;
                    }
                    Resource<R> resource2 = this.ICustomTabsServiceDefault;
                    if (resource2 != null) {
                        this.ICustomTabsServiceDefault = null;
                        resource = resource2;
                    }
                    RequestCoordinator requestCoordinator = this.CoroutineDebuggingKt;
                    if (requestCoordinator == null || requestCoordinator.FlutterError(this)) {
                        this.IEngagementSignalsCallbackDefault.ColorUtils(WakelockPlusApiCompanion());
                    }
                    this.ICustomTabsCallbackStub = Status.CLEARED;
                    if (resource != null) {
                        Engine.ColorUtils((Resource<?>) resource);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            }
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.bumptech.glide.request.Request
    public final void ToggleMessageCompanion() {
        synchronized (this.ICustomTabsCallbackDefault) {
            if (Messages_gKt()) {
                ColorUtils();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    @Override // com.bumptech.glide.request.Request
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Messages_gKt() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.ICustomTabsCallbackDefault
            monitor-enter(r0)
            com.bumptech.glide.request.SingleRequest$Status r1 = r3.ICustomTabsCallbackStub     // Catch: java.lang.Throwable -> L15
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest.Status.RUNNING     // Catch: java.lang.Throwable -> L15
            if (r1 == r2) goto L12
            com.bumptech.glide.request.SingleRequest$Status r1 = r3.ICustomTabsCallbackStub     // Catch: java.lang.Throwable -> L15
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest.Status.WAITING_FOR_SIZE     // Catch: java.lang.Throwable -> L15
            if (r1 != r2) goto L10
            goto L12
        L10:
            r1 = 0
            goto L13
        L12:
            r1 = 1
        L13:
            monitor-exit(r0)
            return r1
        L15:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.Messages_gKt():boolean");
    }

    @Override // com.bumptech.glide.request.Request
    public final boolean WakelockPlusApi() {
        boolean z;
        synchronized (this.ICustomTabsCallbackDefault) {
            z = this.ICustomTabsCallbackStub == Status.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public final boolean IsEnabledMessageCompanion() {
        boolean z;
        synchronized (this.ICustomTabsCallbackDefault) {
            z = this.ICustomTabsCallbackStub == Status.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public final boolean IsEnabledMessage() {
        boolean z;
        synchronized (this.ICustomTabsCallbackDefault) {
            z = this.ICustomTabsCallbackStub == Status.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.target.SizeReadyCallback
    public final void ColorUtilsCompanion(int i, int i2) throws Throwable {
        Object obj;
        int iRound = i;
        this.ICustomTabsService.IsEnabledMessageCompanion();
        Object obj2 = this.ICustomTabsCallbackDefault;
        synchronized (obj2) {
            try {
                boolean z = ColorUtils;
                if (z) {
                    LogTime.IsEnabledMessage(this.ICustomTabsCallback_Parcel);
                }
                if (this.ICustomTabsCallbackStub == Status.WAITING_FOR_SIZE) {
                    this.ICustomTabsCallbackStub = Status.RUNNING;
                    float f = this.ICustomTabsCallback.ICustomTabsCallbackStubProxy;
                    if (iRound != Integer.MIN_VALUE) {
                        iRound = Math.round(iRound * f);
                    }
                    this.ICustomTabsService_Parcel = iRound;
                    this.ToggleMessage = i2 != Integer.MIN_VALUE ? Math.round(f * i2) : i2;
                    if (z) {
                        LogTime.IsEnabledMessage(this.ICustomTabsCallback_Parcel);
                    }
                    obj = obj2;
                    try {
                        try {
                            this.ArtificialStackFrames = this.FlutterError.ColorUtils(this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ICustomTabsCallback.ICustomTabsCallbackStub, this.ICustomTabsService_Parcel, this.ToggleMessage, this.ICustomTabsCallback.ICustomTabsCallback_Parcel, this.ICustomTabsServiceStubProxy, this._BOUNDARY, this.ICustomTabsCallback.WakelockPlusApiCompanion, this.ICustomTabsCallback.IEngagementSignalsCallbackDefault, this.ICustomTabsCallback._BOUNDARY, this.ICustomTabsCallback.ICustomTabsCallbackDefault, this.ICustomTabsCallback.CoroutineDebuggingKt, this.ICustomTabsCallback.ArtificialStackFrames, this.ICustomTabsCallback.ICustomTabsService_Parcel, this.ICustomTabsCallback.IEngagementSignalsCallback, this.ICustomTabsCallback.ICustomTabsCallback, this, this.IsEnabledMessageCompanion);
                            if (this.ICustomTabsCallbackStub != Status.RUNNING) {
                                this.ArtificialStackFrames = null;
                            }
                            if (z) {
                                LogTime.IsEnabledMessage(this.ICustomTabsCallback_Parcel);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r7 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        com.bumptech.glide.load.engine.Engine.ColorUtils(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a7, code lost:
    
        if (r7 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a9, code lost:
    
        com.bumptech.glide.load.engine.Engine.ColorUtils(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ac, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.ResourceCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(com.bumptech.glide.load.engine.Resource<?> r7, com.bumptech.glide.load.DataSource r8) throws java.lang.Throwable {
        /*
            r6 = this;
            com.bumptech.glide.util.pool.StateVerifier r0 = r6.ICustomTabsService
            r0.IsEnabledMessageCompanion()
            r0 = 0
            java.lang.Object r1 = r6.ICustomTabsCallbackDefault     // Catch: java.lang.Throwable -> Lb7
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lb7
            r6.ArtificialStackFrames = r0     // Catch: java.lang.Throwable -> Laf
            r2 = 5
            if (r7 != 0) goto L2d
            com.bumptech.glide.load.engine.GlideException r7 = new com.bumptech.glide.load.engine.GlideException     // Catch: java.lang.Throwable -> Laf
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Laf
            java.lang.String r3 = "Expected to receive a Resource<R> with an object of "
            r8.<init>(r3)     // Catch: java.lang.Throwable -> Laf
            java.lang.Class<R> r3 = r6.ICustomTabsServiceStubProxy     // Catch: java.lang.Throwable -> Laf
            r8.append(r3)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r3 = " inside, but instead got null."
            r8.append(r3)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> Laf
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Laf
            r6.ColorUtilsCompanion(r7, r2)     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r1)
            return
        L2d:
            java.lang.Object r3 = r7.FlutterError()     // Catch: java.lang.Throwable -> Laf
            if (r3 == 0) goto L5c
            java.lang.Class<R> r4 = r6.ICustomTabsServiceStubProxy     // Catch: java.lang.Throwable -> Laf
            java.lang.Class r5 = r3.getClass()     // Catch: java.lang.Throwable -> Laf
            boolean r4 = r4.isAssignableFrom(r5)     // Catch: java.lang.Throwable -> Laf
            if (r4 != 0) goto L40
            goto L5c
        L40:
            com.bumptech.glide.request.RequestCoordinator r2 = r6.CoroutineDebuggingKt     // Catch: java.lang.Throwable -> Laf
            if (r2 == 0) goto L57
            boolean r2 = r2.IsEnabledMessage(r6)     // Catch: java.lang.Throwable -> Laf
            if (r2 != 0) goto L57
            r6.ICustomTabsServiceDefault = r0     // Catch: java.lang.Throwable -> Lad
            com.bumptech.glide.request.SingleRequest$Status r8 = com.bumptech.glide.request.SingleRequest.Status.COMPLETE     // Catch: java.lang.Throwable -> Lad
            r6.ICustomTabsCallbackStub = r8     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r1)
            if (r7 == 0) goto L56
            com.bumptech.glide.load.engine.Engine.ColorUtils(r7)
        L56:
            return
        L57:
            r6.IsEnabledMessage(r7, r3, r8)     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r1)
            return
        L5c:
            r6.ICustomTabsServiceDefault = r0     // Catch: java.lang.Throwable -> Lad
            com.bumptech.glide.load.engine.GlideException r8 = new com.bumptech.glide.load.engine.GlideException     // Catch: java.lang.Throwable -> Lad
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
            java.lang.String r4 = "Expected to receive an object of "
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<R> r4 = r6.ICustomTabsServiceStubProxy     // Catch: java.lang.Throwable -> Lad
            r0.append(r4)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r4 = " but instead got "
            r0.append(r4)     // Catch: java.lang.Throwable -> Lad
            if (r3 == 0) goto L78
            java.lang.Class r4 = r3.getClass()     // Catch: java.lang.Throwable -> Lad
            goto L7a
        L78:
            java.lang.String r4 = ""
        L7a:
            r0.append(r4)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r4 = "{"
            r0.append(r4)     // Catch: java.lang.Throwable -> Lad
            r0.append(r3)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r4 = "} inside Resource{"
            r0.append(r4)     // Catch: java.lang.Throwable -> Lad
            r0.append(r7)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r4 = "}."
            r0.append(r4)     // Catch: java.lang.Throwable -> Lad
            if (r3 == 0) goto L97
            java.lang.String r3 = ""
            goto L99
        L97:
            java.lang.String r3 = " To indicate failure return a null Resource object, rather than a Resource object containing null data."
        L99:
            r0.append(r3)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lad
            r8.<init>(r0)     // Catch: java.lang.Throwable -> Lad
            r6.ColorUtilsCompanion(r8, r2)     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r1)
            if (r7 == 0) goto Lac
            com.bumptech.glide.load.engine.Engine.ColorUtils(r7)
        Lac:
            return
        Lad:
            r8 = move-exception
            goto Lb2
        Laf:
            r7 = move-exception
            r8 = r7
            r7 = r0
        Lb2:
            monitor-exit(r1)
            throw r8     // Catch: java.lang.Throwable -> Lb4
        Lb4:
            r8 = move-exception
            r0 = r7
            goto Lb8
        Lb7:
            r8 = move-exception
        Lb8:
            if (r0 == 0) goto Lbd
            com.bumptech.glide.load.engine.Engine.ColorUtils(r0)
        Lbd:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.IsEnabledMessage(com.bumptech.glide.load.engine.Resource, com.bumptech.glide.load.DataSource):void");
    }

    private void IsEnabledMessage(Resource<R> resource, R r, DataSource dataSource) {
        boolean zOnResourceReady;
        RequestCoordinator requestCoordinator = this.CoroutineDebuggingKt;
        boolean z = true;
        boolean z2 = requestCoordinator == null || !requestCoordinator.ColorUtilsCompanion().IsEnabledMessage();
        this.ICustomTabsCallbackStub = Status.COMPLETE;
        this.ICustomTabsServiceDefault = resource;
        if (this.ToggleMessageCompanion.ToggleMessageCompanion <= 3) {
            LogTime.IsEnabledMessage(this.ICustomTabsCallback_Parcel);
        }
        this.Messages_gKt = true;
        try {
            List<RequestListener<R>> list = this._CREATION;
            if (list != null) {
                Iterator<RequestListener<R>> it = list.iterator();
                zOnResourceReady = false;
                while (it.hasNext()) {
                    zOnResourceReady |= it.next().onResourceReady(r, this.WakelockPlusApiCompanioncodec2, this.IEngagementSignalsCallbackDefault, dataSource, z2);
                }
            } else {
                zOnResourceReady = false;
            }
            RequestListener<R> requestListener = this.IEngagementSignalsCallback;
            if (requestListener == null || !requestListener.onResourceReady(r, this.WakelockPlusApiCompanioncodec2, this.IEngagementSignalsCallbackDefault, dataSource, z2)) {
                z = false;
            }
            if (!(z | zOnResourceReady)) {
                this.IEngagementSignalsCallbackDefault.ColorUtilsCompanion(r, this.IsEnabledMessage.FlutterError(dataSource, z2));
            }
            this.Messages_gKt = false;
            RequestCoordinator requestCoordinator2 = this.CoroutineDebuggingKt;
            if (requestCoordinator2 != null) {
                requestCoordinator2.Messages_gKt(this);
            }
        } catch (Throwable th) {
            this.Messages_gKt = false;
            throw th;
        }
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public final void FlutterError(GlideException glideException) {
        ColorUtilsCompanion(glideException, 5);
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public final Object ColorUtilsCompanion() {
        this.ICustomTabsService.IsEnabledMessageCompanion();
        return this.ICustomTabsCallbackDefault;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(com.bumptech.glide.load.engine.GlideException r10, int r11) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.ColorUtilsCompanion(com.bumptech.glide.load.engine.GlideException, int):void");
    }

    @Override // com.bumptech.glide.request.Request
    public final boolean ColorUtilsCompanion(Request request) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        BaseRequestOptions<?> baseRequestOptions;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        BaseRequestOptions<?> baseRequestOptions2;
        Priority priority2;
        int size2;
        if (!(request instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.ICustomTabsCallbackDefault) {
            i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            obj = this.WakelockPlusApiCompanioncodec2;
            cls = this.ICustomTabsServiceStubProxy;
            baseRequestOptions = this.ICustomTabsCallback;
            priority = this._BOUNDARY;
            List<RequestListener<R>> list = this._CREATION;
            size = list != null ? list.size() : 0;
        }
        SingleRequest singleRequest = (SingleRequest) request;
        synchronized (singleRequest.ICustomTabsCallbackDefault) {
            i3 = singleRequest.WakelockPlusApiCompanionExternalSyntheticLambda0;
            i4 = singleRequest.WakelockPlusApiCompanionExternalSyntheticLambda1;
            obj2 = singleRequest.WakelockPlusApiCompanioncodec2;
            cls2 = singleRequest.ICustomTabsServiceStubProxy;
            baseRequestOptions2 = singleRequest.ICustomTabsCallback;
            priority2 = singleRequest._BOUNDARY;
            List<RequestListener<R>> list2 = singleRequest._CREATION;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i == i3 && i2 == i4 && Util.ColorUtils(obj, obj2) && cls.equals(cls2) && baseRequestOptions.equals(baseRequestOptions2) && priority == priority2 && size == size2;
    }

    private Drawable ToggleMessage() {
        if (this.WakelockPlusApiCompanion == null) {
            Drawable drawable = this.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanion = drawable;
            if (drawable == null && this.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0 > 0) {
                this.WakelockPlusApiCompanion = IsEnabledMessage(this.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0);
            }
        }
        return this.WakelockPlusApiCompanion;
    }

    private Drawable WakelockPlusApiCompanion() {
        if (this.WakelockPlusApiCodec == null) {
            Drawable drawable = this.ICustomTabsCallback._CREATION;
            this.WakelockPlusApiCodec = drawable;
            if (drawable == null && this.ICustomTabsCallback.ICustomTabsService > 0) {
                this.WakelockPlusApiCodec = IsEnabledMessage(this.ICustomTabsCallback.ICustomTabsService);
            }
        }
        return this.WakelockPlusApiCodec;
    }

    private Drawable IsEnabledMessage(int i) {
        Resources.Theme theme;
        if (this.ICustomTabsCallback.ICustomTabsServiceDefault == null) {
            theme = this.ColorUtilsCompanion.getTheme();
        } else {
            theme = this.ICustomTabsCallback.ICustomTabsServiceDefault;
        }
        return DrawableDecoderCompat.FlutterError(this.ToggleMessageCompanion, i, theme);
    }
}
