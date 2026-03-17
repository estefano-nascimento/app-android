package androidx.view;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.Api26Impl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/lifecycle/Api26Impl;", "", "<init>", "()V", "Ljava/time/Duration;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "", "toMillis", "(Ljava/time/Duration;)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0301Api26Impl {
    public static final C0301Api26Impl INSTANCE = new C0301Api26Impl();

    private C0301Api26Impl() {
    }

    public final long toMillis(Duration timeout) {
        Intrinsics.checkNotNullParameter(timeout, "");
        return timeout.toMillis();
    }
}
