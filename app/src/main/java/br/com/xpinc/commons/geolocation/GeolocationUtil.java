package br.com.xpinc.commons.geolocation;

import br.com.xpinc.commons.geolocation.model.GeolocationReport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\u00020\u00052\u0019\u0010\u0006\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u0002H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/geolocation/GeolocationUtil;", "", "Lkotlin/Function1;", "Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;", "Lkotlin/ParameterName;", "", "p0", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface GeolocationUtil {
    void IsEnabledMessage(Function1<? super GeolocationReport, Unit> p0);
}
