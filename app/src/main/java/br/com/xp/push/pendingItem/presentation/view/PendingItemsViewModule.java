package br.com.xp.push.pendingItem.presentation.view;

import br.com.xp.push.pendingItem.domain.PendingItemsViewContract;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewModule;", "", "<init>", "()V", "Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewActivity;", "p0", "Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IView;", "FlutterError", "(Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewActivity;)Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IView;", "Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewPresenter;", "Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IPresenter;", "(Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewPresenter;)Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IPresenter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PendingItemsViewModule {
    @Binds
    public abstract PendingItemsViewContract.IPresenter FlutterError(PendingItemsViewPresenter p0);

    @Binds
    public abstract PendingItemsViewContract.IView FlutterError(PendingItemsViewActivity p0);
}
