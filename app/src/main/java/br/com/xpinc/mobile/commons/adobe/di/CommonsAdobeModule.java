package br.com.xpinc.mobile.commons.adobe.di;

import br.com.xpinc.mobile.commons.adobe.AdobeImpl;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.adobe.repository.AdobeRepository;
import br.com.xpinc.mobile.commons.adobe.repository.AdobeRepositoryImpl;
import dagger.Binds;
import dagger.Module;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/adobe/di/CommonsAdobeModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepositoryImpl;", "p0", "Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepositoryImpl;)Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepository;", "Lbr/com/xpinc/mobile/commons/adobe/AdobeImpl;", "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/adobe/AdobeImpl;)Lbr/com/xpinc/mobile/commons/adobe/IAdobe;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsAdobeModule {
    @Binds
    public abstract AdobeRepository IsEnabledMessage(AdobeRepositoryImpl p0);

    @Singleton
    @Binds
    public abstract IAdobe IsEnabledMessageCompanion(AdobeImpl p0);
}
