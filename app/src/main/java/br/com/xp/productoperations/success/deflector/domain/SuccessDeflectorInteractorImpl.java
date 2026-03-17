package br.com.xp.productoperations.success.deflector.domain;

import br.com.xp.productoperations.success.deflector.data.SuccessDeflectorRepository;
import br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationSection;
import br.com.xp.productoperations.success.deflector.domain.model.SuccessDeflectorVO;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractorImpl;", "Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractor;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepository;", "p1", "Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorMapper;", "p2", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "p3", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepository;Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorMapper;Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;)V", "Lio/reactivex/Single;", "Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationSection;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;", "FlutterError", "()Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;", "", "IsEnabledMessage", "()Ljava/lang/String;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "ColorUtilsCompanion", "Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepository;", "IsEnabledMessageCompanion", "Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorMapper;", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessDeflectorInteractorImpl implements SuccessDeflectorInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FirebaseRemoteConfig FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SuccessDeflectorRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SuccessViewInfo ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SuccessDeflectorMapper IsEnabledMessage;

    @Inject
    public SuccessDeflectorInteractorImpl(FirebaseRemoteConfig firebaseRemoteConfig, SuccessDeflectorRepository successDeflectorRepository, SuccessDeflectorMapper successDeflectorMapper, SuccessViewInfo successViewInfo) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(successDeflectorRepository, "");
        Intrinsics.checkNotNullParameter(successDeflectorMapper, "");
        Intrinsics.checkNotNullParameter(successViewInfo, "");
        this.FlutterError = firebaseRemoteConfig;
        this.IsEnabledMessageCompanion = successDeflectorRepository;
        this.IsEnabledMessage = successDeflectorMapper;
        this.ColorUtils = successViewInfo;
    }

    @Override // br.com.xp.productoperations.success.deflector.domain.SuccessDeflectorInteractor
    public final Single<AssetRecommendationSection> ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Single<AssetRecommendationSection> singleColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(IsEnabledMessage());
        int i4 = Messages_gKt + 15;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xp.productoperations.success.deflector.domain.SuccessDeflectorInteractor
    public final SuccessDeflectorVO FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SuccessDeflectorVO successDeflectorVOColorUtilsCompanion = SuccessDeflectorMapper.ColorUtilsCompanion(this.ColorUtils);
        int i4 = Messages_gKt + 33;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return successDeflectorVOColorUtilsCompanion;
    }

    @Override // br.com.xp.productoperations.success.deflector.domain.SuccessDeflectorInteractor
    public final String IsEnabledMessage() {
        String string;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            string = this.FlutterError.getString("funds_deflector_variant");
            Intrinsics.checkNotNullExpressionValue(string, "");
            int i3 = 47 / 0;
        } else {
            string = this.FlutterError.getString("funds_deflector_variant");
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        int i4 = WakelockPlusApi + 35;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 75;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
