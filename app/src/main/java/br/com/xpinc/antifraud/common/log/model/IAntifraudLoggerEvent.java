package br.com.xpinc.antifraud.common.log.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "", "", "message", "Lbr/com/xpinc/antifraud/common/log/model/AntifraudEventTypeEnum;", "type", "", "logEvent", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/common/log/model/AntifraudEventTypeEnum;)V", "flow", "setFlow", "(Ljava/lang/String;)Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IAntifraudLoggerEvent {
    void logEvent(String message, AntifraudEventTypeEnum type);

    IAntifraudLoggerEvent setFlow(String flow);
}
