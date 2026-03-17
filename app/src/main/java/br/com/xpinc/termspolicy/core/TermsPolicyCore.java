package br.com.xpinc.termspolicy.core;

import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import br.com.xpinc.termspolicy.core.TermsPolicy;
import br.com.xpinc.termspolicy.core.data.model.TermsAccordance;
import br.com.xpinc.termspolicy.core.data.service.TermsPolicyCustomRemoteService;
import br.com.xpinc.termspolicy.core.data.service.TermsPolicyRemoteService;
import br.com.xpinc.termspolicy.core.data.service.TermsPolicyRicoRemoteServiceLegacy;
import br.com.xpinc.termspolicy.core.data.service.TermsPolicyServiceBuilder;
import br.com.xpinc.termspolicy.core.data.service.TermsPolicyXpRemoteService;
import br.com.xpinc.termspolicy.core.lgpd.LgpdCore;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0005J\u001a\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0004\u001a\u00020\u0010¢\u0006\u0004\b\u0004\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\n\u0010\u0015R\u001f\u0010\u0006\u001a\u0006*\u00020\u00170\u00178CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\u0006*\u00020\u001c0\u001c8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u000e\u001a\u0006*\u00020\u001f0\u001f8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0013\u0010 R\u001f\u0010\n\u001a\u0006*\u00020\u001f0\u001f8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\u0018\u0010 R\u001f\u0010\u0013\u001a\u0006*\u00020\u001f0\u001f8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u0006\u0010 R\u001f\u0010\u001d\u001a\u0006*\u00020\u001f0\u001f8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u0016\u0010 R\u001f\u0010!\u001a\u0006*\u00020\"0\"8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u000e\u0010#R\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\u0018\u001a\u00020%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010&"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicyCore;", "", "", "Lbr/com/xpinc/termspolicy/core/data/model/Terms;", "FlutterError", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtils", "", "p0", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;", "IsEnabledMessage", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/termspolicy/core/lgpd/LgpdCore;", "()Lbr/com/xpinc/termspolicy/core/lgpd/LgpdCore;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;", "ToggleMessage", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;", "()Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;", "ColorUtilsCompanion", "Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRemoteService;", "WakelockPlusApiCompanion", "Lkotlin/Lazy;", "WakelockPlusApi", "()Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRemoteService;", "Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRicoRemoteServiceLegacy;", "Messages_gKt", "()Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRicoRemoteServiceLegacy;", "Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyXpRemoteService;", "()Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyXpRemoteService;", "ToggleMessageCompanion", "Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyCustomRemoteService;", "()Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyCustomRemoteService;", "I", "", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyCore {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCodec = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final TermsPolicy.Settings ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~(i5 | i3);
        int i8 = i2 | i7;
        int i9 = (~(i3 | (~i2))) | i5;
        int i10 = i5 + i2 + i + ((-1932811043) * i6) + (1521317780 * i4);
        int i11 = i10 * i10;
        int i12 = ((i5 * (-919556932)) - 154402816) + ((-919556932) * i2) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i) + ((-2098724864) * i6) + ((-1398800384) * i4) + ((-1444151296) * i11);
        int i13 = (i5 * 1794637580) + 2133191799 + (i2 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i * 1794637741) + (i6 * (-1844343719)) + (i4 * (-1188939004)) + (i11 * (-394526720));
        int i14 = i12 + (i13 * i13 * 821297152);
        if (i14 != 1) {
            return i14 != 2 ? i14 != 3 ? i14 != 4 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
        }
        TermsPolicyCore termsPolicyCore = (TermsPolicyCore) objArr[0];
        int i15 = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyCore, "");
        TermsPolicyRemoteService termsPolicyRemoteServiceWakelockPlusApi = new TermsPolicyServiceBuilder(termsPolicyCore.ColorUtilsCompanion).WakelockPlusApi();
        int i16 = ArtificialStackFrames + 15;
        WakelockPlusApiCodec = i16 % 128;
        int i17 = i16 % 2;
        return termsPolicyRemoteServiceWakelockPlusApi;
    }

    private final TermsPolicyRemoteService WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 97;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyRemoteService termsPolicyRemoteService = (TermsPolicyRemoteService) this.ColorUtils.getValue();
        int i4 = ArtificialStackFrames + 15;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return termsPolicyRemoteService;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TermsPolicyCore termsPolicyCore = (TermsPolicyCore) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        TermsPolicyRicoRemoteServiceLegacy termsPolicyRicoRemoteServiceLegacy = (TermsPolicyRicoRemoteServiceLegacy) termsPolicyCore.FlutterError.getValue();
        int i3 = ArtificialStackFrames + 33;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return termsPolicyRicoRemoteServiceLegacy;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TermsPolicyCore termsPolicyCore = (TermsPolicyCore) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyCore, "");
        TermsPolicyRicoRemoteServiceLegacy termsPolicyRicoRemoteServiceLegacyColorUtilsCompanion = new TermsPolicyServiceBuilder(termsPolicyCore.ColorUtilsCompanion).ColorUtilsCompanion();
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return termsPolicyRicoRemoteServiceLegacyColorUtilsCompanion;
        }
        throw null;
    }

    private final TermsPolicyXpRemoteService ToggleMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TermsPolicyXpRemoteService termsPolicyXpRemoteService = (TermsPolicyXpRemoteService) this.IsEnabledMessageCompanion.getValue();
        int i3 = ArtificialStackFrames + 29;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 40 / 0;
        }
        return termsPolicyXpRemoteService;
    }

    private static final TermsPolicyXpRemoteService ArtificialStackFrames(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyCore, "");
        TermsPolicyXpRemoteService termsPolicyXpRemoteServiceFlutterError = new TermsPolicyServiceBuilder(termsPolicyCore.ColorUtilsCompanion).FlutterError();
        int i2 = WakelockPlusApiCodec + 59;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return termsPolicyXpRemoteServiceFlutterError;
    }

    private final TermsPolicyXpRemoteService WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 105;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return (TermsPolicyXpRemoteService) this.IsEnabledMessage.getValue();
        }
        throw null;
    }

    private static final TermsPolicyXpRemoteService WakelockPlusApiCompanioncodec2(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyCore, "");
        TermsPolicyXpRemoteService termsPolicyXpRemoteServiceMessages_gKt = new TermsPolicyServiceBuilder(termsPolicyCore.ColorUtilsCompanion).Messages_gKt();
        int i2 = WakelockPlusApiCodec + 33;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return termsPolicyXpRemoteServiceMessages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final TermsPolicyXpRemoteService ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 35;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return (TermsPolicyXpRemoteService) this.ToggleMessage.getValue();
        }
        int i3 = 83 / 0;
        return (TermsPolicyXpRemoteService) this.ToggleMessage.getValue();
    }

    private static final TermsPolicyXpRemoteService WakelockPlusApi(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyCore, "");
        TermsPolicyXpRemoteService termsPolicyXpRemoteServiceIsEnabledMessage = new TermsPolicyServiceBuilder(termsPolicyCore.ColorUtilsCompanion).IsEnabledMessage();
        int i2 = ArtificialStackFrames + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return termsPolicyXpRemoteServiceIsEnabledMessage;
    }

    private final TermsPolicyXpRemoteService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return (TermsPolicyXpRemoteService) this.Messages_gKt.getValue();
        }
        throw null;
    }

    private static final TermsPolicyXpRemoteService ToggleMessageCompanion(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyCore, "");
        TermsPolicyXpRemoteService termsPolicyXpRemoteService = (TermsPolicyXpRemoteService) TermsPolicyServiceBuilder.ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -403121624, 403121624, new Object[]{new TermsPolicyServiceBuilder(termsPolicyCore.ColorUtilsCompanion)}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
        int i2 = ArtificialStackFrames + 81;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return termsPolicyXpRemoteService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final TermsPolicyCustomRemoteService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return (TermsPolicyCustomRemoteService) this.ToggleMessageCompanion.getValue();
        }
        int i3 = 6 / 0;
        return (TermsPolicyCustomRemoteService) this.ToggleMessageCompanion.getValue();
    }

    private static final TermsPolicyCustomRemoteService Messages_gKt(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyCore, "");
        TermsPolicyCustomRemoteService termsPolicyCustomRemoteService = (TermsPolicyCustomRemoteService) TermsPolicyServiceBuilder.ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1058468107, 1058468108, new Object[]{new TermsPolicyServiceBuilder(termsPolicyCore.ColorUtilsCompanion)}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return termsPolicyCustomRemoteService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.termspolicy.core.data.model.Terms>> r15) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.core.TermsPolicyCore.FlutterError(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x009a, code lost:
    
        if (r13 == r2) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x00b3, code lost:
    
        if (r13 == r2) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00b5, code lost:
    
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.termspolicy.core.data.model.Terms>> r13) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.core.TermsPolicyCore.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x010e, code lost:
    
        if (r14 == r2) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x011e, code lost:
    
        if (r14 == r2) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0120, code lost:
    
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(int r13, kotlin.coroutines.Continuation<? super br.com.xpinc.termspolicy.core.data.model.TermsDetail> r14) {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.core.TermsPolicyCore.IsEnabledMessage(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object IsEnabledMessageCompanion(TermsAccordance termsAccordance, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() instanceof TermsPolicy.Environment.CustomUrls) {
            Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion().IsEnabledMessageCompanion(((TermsPolicy.Environment.CustomUrls) this.ColorUtilsCompanion.IsEnabledMessageCompanion()).ColorUtilsCompanion(), termsAccordance, continuation);
            return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
        }
        TermsPolicy.Brand brandColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        if (Intrinsics.areEqual(brandColorUtilsCompanion, TermsPolicy.Brand.RicoLegacy.INSTANCE)) {
            Object objColorUtils = ((TermsPolicyRicoRemoteServiceLegacy) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -135940732, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 135940736, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this})).ColorUtils(termsAccordance, continuation);
            return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(brandColorUtilsCompanion, TermsPolicy.Brand.Rico.INSTANCE)) {
            Object objColorUtils2 = ToggleMessage().ColorUtils(this.WakelockPlusApiCompanion, termsAccordance, continuation);
            if (objColorUtils2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            int i2 = ArtificialStackFrames + 23;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 74 / 0;
            }
            return objColorUtils2;
        }
        Object obj = null;
        if (Intrinsics.areEqual(brandColorUtilsCompanion, TermsPolicy.Brand.Xp.INSTANCE)) {
            int i4 = WakelockPlusApiCodec + 69;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                WakelockPlusApiCompanion().ColorUtils(this.WakelockPlusApiCompanion, termsAccordance, continuation);
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                obj.hashCode();
                throw null;
            }
            Object objColorUtils3 = WakelockPlusApiCompanion().ColorUtils(this.WakelockPlusApiCompanion, termsAccordance, continuation);
            if (objColorUtils3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objColorUtils3;
            }
            Unit unit = Unit.INSTANCE;
            int i5 = ArtificialStackFrames + 11;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            return unit;
        }
        if (!(!Intrinsics.areEqual(brandColorUtilsCompanion, TermsPolicy.Brand.InfoMoney.INSTANCE))) {
            Object objColorUtils4 = ColorUtils().ColorUtils(this.WakelockPlusApiCompanion, termsAccordance, continuation);
            if (objColorUtils4 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            int i7 = ArtificialStackFrames + 73;
            WakelockPlusApiCodec = i7 % 128;
            if (i7 % 2 != 0) {
                return objColorUtils4;
            }
            obj.hashCode();
            throw null;
        }
        if (brandColorUtilsCompanion instanceof TermsPolicy.Brand.Custom) {
            Object objColorUtils5 = ColorUtilsCompanion().ColorUtils(this.WakelockPlusApiCompanion, termsAccordance, continuation);
            if (objColorUtils5 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            int i8 = WakelockPlusApiCodec + 87;
            ArtificialStackFrames = i8 % 128;
            if (i8 % 2 == 0) {
                return objColorUtils5;
            }
            throw null;
        }
        Object objColorUtilsCompanion = WakelockPlusApi().ColorUtilsCompanion(this.WakelockPlusApi, termsAccordance, continuation);
        if (objColorUtilsCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        int i9 = ArtificialStackFrames + 71;
        WakelockPlusApiCodec = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 46 / 0;
        }
        return objColorUtilsCompanion;
    }

    public final LgpdCore FlutterError() {
        int i = 2 % 2;
        LgpdCore lgpdCore = new LgpdCore(this);
        int i2 = WakelockPlusApiCodec + 97;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return lgpdCore;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TermsPolicyCore termsPolicyCore = (TermsPolicyCore) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr2 = {termsPolicyCore};
            return (TermsPolicyRemoteService) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 796887944, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -796887943, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), objArr2);
        }
        int iColorUtilsCompanion = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TermsPolicyCore termsPolicyCore = (TermsPolicyCore) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyXpRemoteService termsPolicyXpRemoteServiceWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(termsPolicyCore);
        int i4 = WakelockPlusApiCodec + 115;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return termsPolicyXpRemoteServiceWakelockPlusApiCompanioncodec2;
    }

    public final TermsPolicy.Settings IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 95;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        TermsPolicy.Settings settings = this.ColorUtilsCompanion;
        int i5 = i3 + 43;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return settings;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final TermsPolicyRemoteService WakelockPlusApiCodec(TermsPolicyCore termsPolicyCore) {
        Object[] objArr = {termsPolicyCore};
        return (TermsPolicyRemoteService) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 796887944, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -796887943, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), objArr);
    }

    private static final TermsPolicyRicoRemoteServiceLegacy WakelockPlusApiCompanionExternalSyntheticLambda1(TermsPolicyCore termsPolicyCore) {
        Object[] objArr = {termsPolicyCore};
        return (TermsPolicyRicoRemoteServiceLegacy) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1906582186, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1906582183, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), objArr);
    }

    private final TermsPolicyRicoRemoteServiceLegacy Messages_gKt() {
        Object[] objArr = {this};
        return (TermsPolicyRicoRemoteServiceLegacy) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -135940732, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 135940736, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), objArr);
    }

    public static /* synthetic */ TermsPolicyXpRemoteService ToggleMessage(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return ArtificialStackFrames(termsPolicyCore);
        }
        ArtificialStackFrames(termsPolicyCore);
        throw null;
    }

    public static /* synthetic */ TermsPolicyXpRemoteService WakelockPlusApiCompanion(TermsPolicyCore termsPolicyCore) {
        Object[] objArr = {termsPolicyCore};
        return (TermsPolicyXpRemoteService) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -993452116, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 993452116, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), objArr);
    }

    public static /* synthetic */ TermsPolicyXpRemoteService FlutterError(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApi(termsPolicyCore);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TermsPolicyXpRemoteService termsPolicyXpRemoteServiceWakelockPlusApi = WakelockPlusApi(termsPolicyCore);
        int i3 = ArtificialStackFrames + 27;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return termsPolicyXpRemoteServiceWakelockPlusApi;
    }

    public static /* synthetic */ TermsPolicyCustomRemoteService IsEnabledMessage(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyCustomRemoteService termsPolicyCustomRemoteServiceMessages_gKt = Messages_gKt(termsPolicyCore);
        int i4 = ArtificialStackFrames + 63;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return termsPolicyCustomRemoteServiceMessages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TermsPolicyXpRemoteService ColorUtilsCompanion(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion(termsPolicyCore);
        }
        ToggleMessageCompanion(termsPolicyCore);
        throw null;
    }

    public static /* synthetic */ TermsPolicyRicoRemoteServiceLegacy IsEnabledMessageCompanion(TermsPolicyCore termsPolicyCore) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {termsPolicyCore};
            return (TermsPolicyRicoRemoteServiceLegacy) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1906582186, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1906582183, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), objArr);
        }
        int iColorUtilsCompanion = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TermsPolicyRemoteService ColorUtils(TermsPolicyCore termsPolicyCore) {
        Object[] objArr = {termsPolicyCore};
        return (TermsPolicyRemoteService) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -217973732, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 217973734, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), objArr);
    }
}
