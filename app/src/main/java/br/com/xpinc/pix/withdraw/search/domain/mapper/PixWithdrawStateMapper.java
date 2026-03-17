package br.com.xpinc.pix.withdraw.search.domain.mapper;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/mapper/PixWithdrawStateMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawState;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;)Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawStateMapper implements IMapper<PixWithdrawStateResponse, PixWithdrawState> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    @Inject
    public PixWithdrawStateMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ PixWithdrawState IsEnabledMessageCompanion(PixWithdrawStateResponse pixWithdrawStateResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        PixWithdrawStateResponse pixWithdrawStateResponse2 = pixWithdrawStateResponse;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(pixWithdrawStateResponse2);
            throw null;
        }
        PixWithdrawState pixWithdrawStateColorUtilsCompanion = ColorUtilsCompanion(pixWithdrawStateResponse2);
        int i3 = ColorUtilsCompanion + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return pixWithdrawStateColorUtilsCompanion;
        }
        throw null;
    }

    private static PixWithdrawState ColorUtilsCompanion(PixWithdrawStateResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PixWithdrawState pixWithdrawState = new PixWithdrawState(p0.getState(), p0.getName());
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawState;
        }
        throw null;
    }
}
