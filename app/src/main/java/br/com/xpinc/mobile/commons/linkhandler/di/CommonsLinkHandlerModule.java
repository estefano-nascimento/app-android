package br.com.xpinc.mobile.commons.linkhandler.di;

import br.com.xpinc.mobile.commons.linkhandler.OptionsLink;
import br.com.xpinc.mobile.commons.linkhandler.domain.AppLinkOptionsLinkDefault;
import br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandler;
import br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/linkhandler/di/CommonsLinkHandlerModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandlerImpl;", "p0", "Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandler;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandlerImpl;)Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandler;", "Lbr/com/xpinc/mobile/commons/linkhandler/domain/AppLinkOptionsLinkDefault;", "Lbr/com/xpinc/mobile/commons/linkhandler/OptionsLink;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/linkhandler/domain/AppLinkOptionsLinkDefault;)Lbr/com/xpinc/mobile/commons/linkhandler/OptionsLink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsLinkHandlerModule {
    @Binds
    @IntoSet
    public abstract OptionsLink IsEnabledMessage(AppLinkOptionsLinkDefault p0);

    @Binds
    public abstract LinkHandler IsEnabledMessageCompanion(LinkHandlerImpl p0);
}
