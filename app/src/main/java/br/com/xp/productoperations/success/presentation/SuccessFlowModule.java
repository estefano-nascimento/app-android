package br.com.xp.productoperations.success.presentation;

import br.com.xp.productoperations.success.domain.SuccessFlowContract;
import br.com.xp.productoperations.success.domain.SuccessFlowInteractor;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/productoperations/success/presentation/SuccessFlowModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/success/presentation/SuccessFlowPresenter;", "p0", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IPresenter;", "ColorUtils", "(Lbr/com/xp/productoperations/success/presentation/SuccessFlowPresenter;)Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IPresenter;", "Lbr/com/xp/productoperations/success/presentation/SuccessActivity;", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IView;", "ColorUtilsCompanion", "(Lbr/com/xp/productoperations/success/presentation/SuccessActivity;)Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IView;", "Lbr/com/xp/productoperations/success/domain/SuccessFlowInteractor;", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IInteractor;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/success/domain/SuccessFlowInteractor;)Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IInteractor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class SuccessFlowModule {
    @Binds
    public abstract SuccessFlowContract.IPresenter ColorUtils(SuccessFlowPresenter p0);

    @Binds
    public abstract SuccessFlowContract.IView ColorUtilsCompanion(SuccessActivity p0);

    @Binds
    public abstract SuccessFlowContract.IInteractor IsEnabledMessage(SuccessFlowInteractor p0);
}
