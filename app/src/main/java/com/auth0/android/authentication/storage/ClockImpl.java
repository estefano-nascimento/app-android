package com.auth0.android.authentication.storage;

import com.auth0.android.util.Clock;

/* JADX INFO: loaded from: classes9.dex */
final class ClockImpl implements Clock {
    ClockImpl() {
    }

    @Override // com.auth0.android.util.Clock
    public final long FlutterError() {
        return System.currentTimeMillis();
    }
}
