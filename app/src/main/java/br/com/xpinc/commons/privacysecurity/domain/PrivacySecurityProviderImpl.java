package br.com.xpinc.commons.privacysecurity.domain;

import br.com.xpinc.commons.privacysecurity.data.PrivacySecurityCache;
import br.com.xpinc.commons.privacysecurity.data.PrivacySecurityRepository;
import br.com.xpinc.commons.privacysecurity.domain.model.PrivacyOption;
import br.com.xpinc.commons.privacysecurity.domain.model.PrivacySettings;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f"}, d2 = {"Lbr/com/xpinc/commons/privacysecurity/domain/PrivacySecurityProviderImpl;", "Lbr/com/xpinc/commons/privacysecurity/domain/PrivacySecurityProvider;", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepository;", "p0", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityCache;", "p1", "<init>", "(Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepository;Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityCache;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/commons/privacysecurity/domain/model/PrivacyOption;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepository;", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrivacySecurityProviderImpl implements PrivacySecurityProvider {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PrivacySecurityRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PrivacySecurityCache ColorUtilsCompanion;

    @Inject
    public PrivacySecurityProviderImpl(PrivacySecurityRepository privacySecurityRepository, PrivacySecurityCache privacySecurityCache) {
        Intrinsics.checkNotNullParameter(privacySecurityRepository, "");
        Intrinsics.checkNotNullParameter(privacySecurityCache, "");
        this.IsEnabledMessage = privacySecurityRepository;
        this.ColorUtilsCompanion = privacySecurityCache;
    }

    private static final Unit FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Unit) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.commons.privacysecurity.domain.PrivacySecurityProvider
    public final Single<PrivacyOption> IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<PrivacyOption> singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.commons.privacysecurity.domain.PrivacySecurityProviderImpl$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PrivacySecurityProviderImpl.IsEnabledMessage(this.ColorUtils, p0, singleEmitter);
                int i5 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 36 / 0;
        }
        return singleCreate;
    }

    private static final void ColorUtils(PrivacySecurityProviderImpl privacySecurityProviderImpl, String str, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(privacySecurityProviderImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        if (!privacySecurityProviderImpl.IsEnabledMessage.IsEnabledMessageCompanion()) {
            singleEmitter.onError(new PrivacyNotFoundException(null, 1, null));
            return;
        }
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PrivacyOption privacyOptionColorUtilsCompanion = privacySecurityProviderImpl.ColorUtilsCompanion.ColorUtilsCompanion(str);
        if (privacyOptionColorUtilsCompanion == null) {
            singleEmitter.onError(new PrivacyNotFoundException(null, 1, null));
            int i4 = FlutterError + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        int i6 = FlutterError + 125;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            singleEmitter.onSuccess(privacyOptionColorUtilsCompanion);
        } else {
            singleEmitter.onSuccess(privacyOptionColorUtilsCompanion);
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit ColorUtils(PrivacySecurityProviderImpl privacySecurityProviderImpl, Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(privacySecurityProviderImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        T t = response.body;
        Intrinsics.checkNotNull(t, "");
        List<PrivacyOption> result = ((PrivacySettings) t).getResult();
        if (result == null) {
            return null;
        }
        for (PrivacyOption privacyOption : result) {
            privacySecurityProviderImpl.ColorUtilsCompanion.ColorUtils(privacyOption.getIdentifier(), privacyOption);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(PrivacySecurityProviderImpl privacySecurityProviderImpl, Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(privacySecurityProviderImpl, response);
        int i4 = FlutterError + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(function1, obj);
        }
        FlutterError(function1, obj);
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(PrivacySecurityProviderImpl privacySecurityProviderImpl, String str, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(privacySecurityProviderImpl, str, singleEmitter);
        if (i3 != 0) {
            throw null;
        }
    }
}
