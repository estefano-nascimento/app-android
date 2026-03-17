package br.com.xp.signature.modal.domain;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.components.keyboard.model.KeyResponse;
import br.com.xp.signature.modal.data.service.mapper.KeyboardMapperKt;
import br.com.xp.signature.modal.domain.SignatureContract;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/signature/modal/domain/SignatureInteractor;", "Lbr/com/xp/signature/modal/domain/SignatureContract$IInteractor;", "Lbr/com/xp/signature/modal/domain/SignatureContract$IRepository;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p1", "<init>", "(Lbr/com/xp/signature/modal/domain/SignatureContract$IRepository;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "", "Lbr/com/xp/components/keyboard/model/Key;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xp/signature/modal/domain/SignatureContract$IRepository;", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignatureInteractor implements SignatureContract.IInteractor {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final RemoteConfig ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SignatureContract.IRepository ColorUtilsCompanion;

    @Inject
    public SignatureInteractor(SignatureContract.IRepository iRepository, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.ColorUtilsCompanion = iRepository;
        this.ColorUtils = remoteConfig;
    }

    private static final Integer IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Integer) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Integer IsEnabledMessage(Response response) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.code() == 200) {
            int i4 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if (!(!Intrinsics.areEqual(String.valueOf(response.body), FirebaseAnalytics.Param.SUCCESS))) {
                int i6 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return Integer.valueOf(SignatureInteractorKt.access$toResponseCode(response));
                }
                int i7 = 72 / 0;
                return Integer.valueOf(SignatureInteractorKt.access$toResponseCode(response));
            }
        }
        throw new Exception("Could not send recover signature");
    }

    private static final Pair ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i3 = 51 / 0;
        return pair;
    }

    @Override // br.com.xp.signature.modal.domain.SignatureContract.IInteractor
    public final Single<Pair<Integer, List<Key>>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<Response<List<KeyResponse>>> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.signature.modal.domain.SignatureInteractor$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$30irxaUaJOCVuLm4gYCxEFChIqU = SignatureInteractor.$r8$lambda$30irxaUaJOCVuLm4gYCxEFChIqU((Response) obj);
                if (i4 == 0) {
                    int i5 = 58 / 0;
                }
                return pair$r8$lambda$30irxaUaJOCVuLm4gYCxEFChIqU;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xp.signature.modal.domain.SignatureInteractor$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$CoaDldJ8p3VDs9lkHVja_ZiSWjE = SignatureInteractor.$r8$lambda$CoaDldJ8p3VDs9lkHVja_ZiSWjE(function1, obj);
                int i5 = IsEnabledMessage + 73;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return pair$r8$lambda$CoaDldJ8p3VDs9lkHVja_ZiSWjE;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            KeyboardMapperKt.IsEnabledMessageCompanion(response);
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, List<Key>> pairIsEnabledMessageCompanion = KeyboardMapperKt.IsEnabledMessageCompanion(response);
        int i3 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return pairIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/signature/modal/domain/SignatureInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 89;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Integer $r8$lambda$pHHRt2BXjyDdoRbOzZ2PHFAuIdQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return numIsEnabledMessage;
    }

    public static /* synthetic */ Integer $r8$lambda$bozvzLf2SNu3iEeI_xPgm3ca_Pg(Response response) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessage = IsEnabledMessage(response);
        int i4 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return numIsEnabledMessage;
    }

    public static /* synthetic */ Pair $r8$lambda$CoaDldJ8p3VDs9lkHVja_ZiSWjE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        int i5 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return pairColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$30irxaUaJOCVuLm4gYCxEFChIqU(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(response);
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return pairColorUtilsCompanion;
    }
}
