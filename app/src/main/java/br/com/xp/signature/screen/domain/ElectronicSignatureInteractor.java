package br.com.xp.signature.screen.domain;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.components.keyboard.model.KeyResponse;
import br.com.xp.signature.screen.data.service.mapper.KeyboardMapperKt;
import br.com.xp.signature.screen.domain.ElectronicSignatureContract;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014"}, d2 = {"Lbr/com/xp/signature/screen/domain/ElectronicSignatureInteractor;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IInteractor;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IRepository;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p1", "<init>", "(Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IRepository;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "Lio/reactivex/Single;", "", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/components/keyboard/model/Key;", "ColorUtilsCompanion", "", "ColorUtils", "()Z", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IRepository;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElectronicSignatureInteractor implements ElectronicSignatureContract.IInteractor {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;
    private final RemoteConfig ColorUtilsCompanion;
    private final ElectronicSignatureContract.IRepository IsEnabledMessage;

    @Inject
    public ElectronicSignatureInteractor(ElectronicSignatureContract.IRepository iRepository, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessage = iRepository;
        this.ColorUtilsCompanion = remoteConfig;
    }

    private static final Integer IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Integer num = (Integer) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.signature.screen.domain.ElectronicSignatureContract.IInteractor
    public final Single<Integer> IsEnabledMessage() {
        int i = 2 % 2;
        Single<Response<ResponseBody>> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(ColorUtils(), "XP.Intranet");
        final Function1 function1 = new Function1() { // from class: br.com.xp.signature.screen.domain.ElectronicSignatureInteractor$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Integer numM439$r8$lambda$hhU3WpDjvZIKB_rHhl4ney1MgA = ElectronicSignatureInteractor.m439$r8$lambda$hhU3WpDjvZIKB_rHhl4ney1MgA((Response) obj);
                if (i4 == 0) {
                    int i5 = 92 / 0;
                }
                int i6 = IsEnabledMessage + 103;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return numM439$r8$lambda$hhU3WpDjvZIKB_rHhl4ney1MgA;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xp.signature.screen.domain.ElectronicSignatureInteractor$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Integer num$r8$lambda$frejKvJNsZGZ4P3oWv336pjedA4 = ElectronicSignatureInteractor.$r8$lambda$frejKvJNsZGZ4P3oWv336pjedA4(function1, obj);
                if (i4 == 0) {
                    int i5 = 74 / 0;
                }
                return num$r8$lambda$frejKvJNsZGZ4P3oWv336pjedA4;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.Integer FlutterError(retrofit2.Response r3) throws java.lang.Exception {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.signature.screen.domain.ElectronicSignatureInteractor.IsEnabledMessageCompanion
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xp.signature.screen.domain.ElectronicSignatureInteractor.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r1 = r3.rawResponse
            int r1 = r1.code()
            r2 = 17350(0x43c6, float:2.4313E-41)
            if (r1 != r2) goto L63
            goto L2b
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r1 = r3.rawResponse
            int r1 = r1.code()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L63
        L2b:
            int r1 = br.com.xp.signature.screen.domain.ElectronicSignatureInteractor.IsEnabledMessageCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xp.signature.screen.domain.ElectronicSignatureInteractor.ColorUtils = r2
            int r1 = r1 % r0
            T r1 = r3.body
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "success"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L63
            int r1 = br.com.xp.signature.screen.domain.ElectronicSignatureInteractor.IsEnabledMessageCompanion
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xp.signature.screen.domain.ElectronicSignatureInteractor.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L5a
            int r3 = br.com.xp.signature.screen.domain.ElectronicSignatureInteractorKt.access$toResponseCode(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0 = 37
            int r0 = r0 / 0
            goto L62
        L5a:
            int r3 = br.com.xp.signature.screen.domain.ElectronicSignatureInteractorKt.access$toResponseCode(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L62:
            return r3
        L63:
            java.lang.Exception r3 = new java.lang.Exception
            java.lang.String r0 = "Could not send recover signature"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.signature.screen.domain.ElectronicSignatureInteractor.FlutterError(retrofit2.Response):java.lang.Integer");
    }

    private static final Pair IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pair;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.signature.screen.domain.ElectronicSignatureContract.IInteractor
    public final Single<Pair<Integer, List<Key>>> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<Response<List<KeyResponse>>> singleColorUtils = this.IsEnabledMessage.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xp.signature.screen.domain.ElectronicSignatureInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$zkt3IZzx0sgbX4ij2LvodL1rwqw = ElectronicSignatureInteractor.$r8$lambda$zkt3IZzx0sgbX4ij2LvodL1rwqw((Response) obj);
                int i5 = IsEnabledMessageCompanion + 17;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 41 / 0;
                }
                return pair$r8$lambda$zkt3IZzx0sgbX4ij2LvodL1rwqw;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xp.signature.screen.domain.ElectronicSignatureInteractor$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$hloTI3AxhyDkivwme3D6AIKYAko = ElectronicSignatureInteractor.$r8$lambda$hloTI3AxhyDkivwme3D6AIKYAko(function1, obj);
                int i5 = FlutterError + 55;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return pair$r8$lambda$hloTI3AxhyDkivwme3D6AIKYAko;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair ColorUtils(Response response) {
        Pair<Integer, List<Key>> pairIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            pairIsEnabledMessage = KeyboardMapperKt.IsEnabledMessage(response);
            int i3 = 87 / 0;
        } else {
            Intrinsics.checkNotNullParameter(response, "");
            pairIsEnabledMessage = KeyboardMapperKt.IsEnabledMessage(response);
        }
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pairIsEnabledMessage;
    }

    private boolean ColorUtils() {
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.ColorUtilsCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        Object objFromJson = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_enable_v2_digital_signature"));
                throw null;
            }
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_enable_v2_digital_signature"));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getLong("is_enable_v2_digital_signature");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            int i3 = ColorUtils + 41;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            remoteConfig.IsEnabledMessageCompanion().getDouble("is_enable_v2_digital_signature");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            remoteConfig.IsEnabledMessageCompanion().getString("is_enable_v2_digital_signature");
            int i5 = ColorUtils + 19;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("is_enable_v2_digital_signature");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/signature/screen/domain/ElectronicSignatureInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 59;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Pair $r8$lambda$zkt3IZzx0sgbX4ij2LvodL1rwqw(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtils = ColorUtils(response);
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pairColorUtils;
    }

    public static /* synthetic */ Pair $r8$lambda$hloTI3AxhyDkivwme3D6AIKYAko(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pairIsEnabledMessage;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$hhU3WpDjvZIKB_rHhl4ney-1MgA, reason: not valid java name */
    public static /* synthetic */ Integer m439$r8$lambda$hhU3WpDjvZIKB_rHhl4ney1MgA(Response response) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(response);
        }
        FlutterError(response);
        throw null;
    }

    public static /* synthetic */ Integer $r8$lambda$frejKvJNsZGZ4P3oWv336pjedA4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return numIsEnabledMessageCompanion;
    }
}
