package br.com.xpinc.antifraud.util;

import br.com.xpinc.antifraud.data.models.DeviceInfoData;
import io.reactivex.Completable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\rH&¢\u0006\u0004\b\u000b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/antifraud/util/DeviceInfoHelper;", "", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "", "p0", "", "p1", "p2", "Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;", "ColorUtils", "(Ljava/lang/String;ILjava/lang/String;)Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;", "", "(Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;Z)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DeviceInfoHelper {
    DeviceInfoData ColorUtils(String p0, int p1, String p2);

    Completable ColorUtils(DeviceInfoData p0, boolean p1);

    Completable IsEnabledMessageCompanion();
}
