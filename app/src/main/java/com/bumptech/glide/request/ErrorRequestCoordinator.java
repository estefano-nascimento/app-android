package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* JADX INFO: loaded from: classes4.dex */
public final class ErrorRequestCoordinator implements RequestCoordinator, Request {
    public volatile Request FlutterError;
    public volatile Request IsEnabledMessage;
    private final RequestCoordinator IsEnabledMessageCompanion;
    private final Object WakelockPlusApiCompanion;
    private RequestCoordinator.RequestState ColorUtilsCompanion = RequestCoordinator.RequestState.CLEARED;
    private RequestCoordinator.RequestState ColorUtils = RequestCoordinator.RequestState.CLEARED;

    public ErrorRequestCoordinator(Object obj, RequestCoordinator requestCoordinator) {
        this.WakelockPlusApiCompanion = obj;
        this.IsEnabledMessageCompanion = requestCoordinator;
    }

    @Override // com.bumptech.glide.request.Request
    public final void FlutterError() {
        synchronized (this.WakelockPlusApiCompanion) {
            if (this.ColorUtilsCompanion != RequestCoordinator.RequestState.RUNNING) {
                this.ColorUtilsCompanion = RequestCoordinator.RequestState.RUNNING;
                this.IsEnabledMessage.FlutterError();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public final void ColorUtils() {
        synchronized (this.WakelockPlusApiCompanion) {
            this.ColorUtilsCompanion = RequestCoordinator.RequestState.CLEARED;
            this.IsEnabledMessage.ColorUtils();
            if (this.ColorUtils != RequestCoordinator.RequestState.CLEARED) {
                this.ColorUtils = RequestCoordinator.RequestState.CLEARED;
                this.FlutterError.ColorUtils();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public final void ToggleMessageCompanion() {
        synchronized (this.WakelockPlusApiCompanion) {
            if (this.ColorUtilsCompanion == RequestCoordinator.RequestState.RUNNING) {
                this.ColorUtilsCompanion = RequestCoordinator.RequestState.PAUSED;
                this.IsEnabledMessage.ToggleMessageCompanion();
            }
            if (this.ColorUtils == RequestCoordinator.RequestState.RUNNING) {
                this.ColorUtils = RequestCoordinator.RequestState.PAUSED;
                this.FlutterError.ToggleMessageCompanion();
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
            java.lang.Object r0 = r3.WakelockPlusApiCompanion
            monitor-enter(r0)
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = r3.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L15
            com.bumptech.glide.request.RequestCoordinator$RequestState r2 = com.bumptech.glide.request.RequestCoordinator.RequestState.RUNNING     // Catch: java.lang.Throwable -> L15
            if (r1 == r2) goto L12
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = r3.ColorUtils     // Catch: java.lang.Throwable -> L15
            com.bumptech.glide.request.RequestCoordinator$RequestState r2 = com.bumptech.glide.request.RequestCoordinator.RequestState.RUNNING     // Catch: java.lang.Throwable -> L15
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.ErrorRequestCoordinator.Messages_gKt():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    @Override // com.bumptech.glide.request.Request
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean WakelockPlusApi() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.WakelockPlusApiCompanion
            monitor-enter(r0)
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = r3.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L15
            com.bumptech.glide.request.RequestCoordinator$RequestState r2 = com.bumptech.glide.request.RequestCoordinator.RequestState.SUCCESS     // Catch: java.lang.Throwable -> L15
            if (r1 == r2) goto L12
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = r3.ColorUtils     // Catch: java.lang.Throwable -> L15
            com.bumptech.glide.request.RequestCoordinator$RequestState r2 = com.bumptech.glide.request.RequestCoordinator.RequestState.SUCCESS     // Catch: java.lang.Throwable -> L15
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.ErrorRequestCoordinator.WakelockPlusApi():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    @Override // com.bumptech.glide.request.Request
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessageCompanion() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.WakelockPlusApiCompanion
            monitor-enter(r0)
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = r3.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L14
            com.bumptech.glide.request.RequestCoordinator$RequestState r2 = com.bumptech.glide.request.RequestCoordinator.RequestState.CLEARED     // Catch: java.lang.Throwable -> L14
            if (r1 != r2) goto L11
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = r3.ColorUtils     // Catch: java.lang.Throwable -> L14
            com.bumptech.glide.request.RequestCoordinator$RequestState r2 = com.bumptech.glide.request.RequestCoordinator.RequestState.CLEARED     // Catch: java.lang.Throwable -> L14
            if (r1 != r2) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            monitor-exit(r0)
            return r1
        L14:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.ErrorRequestCoordinator.IsEnabledMessageCompanion():boolean");
    }

    @Override // com.bumptech.glide.request.Request
    public final boolean ColorUtilsCompanion(Request request) {
        if (!(request instanceof ErrorRequestCoordinator)) {
            return false;
        }
        ErrorRequestCoordinator errorRequestCoordinator = (ErrorRequestCoordinator) request;
        return this.IsEnabledMessage.ColorUtilsCompanion(errorRequestCoordinator.IsEnabledMessage) && this.FlutterError.ColorUtilsCompanion(errorRequestCoordinator.FlutterError);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean IsEnabledMessage(Request request) {
        boolean z;
        synchronized (this.WakelockPlusApiCompanion) {
            RequestCoordinator requestCoordinator = this.IsEnabledMessageCompanion;
            if (requestCoordinator == null || requestCoordinator.IsEnabledMessage(this)) {
                z = ToggleMessage(request);
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean IsEnabledMessageCompanion(Request request) {
        boolean z;
        synchronized (this.WakelockPlusApiCompanion) {
            RequestCoordinator requestCoordinator = this.IsEnabledMessageCompanion;
            if (requestCoordinator == null || requestCoordinator.IsEnabledMessageCompanion(this)) {
                z = ToggleMessage(request);
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean FlutterError(Request request) {
        boolean z;
        synchronized (this.WakelockPlusApiCompanion) {
            RequestCoordinator requestCoordinator = this.IsEnabledMessageCompanion;
            if (requestCoordinator == null || requestCoordinator.FlutterError(this)) {
                z = ToggleMessage(request);
            }
        }
        return z;
    }

    private boolean ToggleMessage(Request request) {
        return request.equals(this.IsEnabledMessage) || (this.ColorUtilsCompanion == RequestCoordinator.RequestState.FAILED && request.equals(this.FlutterError));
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
            java.lang.Object r0 = r2.WakelockPlusApiCompanion
            monitor-enter(r0)
            com.bumptech.glide.request.Request r1 = r2.IsEnabledMessage     // Catch: java.lang.Throwable -> L19
            boolean r1 = r1.IsEnabledMessage()     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L16
            com.bumptech.glide.request.Request r1 = r2.FlutterError     // Catch: java.lang.Throwable -> L19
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.ErrorRequestCoordinator.IsEnabledMessage():boolean");
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void Messages_gKt(Request request) {
        synchronized (this.WakelockPlusApiCompanion) {
            if (request.equals(this.IsEnabledMessage)) {
                this.ColorUtilsCompanion = RequestCoordinator.RequestState.SUCCESS;
            } else if (request.equals(this.FlutterError)) {
                this.ColorUtils = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.IsEnabledMessageCompanion;
            if (requestCoordinator != null) {
                requestCoordinator.Messages_gKt(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void ColorUtils(Request request) {
        synchronized (this.WakelockPlusApiCompanion) {
            if (!request.equals(this.FlutterError)) {
                this.ColorUtilsCompanion = RequestCoordinator.RequestState.FAILED;
                if (this.ColorUtils != RequestCoordinator.RequestState.RUNNING) {
                    this.ColorUtils = RequestCoordinator.RequestState.RUNNING;
                    this.FlutterError.FlutterError();
                }
                return;
            }
            this.ColorUtils = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.IsEnabledMessageCompanion;
            if (requestCoordinator != null) {
                requestCoordinator.ColorUtils(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final RequestCoordinator ColorUtilsCompanion() {
        RequestCoordinator requestCoordinatorColorUtilsCompanion;
        synchronized (this.WakelockPlusApiCompanion) {
            RequestCoordinator requestCoordinator = this.IsEnabledMessageCompanion;
            requestCoordinatorColorUtilsCompanion = requestCoordinator != null ? requestCoordinator.ColorUtilsCompanion() : this;
        }
        return requestCoordinatorColorUtilsCompanion;
    }
}
