package br.com.xpinc.mobile.commons.flutter.configuration.exception;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/configuration/exception/FlutterInitialRouteNotSpecifiedException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterInitialRouteNotSpecifiedException extends Exception {
    public FlutterInitialRouteNotSpecifiedException() {
        super("Initial Route needed but not specified. Please Supply a Flutter Initial Route, and try again.");
    }
}
