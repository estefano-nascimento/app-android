package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationLandingPageMapper;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationLandingPageRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanActivationLandingPageRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationLandingPageRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationLandingPageMapper;", "p1", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationLandingPageMapper;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", "FlutterError", "()Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationLandingPageMapper;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationLandingPageRepositoryImpl implements RotativeLoanActivationLandingPageRepository {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RotativeLoanActivationLandingPageMapper ColorUtilsCompanion;
    private final RotativeLoanApi IsEnabledMessage;

    @Inject
    public RotativeLoanActivationLandingPageRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanActivationLandingPageMapper rotativeLoanActivationLandingPageMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageMapper, "");
        this.IsEnabledMessage = rotativeLoanApi;
        this.ColorUtilsCompanion = rotativeLoanActivationLandingPageMapper;
    }

    private static final RotativeLoanActivationLandingPageModel ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (RotativeLoanActivationLandingPageModel) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationLandingPageRepository
    public final Single<RotativeLoanActivationLandingPageModel> FlutterError() {
        int i = 2 % 2;
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.IsEnabledMessage.ColorUtilsCompanion());
        final RotativeLoanActivationLandingPageRepositoryImpl$getLandingPage$1 rotativeLoanActivationLandingPageRepositoryImpl$getLandingPage$1 = new RotativeLoanActivationLandingPageRepositoryImpl$getLandingPage$1(this.ColorUtilsCompanion);
        Single<RotativeLoanActivationLandingPageModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanActivationLandingPageRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModelIsEnabledMessage = RotativeLoanActivationLandingPageRepositoryImpl.IsEnabledMessage(rotativeLoanActivationLandingPageRepositoryImpl$getLandingPage$1, obj);
                int i5 = FlutterError + 27;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return rotativeLoanActivationLandingPageModelIsEnabledMessage;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
        return map;
    }

    public static /* synthetic */ RotativeLoanActivationLandingPageModel IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModelColorUtils = ColorUtils(function1, obj);
        int i3 = ColorUtilsCompanion + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanActivationLandingPageModelColorUtils;
    }
}
