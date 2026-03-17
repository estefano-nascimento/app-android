package br.com.xpinc.mobile.commons.session.infoaccount.provider.data;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.model.InfoDigitalAccount;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Flowable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/data/InfoDigitalAccountRepositoryImpl;", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/data/InfoDigitalAccountRepository;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccount;", "FlutterError", "()Lio/reactivex/Flowable;", "", "Lio/reactivex/Completable;", "(Z)Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccount;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InfoDigitalAccountRepositoryImpl implements InfoDigitalAccountRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private InfoDigitalAccount ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CustomerCache ColorUtilsCompanion;

    @Inject
    public InfoDigitalAccountRepositoryImpl(CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.ColorUtilsCompanion = customerCache;
    }

    @Override // br.com.xpinc.mobile.commons.session.infoaccount.provider.data.InfoDigitalAccountRepository
    public final Flowable<InfoDigitalAccount> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InfoDigitalAccount infoDigitalAccount = this.ColorUtils;
        if (infoDigitalAccount == null) {
            InfoDigitalAccount infoDigitalAccount2 = new InfoDigitalAccount(false, System.currentTimeMillis());
            int i4 = ColorUtils + 61;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            infoDigitalAccount = infoDigitalAccount2;
        }
        Flowable<InfoDigitalAccount> flowableJust = Flowable.just(infoDigitalAccount);
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        return flowableJust;
    }

    @Override // br.com.xpinc.mobile.commons.session.infoaccount.provider.data.InfoDigitalAccountRepository
    public final Completable FlutterError(final boolean p0) {
        int i = 2 % 2;
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: br.com.xpinc.mobile.commons.session.infoaccount.provider.data.InfoDigitalAccountRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter completableEmitter) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InfoDigitalAccountRepositoryImpl.ColorUtilsCompanion(this.IsEnabledMessage, p0, completableEmitter);
                int i5 = FlutterError + 5;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "");
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 0 / 0;
        }
        return completableCreate;
    }

    private static final void FlutterError(InfoDigitalAccountRepositoryImpl infoDigitalAccountRepositoryImpl, boolean z, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(infoDigitalAccountRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        String strColorUtilsCompanion = infoDigitalAccountRepositoryImpl.ColorUtilsCompanion.ColorUtilsCompanion();
        if (!(!StringsKt.isBlank(strColorUtilsCompanion))) {
            int i2 = ColorUtils + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            strColorUtilsCompanion = null;
        }
        if (strColorUtilsCompanion != null) {
            infoDigitalAccountRepositoryImpl.ColorUtils = new InfoDigitalAccount(z, System.currentTimeMillis());
            int i4 = ColorUtilsCompanion + 121;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        completableEmitter.onComplete();
    }

    public static /* synthetic */ void ColorUtilsCompanion(InfoDigitalAccountRepositoryImpl infoDigitalAccountRepositoryImpl, boolean z, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(infoDigitalAccountRepositoryImpl, z, completableEmitter);
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
