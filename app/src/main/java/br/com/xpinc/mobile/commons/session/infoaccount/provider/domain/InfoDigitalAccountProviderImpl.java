package br.com.xpinc.mobile.commons.session.infoaccount.provider.domain;

import br.com.xpinc.mobile.commons.session.infoaccount.provider.data.InfoDigitalAccountRepository;
import br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.model.InfoDigitalAccount;
import br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.model.InfoDigitalAccountCache;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\f\u0012\b\u0012\u0006*\u00020\u00070\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/InfoDigitalAccountProviderImpl;", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/InfoDigitalAccountProvider;", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/data/InfoDigitalAccountRepository;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/data/InfoDigitalAccountRepository;)V", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccountCache;", "IsEnabledMessageCompanion", "()Lio/reactivex/Flowable;", "", "Lio/reactivex/Completable;", "ColorUtils", "(Z)Lio/reactivex/Completable;", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/data/InfoDigitalAccountRepository;", "ColorUtilsCompanion", "IsEnabledMessage", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InfoDigitalAccountProviderImpl implements InfoDigitalAccountProvider {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final InfoDigitalAccountRepository ColorUtilsCompanion;
    private boolean IsEnabledMessage;

    @Inject
    public InfoDigitalAccountProviderImpl(InfoDigitalAccountRepository infoDigitalAccountRepository) {
        Intrinsics.checkNotNullParameter(infoDigitalAccountRepository, "");
        this.ColorUtilsCompanion = infoDigitalAccountRepository;
    }

    private static final InfoDigitalAccountCache IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InfoDigitalAccountCache) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.InfoDigitalAccountProvider
    public final Flowable<InfoDigitalAccountCache> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Flowable<InfoDigitalAccount> flowableFlutterError = this.ColorUtilsCompanion.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.InfoDigitalAccountProviderImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InfoDigitalAccountCache infoDigitalAccountCacheFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    infoDigitalAccountCacheFlutterError = InfoDigitalAccountProviderImpl.FlutterError(this.FlutterError, (InfoDigitalAccount) obj);
                    int i4 = 32 / 0;
                } else {
                    infoDigitalAccountCacheFlutterError = InfoDigitalAccountProviderImpl.FlutterError(this.FlutterError, (InfoDigitalAccount) obj);
                }
                int i5 = IsEnabledMessage + 63;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return infoDigitalAccountCacheFlutterError;
            }
        };
        Flowable map = flowableFlutterError.map(new Function() { // from class: br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.InfoDigitalAccountProviderImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    InfoDigitalAccountProviderImpl.ColorUtils(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                InfoDigitalAccountCache infoDigitalAccountCacheColorUtils = InfoDigitalAccountProviderImpl.ColorUtils(function1, obj);
                int i4 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return infoDigitalAccountCacheColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return map;
    }

    private static final InfoDigitalAccountCache IsEnabledMessage(InfoDigitalAccountProviderImpl infoDigitalAccountProviderImpl, InfoDigitalAccount infoDigitalAccount) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(infoDigitalAccountProviderImpl, "");
        Intrinsics.checkNotNullParameter(infoDigitalAccount, "");
        infoDigitalAccountProviderImpl.IsEnabledMessage = infoDigitalAccount.getHasDigitalAccount();
        InfoDigitalAccountCache infoDigitalAccountCache = new InfoDigitalAccountCache(infoDigitalAccount);
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 70 / 0;
        }
        return infoDigitalAccountCache;
    }

    @Override // br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.InfoDigitalAccountProvider
    public final Completable ColorUtils(boolean p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage = p0;
            this.ColorUtilsCompanion.FlutterError(p0);
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage = p0;
        Completable completableFlutterError = this.ColorUtilsCompanion.FlutterError(p0);
        int i3 = FlutterError + 121;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return completableFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InfoDigitalAccountCache FlutterError(InfoDigitalAccountProviderImpl infoDigitalAccountProviderImpl, InfoDigitalAccount infoDigitalAccount) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InfoDigitalAccountCache infoDigitalAccountCacheIsEnabledMessage = IsEnabledMessage(infoDigitalAccountProviderImpl, infoDigitalAccount);
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        int i5 = FlutterError + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return infoDigitalAccountCacheIsEnabledMessage;
    }

    public static /* synthetic */ InfoDigitalAccountCache ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(function1, obj);
            throw null;
        }
        InfoDigitalAccountCache infoDigitalAccountCacheIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = FlutterError + 107;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return infoDigitalAccountCacheIsEnabledMessage;
        }
        throw null;
    }
}
