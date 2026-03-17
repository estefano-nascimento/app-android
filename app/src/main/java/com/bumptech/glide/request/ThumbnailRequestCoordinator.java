package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* JADX INFO: loaded from: classes4.dex */
public class ThumbnailRequestCoordinator implements RequestCoordinator, Request {
    public volatile Request ColorUtils;
    private boolean ColorUtilsCompanion;
    private final RequestCoordinator IsEnabledMessage;
    public volatile Request IsEnabledMessageCompanion;
    private final Object Messages_gKt;
    private RequestCoordinator.RequestState FlutterError = RequestCoordinator.RequestState.CLEARED;
    private RequestCoordinator.RequestState WakelockPlusApiCompanion = RequestCoordinator.RequestState.CLEARED;

    public ThumbnailRequestCoordinator(Object obj, RequestCoordinator requestCoordinator) {
        this.Messages_gKt = obj;
        this.IsEnabledMessage = requestCoordinator;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean IsEnabledMessage(Request request) {
        boolean z;
        synchronized (this.Messages_gKt) {
            RequestCoordinator requestCoordinator = this.IsEnabledMessage;
            if (requestCoordinator == null || requestCoordinator.IsEnabledMessage(this)) {
                if (!request.equals(this.ColorUtils)) {
                    if (this.FlutterError != RequestCoordinator.RequestState.SUCCESS) {
                    }
                }
                z = true;
            }
            z = false;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    @Override // com.bumptech.glide.request.RequestCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessageCompanion(com.bumptech.glide.request.Request r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.Messages_gKt
            monitor-enter(r0)
            com.bumptech.glide.request.RequestCoordinator r1 = r2.IsEnabledMessage     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto Le
            boolean r1 = r1.IsEnabledMessageCompanion(r2)     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto Le
            goto L1e
        Le:
            com.bumptech.glide.request.Request r1 = r2.ColorUtils     // Catch: java.lang.Throwable -> L21
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L21
            if (r3 == 0) goto L1e
            boolean r3 = r2.IsEnabledMessage()     // Catch: java.lang.Throwable -> L21
            if (r3 != 0) goto L1e
            r3 = 1
            goto L1f
        L1e:
            r3 = 0
        L1f:
            monitor-exit(r0)
            return r3
        L21:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.ThumbnailRequestCoordinator.IsEnabledMessageCompanion(com.bumptech.glide.request.Request):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    @Override // com.bumptech.glide.request.RequestCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean FlutterError(com.bumptech.glide.request.Request r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.Messages_gKt
            monitor-enter(r0)
            com.bumptech.glide.request.RequestCoordinator r1 = r2.IsEnabledMessage     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto Le
            boolean r1 = r1.FlutterError(r2)     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto Le
            goto L1e
        Le:
            com.bumptech.glide.request.Request r1 = r2.ColorUtils     // Catch: java.lang.Throwable -> L21
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L21
            if (r3 == 0) goto L1e
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = r2.FlutterError     // Catch: java.lang.Throwable -> L21
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = com.bumptech.glide.request.RequestCoordinator.RequestState.PAUSED     // Catch: java.lang.Throwable -> L21
            if (r3 == r1) goto L1e
            r3 = 1
            goto L1f
        L1e:
            r3 = 0
        L1f:
            monitor-exit(r0)
            return r3
        L21:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.ThumbnailRequestCoordinator.FlutterError(com.bumptech.glide.request.Request):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessage() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.Messages_gKt
            monitor-enter(r0)
            com.bumptech.glide.request.Request r1 = r2.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L19
            boolean r1 = r1.IsEnabledMessage()     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L16
            com.bumptech.glide.request.Request r1 = r2.ColorUtils     // Catch: java.lang.Throwable -> L19
            boolean r1 = r1.IsEnabledMessage()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L14
            goto L16
        L14:
            r1 = 0
            goto L17
        L16:
            r1 = 1
        L17:
            monitor-exit(r0)
            return r1
        L19:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.ThumbnailRequestCoordinator.IsEnabledMessage():boolean");
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void Messages_gKt(Request request) {
        synchronized (this.Messages_gKt) {
            if (request.equals(this.IsEnabledMessageCompanion)) {
                this.WakelockPlusApiCompanion = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.FlutterError = RequestCoordinator.RequestState.SUCCESS;
            RequestCoordinator requestCoordinator = this.IsEnabledMessage;
            if (requestCoordinator != null) {
                requestCoordinator.Messages_gKt(this);
            }
            if (!this.WakelockPlusApiCompanion.ToggleMessageCompanion) {
                this.IsEnabledMessageCompanion.ColorUtils();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void ColorUtils(Request request) {
        synchronized (this.Messages_gKt) {
            if (!request.equals(this.ColorUtils)) {
                this.WakelockPlusApiCompanion = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.FlutterError = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.IsEnabledMessage;
            if (requestCoordinator != null) {
                requestCoordinator.ColorUtils(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final RequestCoordinator ColorUtilsCompanion() {
        RequestCoordinator requestCoordinatorColorUtilsCompanion;
        synchronized (this.Messages_gKt) {
            RequestCoordinator requestCoordinator = this.IsEnabledMessage;
            requestCoordinatorColorUtilsCompanion = requestCoordinator != null ? requestCoordinator.ColorUtilsCompanion() : this;
        }
        return requestCoordinatorColorUtilsCompanion;
    }

    @Override // com.bumptech.glide.request.Request
    public final void FlutterError() {
        synchronized (this.Messages_gKt) {
            this.ColorUtilsCompanion = true;
            try {
                if (this.FlutterError != RequestCoordinator.RequestState.SUCCESS && this.WakelockPlusApiCompanion != RequestCoordinator.RequestState.RUNNING) {
                    this.WakelockPlusApiCompanion = RequestCoordinator.RequestState.RUNNING;
                    this.IsEnabledMessageCompanion.FlutterError();
                }
                if (this.ColorUtilsCompanion && this.FlutterError != RequestCoordinator.RequestState.RUNNING) {
                    this.FlutterError = RequestCoordinator.RequestState.RUNNING;
                    this.ColorUtils.FlutterError();
                }
            } finally {
                this.ColorUtilsCompanion = false;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public final void ColorUtils() {
        synchronized (this.Messages_gKt) {
            this.ColorUtilsCompanion = false;
            this.FlutterError = RequestCoordinator.RequestState.CLEARED;
            this.WakelockPlusApiCompanion = RequestCoordinator.RequestState.CLEARED;
            this.IsEnabledMessageCompanion.ColorUtils();
            this.ColorUtils.ColorUtils();
        }
    }

    @Override // com.bumptech.glide.request.Request
    public final void ToggleMessageCompanion() {
        synchronized (this.Messages_gKt) {
            if (!this.WakelockPlusApiCompanion.ToggleMessageCompanion) {
                this.WakelockPlusApiCompanion = RequestCoordinator.RequestState.PAUSED;
                this.IsEnabledMessageCompanion.ToggleMessageCompanion();
            }
            if (!this.FlutterError.ToggleMessageCompanion) {
                this.FlutterError = RequestCoordinator.RequestState.PAUSED;
                this.ColorUtils.ToggleMessageCompanion();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public final boolean Messages_gKt() {
        boolean z;
        synchronized (this.Messages_gKt) {
            z = this.FlutterError == RequestCoordinator.RequestState.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public final boolean WakelockPlusApi() {
        boolean z;
        synchronized (this.Messages_gKt) {
            z = this.FlutterError == RequestCoordinator.RequestState.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public final boolean IsEnabledMessageCompanion() {
        boolean z;
        synchronized (this.Messages_gKt) {
            z = this.FlutterError == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public final boolean ColorUtilsCompanion(Request request) {
        if (!(request instanceof ThumbnailRequestCoordinator)) {
            return false;
        }
        ThumbnailRequestCoordinator thumbnailRequestCoordinator = (ThumbnailRequestCoordinator) request;
        if (this.ColorUtils == null) {
            if (thumbnailRequestCoordinator.ColorUtils != null) {
                return false;
            }
        } else if (!this.ColorUtils.ColorUtilsCompanion(thumbnailRequestCoordinator.ColorUtils)) {
            return false;
        }
        if (this.IsEnabledMessageCompanion == null) {
            if (thumbnailRequestCoordinator.IsEnabledMessageCompanion != null) {
                return false;
            }
        } else if (!this.IsEnabledMessageCompanion.ColorUtilsCompanion(thumbnailRequestCoordinator.IsEnabledMessageCompanion)) {
            return false;
        }
        return true;
    }
}
