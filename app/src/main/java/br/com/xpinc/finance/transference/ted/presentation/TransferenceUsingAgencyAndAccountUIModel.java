package br.com.xpinc.finance.transference.ted.presentation;

import android.content.res.Resources;
import br.com.xpinc.antifraud.AntifraudProductActionResult;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.finance.transference.service.model.TransferenceRequestException;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.domain.model.ContactBankData;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\f\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\f\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountUIModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/ITransferenceUsingAgencyAndAccountUIModel;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;", "p1", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p2", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)V", "", "", "IsEnabledMessage", "(Ljava/lang/Throwable;)Ljava/lang/String;", "", "ColorUtilsCompanion", "()I", "Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/AntifraudProductActionResult;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;", "FlutterError", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;", "IsEnabledMessageCompanion", "Landroid/content/res/Resources;", "ColorUtils", "Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceUsingAgencyAndAccountUIModel implements ITransferenceUsingAgencyAndAccountUIModel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ContactBankData IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IRunningAppStrategy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources FlutterError;

    @Inject
    public TransferenceUsingAgencyAndAccountUIModel(Resources resources, ContactBankData contactBankData, IRunningAppStrategy iRunningAppStrategy) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        this.FlutterError = resources;
        this.IsEnabledMessageCompanion = contactBankData;
        this.IsEnabledMessage = iRunningAppStrategy;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.ITransferenceUsingAgencyAndAccountUIModel
    public final String IsEnabledMessage(Throwable p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof TransferenceRequestException;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!(p0 instanceof TransferenceRequestException)) && (str = (String) CollectionsKt.firstOrNull((List) ((TransferenceRequestException) p0).getErrorMessages())) != null) {
            return str;
        }
        String string = this.FlutterError.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i3 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.ITransferenceUsingAgencyAndAccountUIModel
    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.IsEnabledMessageCompanion != null) {
            return R.id.ICustomTabsCallbackStubProxy;
        }
        int i4 = R.id.ICustomTabsCallbackStub;
        int i5 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        int i6 = 2 / 2;
        return i4;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.ITransferenceUsingAgencyAndAccountUIModel
    public final FeedbackVO IsEnabledMessage(String p0, AntifraudProductActionResult p1) {
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            if (p1 != null) {
                FeedbackVO.AntifraudValues antifraudValues = new FeedbackVO.AntifraudValues(R.string.ITrustedWebActivityService, p0, p1, R.string.ITrustedWebActivityCallbackStubProxy, R.drawable.ToggleMessage, null, null, 96, null);
                int i4 = ColorUtilsCompanion + 91;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return antifraudValues;
            }
        }
        String string = this.FlutterError.getString(R.string.ITrustedWebActivityService);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.ITrustedWebActivityServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.FlutterError.getString(R.string.ITrustedWebActivityCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        return new FeedbackVO.Values(string, string2, string3, null, R.drawable.ToggleMessage, null, null, null, null, 480, null);
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.ITransferenceUsingAgencyAndAccountUIModel
    public final FeedbackVO.Values FlutterError() {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.IPostMessageService_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.ITrustedWebActivityCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.FlutterError.getString(R.string.IPostMessageServiceStub);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        FeedbackVO.Values values = new FeedbackVO.Values(string, string2, string3, null, R.drawable.ColorUtilsCompanion, null, null, this.FlutterError.getString(R.string.INotificationSideChannelStubProxy, this.IsEnabledMessage.IsEnabledMessageCompanion()), null, 352, null);
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return values;
    }
}
