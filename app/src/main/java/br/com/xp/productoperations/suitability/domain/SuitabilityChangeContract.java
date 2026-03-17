package br.com.xp.productoperations.suitability.domain;

import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005"}, d2 = {"Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract;", "", "IView", "IPresenter", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SuitabilityChangeContract {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH&¢\u0006\u0004\b\b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;)V", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOption;", "ColorUtils", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOption;)V", "", "", "(I)Ljava/lang/String;", "IsEnabledMessage", "(Ljava/lang/String;)V", "()V", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        String ColorUtils(int p0);

        void ColorUtils(SuitabilityInfoOption p0);

        void FlutterError();

        void IsEnabledMessage();

        void IsEnabledMessage(String p0);

        void IsEnabledMessageCompanion(SuitabilityInfo p0);

        void IsEnabledMessageCompanion(SuitabilityInfoOption p0);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0006\u0010\nJ;\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0006\u0010\u0010"}, d2 = {"Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;", "", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOption;", "p0", "", "ColorUtilsCompanion", "(Ljava/util/List;)V", "", "p1", "(ZZ)V", "", "", "p2", "p3", "p4", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
        void ColorUtilsCompanion(String p0, String p1, double p2, String p3, String p4);

        void ColorUtilsCompanion(List<SuitabilityInfoOption> p0);

        void ColorUtilsCompanion(boolean p0, boolean p1);

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            public static /* synthetic */ void ColorUtilsCompanion$default(IPresenter iPresenter, String str, String str2, double d, String str3, String str4, int i, Object obj) {
                String str5;
                int i2 = 2 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachView");
                }
                int i3 = IsEnabledMessageCompanion + 71;
                int i4 = i3 % 128;
                ColorUtils = i4;
                if (i3 % 2 == 0 ? (i & 16) == 0 : (i & 37) == 0) {
                    str5 = str4;
                } else {
                    int i5 = i4 + 115;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    str5 = null;
                }
                iPresenter.ColorUtilsCompanion(str, str2, d, str3, str5);
                int i7 = IsEnabledMessageCompanion + 7;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JM\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IInteractor;", "", "", "p0", "p1", "", "p2", "p3", "p4", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Single<Pair<Integer, SuitabilityInfo>> FlutterError(String p0, String p1, double p2, String p3, String p4);

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            public static /* synthetic */ Single FlutterError$default(IInteractor iInteractor, String str, String str2, double d, String str3, String str4, int i, Object obj) {
                String str5;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                int i4 = i3 % 128;
                FlutterError = i4;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    obj2.hashCode();
                    throw null;
                }
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSuitabilityInfo");
                }
                if ((i & 16) != 0) {
                    int i5 = i4 + 111;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    str5 = null;
                } else {
                    str5 = str4;
                }
                Single<Pair<Integer, SuitabilityInfo>> singleFlutterError = iInteractor.FlutterError(str, str2, d, str3, str5);
                int i7 = IsEnabledMessageCompanion + 101;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    return singleFlutterError;
                }
                obj2.hashCode();
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\bH&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IRepository;", "", "", "p0", "", "p1", "p2", "p3", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<Boolean> ColorUtilsCompanion();

        Single<Response<SuitabilityInfoResponse>> IsEnabledMessageCompanion(String p0, double p1, String p2, String p3);

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            public static /* synthetic */ Single IsEnabledMessageCompanion$default(IRepository iRepository, String str, double d, String str2, String str3, int i, Object obj) {
                String str4;
                int i2 = 2 % 2;
                int i3 = FlutterError;
                int i4 = i3 + 115;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSuitabilityInfo");
                }
                if ((i & 8) != 0) {
                    int i5 = i3 + 101;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 83 / 0;
                    }
                    str4 = null;
                } else {
                    str4 = str3;
                }
                return iRepository.IsEnabledMessageCompanion(str, d, str2, str4);
            }
        }
    }
}
