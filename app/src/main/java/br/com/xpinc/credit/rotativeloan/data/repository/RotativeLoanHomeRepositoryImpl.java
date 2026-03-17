package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanHomeMapper;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanHomeRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanHomeRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanHomeRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanHomeMapper;", "p1", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanHomeMapper;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;", "FlutterError", "()Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanHomeMapper;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanHomeRepositoryImpl implements RotativeLoanHomeRepository {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanApi IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RotativeLoanHomeMapper ColorUtils;

    @Inject
    public RotativeLoanHomeRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanHomeMapper rotativeLoanHomeMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanHomeMapper, "");
        this.IsEnabledMessageCompanion = rotativeLoanApi;
        this.ColorUtils = rotativeLoanHomeMapper;
    }

    private static final RotativeLoanHomeModel FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RotativeLoanHomeModel rotativeLoanHomeModel = (RotativeLoanHomeModel) function1.invoke(obj);
        int i3 = FlutterError + 9;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return rotativeLoanHomeModel;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanHomeRepository
    public final Single<RotativeLoanHomeModel> FlutterError() {
        int i = 2 % 2;
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final RotativeLoanHomeRepositoryImpl$getHome$1 rotativeLoanHomeRepositoryImpl$getHome$1 = new RotativeLoanHomeRepositoryImpl$getHome$1(this.ColorUtils);
        Single<RotativeLoanHomeModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanHomeRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanHomeRepositoryImpl.IsEnabledMessageCompanion(rotativeLoanHomeRepositoryImpl$getHome$1, obj);
                    throw null;
                }
                RotativeLoanHomeModel rotativeLoanHomeModelIsEnabledMessageCompanion = RotativeLoanHomeRepositoryImpl.IsEnabledMessageCompanion(rotativeLoanHomeRepositoryImpl$getHome$1, obj);
                int i4 = ColorUtils + 69;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 80 / 0;
                }
                return rotativeLoanHomeModelIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    public static /* synthetic */ RotativeLoanHomeModel IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeModel rotativeLoanHomeModelFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtils + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanHomeModelFlutterError;
    }
}
