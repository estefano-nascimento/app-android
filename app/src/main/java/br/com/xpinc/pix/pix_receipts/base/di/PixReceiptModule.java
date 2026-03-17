package br.com.xpinc.pix.pix_receipts.base.di;

import br.com.xpinc.pix.pix_receipts.base.data.IPixReceiptRepository;
import br.com.xpinc.pix.pix_receipts.base.data.PixReceiptRepository;
import br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractor;
import br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor;
import br.com.xpinc.pix.pix_receipts.base.presentation.IPixReceiptUIModel;
import br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/base/di/PixReceiptModule;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_receipts/base/domain/PixReceiptInteractor;", "p0", "Lbr/com/xpinc/pix/pix_receipts/base/domain/IPixReceiptInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/pix/pix_receipts/base/domain/PixReceiptInteractor;)Lbr/com/xpinc/pix/pix_receipts/base/domain/IPixReceiptInteractor;", "Lbr/com/xpinc/pix/pix_receipts/base/presentation/PixReceiptUIModel;", "Lbr/com/xpinc/pix/pix_receipts/base/presentation/IPixReceiptUIModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/pix/pix_receipts/base/presentation/PixReceiptUIModel;)Lbr/com/xpinc/pix/pix_receipts/base/presentation/IPixReceiptUIModel;", "Lbr/com/xpinc/pix/pix_receipts/base/data/PixReceiptRepository;", "Lbr/com/xpinc/pix/pix_receipts/base/data/IPixReceiptRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_receipts/base/data/PixReceiptRepository;)Lbr/com/xpinc/pix/pix_receipts/base/data/IPixReceiptRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixReceiptModule {
    @Binds
    public abstract IPixReceiptUIModel ColorUtilsCompanion(PixReceiptUIModel p0);

    @Binds
    public abstract IPixReceiptInteractor IsEnabledMessage(PixReceiptInteractor p0);

    @Binds
    public abstract IPixReceiptRepository IsEnabledMessageCompanion(PixReceiptRepository p0);
}
