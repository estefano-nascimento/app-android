package br.com.xpinc.mobile.commons.documentfile.data.di;

import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepository;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl;
import dagger.Binds;
import dagger.Module;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/documentfile/data/di/CommonsDocumentFileModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepositoryImpl;", "p0", "Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepositoryImpl;)Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsDocumentFileModule {
    @Singleton
    @Binds
    public abstract DocumentFileRepository IsEnabledMessageCompanion(DocumentFileRepositoryImpl p0);
}
