package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.activation.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.activation.termsandcondition.data.mapper.IFromTermsAndConditionDataToTermAndConditionDomainMapper;
import br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse;
import br.com.xpinc.finance.activation.termsandcondition.data.model.TermsAndConditionsResponse;
import br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountTermsAndConditionsRepository;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.AcceptAllTermsInMemoryException;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndCondition;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import com.qualtrics.digital.u;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0017H\u0016¢\u0006\u0004\b\u0010\u0010\u001cJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a2\u0006\u0010\u0003\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b$\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010("}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/DigitalActivationTermsAndConditionsUseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IDigitalActivationTermsAndConditionsUseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountTermsAndConditionsRepository;", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/IFromTermsAndConditionDataToTermAndConditionDomainMapper;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "p2", "Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "p3", "<init>", "(Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountTermsAndConditionsRepository;Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/IFromTermsAndConditionDataToTermAndConditionDomainMapper;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "()Lio/reactivex/Completable;", "", "(Z)Lio/reactivex/Completable;", "Lio/reactivex/Single;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermsAndConditionsResponse;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermAndConditionResponse;", "FlutterError", "(Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermsAndConditionsResponse;)Ljava/util/List;", "ToggleMessage", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountTermsAndConditionsRepository;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/IFromTermsAndConditionDataToTermAndConditionDomainMapper;", "IsEnabledMessage", "WakelockPlusApiCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Ljava/util/List;", "Ljava/lang/String;", "WakelockPlusApi", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalActivationTermsAndConditionsUseCase implements IDigitalActivationTermsAndConditionsUseCase {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IFromTermsAndConditionDataToTermAndConditionDomainMapper IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<BankActivationTermResponse, TermAndConditionContent> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public List<TermAndCondition> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public String WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IDigitalAccountTermsAndConditionsRepository ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IMapper<TermAndConditionContentResponse, TermAndConditionContent> ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~i6;
        int i11 = i9 | (~(i10 | i));
        int i12 = i8 | i4;
        int i13 = ~(i12 | i6);
        int i14 = (~(i | i7)) | (~(i8 | i10)) | (~i12);
        int i15 = i4 + i6 + i3 + (1650861130 * i2) + ((-924421097) * i5);
        int i16 = i15 * i15;
        int i17 = (i4 * (-405912681)) + 1474035712 + ((-405912681) * i6) + (i11 * (-1619411862)) + (1619411862 * i13) + ((-1619411862) * i14) + ((-2025324544) * i3) + (986710016 * i2) + ((-948436992) * i5) + ((-1864630272) * i16);
        int i18 = ((i4 * (-959335331)) - 587927435) + (i6 * (-959335331)) + (i11 * 462) + (i13 * (-462)) + (i14 * 462) + (i3 * (-959334869)) + (i2 * 22983790) + (i5 * 637852125) + (i16 * (-1124859904));
        int i19 = i17 + (i18 * i18 * (-1807482880));
        return i19 != 1 ? i19 != 2 ? i19 != 3 ? i19 != 4 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public DigitalActivationTermsAndConditionsUseCase(IDigitalAccountTermsAndConditionsRepository iDigitalAccountTermsAndConditionsRepository, IFromTermsAndConditionDataToTermAndConditionDomainMapper iFromTermsAndConditionDataToTermAndConditionDomainMapper, IMapper<TermAndConditionContentResponse, TermAndConditionContent> iMapper, IMapper<BankActivationTermResponse, TermAndConditionContent> iMapper2) {
        Intrinsics.checkNotNullParameter(iDigitalAccountTermsAndConditionsRepository, "");
        Intrinsics.checkNotNullParameter(iFromTermsAndConditionDataToTermAndConditionDomainMapper, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.ColorUtils = iDigitalAccountTermsAndConditionsRepository;
        this.IsEnabledMessage = iFromTermsAndConditionDataToTermAndConditionDomainMapper;
        this.ColorUtilsCompanion = iMapper;
        this.IsEnabledMessageCompanion = iMapper2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IDigitalActivationTermsAndConditionsUseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction IsEnabledMessageCompanion(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.String r1 = r4.Messages_gKt
            if (r1 == 0) goto L31
            int r2 = br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase.ToggleMessageCompanion
            int r2 = r2 + 119
            int r3 = r2 % 128
            br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase.Messages_gKt = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L29
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            r1 = r1 ^ 1
            if (r1 == 0) goto L24
            r4.Messages_gKt = r5
            br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction r1 = br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction.SHOW_TERM
            goto L26
        L24:
            br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction r1 = br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction.REOPEN_LAST_SHOWN_TERM
        L26:
            if (r1 != 0) goto L41
            goto L31
        L29:
            kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            r5 = 0
            r5.hashCode()
            throw r5
        L31:
            r1 = r4
            br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase r1 = (br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase) r1
            r4.Messages_gKt = r5
            br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction r1 = br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction.SHOW_TERM
            int r5 = br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase.Messages_gKt
            int r5 = r5 + 23
            int r2 = r5 % 128
            br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase.ToggleMessageCompanion = r2
            int r5 = r5 % r0
        L41:
            int r5 = br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase.Messages_gKt
            int r5 = r5 + 13
            int r2 = r5 % 128
            br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase.ToggleMessageCompanion = r2
            int r5 = r5 % r0
            if (r5 != 0) goto L50
            r5 = 54
            int r5 = r5 / 0
        L50:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase.IsEnabledMessageCompanion(java.lang.String):br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction");
    }

    private static final boolean IsEnabledMessageCompanion(DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase, TermAndCondition termAndCondition) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalActivationTermsAndConditionsUseCase, "");
        Intrinsics.checkNotNullParameter(termAndCondition, "");
        boolean z = !Intrinsics.areEqual(termAndCondition.getId(), digitalActivationTermsAndConditionsUseCase.WakelockPlusApi);
        int i4 = ToggleMessageCompanion + 47;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return z;
    }

    private static final boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ToggleMessageCompanion + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final CompletableSource IsEnabledMessage(DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase, TermAndCondition termAndCondition) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalActivationTermsAndConditionsUseCase, "");
        Intrinsics.checkNotNullParameter(termAndCondition, "");
        Completable completableIsEnabledMessageCompanion = digitalActivationTermsAndConditionsUseCase.ColorUtils.IsEnabledMessageCompanion(termAndCondition.getId());
        int i4 = Messages_gKt + 125;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CompletableSource Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = Messages_gKt + 1;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSource;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IDigitalActivationTermsAndConditionsUseCase
    public final Completable ColorUtilsCompanion() {
        int i = 2 % 2;
        Observable observableFromIterable = Observable.fromIterable(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return Boolean.valueOf(((Boolean) DigitalActivationTermsAndConditionsUseCase.ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (TermAndCondition) obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1186611508, u.b.ColorUtilsCompanion(), 1186611508)).booleanValue());
                }
                Boolean.valueOf(((Boolean) DigitalActivationTermsAndConditionsUseCase.ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (TermAndCondition) obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1186611508, u.b.ColorUtilsCompanion(), 1186611508)).booleanValue());
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable observableFilter = observableFromIterable.filter(new Predicate() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                boolean zIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    zIsEnabledMessage = DigitalActivationTermsAndConditionsUseCase.IsEnabledMessage(function1, obj);
                    int i4 = 71 / 0;
                } else {
                    zIsEnabledMessage = DigitalActivationTermsAndConditionsUseCase.IsEnabledMessage(function1, obj);
                }
                int i5 = IsEnabledMessage + 105;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return zIsEnabledMessage;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 3;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceColorUtils = DigitalActivationTermsAndConditionsUseCase.ColorUtils(this.IsEnabledMessage, (TermAndCondition) obj);
                if (i4 == 0) {
                    int i5 = 43 / 0;
                }
                return completableSourceColorUtils;
            }
        };
        Completable completableFlatMapCompletable = observableFilter.flatMapCompletable(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceColorUtils = DigitalActivationTermsAndConditionsUseCase.ColorUtils(function12, obj);
                int i5 = ColorUtils + 59;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 23 / 0;
                }
                return completableSourceColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = ToggleMessageCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return completableFlatMapCompletable;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IDigitalActivationTermsAndConditionsUseCase
    public final Completable ColorUtilsCompanion(final boolean p0) {
        int i = 2 % 2;
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object objColorUtilsCompanion = DigitalActivationTermsAndConditionsUseCase.ColorUtilsCompanion(this.ColorUtilsCompanion, p0);
                int i5 = FlutterError + 95;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return objColorUtilsCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = ToggleMessageCompanion + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return completableFromCallable;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) throws AcceptAllTermsInMemoryException {
        DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase = (DigitalActivationTermsAndConditionsUseCase) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalActivationTermsAndConditionsUseCase, "");
        List<TermAndCondition> list = digitalActivationTermsAndConditionsUseCase.FlutterError;
        if (list != null) {
            List<TermAndCondition> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            int i2 = Messages_gKt + 31;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            while (it.hasNext()) {
                int i4 = ToggleMessageCompanion + 41;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add(TermAndCondition.copy$default((TermAndCondition) it.next(), null, null, null, zBooleanValue, false, 23, null));
            }
            digitalActivationTermsAndConditionsUseCase.FlutterError = arrayList;
            Completable completableComplete = Completable.complete();
            if (completableComplete != null) {
                return completableComplete;
            }
        }
        throw new AcceptAllTermsInMemoryException();
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase = (DigitalActivationTermsAndConditionsUseCase) objArr[0];
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalActivationTermsAndConditionsUseCase, "");
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            return digitalActivationTermsAndConditionsUseCase.IsEnabledMessageCompanion.IsEnabledMessageCompanion((BankActivationTermResponse) xPDigitalAccountBody.getResult());
        }
        Intrinsics.checkNotNullParameter(digitalActivationTermsAndConditionsUseCase, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        TermAndConditionContent termAndConditionContentIsEnabledMessageCompanion = digitalActivationTermsAndConditionsUseCase.IsEnabledMessageCompanion.IsEnabledMessageCompanion((BankActivationTermResponse) xPDigitalAccountBody.getResult());
        int i3 = 96 / 0;
        return termAndConditionContentIsEnabledMessageCompanion;
    }

    private static final TermAndConditionContent ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        TermAndConditionContent termAndConditionContent = (TermAndConditionContent) function1.invoke(obj);
        int i4 = Messages_gKt + 5;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return termAndConditionContent;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (TermAndConditionContent) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IDigitalActivationTermsAndConditionsUseCase
    public final Single<TermAndConditionContent> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.areEqual(p0, this.WakelockPlusApi);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (Intrinsics.areEqual(p0, this.WakelockPlusApi)) {
            Single<XPDigitalAccountBody<BankActivationTermResponse>> singleColorUtils = this.ColorUtils.ColorUtils();
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 101;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    TermAndConditionContent termAndConditionContentFlutterError = DigitalActivationTermsAndConditionsUseCase.FlutterError(this.IsEnabledMessageCompanion, (XPDigitalAccountBody) obj);
                    int i6 = ColorUtilsCompanion + 47;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return termAndConditionContentFlutterError;
                }
            };
            Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 53;
                    IsEnabledMessage = i4 % 128;
                    Object obj2 = null;
                    if (i4 % 2 != 0) {
                        DigitalActivationTermsAndConditionsUseCase.IsEnabledMessageCompanion(function1, obj);
                        throw null;
                    }
                    TermAndConditionContent termAndConditionContentIsEnabledMessageCompanion = DigitalActivationTermsAndConditionsUseCase.IsEnabledMessageCompanion(function1, obj);
                    int i5 = ColorUtilsCompanion + 19;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        return termAndConditionContentIsEnabledMessageCompanion;
                    }
                    obj2.hashCode();
                    throw null;
                }
            });
            Intrinsics.checkNotNull(map);
            return map;
        }
        Single<TermAndConditionContentResponse> singleFlutterError = this.ColorUtils.FlutterError(p0);
        final DigitalActivationTermsAndConditionsUseCase$getTerm$2 digitalActivationTermsAndConditionsUseCase$getTerm$2 = new DigitalActivationTermsAndConditionsUseCase$getTerm$2(this.ColorUtilsCompanion);
        Single map2 = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 105;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Function1 function12 = digitalActivationTermsAndConditionsUseCase$getTerm$2;
                if (i5 == 0) {
                    return DigitalActivationTermsAndConditionsUseCase.ColorUtilsCompanion(function12, obj);
                }
                DigitalActivationTermsAndConditionsUseCase.ColorUtilsCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNull(map2);
        int i3 = ToggleMessageCompanion + 79;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return map2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IDigitalActivationTermsAndConditionsUseCase
    public final Single<List<TermAndCondition>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<Pair<TermsAndConditionsResponse, Boolean>> singleColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List listFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    listFlutterError = DigitalActivationTermsAndConditionsUseCase.FlutterError(this.FlutterError, (Pair) obj);
                    int i4 = 6 / 0;
                } else {
                    listFlutterError = DigitalActivationTermsAndConditionsUseCase.FlutterError(this.FlutterError, (Pair) obj);
                }
                int i5 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 35 / 0;
                }
                return listFlutterError;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listFlutterError = DigitalActivationTermsAndConditionsUseCase.FlutterError(function1, obj);
                int i5 = FlutterError + 57;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return listFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = Messages_gKt + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final List ColorUtils(DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase, Pair pair) {
        List<TermAndConditionResponse> listFlutterError;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalActivationTermsAndConditionsUseCase, "");
        Intrinsics.checkNotNullParameter(pair, "");
        TermsAndConditionsResponse termsAndConditionsResponse = (TermsAndConditionsResponse) pair.component1();
        if (((Boolean) pair.component2()).booleanValue()) {
            int i4 = ToggleMessageCompanion + 49;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                listFlutterError = FlutterError(termsAndConditionsResponse);
                int i5 = 2 / 0;
            } else {
                listFlutterError = FlutterError(termsAndConditionsResponse);
            }
        } else {
            listFlutterError = termsAndConditionsResponse.terms;
        }
        List<TermAndCondition> listColorUtilsCompanion = digitalActivationTermsAndConditionsUseCase.IsEnabledMessage.ColorUtilsCompanion(listFlutterError, termsAndConditionsResponse.accountTermId);
        digitalActivationTermsAndConditionsUseCase.FlutterError = listColorUtilsCompanion;
        digitalActivationTermsAndConditionsUseCase.WakelockPlusApi = termsAndConditionsResponse.accountTermId;
        int i6 = ToggleMessageCompanion + 23;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            return listColorUtilsCompanion;
        }
        throw null;
    }

    private static List<TermAndConditionResponse> FlutterError(TermsAndConditionsResponse p0) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : p0.terms) {
            if (!Intrinsics.areEqual(((TermAndConditionResponse) obj).id, p0.accountTermId)) {
                int i2 = ToggleMessageCompanion + 3;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                arrayList.add(obj);
                int i4 = ToggleMessageCompanion + 105;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        return arrayList;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase = (DigitalActivationTermsAndConditionsUseCase) objArr[0];
        TermAndCondition termAndCondition = (TermAndCondition) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(digitalActivationTermsAndConditionsUseCase, termAndCondition);
            throw null;
        }
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalActivationTermsAndConditionsUseCase, termAndCondition);
        int i3 = ToggleMessageCompanion + 107;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return Boolean.valueOf(zIsEnabledMessageCompanion);
    }

    private static final List WakelockPlusApi(Function1 function1, Object obj) {
        return (List) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1018136991, u.b.ColorUtilsCompanion(), -1018136990);
    }

    private static final TermAndConditionContent ColorUtils(DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase, XPDigitalAccountBody xPDigitalAccountBody) {
        return (TermAndConditionContent) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{digitalActivationTermsAndConditionsUseCase, xPDigitalAccountBody}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1316430891, u.b.ColorUtilsCompanion(), -1316430889);
    }

    private static final TermAndConditionContent ToggleMessage(Function1 function1, Object obj) {
        return (TermAndConditionContent) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1305061345, u.b.ColorUtilsCompanion(), -1305061342);
    }

    private static final Object IsEnabledMessageCompanion(DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase, boolean z) {
        return ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{digitalActivationTermsAndConditionsUseCase, Boolean.valueOf(z)}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 2137927541, u.b.ColorUtilsCompanion(), -2137927537);
    }

    public static /* synthetic */ CompletableSource ColorUtils(DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase, TermAndCondition termAndCondition) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessage = IsEnabledMessage(digitalActivationTermsAndConditionsUseCase, termAndCondition);
        if (i3 == 0) {
            int i4 = 23 / 0;
        }
        return completableSourceIsEnabledMessage;
    }

    public static /* synthetic */ TermAndConditionContent FlutterError(DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase, XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        TermAndConditionContent termAndConditionContent = (TermAndConditionContent) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{digitalActivationTermsAndConditionsUseCase, xPDigitalAccountBody}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1316430891, u.b.ColorUtilsCompanion(), -1316430889);
        int i3 = ToggleMessageCompanion + 7;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return termAndConditionContent;
    }

    public static /* synthetic */ TermAndConditionContent ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        TermAndConditionContent termAndConditionContent = (TermAndConditionContent) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1305061345, u.b.ColorUtilsCompanion(), -1305061342);
        int i3 = ToggleMessageCompanion + 21;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return termAndConditionContent;
    }

    public static /* synthetic */ TermAndConditionContent IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermAndConditionContent termAndConditionContentToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = Messages_gKt + 29;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return termAndConditionContentToggleMessageCompanion;
    }

    public static /* synthetic */ CompletableSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(function1, obj);
        }
        Messages_gKt(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Object ColorUtilsCompanion(DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{digitalActivationTermsAndConditionsUseCase, Boolean.valueOf(z)}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 2137927541, u.b.ColorUtilsCompanion(), -2137927537);
        int i4 = ToggleMessageCompanion + 19;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = Messages_gKt + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zWakelockPlusApiCompanion;
    }

    public static /* synthetic */ List FlutterError(DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase, Pair pair) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(digitalActivationTermsAndConditionsUseCase, pair);
        }
        ColorUtils(digitalActivationTermsAndConditionsUseCase, pair);
        throw null;
    }

    public static /* synthetic */ List FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        List list = (List) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1018136991, u.b.ColorUtilsCompanion(), -1018136990);
        int i4 = ToggleMessageCompanion + 67;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return list;
    }
}
