package br.com.xp.productfilterrepository.data;

import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.mapper.DynamicMapperKt;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JO\u0010\u000e\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\u000b0\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0010\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\u000b0\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/productfilterrepository/data/WealthProductFilterRepositoryImpl;", "Lbr/com/xp/productfilterrepository/data/WealthProductFilterRepository;", "Lbr/com/xp/productfilterrepository/data/WealthProductFiltersService;", "p0", "", "p1", "<init>", "(Lbr/com/xp/productfilterrepository/data/WealthProductFiltersService;I)V", "", "p2", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lretrofit2/Response;", "ColorUtils", "(Lretrofit2/Response;)Lkotlin/Pair;", "Lbr/com/xp/productfilterrepository/data/WealthProductFiltersService;", "ColorUtilsCompanion", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WealthProductFilterRepositoryImpl implements WealthProductFilterRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private final WealthProductFiltersService FlutterError;

    @Inject
    public WealthProductFilterRepositoryImpl(WealthProductFiltersService wealthProductFiltersService, int i) {
        Intrinsics.checkNotNullParameter(wealthProductFiltersService, "");
        this.FlutterError = wealthProductFiltersService;
        this.IsEnabledMessageCompanion = i;
    }

    private static final Pair IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xp.productfilterrepository.data.WealthProductFilterRepository
    public final Single<Pair<Boolean, SimpleVO>> IsEnabledMessageCompanion(String p0, String p1, String p2) {
        int i = 2 % 2;
        Single<Response<SimpleVO>> singleColorUtils = this.FlutterError.ColorUtils(String.valueOf(this.IsEnabledMessageCompanion), p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productfilterrepository.data.WealthProductFilterRepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$mOSP4aXCV2bHe6UYZtzM6JklwD4 = WealthProductFilterRepositoryImpl.$r8$lambda$mOSP4aXCV2bHe6UYZtzM6JklwD4(this.IsEnabledMessage, (Response) obj);
                int i5 = ColorUtils + 21;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return pair$r8$lambda$mOSP4aXCV2bHe6UYZtzM6JklwD4;
                }
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xp.productfilterrepository.data.WealthProductFilterRepositoryImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                Pair pair$r8$lambda$MZzVQjflBEFqbH0tW0UBtRGlO5w;
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    pair$r8$lambda$MZzVQjflBEFqbH0tW0UBtRGlO5w = WealthProductFilterRepositoryImpl.$r8$lambda$MZzVQjflBEFqbH0tW0UBtRGlO5w(function1, obj);
                    int i4 = 52 / 0;
                } else {
                    pair$r8$lambda$MZzVQjflBEFqbH0tW0UBtRGlO5w = WealthProductFilterRepositoryImpl.$r8$lambda$MZzVQjflBEFqbH0tW0UBtRGlO5w(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 35;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return pair$r8$lambda$MZzVQjflBEFqbH0tW0UBtRGlO5w;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Pair IsEnabledMessage(WealthProductFilterRepositoryImpl wealthProductFilterRepositoryImpl, Response response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(wealthProductFilterRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        SimpleVO simpleVO = (SimpleVO) response.body;
        if (simpleVO != null) {
            int i2 = ColorUtils + 31;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            DynamicMapperKt.FlutterError(simpleVO);
            int i4 = ColorUtils + 103;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return ColorUtils(response);
    }

    private static final Pair ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ColorUtils + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return pair;
    }

    @Override // br.com.xp.productfilterrepository.data.WealthProductFilterRepository
    public final Single<Pair<Boolean, SimpleVO>> FlutterError(String p0, String p1) {
        int i = 2 % 2;
        Single<Response<SimpleVO>> singleColorUtils = this.FlutterError.ColorUtils(String.valueOf(this.IsEnabledMessageCompanion), p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productfilterrepository.data.WealthProductFilterRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Pair pairM234$r8$lambda$tyhru4UIALQBG75dfn73bIyxco = WealthProductFilterRepositoryImpl.m234$r8$lambda$tyhru4UIALQBG75dfn73bIyxco(this.ColorUtilsCompanion, (Response) obj);
                int i5 = ColorUtils + 25;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return pairM234$r8$lambda$tyhru4UIALQBG75dfn73bIyxco;
                }
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xp.productfilterrepository.data.WealthProductFilterRepositoryImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pairM233$r8$lambda$hJpBqKUnbk8L7rzc6FCCl9zNGs = WealthProductFilterRepositoryImpl.m233$r8$lambda$hJpBqKUnbk8L7rzc6FCCl9zNGs(function1, obj);
                int i5 = IsEnabledMessageCompanion + 35;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return pairM233$r8$lambda$hJpBqKUnbk8L7rzc6FCCl9zNGs;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Pair FlutterError(WealthProductFilterRepositoryImpl wealthProductFilterRepositoryImpl, Response response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(wealthProductFilterRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        SimpleVO simpleVO = (SimpleVO) response.body;
        if (simpleVO != null) {
            int i2 = IsEnabledMessage + 39;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            DynamicMapperKt.FlutterError(simpleVO);
        }
        Pair<Boolean, SimpleVO> pairColorUtils = ColorUtils(response);
        int i4 = IsEnabledMessage + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pairColorUtils;
        }
        throw null;
    }

    private static Pair<Boolean, SimpleVO> ColorUtils(Response<SimpleVO> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsSuccessful = p0.rawResponse.isSuccessful();
        SimpleVO simpleVO = p0.body;
        if (simpleVO == null) {
            simpleVO = new SimpleVO("", "", null);
        }
        Pair<Boolean, SimpleVO> pair = new Pair<>(Boolean.valueOf(zIsSuccessful), simpleVO);
        int i4 = IsEnabledMessage + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
        return pair;
    }

    /* JADX INFO: renamed from: $r8$lambda$tyhru4UIALQBG75-dfn73bIyxco, reason: not valid java name */
    public static /* synthetic */ Pair m234$r8$lambda$tyhru4UIALQBG75dfn73bIyxco(WealthProductFilterRepositoryImpl wealthProductFilterRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(wealthProductFilterRepositoryImpl, response);
            throw null;
        }
        Pair pairFlutterError = FlutterError(wealthProductFilterRepositoryImpl, response);
        int i3 = IsEnabledMessage + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return pairFlutterError;
    }

    public static /* synthetic */ Pair $r8$lambda$mOSP4aXCV2bHe6UYZtzM6JklwD4(WealthProductFilterRepositoryImpl wealthProductFilterRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessage = IsEnabledMessage(wealthProductFilterRepositoryImpl, response);
        int i4 = IsEnabledMessage + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pairIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$hJpBqKUnbk8L7rz-c6FCCl9zNGs, reason: not valid java name */
    public static /* synthetic */ Pair m233$r8$lambda$hJpBqKUnbk8L7rzc6FCCl9zNGs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtils = ColorUtils(function1, obj);
        int i4 = IsEnabledMessage + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pairColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$MZzVQjflBEFqbH0tW0UBtRGlO5w(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = IsEnabledMessage + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pairIsEnabledMessageCompanion;
        }
        throw null;
    }
}
