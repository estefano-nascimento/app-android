package br.com.xp.productoperations.success.deflector.data;

import br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationSection;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.firebase.firestore.DocumentSnapshot;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepositoryImpl;", "Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepository;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/firestore/IFirestore;)V", "", "Lio/reactivex/Single;", "Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationSection;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessDeflectorRepositoryImpl implements SuccessDeflectorRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IFirestore IsEnabledMessageCompanion;

    @Inject
    public SuccessDeflectorRepositoryImpl(IFirestore iFirestore) {
        Intrinsics.checkNotNullParameter(iFirestore, "");
        this.IsEnabledMessageCompanion = iFirestore;
    }

    private static final AssetRecommendationSection ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AssetRecommendationSection assetRecommendationSection = (AssetRecommendationSection) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return assetRecommendationSection;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.success.deflector.data.SuccessDeflectorRepository
    public final Single<AssetRecommendationSection> ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<DocumentSnapshot> singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils("xpFunds/fundsDeflector");
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.success.deflector.data.SuccessDeflectorRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AssetRecommendationSection assetRecommendationSection$r8$lambda$6vgiQlNPkCl1yS1TtCz5qv2wurg = SuccessDeflectorRepositoryImpl.$r8$lambda$6vgiQlNPkCl1yS1TtCz5qv2wurg(p0, (DocumentSnapshot) obj);
                int i5 = ColorUtils + 65;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return assetRecommendationSection$r8$lambda$6vgiQlNPkCl1yS1TtCz5qv2wurg;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xp.productoperations.success.deflector.data.SuccessDeflectorRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    SuccessDeflectorRepositoryImpl.m329$r8$lambda$9ruSVEj_BqaQoJm91P0MeYxqMo(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AssetRecommendationSection assetRecommendationSectionM329$r8$lambda$9ruSVEj_BqaQoJm91P0MeYxqMo = SuccessDeflectorRepositoryImpl.m329$r8$lambda$9ruSVEj_BqaQoJm91P0MeYxqMo(function1, obj);
                int i4 = IsEnabledMessageCompanion + 47;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return assetRecommendationSectionM329$r8$lambda$9ruSVEj_BqaQoJm91P0MeYxqMo;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final AssetRecommendationSection IsEnabledMessage(String str, DocumentSnapshot documentSnapshot) {
        Object obj;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(documentSnapshot, "");
        Map<String, Object> data = documentSnapshot.getData();
        if (data != null) {
            obj = data.get(str);
            int i2 = ColorUtilsCompanion + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        } else {
            int i4 = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            obj = null;
        }
        Object objConvertValue = new ObjectMapper().convertValue(obj, (Class<Object>) AssetRecommendationSection.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationSection");
        }
        int i6 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return (AssetRecommendationSection) objConvertValue;
    }

    static {
        int i = ColorUtils + 39;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$9ruSVEj_BqaQoJm91P-0MeYxqMo, reason: not valid java name */
    public static /* synthetic */ AssetRecommendationSection m329$r8$lambda$9ruSVEj_BqaQoJm91P0MeYxqMo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AssetRecommendationSection assetRecommendationSectionColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return assetRecommendationSectionColorUtilsCompanion;
    }

    public static /* synthetic */ AssetRecommendationSection $r8$lambda$6vgiQlNPkCl1yS1TtCz5qv2wurg(String str, DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AssetRecommendationSection assetRecommendationSectionIsEnabledMessage = IsEnabledMessage(str, documentSnapshot);
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
        return assetRecommendationSectionIsEnabledMessage;
    }
}
