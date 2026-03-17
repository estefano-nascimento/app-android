package br.com.xpinc.commons.xpuzzle.extracontent.data;

import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentRepositoryImpl;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentRepository;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentService;", "p0", "<init>", "(Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExtraContentRepositoryImpl implements ExtraContentRepository {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final ExtraContentService IsEnabledMessage;

    @Inject
    public ExtraContentRepositoryImpl(ExtraContentService extraContentService) {
        Intrinsics.checkNotNullParameter(extraContentService, "");
        this.IsEnabledMessage = extraContentService;
    }

    @Override // br.com.xpinc.commons.xpuzzle.extracontent.data.ExtraContentRepository
    public final Single<XPuzzleVO> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<XPuzzleVO> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(p0);
        int i4 = ColorUtilsCompanion + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return singleColorUtilsCompanion;
    }
}
