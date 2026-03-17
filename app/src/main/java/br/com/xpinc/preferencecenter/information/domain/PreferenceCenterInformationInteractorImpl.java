package br.com.xpinc.preferencecenter.information.domain;

import br.com.xpinc.preferencecenter.information.data.PreferenceCenterInformationRepository;
import br.com.xpinc.preferencecenter.information.domain.model.PreferenceCenterInformationVO;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/domain/PreferenceCenterInformationInteractorImpl;", "Lbr/com/xpinc/preferencecenter/information/domain/PreferenceCenterInformationInteractor;", "Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationRepository;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationRepository;Ljava/lang/String;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationVO;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationRepository;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterInformationInteractorImpl implements PreferenceCenterInformationInteractor {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final PreferenceCenterInformationRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    @Inject
    public PreferenceCenterInformationInteractorImpl(PreferenceCenterInformationRepository preferenceCenterInformationRepository, String str) {
        Intrinsics.checkNotNullParameter(preferenceCenterInformationRepository, "");
        this.FlutterError = preferenceCenterInformationRepository;
        this.ColorUtilsCompanion = str;
    }

    @Override // br.com.xpinc.preferencecenter.information.domain.PreferenceCenterInformationInteractor
    public final Single<PreferenceCenterInformationVO> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            String str = this.ColorUtilsCompanion;
            obj.hashCode();
            throw null;
        }
        String str2 = this.ColorUtilsCompanion;
        if (str2 != null) {
            int i4 = i2 + 85;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                StringsKt.isBlank(str2);
                obj.hashCode();
                throw null;
            }
            if (!StringsKt.isBlank(str2)) {
                Single<PreferenceCenterInformationVO> singleIsEnabledMessage = this.FlutterError.IsEnabledMessage(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 121;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleIsEnabledMessage;
                }
                obj.hashCode();
                throw null;
            }
        }
        Single<PreferenceCenterInformationVO> singleError = Single.error(new RuntimeException());
        Intrinsics.checkNotNullExpressionValue(singleError, "");
        int i6 = IsEnabledMessageCompanion + 93;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return singleError;
        }
        obj.hashCode();
        throw null;
    }
}
