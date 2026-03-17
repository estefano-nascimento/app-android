package br.com.xpinc.finance.transference.ted.domain.pattern;

import br.com.xp.repository.BuildConfig;
import br.com.xpinc.finance.service.core.model.AntifraudRequest;
import br.com.xpinc.finance.transference.commons.model.PersonType;
import br.com.xpinc.finance.transference.service.model.BeneficiaryTed;
import br.com.xpinc.finance.transference.service.model.TedUsingAgencyAndAccountFlutter;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountBeneficiaryV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u000e\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u000e\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0010\u0010\u0019J\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u0007\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0007\u0010\u001cJ\u000f\u0010\u000b\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u000b\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0016\u0010\u0007\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u0016\u0010\u001f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010 R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010 R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010 R\u0018\u0010+\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010 R\u0016\u0010(\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010!R\u0018\u0010'\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u0016\u00100\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010 R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00102"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/domain/pattern/TransferenceUsingAgencyAndAccountBuilder;", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "ColorUtils", "(D)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "", "(Z)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "", "IsEnabledMessage", "(J)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "IsEnabledMessageCompanion", "()D", "Lbr/com/xpinc/finance/service/core/model/AntifraudRequest;", "(Lbr/com/xpinc/finance/service/core/model/AntifraudRequest;)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "ToggleMessageCompanion", "FlutterError", "()Ljava/lang/String;", "Messages_gKt", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "WakelockPlusApi", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "()Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "Lbr/com/xpinc/finance/transference/service/model/TedUsingAgencyAndAccountFlutter;", "()Lbr/com/xpinc/finance/transference/service/model/TedUsingAgencyAndAccountFlutter;", "WakelockPlusApiCompanion", "Ljava/lang/String;", "D", "", "I", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "J", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "ArtificialStackFrames", "ICustomTabsCallbackDefault", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsCallback", "Z", "_BOUNDARY", "Lbr/com/xpinc/finance/service/core/model/AntifraudRequest;", "CoroutineDebuggingKt", "Lbr/com/xpinc/financecomponenents/patterns/validation/CNPJValidationStrategy;", "Lbr/com/xpinc/financecomponenents/patterns/validation/CNPJValidationStrategy;", "_CREATION"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceUsingAgencyAndAccountBuilder implements ITransferenceUsingAgencyAndAccountBuilder {
    private static int CoroutineDebuggingKt = 0;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private String WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private double ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private AntifraudRequest WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda1;
    private String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CNPJValidationStrategy _CREATION;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private boolean CoroutineDebuggingKt;
    private String ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private String WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private String Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private String _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private double ArtificialStackFrames;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = i5 | i7 | i8;
        int i10 = ~(i3 | i7);
        int i11 = (~(i7 | i8)) | (~i5);
        int i12 = i5 + i + i2 + ((-1537480081) * i6) + ((-1176924877) * i4);
        int i13 = i12 * i12;
        int i14 = (((-324914750) * i5) - 1179058176) + ((-1443770816) * i) + (1588055615 * i9) + (i10 * (-1588055615)) + ((-1588055615) * i11) + (1263140864 * i2) + (1226178560 * i6) + ((-1044512768) * i4) + (1201733632 * i13);
        int i15 = (i5 * 1018573086) + 1206756779 + (i * 1018572224) + (i9 * (-431)) + (i10 * 431) + (i11 * 431) + (i2 * 1018572655) + (i6 * (-758184159)) + (i4 * (-595421667)) + (i13 * (-1647378432));
        int i16 = i14 + (i15 * i15 * 1518272512);
        return i16 != 1 ? i16 != 2 ? FlutterError(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public TransferenceUsingAgencyAndAccountBuilder(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
        this.Messages_gKt = "";
        this._CREATION = new CNPJValidationStrategy();
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder ColorUtils(double p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 99;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion = p0;
            return this;
        }
        this.ColorUtilsCompanion = p0;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder ColorUtils(boolean p0) {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 43;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCodec = p0;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = this;
        int i5 = i2 + 25;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return transferenceUsingAgencyAndAccountBuilder;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 67;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = this;
        int i4 = CoroutineDebuggingKt + 111;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return transferenceUsingAgencyAndAccountBuilder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage(long p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 119;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCompanion = p0;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = this;
        int i5 = i2 + 69;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return transferenceUsingAgencyAndAccountBuilder;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 91;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanioncodec2 = p0;
            return this;
        }
        this.WakelockPlusApiCompanioncodec2 = p0;
        int i3 = 61 / 0;
        return this;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder ColorUtilsCompanion(double p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 71;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        if (i2 % 2 != 0) {
            this.ArtificialStackFrames = p0;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ArtificialStackFrames = p0;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = this;
        int i4 = i3 + 35;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return transferenceUsingAgencyAndAccountBuilder;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage(boolean p0) {
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 99;
        int i3 = i2 % 128;
        _CREATION = i3;
        if (i2 % 2 == 0) {
            this.CoroutineDebuggingKt = p0;
            transferenceUsingAgencyAndAccountBuilder = this;
            int i4 = 51 / 0;
        } else {
            this.CoroutineDebuggingKt = p0;
            transferenceUsingAgencyAndAccountBuilder = this;
        }
        int i5 = i3 + 43;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return transferenceUsingAgencyAndAccountBuilder;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = (TransferenceUsingAgencyAndAccountBuilder) objArr[0];
        AntifraudRequest antifraudRequest = (AntifraudRequest) objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 43;
        _CREATION = i3 % 128;
        if (i3 % 2 == 0) {
            transferenceUsingAgencyAndAccountBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0 = antifraudRequest;
            throw null;
        }
        transferenceUsingAgencyAndAccountBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0 = antifraudRequest;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder2 = transferenceUsingAgencyAndAccountBuilder;
        int i4 = i2 + 49;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return transferenceUsingAgencyAndAccountBuilder2;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder ToggleMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 81;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p0;
            obj.hashCode();
            throw null;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p0;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = this;
        int i4 = i3 + 21;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return transferenceUsingAgencyAndAccountBuilder;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 87;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtils;
        if (str == null) {
            int i5 = i3 + 15;
            CoroutineDebuggingKt = i5 % 128;
            int i6 = i5 % 2;
            str = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                throw null;
            }
            int i7 = CoroutineDebuggingKt + 89;
            _CREATION = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 5 % 2;
            }
        }
        return str;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder Messages_gKt(String p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 95;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApi = p0;
            return this;
        }
        this.WakelockPlusApi = p0;
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 107;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            this.ToggleMessageCompanion = p0;
            return this;
        }
        this.ToggleMessageCompanion = p0;
        int i3 = 49 / 0;
        return this;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessageCompanion(AccountType p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 19;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessage = p0.ordinal();
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = this;
        int i4 = CoroutineDebuggingKt + 87;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return transferenceUsingAgencyAndAccountBuilder;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder ColorUtils(String p0) {
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder;
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = p0;
            transferenceUsingAgencyAndAccountBuilder = this;
            int i3 = 38 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = p0;
            transferenceUsingAgencyAndAccountBuilder = this;
        }
        int i4 = _CREATION + 119;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return transferenceUsingAgencyAndAccountBuilder;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = (TransferenceUsingAgencyAndAccountBuilder) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 29;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            transferenceUsingAgencyAndAccountBuilder.IsEnabledMessage = str;
            return transferenceUsingAgencyAndAccountBuilder;
        }
        Intrinsics.checkNotNullParameter(str, "");
        transferenceUsingAgencyAndAccountBuilder.IsEnabledMessage = str;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder WakelockPlusApi(String p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 101;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this._BOUNDARY = p0;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = this;
        int i4 = _CREATION + 3;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return transferenceUsingAgencyAndAccountBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Integer num;
        String str;
        Boolean bool;
        String str2;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = (TransferenceUsingAgencyAndAccountBuilder) objArr[0];
        int i = 2 % 2;
        double d = transferenceUsingAgencyAndAccountBuilder.ColorUtilsCompanion;
        String str3 = transferenceUsingAgencyAndAccountBuilder.IsEnabledMessageCompanion;
        String str4 = transferenceUsingAgencyAndAccountBuilder.WakelockPlusApiCompanioncodec2;
        String str5 = transferenceUsingAgencyAndAccountBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1;
        String str6 = transferenceUsingAgencyAndAccountBuilder.WakelockPlusApi;
        String str7 = transferenceUsingAgencyAndAccountBuilder.ToggleMessageCompanion;
        if (str7 != null) {
            int i2 = _CREATION + 93;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            CNPJValidationStrategy cNPJValidationStrategy = transferenceUsingAgencyAndAccountBuilder._CREATION;
            Integer numValueOf = Integer.valueOf((CNPJValidationStrategy.ColorUtils(str7) ? PersonType.LEGAL : PersonType.NATURAL).ordinal());
            int i4 = CoroutineDebuggingKt + 65;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            num = numValueOf;
        } else {
            num = null;
        }
        int i6 = transferenceUsingAgencyAndAccountBuilder.ToggleMessage;
        long j = transferenceUsingAgencyAndAccountBuilder.WakelockPlusApiCompanion;
        String str8 = transferenceUsingAgencyAndAccountBuilder.IsEnabledMessage;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            str = null;
        } else {
            str = str8;
        }
        String str9 = transferenceUsingAgencyAndAccountBuilder.FlutterError;
        if (str9 == null) {
            int i7 = CoroutineDebuggingKt + 51;
            _CREATION = i7 % 128;
            if (i7 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            bool = null;
            str2 = null;
        } else {
            bool = null;
            str2 = str9;
        }
        TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request = new TransferenceUsingAgencyAndAccountBeneficiaryV2Request(null, str6, str7, num, i6, j, str, str2, transferenceUsingAgencyAndAccountBuilder.WakelockPlusApiCodec, 1, null);
        AntifraudRequest antifraudRequest = transferenceUsingAgencyAndAccountBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Boolean boolValueOf = antifraudRequest != null ? Boolean.valueOf(antifraudRequest.getUseOverdraft()) : bool;
        AntifraudRequest antifraudRequest2 = transferenceUsingAgencyAndAccountBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Double amountOverdraft = antifraudRequest2 != null ? antifraudRequest2.getAmountOverdraft() : bool;
        AntifraudRequest antifraudRequest3 = transferenceUsingAgencyAndAccountBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        return new TransferenceUsingAgencyAndAccountV2Request(d, str3, str4, null, str5, transferenceUsingAgencyAndAccountBeneficiaryV2Request, boolValueOf, amountOverdraft, antifraudRequest3 != null ? antifraudRequest3.getAmountOverdraftBefore() : bool, 8, null);
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final TedUsingAgencyAndAccountFlutter ColorUtilsCompanion() throws IOException {
        String str;
        String str2;
        String str3;
        String str4;
        Double amountOverdraftBefore;
        int i = 2 % 2;
        double d = this.ColorUtilsCompanion;
        String str5 = this.IsEnabledMessageCompanion;
        String str6 = this.WakelockPlusApiCompanioncodec2;
        String str7 = this._BOUNDARY;
        String str8 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        String str9 = this.WakelockPlusApi;
        String str10 = this.ToggleMessageCompanion;
        String str11 = this.ColorUtils;
        Object obj = null;
        if (str11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            str = null;
        } else {
            str = str11;
        }
        String str12 = this.ToggleMessageCompanion;
        if (str12 != null) {
            int i2 = CoroutineDebuggingKt + 57;
            _CREATION = i2 % 128;
            if (i2 % 2 == 0) {
                CNPJValidationStrategy.ColorUtils(str12);
                throw null;
            }
            str2 = CNPJValidationStrategy.ColorUtils(str12) ? "LEGAL" : "NATURAL";
        } else {
            str2 = null;
        }
        AccountType.Companion companion = AccountType.INSTANCE;
        String strName = AccountType.Companion.ColorUtilsCompanion(this.ToggleMessage).name();
        long j = this.WakelockPlusApiCompanion;
        String str13 = this.IsEnabledMessage;
        if (str13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            str3 = null;
        } else {
            str3 = str13;
        }
        String str14 = this.FlutterError;
        if (str14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            str4 = null;
        } else {
            str4 = str14;
        }
        BeneficiaryTed beneficiaryTed = new BeneficiaryTed(null, str9, str10, str, str2, strName, j, str3, str4, this.WakelockPlusApiCodec, 1, null);
        AntifraudRequest antifraudRequest = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Boolean boolValueOf = antifraudRequest != null ? Boolean.valueOf(antifraudRequest.getUseOverdraft()) : null;
        AntifraudRequest antifraudRequest2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Double amountOverdraft = antifraudRequest2 != null ? antifraudRequest2.getAmountOverdraft() : null;
        AntifraudRequest antifraudRequest3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (antifraudRequest3 != null) {
            int i3 = _CREATION + 67;
            CoroutineDebuggingKt = i3 % 128;
            if (i3 % 2 != 0) {
                antifraudRequest3.getAmountOverdraftBefore();
                obj.hashCode();
                throw null;
            }
            amountOverdraftBefore = antifraudRequest3.getAmountOverdraftBefore();
        } else {
            amountOverdraftBefore = null;
        }
        TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutter = new TedUsingAgencyAndAccountFlutter(d, str5, str6, str7, str8, beneficiaryTed, boolValueOf, amountOverdraft, amountOverdraftBefore, this.CoroutineDebuggingKt);
        int i4 = _CREATION + 73;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return tedUsingAgencyAndAccountFlutter;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder FlutterError(String p0) {
        Object[] objArr = {this, p0};
        return (ITransferenceUsingAgencyAndAccountBuilder) IsEnabledMessage(-1166614891, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1166614891, objArr, BuildConfig.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage(AntifraudRequest p0) {
        Object[] objArr = {this, p0};
        return (ITransferenceUsingAgencyAndAccountBuilder) IsEnabledMessage(1206721462, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1206721461, objArr, BuildConfig.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final double IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 43;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        double d = this.ArtificialStackFrames;
        int i5 = i2 + 61;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder
    public final TransferenceUsingAgencyAndAccountV2Request ColorUtils() {
        Object[] objArr = {this};
        return (TransferenceUsingAgencyAndAccountV2Request) IsEnabledMessage(1966199620, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1966199618, objArr, BuildConfig.ColorUtilsCompanion());
    }
}
