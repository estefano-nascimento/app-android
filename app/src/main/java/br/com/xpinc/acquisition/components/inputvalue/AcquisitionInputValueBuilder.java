package br.com.xpinc.acquisition.components.inputvalue;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.adapter.AcquisitionInputValueValidator;
import br.com.xpinc.acquisition.components.adapter.ValueStateMessage;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputActionsOptionsVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueVO;
import br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionButtonValidationWatcherControl;
import br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl;
import br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionMinMaxWatcherControl;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.ComponentVisibilityListener;
import br.com.xpinc.acquisition.components.utils.NotifyChangeListener;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.google.android.gms.measurement.internal.zzga;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.model.Action;
import com.xpinc.soma.inputs.SomaTransactionActionsVO;
import com.xpinc.soma.inputs.SomaTransactionMessage;
import com.xpinc.soma.inputs.SomaTransactionMessageType;
import com.xpinc.soma.inputs.SomaTransactionType;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.inputs.SomaTransactionsVO;
import com.xpinc.soma.utils.ViewExtentionKt;
import io.reactivex.internal.operators.observable.ObservableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\t\u0018\u0000 ?2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001?B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ3\u0010\f\u001a\u00020\u00002$\u0010\u0006\u001a \u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u0010\u0012\u000b\u0012\t\u0018\u00010\u000f¢\u0006\u0002\b\u0010\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\u0004\b\f\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0015\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0017¢\u0006\u0004\b\u0015\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\f\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\f\u0010 J!\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020!2\b\u0010\b\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\u001e\u0010\"J\u000f\u0010\f\u001a\u00020!H\u0002¢\u0006\u0004\b\f\u0010#J*\u0010\f\u001a\u00020\u00112\u0019\u0010\u0006\u001a\u0015\u0012\t\u0012\u00070!¢\u0006\u0002\b\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010$H\u0016¢\u0006\u0004\b\f\u0010%J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001dJ\u0017\u0010&\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010\u001dJ\u0017\u0010\f\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\f\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010'J\u0017\u0010\f\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020!H\u0016¢\u0006\u0004\b\f\u0010(J\u001f\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010)J\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020!H\u0016¢\u0006\u0004\b\u001e\u0010(J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020!H\u0016¢\u0006\u0004\b\u0015\u0010(J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u0015\u0010*J\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010+J'\u0010\u001e\u001a\u00020\u001f2\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000f0,\"\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001e\u0010-J\u0019\u0010\f\u001a\u00020\u001f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\f\u0010.J\u0013\u0010\u001a\u001a\u00020!*\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010/R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00100R\u0016\u0010\u001a\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u001e\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00105R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f068\u0017X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b\u0015\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010:R6\u00107\u001a\"\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u0010\u0012\u000b\u0012\t\u0018\u00010\u000f¢\u0006\u0002\b\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010<R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0014068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u00108R\u0016\u0010&\u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b=\u00102R\u0016\u00103\u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u00102R$\u0010>\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u001f8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\f\u00102\"\u0004\b\u001c\u0010 "}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionInputValueBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentVisibilityListener;", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionMinMaxWatcherControl$MinMaxListener;", "Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionQuantityValuesListener;", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionButtonValidationWatcherControl$InputValueButtonValidationListener;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "p1", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;)V", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;)Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionInputValueBuilder;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "", "(Lkotlin/jvm/functions/Function2;)Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionInputValueBuilder;", "", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionCustomWatcherControl;", "IsEnabledMessageCompanion", "(Ljava/util/List;)Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionInputValueBuilder;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;", "Lcom/xpinc/soma/inputs/SomaTransactions;", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;)Lcom/xpinc/soma/inputs/SomaTransactions;", "FlutterError", "(Lcom/xpinc/soma/inputs/SomaTransactions;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;)V", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;)V", "ColorUtilsCompanion", "", "(Z)V", "", "(DLjava/lang/Double;)V", "()D", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "WakelockPlusApiCompanion", "(Ljava/lang/String;)V", "(D)V", "(DLjava/lang/String;)V", "(DZ)V", "()V", "", "([Ljava/lang/String;)Z", "(Ljava/lang/String;)Z", "(Ljava/lang/String;)D", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "ArtificialStackFrames", "Z", "Messages_gKt", "Lcom/xpinc/soma/inputs/SomaTransactions;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;", "", "ToggleMessage", "Ljava/util/List;", "()Ljava/util/List;", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;", "WakelockPlusApi", "Lkotlin/jvm/functions/Function2;", "ToggleMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionInputValueBuilder implements ComponentVisibilityListener, AcquisitionMinMaxWatcherControl.MinMaxListener, AcquisitionQuantityValuesListener, AcquisitionButtonValidationWatcherControl.InputValueButtonValidationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private AcquisitionInputValueVO IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final NotifyChangeListener IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private AcquisitionInputValueValidator WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<AcquisitionCustomWatcherControl> ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SomaTransactions ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final List<String> ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Function2<? super String, ? super String, Unit> ToggleMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~(i4 | i6);
        int i8 = ~(i6 | i3);
        int i9 = i7 | i8;
        int i10 = ~i4;
        int i11 = ~i6;
        int i12 = (~(i10 | i3)) | (~(i10 | i11)) | (~(i11 | i3));
        int i13 = ~i3;
        int i14 = i12 | (~(i13 | i4 | i6));
        int i15 = (~(i13 | i11)) | i4 | i8;
        int i16 = i4 + i6 + i + (1962400304 * i2) + (1167700406 * i5);
        int i17 = i16 * i16;
        int i18 = ((i4 * (-1019457937)) - 559939584) + ((-1019457937) * i6) + (2001489518 * i9) + (i14 * (-2001489518)) + ((-2001489518) * i15) + (1274019840 * i) + ((-1660944384) * i2) + ((-325058560) * i5) + (867827712 * i17);
        int i19 = ((i4 * (-1629562239)) - 1134582380) + (i6 * (-1629562239)) + (i9 * (-910)) + (i14 * 910) + (i15 * 910) + (i * (-1629561329)) + (i2 * (-1621399344)) + (i5 * (-873382486)) + (i17 * 1407582208);
        int i20 = i18 + (i19 * i19 * (-1895432192));
        return i20 != 1 ? i20 != 2 ? i20 != 3 ? i20 != 4 ? ColorUtils(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public AcquisitionInputValueBuilder(Context context, NotifyChangeListener notifyChangeListener) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(notifyChangeListener, "");
        this.IsEnabledMessageCompanion = notifyChangeListener;
        this.ColorUtilsCompanion = new SomaTransactions(context, null, 0, 0, 14, null);
        this.ColorUtils = new ArrayList();
        this.ToggleMessageCompanion = new ArrayList();
        this.Messages_gKt = true;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionInputValueBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025 A[PHI: r1
      0x0025: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v5 java.lang.String) binds: [B:10:0x0023, B:7:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils(boolean r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r4.WakelockPlusApiCompanionExternalSyntheticLambda1 = r5
            br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueVO r1 = r4.IsEnabledMessage
            if (r1 == 0) goto L2a
            int r2 = br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 5
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCodec = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L1f
            java.lang.String r1 = r1.getUniqueId()
            r2 = 29
            int r2 = r2 / 0
            if (r1 == 0) goto L2a
            goto L25
        L1f:
            java.lang.String r1 = r1.getUniqueId()
            if (r1 == 0) goto L2a
        L25:
            br.com.xpinc.acquisition.components.utils.NotifyChangeListener r2 = r4.IsEnabledMessageCompanion
            r2.IsEnabledMessageCompanion(r5, r1)
        L2a:
            int r5 = br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCodec
            int r5 = r5 + 23
            int r1 = r5 % 128
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCompanioncodec2 = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.ColorUtils(boolean):void");
    }

    public final AcquisitionInputValueBuilder IsEnabledMessage(AcquisitionInputValueValidator p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 1;
        WakelockPlusApiCodec = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            this.WakelockPlusApi = p0;
            throw null;
        }
        this.WakelockPlusApi = p0;
        int i4 = i2 + 15;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return this;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionInputValueBuilder acquisitionInputValueBuilder = (AcquisitionInputValueBuilder) objArr[0];
        Function2<? super String, ? super String, Unit> function2 = (Function2) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function2, "");
            acquisitionInputValueBuilder.ToggleMessage = function2;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function2, "");
        acquisitionInputValueBuilder.ToggleMessage = function2;
        int i3 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            return acquisitionInputValueBuilder;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionInputValueBuilder IsEnabledMessageCompanion(List<? extends AcquisitionCustomWatcherControl> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessageCompanion.addAll(p0);
        int i4 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final SomaTransactions IsEnabledMessageCompanion(AcquisitionInputValueVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaTransactions somaTransactions = this.ColorUtilsCompanion;
        somaTransactions.setTag(p0.getUniqueId());
        IsEnabledMessageCompanion().addAll(p0.getNotifyIds());
        ColorUtils(p0);
        IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{this, p0}, ObservableMap.ColorUtils(), -298166190, ObservableMap.ColorUtils(), 298166193);
        ColorUtilsCompanion(p0);
        FlutterError(somaTransactions, p0);
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(somaTransactions, new AcquisitionComponentSpacingVO(0, 0, R.dimen.ICustomTabsCallback, R.dimen.ICustomTabsCallback, 3, null));
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return somaTransactions;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError(SomaTransactions p0, AcquisitionInputValueVO p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (!p1.isHidden()) {
            ViewExtentionKt.FlutterError(p0);
            return;
        }
        int i4 = WakelockPlusApiCodec + 105;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        ColorUtils(false);
        Function2<? super String, ? super String, Unit> function2 = this.ToggleMessage;
        if (function2 != null) {
            int i6 = WakelockPlusApiCodec + 93;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            int i7 = i6 % 2;
            function2.invoke(IdManager.DEFAULT_VERSION_NAME, p1.getSendableData());
        }
        ViewExtentionKt.IsEnabledMessageCompanion(p0);
    }

    private final void ColorUtils(AcquisitionInputValueVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion = ColorUtilsCompanion(p0.getCarouselOptions().getFirst(), p0.getCarouselOptions().getSecond(), p0.getCarouselOptions().getThird());
        int i4 = WakelockPlusApiCodec + 83;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(AcquisitionInputValueVO p0) {
        int i = 2 % 2;
        AcquisitionMinMaxWatcherControl acquisitionMinMaxWatcherControl = new AcquisitionMinMaxWatcherControl();
        acquisitionMinMaxWatcherControl.ColorUtilsCompanion(this.WakelockPlusApi);
        Object[] objArr = {acquisitionMinMaxWatcherControl, p0.getRules()};
        AcquisitionMinMaxWatcherControl.ColorUtilsCompanion(zzga.ColorUtils(), -1097986087, zzga.ColorUtils(), 1097986088, zzga.ColorUtils(), objArr, zzga.ColorUtils());
        acquisitionMinMaxWatcherControl.IsEnabledMessage(p0.getInputFeedback());
        acquisitionMinMaxWatcherControl.ColorUtilsCompanion(this);
        this.ColorUtilsCompanion.IsEnabledMessage(acquisitionMinMaxWatcherControl);
        AcquisitionButtonValidationWatcherControl acquisitionButtonValidationWatcherControl = new AcquisitionButtonValidationWatcherControl();
        acquisitionButtonValidationWatcherControl.ColorUtils(this);
        this.ColorUtilsCompanion.IsEnabledMessage(acquisitionButtonValidationWatcherControl);
        for (AcquisitionCustomWatcherControl acquisitionCustomWatcherControl : this.ToggleMessageCompanion) {
            int i2 = WakelockPlusApiCodec + 67;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            acquisitionCustomWatcherControl.IsEnabledMessage(p0.getRules());
            acquisitionCustomWatcherControl.ColorUtils(p0.getRoundType());
            acquisitionCustomWatcherControl.ColorUtils(this);
            this.ColorUtilsCompanion.IsEnabledMessage(acquisitionCustomWatcherControl);
            int i4 = WakelockPlusApiCompanioncodec2 + 33;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[PHI: r1
      0x002c: PHI (r1v8 com.xpinc.soma.inputs.SomaTransactions) = (r1v4 com.xpinc.soma.inputs.SomaTransactions), (r1v10 com.xpinc.soma.inputs.SomaTransactions) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 com.xpinc.soma.inputs.SomaTransactions) = (r1v4 com.xpinc.soma.inputs.SomaTransactions), (r1v10 com.xpinc.soma.inputs.SomaTransactions) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.acquisition.components.utils.ComponentVisibilityListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(boolean r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCodec
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L17
            com.xpinc.soma.inputs.SomaTransactions r1 = r4.ColorUtilsCompanion
            r3 = 75
            int r3 = r3 / r2
            if (r5 == 0) goto L2c
            goto L1b
        L17:
            com.xpinc.soma.inputs.SomaTransactions r1 = r4.ColorUtilsCompanion
            if (r5 == 0) goto L2c
        L1b:
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r1)
            boolean r2 = r4.Messages_gKt
            int r5 = br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 109
            int r1 = r5 % 128
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCodec = r1
            int r5 = r5 % r0
            goto L31
        L2c:
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r1)
        L31:
            r4.ColorUtils(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.IsEnabledMessage(boolean):void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        double dIsEnabledMessage;
        Double dFlutterError;
        AcquisitionInputValueBuilder acquisitionInputValueBuilder = (AcquisitionInputValueBuilder) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        acquisitionInputValueBuilder.FlutterError = true;
        Iterator<T> it = acquisitionInputValueBuilder.ToggleMessageCompanion.iterator();
        while (it.hasNext()) {
            int i2 = WakelockPlusApiCodec + 89;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 == 0) {
                ((AcquisitionCustomWatcherControl) it.next()).ColorUtilsCompanion(dDoubleValue);
                int i3 = 49 / 0;
            } else {
                ((AcquisitionCustomWatcherControl) it.next()).ColorUtilsCompanion(dDoubleValue);
            }
        }
        SomaTransactions somaTransactions = acquisitionInputValueBuilder.ColorUtilsCompanion;
        AcquisitionInputValueValidator acquisitionInputValueValidator = acquisitionInputValueBuilder.WakelockPlusApi;
        if (acquisitionInputValueValidator == null || (dFlutterError = acquisitionInputValueValidator.FlutterError(dDoubleValue, acquisitionInputValueBuilder.IsEnabledMessage())) == null) {
            dIsEnabledMessage = dDoubleValue * acquisitionInputValueBuilder.IsEnabledMessage();
        } else {
            int i4 = WakelockPlusApiCodec + 53;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            dIsEnabledMessage = dFlutterError.doubleValue();
        }
        somaTransactions.setValue(dIsEnabledMessage);
        Function2<? super String, ? super String, Unit> function2 = acquisitionInputValueBuilder.ToggleMessage;
        Object obj = null;
        if (function2 != null) {
            int i6 = WakelockPlusApiCodec + 55;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            if (i6 % 2 == 0) {
                acquisitionInputValueBuilder.ColorUtilsCompanion.getValue();
                AcquisitionInputValueVO acquisitionInputValueVO = acquisitionInputValueBuilder.IsEnabledMessage;
                obj.hashCode();
                throw null;
            }
            double value = acquisitionInputValueBuilder.ColorUtilsCompanion.getValue();
            AcquisitionInputValueVO acquisitionInputValueVO2 = acquisitionInputValueBuilder.IsEnabledMessage;
            function2.invoke(String.valueOf(value), acquisitionInputValueVO2 != null ? acquisitionInputValueVO2.getSendableData() : null);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final double IsEnabledMessage() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCompanioncodec2
            int r2 = r1 + 29
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCodec = r3
            int r2 = r2 % r0
            br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueVO r2 = r5.IsEnabledMessage
            if (r2 == 0) goto L3d
            int r1 = r1 + 73
            int r3 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCodec = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L38
            br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO r1 = r2.getRules()
            if (r1 == 0) goto L3d
            int r2 = br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 123
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCodec = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L33
            double r1 = r1.getUnitValue()
            r3 = 60
            int r3 = r3 / 0
            goto L3f
        L33:
            double r1 = r1.getUnitValue()
            goto L3f
        L38:
            r2.getRules()
            r0 = 0
            throw r0
        L3d:
            r1 = 0
        L3f:
            int r3 = br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCompanioncodec2
            int r3 = r3 + 119
            int r4 = r3 % 128
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.WakelockPlusApiCodec = r4
            int r3 = r3 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder.IsEnabledMessage():double");
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void IsEnabledMessage(Function1<? super Double, Unit> p0) {
        AcquisitionInputValueVO acquisitionInputValueVO;
        Iterator it;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError = true;
            acquisitionInputValueVO = this.IsEnabledMessage;
            if (acquisitionInputValueVO == null) {
                return;
            }
        } else {
            this.FlutterError = true;
            acquisitionInputValueVO = this.IsEnabledMessage;
            if (acquisitionInputValueVO == null) {
                return;
            }
        }
        AcquisitionInputValueRulesVO rules = acquisitionInputValueVO.getRules();
        if (rules != null) {
            int i3 = WakelockPlusApiCompanioncodec2 + 9;
            WakelockPlusApiCodec = i3 % 128;
            if (i3 % 2 != 0) {
                it = this.ToggleMessageCompanion.iterator();
                int i4 = 72 / 0;
            } else {
                it = this.ToggleMessageCompanion.iterator();
            }
            while (it.hasNext()) {
                ((AcquisitionCustomWatcherControl) it.next()).ColorUtilsCompanion(rules.getMaximumQuantity());
            }
            this.ColorUtilsCompanion.setValue(rules.getMaximumValue());
            Function2<? super String, ? super String, Unit> function2 = this.ToggleMessage;
            if (function2 != null) {
                int i5 = WakelockPlusApiCodec + 101;
                WakelockPlusApiCompanioncodec2 = i5 % 128;
                String sendableData = null;
                if (i5 % 2 == 0) {
                    this.ColorUtilsCompanion.getValue();
                    throw null;
                }
                double value = this.ColorUtilsCompanion.getValue();
                AcquisitionInputValueVO acquisitionInputValueVO2 = this.IsEnabledMessage;
                if (acquisitionInputValueVO2 != null) {
                    int i6 = WakelockPlusApiCompanioncodec2 + 9;
                    WakelockPlusApiCodec = i6 % 128;
                    int i7 = i6 % 2;
                    sendableData = acquisitionInputValueVO2.getSendableData();
                }
                function2.invoke(String.valueOf(value), sendableData);
            }
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AcquisitionInputValueBuilder acquisitionInputValueBuilder = (AcquisitionInputValueBuilder) objArr[0];
        AcquisitionInputValueVO acquisitionInputValueVO = (AcquisitionInputValueVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        acquisitionInputValueBuilder.IsEnabledMessage = acquisitionInputValueVO;
        if (acquisitionInputValueBuilder.WakelockPlusApiCompanion) {
            acquisitionInputValueBuilder.WakelockPlusApiCompanion(acquisitionInputValueVO);
            return null;
        }
        String inputType = acquisitionInputValueVO.getInputType();
        if (inputType != null && inputType.length() != 0) {
            int i4 = WakelockPlusApiCodec + 41;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            acquisitionInputValueBuilder.IsEnabledMessage(acquisitionInputValueVO);
            return null;
        }
        SomaTransactions somaTransactions = acquisitionInputValueBuilder.ColorUtilsCompanion;
        String informative = acquisitionInputValueVO.getInputFeedback().getInformative();
        somaTransactions.setViewObject(new SomaTransactionsVO(acquisitionInputValueVO.getTitle(), acquisitionInputValueVO.getInitialValue(), informative, null, null, false, null, null, acquisitionInputValueVO.getDisabled(), 248, null));
        return null;
    }

    private final void WakelockPlusApiCompanion(AcquisitionInputValueVO p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.setViewObject(new SomaTransactionsVO(p0.getTitle(), p0.getInitialValue(), null, null, null, false, new SomaTransactionActionsVO(new Action(p0.getCarouselOptions().getFirst(), FlutterError(p0.getCarouselOptions().getFirst()), Action.Operation.PLUS, false, null, 24, null), new Action(p0.getCarouselOptions().getSecond(), FlutterError(p0.getCarouselOptions().getSecond()), Action.Operation.PLUS, false, null, 24, null), new Action(p0.getCarouselOptions().getThird(), FlutterError(p0.getCarouselOptions().getThird()), Action.Operation.PLUS, false, null, 24, null)), null, false, 444, null));
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtils(AcquisitionInputValueBuilder acquisitionInputValueBuilder, AcquisitionInputValueVO acquisitionInputValueVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionInputValueBuilder, "");
        Intrinsics.checkNotNullParameter(acquisitionInputValueVO, "");
        acquisitionInputValueBuilder.ColorUtilsCompanion.setValue(acquisitionInputValueVO.getInitialValue());
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(final AcquisitionInputValueVO p0) {
        SomaTransactionType.Value value;
        SomaTransactionActionsVO somaTransactionActionsVO;
        int i = 2 % 2;
        SomaTransactions somaTransactions = this.ColorUtilsCompanion;
        String title = p0.getTitle();
        double initialValue = p0.getInitialValue();
        String inputType = p0.getInputType();
        if (Intrinsics.areEqual(inputType, FirebaseAnalytics.Param.QUANTITY)) {
            int i2 = WakelockPlusApiCodec + 107;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            value = SomaTransactionType.Unit.INSTANCE;
            int i4 = WakelockPlusApiCompanioncodec2 + 101;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        } else {
            Intrinsics.areEqual(inputType, FirebaseAnalytics.Param.CURRENCY);
            value = SomaTransactionType.Value.INSTANCE;
        }
        SomaTransactionType somaTransactionType = value;
        int size = p0.getActionsOptions().size();
        if (size != 2) {
            int i6 = WakelockPlusApiCodec + 97;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            somaTransactionActionsVO = (i6 % 2 != 0 ? size == 3 : size == 3) ? new SomaTransactionActionsVO(new Action(p0.getActionsOptions().get(0).getTitle(), FlutterError(p0.getActionsOptions().get(0).getValue()), p0.getActionsOptions().get(0).getAction(), false, null, 24, null), new Action(p0.getActionsOptions().get(1).getTitle(), FlutterError(p0.getActionsOptions().get(1).getValue()), p0.getActionsOptions().get(1).getAction(), false, null, 24, null), new Action(p0.getActionsOptions().get(2).getTitle(), FlutterError(p0.getActionsOptions().get(2).getValue()), p0.getActionsOptions().get(2).getAction(), false, null, 24, null)) : null;
        } else {
            somaTransactionActionsVO = new SomaTransactionActionsVO(new Action(((AcquisitionInputActionsOptionsVO) CollectionsKt.first((List) p0.getActionsOptions())).getTitle(), FlutterError(((AcquisitionInputActionsOptionsVO) CollectionsKt.first((List) p0.getActionsOptions())).getValue()), ((AcquisitionInputActionsOptionsVO) CollectionsKt.first((List) p0.getActionsOptions())).getAction(), false, null, 24, null), null, new Action(((AcquisitionInputActionsOptionsVO) CollectionsKt.last((List) p0.getActionsOptions())).getTitle(), FlutterError(((AcquisitionInputActionsOptionsVO) CollectionsKt.last((List) p0.getActionsOptions())).getValue()), ((AcquisitionInputActionsOptionsVO) CollectionsKt.last((List) p0.getActionsOptions())).getAction(), false, null, 24, null), 2, null);
        }
        somaTransactions.setViewObject(new SomaTransactionsVO(title, initialValue, null, somaTransactionType, null, false, somaTransactionActionsVO, null, false, 436, null));
        if (p0.getInitialValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            Handler handler = new Handler(Looper.getMainLooper());
            Runnable runnable = new Runnable() { // from class: br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // java.lang.Runnable
                public final void run() {
                    int i7 = 2 % 2;
                    int i8 = ColorUtils + 93;
                    FlutterError = i8 % 128;
                    int i9 = i8 % 2;
                    AcquisitionInputValueBuilder.ColorUtilsCompanion(this.IsEnabledMessage, p0);
                    int i10 = FlutterError + 95;
                    ColorUtils = i10 % 128;
                    int i11 = i10 % 2;
                }
            };
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 500L);
        }
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionMinMaxWatcherControl.MinMaxListener
    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(true);
        this.ColorUtilsCompanion.setMessage(new SomaTransactionMessage(p0, SomaTransactionMessageType.ColorUtils, 0L, 4, null));
        this.Messages_gKt = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i2 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionMinMaxWatcherControl.MinMaxListener
    public final void IsEnabledMessage(double p0) {
        boolean z;
        int i = 2 % 2;
        if (p0 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i2 = WakelockPlusApiCodec + 29;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        ColorUtils(z);
        this.ColorUtilsCompanion.IsEnabledMessage();
        Function2<? super String, ? super String, Unit> function2 = this.ToggleMessage;
        if (function2 != null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 55;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            AcquisitionInputValueVO acquisitionInputValueVO = this.IsEnabledMessage;
            function2.invoke(String.valueOf(p0), acquisitionInputValueVO != null ? acquisitionInputValueVO.getSendableData() : null);
        }
        this.Messages_gKt = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    private void ColorUtils(double p0, String p1) {
        boolean z;
        String sendableData;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i2 = WakelockPlusApiCompanioncodec2 + 23;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        ColorUtils(z);
        this.ColorUtilsCompanion.setMessage(new SomaTransactionMessage(p1, SomaTransactionMessageType.IsEnabledMessageCompanion, 0L, 4, null));
        Function2<? super String, ? super String, Unit> function2 = this.ToggleMessage;
        if (function2 != null) {
            AcquisitionInputValueVO acquisitionInputValueVO = this.IsEnabledMessage;
            if (acquisitionInputValueVO != null) {
                sendableData = acquisitionInputValueVO.getSendableData();
            } else {
                int i4 = WakelockPlusApiCompanioncodec2 + 67;
                WakelockPlusApiCodec = i4 % 128;
                int i5 = i4 % 2;
                sendableData = null;
            }
            function2.invoke(String.valueOf(p0), sendableData);
        }
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener
    public final void ColorUtilsCompanion(double p0) {
        String warning;
        AcquisitionInputFeedbackVO inputFeedback;
        int i = 2 % 2;
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            int i2 = WakelockPlusApiCodec + 63;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            SomaTransactions somaTransactions = this.ColorUtilsCompanion;
            AcquisitionInputValueVO acquisitionInputValueVO = this.IsEnabledMessage;
            if (acquisitionInputValueVO == null || (inputFeedback = acquisitionInputValueVO.getInputFeedback()) == null) {
                warning = null;
            } else {
                int i3 = WakelockPlusApiCompanioncodec2 + 91;
                WakelockPlusApiCodec = i3 % 128;
                if (i3 % 2 != 0) {
                    warning = inputFeedback.getWarning();
                    int i4 = 11 / 0;
                } else {
                    warning = inputFeedback.getWarning();
                }
                int i5 = WakelockPlusApiCompanioncodec2 + 75;
                WakelockPlusApiCodec = i5 % 128;
                int i6 = i5 % 2;
            }
            if (warning == null) {
                int i7 = WakelockPlusApiCompanioncodec2 + 99;
                WakelockPlusApiCodec = i7 % 128;
                if (i7 % 2 != 0) {
                    throw null;
                }
                warning = "";
            }
            somaTransactions.setMessage(new SomaTransactionMessage(warning, SomaTransactionMessageType.FlutterError, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS));
        }
        this.ColorUtilsCompanion.setValue(p0);
        Function2<? super String, ? super String, Unit> function2 = this.ToggleMessage;
        if (function2 != null) {
            AcquisitionInputValueVO acquisitionInputValueVO2 = this.IsEnabledMessage;
            function2.invoke(String.valueOf(p0), acquisitionInputValueVO2 != null ? acquisitionInputValueVO2.getSendableData() : null);
        }
        int i8 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCodec = i8 % 128;
        if (i8 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener
    public final void IsEnabledMessageCompanion(double p0) {
        AcquisitionInputValueRulesVO rules;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 117;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionInputValueValidator acquisitionInputValueValidator = this.WakelockPlusApi;
        if (acquisitionInputValueValidator != null) {
            AcquisitionInputValueVO acquisitionInputValueVO = this.IsEnabledMessage;
            if (acquisitionInputValueVO != null) {
                rules = acquisitionInputValueVO.getRules();
            } else {
                int i4 = i2 + 63;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                rules = null;
            }
            AcquisitionInputValueVO acquisitionInputValueVO2 = this.IsEnabledMessage;
            ValueStateMessage valueStateMessageFlutterError = acquisitionInputValueValidator.FlutterError(rules, acquisitionInputValueVO2 != null ? acquisitionInputValueVO2.getInputFeedback() : null, p0);
            if (valueStateMessageFlutterError.ColorUtilsCompanion()) {
                ColorUtilsCompanion(valueStateMessageFlutterError.IsEnabledMessage());
                return;
            }
            if (valueStateMessageFlutterError.IsEnabledMessage().length() <= 0) {
                IsEnabledMessage(p0);
                return;
            }
            int i6 = WakelockPlusApiCodec + 105;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            if (i6 % 2 != 0) {
                ColorUtils(p0, valueStateMessageFlutterError.IsEnabledMessage());
            } else {
                ColorUtils(p0, valueStateMessageFlutterError.IsEnabledMessage());
                obj.hashCode();
                throw null;
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String uniqueId;
        AcquisitionInputValueBuilder acquisitionInputValueBuilder = (AcquisitionInputValueBuilder) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        if (!acquisitionInputValueBuilder.FlutterError || zBooleanValue) {
            Iterator<T> it = acquisitionInputValueBuilder.ToggleMessageCompanion.iterator();
            while (it.hasNext()) {
                int i2 = WakelockPlusApiCompanioncodec2 + 59;
                WakelockPlusApiCodec = i2 % 128;
                if (i2 % 2 != 0) {
                    ((AcquisitionCustomWatcherControl) it.next()).ColorUtilsCompanion(dDoubleValue);
                    throw null;
                }
                ((AcquisitionCustomWatcherControl) it.next()).ColorUtilsCompanion(dDoubleValue);
            }
            NotifyChangeListener notifyChangeListener = acquisitionInputValueBuilder.IsEnabledMessageCompanion;
            AcquisitionInputValueVO acquisitionInputValueVO = acquisitionInputValueBuilder.IsEnabledMessage;
            if (acquisitionInputValueVO != null) {
                int i3 = WakelockPlusApiCodec + 65;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                int i4 = i3 % 2;
                uniqueId = acquisitionInputValueVO.getUniqueId();
            } else {
                uniqueId = null;
            }
            if (uniqueId == null) {
                int i5 = WakelockPlusApiCodec + 13;
                int i6 = i5 % 128;
                WakelockPlusApiCompanioncodec2 = i6;
                int i7 = i5 % 2;
                int i8 = i6 + 51;
                WakelockPlusApiCodec = i8 % 128;
                int i9 = i8 % 2;
                uniqueId = "";
            }
            notifyChangeListener.IsEnabledMessageCompanion(dDoubleValue, uniqueId, Double.valueOf(acquisitionInputValueBuilder.IsEnabledMessage()));
        }
        acquisitionInputValueBuilder.FlutterError = false;
        return null;
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionButtonValidationWatcherControl.InputValueButtonValidationListener
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 71;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this.WakelockPlusApi != null && !this.FlutterError) {
            int i4 = i2 + 71;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            ColorUtils(true);
            int i6 = WakelockPlusApiCompanioncodec2 + 85;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCodec = i8 % 128;
        if (i8 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static boolean ColorUtilsCompanion(String... p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int length = p0.length;
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = WakelockPlusApiCompanioncodec2 + 19;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 != 0) {
                ((Boolean) IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{p0[i4]}, ObservableMap.ColorUtils(), -1709495636, ObservableMap.ColorUtils(), 1709495636)).booleanValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!((Boolean) IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{p0[i4]}, ObservableMap.ColorUtils(), -1709495636, ObservableMap.ColorUtils(), 1709495636)).booleanValue()) {
                int i6 = WakelockPlusApiCodec + 123;
                WakelockPlusApiCompanioncodec2 = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
        }
        return true;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        boolean z = false;
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 113;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        if (str != null) {
            int i5 = i2 + 73;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            String str2 = str;
            if (str2.length() > 0 && !StringsKt.isBlank(str2)) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    private static double FlutterError(String str) {
        int i = 2 % 2;
        double d = Double.parseDouble(new Regex(",\\d{2}").replace(StringsKt.replace$default(StringsKt.replace$default(str, "R$ ", "", false, 4, (Object) null), ".", "", false, 4, (Object) null), ""));
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return d;
    }

    public final AcquisitionInputValueBuilder IsEnabledMessage(Function2<? super String, ? super String, Unit> p0) {
        return (AcquisitionInputValueBuilder) IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{this, p0}, ObservableMap.ColorUtils(), 1357973836, ObservableMap.ColorUtils(), -1357973832);
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void ColorUtilsCompanion(double p0, Double p1) {
        IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{this, Double.valueOf(p0), p1}, ObservableMap.ColorUtils(), -161860860, ObservableMap.ColorUtils(), 161860862);
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener
    public final void IsEnabledMessageCompanion(double p0, boolean p1) {
        IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{this, Double.valueOf(p0), Boolean.valueOf(p1)}, ObservableMap.ColorUtils(), -16296387, ObservableMap.ColorUtils(), 16296388);
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final List<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 27;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<String> list = this.ColorUtils;
        int i4 = i2 + 53;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private final void FlutterError(AcquisitionInputValueVO p0) {
        IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{this, p0}, ObservableMap.ColorUtils(), -298166190, ObservableMap.ColorUtils(), 298166193);
    }

    private static boolean IsEnabledMessage(String p0) {
        return ((Boolean) IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{p0}, ObservableMap.ColorUtils(), -1709495636, ObservableMap.ColorUtils(), 1709495636)).booleanValue();
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 == 0) {
            int i2 = 94 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(AcquisitionInputValueBuilder acquisitionInputValueBuilder, AcquisitionInputValueVO acquisitionInputValueVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(acquisitionInputValueBuilder, acquisitionInputValueVO);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
    }
}
