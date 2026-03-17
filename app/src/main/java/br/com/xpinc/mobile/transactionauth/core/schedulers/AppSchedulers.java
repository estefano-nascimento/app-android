package br.com.xpinc.mobile.transactionauth.core.schedulers;

import io.reactivex.Scheduler;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0005\u001a\u00020\u00028\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/core/schedulers/AppSchedulers;", "", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "()Lio/reactivex/Scheduler;", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppSchedulers {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Scheduler IsEnabledMessageCompanion;

    public final Scheduler FlutterError() {
        Scheduler scheduler;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            scheduler = this.IsEnabledMessageCompanion;
            int i4 = 94 / 0;
        } else {
            scheduler = this.IsEnabledMessageCompanion;
        }
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return scheduler;
        }
        throw null;
    }

    public final Scheduler IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Scheduler scheduler = this.IsEnabledMessage;
        int i4 = i2 + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return scheduler;
    }
}
