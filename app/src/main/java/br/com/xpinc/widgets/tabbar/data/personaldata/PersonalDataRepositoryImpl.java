package br.com.xpinc.widgets.tabbar.data.personaldata;

import br.com.xpinc.widgets.tabbar.data.model.PersonalDataDependencies;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataRepositoryImpl;", "Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataRepository;", "Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataService;", "p0", "<init>", "(Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataService;)V", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PersonalDataRepositoryImpl implements PersonalDataRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PersonalDataService IsEnabledMessage;

    @Inject
    public PersonalDataRepositoryImpl(PersonalDataService personalDataService) {
        Intrinsics.checkNotNullParameter(personalDataService, "");
        this.IsEnabledMessage = personalDataService;
    }

    private static final Boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
        return bool;
    }

    private static final Boolean IsEnabledMessage(PersonalDataDependencies personalDataDependencies) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(personalDataDependencies, "");
            return Boolean.valueOf(personalDataDependencies.getHasPendencies());
        }
        Intrinsics.checkNotNullParameter(personalDataDependencies, "");
        Boolean.valueOf(personalDataDependencies.getHasPendencies());
        throw null;
    }

    @Override // br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataRepository
    public final Single<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<PersonalDataDependencies> singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataRepositoryImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                IsEnabledMessage = i3 % 128;
                PersonalDataDependencies personalDataDependencies = (PersonalDataDependencies) obj;
                if (i3 % 2 == 0) {
                    PersonalDataRepositoryImpl.FlutterError(personalDataDependencies);
                    throw null;
                }
                Boolean boolFlutterError = PersonalDataRepositoryImpl.FlutterError(personalDataDependencies);
                int i4 = FlutterError + 5;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 50 / 0;
                }
                return boolFlutterError;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtilsCompanion = PersonalDataRepositoryImpl.ColorUtilsCompanion(function1, obj);
                if (i4 == 0) {
                    int i5 = 52 / 0;
                }
                return boolColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 14 / 0;
        }
        return map;
    }

    public static /* synthetic */ Boolean FlutterError(PersonalDataDependencies personalDataDependencies) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(personalDataDependencies);
        int i4 = ColorUtils + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Boolean boolFlutterError = FlutterError(function1, obj);
        int i3 = ColorUtils + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 7 / 0;
        }
        return boolFlutterError;
    }
}
