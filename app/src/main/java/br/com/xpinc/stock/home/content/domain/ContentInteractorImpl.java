package br.com.xpinc.stock.home.content.domain;

import br.com.xpinc.stock.home.content.data.ContentRepository;
import br.com.xpinc.stock.home.content.domain.model.Content;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/content/domain/ContentInteractorImpl;", "Lbr/com/xpinc/stock/home/content/domain/ContentInteractor;", "Lbr/com/xpinc/stock/home/content/data/ContentRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/content/data/ContentRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/content/domain/model/Content;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/stock/home/content/data/ContentRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContentInteractorImpl implements ContentInteractor {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ContentRepository IsEnabledMessageCompanion;

    @Inject
    public ContentInteractorImpl(ContentRepository contentRepository) {
        Intrinsics.checkNotNullParameter(contentRepository, "");
        this.IsEnabledMessageCompanion = contentRepository;
    }

    @Override // br.com.xpinc.stock.home.content.domain.ContentInteractor
    public final Single<Content> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Single<Content> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        int i4 = FlutterError + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return singleFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
