package br.com.xp.push.pendingItem.fragments.html.presentation;

import br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract;
import br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewInteractor;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewModule;", "", "<init>", "()V", "Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewPresenter;", "p0", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IPresenter;", "ColorUtils", "(Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewPresenter;)Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewInteractor;)Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IView;", "(Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewFragment;)Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class HtmlViewModule {
    @Binds
    public abstract HtmlViewContract.IPresenter ColorUtils(HtmlViewPresenter p0);

    @Binds
    public abstract HtmlViewContract.IView ColorUtils(HtmlViewFragment p0);

    @Binds
    public abstract HtmlViewContract.IInteractor IsEnabledMessageCompanion(HtmlViewInteractor p0);
}
