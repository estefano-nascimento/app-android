package br.com.xpinc.finance.financecomponents.otp;

import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078'X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00078'X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/otp/IOtpCommand;", "", "Lkotlin/Function0;", "", "p0", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessageCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "IsEnabledMessageCompanion", "", "WakelockPlusApiCodec", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IOtpCommand {
    void IsEnabledMessage(Function0<Unit> p0);

    SingleLiveEvent<Unit> ToggleMessageCompanion();

    SingleLiveEvent<Long> WakelockPlusApiCodec();
}
