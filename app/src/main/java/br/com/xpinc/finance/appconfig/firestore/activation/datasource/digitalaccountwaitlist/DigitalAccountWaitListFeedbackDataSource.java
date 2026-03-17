package br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist;

import android.content.res.Resources;
import br.com.xpinc.finance.appconfig.R;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import com.google.firebase.firestore.DocumentSnapshot;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/DigitalAccountWaitListFeedbackDataSource;", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/IDigitalAccountWaitListFeedbackDataSource;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p0", "Landroid/content/res/Resources;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/firestore/IFirestore;Landroid/content/res/Resources;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/model/DigitalAccountWaitListFeedbackDTO;", "FlutterError", "()Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "Landroid/content/res/Resources;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountWaitListFeedbackDataSource implements IDigitalAccountWaitListFeedbackDataSource {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources ColorUtils;
    private final IFirestore IsEnabledMessage;

    @Inject
    public DigitalAccountWaitListFeedbackDataSource(IFirestore iFirestore, Resources resources) {
        Intrinsics.checkNotNullParameter(iFirestore, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessage = iFirestore;
        this.ColorUtils = resources;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/DigitalAccountWaitListFeedbackDataSource$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final DigitalAccountWaitListFeedbackDTO ColorUtils(DocumentSnapshot documentSnapshot) {
        DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO;
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(documentSnapshot, "");
            Object object = documentSnapshot.toObject(DigitalAccountWaitListFeedbackDTO.class);
            Intrinsics.checkNotNull(object);
            digitalAccountWaitListFeedbackDTO = (DigitalAccountWaitListFeedbackDTO) object;
            int i3 = 59 / 0;
        } else {
            Intrinsics.checkNotNullParameter(documentSnapshot, "");
            Object object2 = documentSnapshot.toObject(DigitalAccountWaitListFeedbackDTO.class);
            Intrinsics.checkNotNull(object2);
            digitalAccountWaitListFeedbackDTO = (DigitalAccountWaitListFeedbackDTO) object2;
        }
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountWaitListFeedbackDTO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final DigitalAccountWaitListFeedbackDTO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO = (DigitalAccountWaitListFeedbackDTO) function1.invoke(obj);
        int i4 = ColorUtils + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountWaitListFeedbackDTO;
    }

    @Override // br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.IDigitalAccountWaitListFeedbackDataSource
    public final Single<DigitalAccountWaitListFeedbackDTO> FlutterError() {
        int i = 2 % 2;
        Single<DocumentSnapshot> singleColorUtils = this.IsEnabledMessage.ColorUtils("xpFinance/digitalAccountWaitListFeedback");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.DigitalAccountWaitListFeedbackDataSource$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTOIsEnabledMessageCompanion = DigitalAccountWaitListFeedbackDataSource.IsEnabledMessageCompanion((DocumentSnapshot) obj);
                int i5 = IsEnabledMessageCompanion + 29;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return digitalAccountWaitListFeedbackDTOIsEnabledMessageCompanion;
            }
        };
        Single<DigitalAccountWaitListFeedbackDTO> singleOnErrorReturn = singleColorUtils.map(new Function() { // from class: br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.DigitalAccountWaitListFeedbackDataSource$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTOColorUtilsCompanion = DigitalAccountWaitListFeedbackDataSource.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 43 / 0;
                }
                return digitalAccountWaitListFeedbackDTOColorUtilsCompanion;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.DigitalAccountWaitListFeedbackDataSource$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTOIsEnabledMessage = DigitalAccountWaitListFeedbackDataSource.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                int i5 = FlutterError + 41;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return digitalAccountWaitListFeedbackDTOIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return singleOnErrorReturn;
        }
        throw null;
    }

    private static final DigitalAccountWaitListFeedbackDTO IsEnabledMessageCompanion(DigitalAccountWaitListFeedbackDataSource digitalAccountWaitListFeedbackDataSource, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountWaitListFeedbackDataSource, "");
        Intrinsics.checkNotNullParameter(th, "");
        DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO = new DigitalAccountWaitListFeedbackDTO(digitalAccountWaitListFeedbackDataSource.ColorUtils.getString(R.string.IsEnabledMessage), digitalAccountWaitListFeedbackDataSource.ColorUtils.getResourceEntryName(R.drawable.FlutterError), digitalAccountWaitListFeedbackDataSource.ColorUtils.getString(R.string.IsEnabledMessageCompanion), digitalAccountWaitListFeedbackDataSource.ColorUtils.getString(R.string.ColorUtilsCompanion));
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountWaitListFeedbackDTO;
    }

    static {
        int i = ToggleMessage + 11;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ DigitalAccountWaitListFeedbackDTO IsEnabledMessage(DigitalAccountWaitListFeedbackDataSource digitalAccountWaitListFeedbackDataSource, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTOIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountWaitListFeedbackDataSource, th);
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        return digitalAccountWaitListFeedbackDTOIsEnabledMessageCompanion;
    }

    public static /* synthetic */ DigitalAccountWaitListFeedbackDTO IsEnabledMessageCompanion(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTOColorUtils = ColorUtils(documentSnapshot);
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return digitalAccountWaitListFeedbackDTOColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountWaitListFeedbackDTO ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTOColorUtils = ColorUtils(function1, obj);
        int i4 = IsEnabledMessageCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountWaitListFeedbackDTOColorUtils;
    }
}
