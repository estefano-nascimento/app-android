package br.com.xp.signature.forget.domain;

import br.com.xp.signature.forget.domain.ForgotSignatureContract;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011"}, d2 = {"Lbr/com/xp/signature/forget/domain/ForgotSignatureInteractor;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IInteractor;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IRepository;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p1", "<init>", "(Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IRepository;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "Lio/reactivex/Single;", "", "FlutterError", "()Lio/reactivex/Single;", "", "IsEnabledMessage", "()Z", "ColorUtilsCompanion", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IRepository;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ForgotSignatureInteractor implements ForgotSignatureContract.IInteractor {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ForgotSignatureContract.IRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfig ColorUtils;

    @Inject
    public ForgotSignatureInteractor(ForgotSignatureContract.IRepository iRepository, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessage = iRepository;
        this.ColorUtils = remoteConfig;
    }

    private static final Integer IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Integer) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xp.signature.forget.domain.ForgotSignatureContract.IInteractor
    public final Single<Integer> FlutterError() {
        int i = 2 % 2;
        Single<Response<ResponseBody>> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(IsEnabledMessage(), "XP.Intranet");
        final Function1 function1 = new Function1() { // from class: br.com.xp.signature.forget.domain.ForgotSignatureInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                ColorUtils = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    return ForgotSignatureInteractor.$r8$lambda$l54jAJzKjPNo8mGlNKon1Q1v7fs(response);
                }
                ForgotSignatureInteractor.$r8$lambda$l54jAJzKjPNo8mGlNKon1Q1v7fs(response);
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xp.signature.forget.domain.ForgotSignatureInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Integer numM428$r8$lambda$vnNhjjhsQlxJTkLbb1But6cIlo = ForgotSignatureInteractor.m428$r8$lambda$vnNhjjhsQlxJTkLbb1But6cIlo(function1, obj);
                int i5 = FlutterError + 115;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return numM428$r8$lambda$vnNhjjhsQlxJTkLbb1But6cIlo;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Integer FlutterError(Response response) throws Exception {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.code() == 200) {
            int i2 = FlutterError + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (Intrinsics.areEqual(String.valueOf(response.body), FirebaseAnalytics.Param.SUCCESS)) {
                int i4 = FlutterError + 53;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Integer numValueOf = Integer.valueOf(ForgotSignatureInteractorKt.access$toResponseCode(response));
                int i6 = ColorUtils + 39;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return numValueOf;
            }
        }
        throw new Exception("Could not send recover signature");
    }

    private boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        Object objValueOf = null;
        if (i2 % 2 == 0) {
            Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(Boolean.class), Reflection.getOrCreateKotlinClass(Boolean.TYPE));
            objValueOf.hashCode();
            throw null;
        }
        RemoteConfig remoteConfig = this.ColorUtils;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objValueOf = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_enable_v2_digital_signature"));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getLong("is_enable_v2_digital_signature");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            int i3 = ColorUtils + 87;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("is_enable_v2_digital_signature");
                objValueOf.hashCode();
                throw null;
            }
            remoteConfig.IsEnabledMessageCompanion().getDouble("is_enable_v2_digital_signature");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            remoteConfig.IsEnabledMessageCompanion().getString("is_enable_v2_digital_signature");
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("is_enable_v2_digital_signature");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objValueOf = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        }
        Boolean bool = (Boolean) objValueOf;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/signature/forget/domain/ForgotSignatureInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 79;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Integer $r8$lambda$l54jAJzKjPNo8mGlNKon1Q1v7fs(Response response) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Integer numFlutterError = FlutterError(response);
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return numFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$-vnNhjjhsQlxJTkLbb1But6cIlo, reason: not valid java name */
    public static /* synthetic */ Integer m428$r8$lambda$vnNhjjhsQlxJTkLbb1But6cIlo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        int i5 = FlutterError + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return numIsEnabledMessageCompanion;
    }
}
