package br.com.xpinc.mobile.soma.labelvalue;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u00002\u00020\u0001:\u0001.B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR*\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010%\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R*\u0010(\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-"}, d2 = {"Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType;", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType;)V", "", "ColorUtilsCompanion", "()V", "FlutterError", "(Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType;Landroid/content/Context;)V", "Lcom/xpinc/soma/typography/SomaTextView;", "Lcom/xpinc/soma/typography/SomaTextView;", "IsEnabledMessageCompanion", "ColorUtils", "", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "getValue", "setValue", "labelColor", "I", "getLabelColor", "()I", "setLabelColor", "(I)V", "valueColor", "getValueColor", "setValueColor", "viewType", "Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType;", "getViewType", "()Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType;", "setViewType", "(Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType;)V", "InfoType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpInfoSheetView extends ConstraintLayout {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private SomaTextView ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private SomaTextView IsEnabledMessageCompanion;
    private String label;
    private int labelColor;
    private String value;
    private int valueColor;
    private InfoType viewType;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpInfoSheetView(Context context, AttributeSet attributeSet, int i, InfoType infoType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 75;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i9 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i, (i2 & 8) != 0 ? InfoType.IsEnabledMessage : infoType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpInfoSheetView(Context context, AttributeSet attributeSet, int i, InfoType infoType) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(infoType, "");
        this.label = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.value = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.labelColor = -1;
        this.valueColor = -1;
        this.viewType = InfoType.IsEnabledMessage;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ComponentActivityExternalSyntheticLambda2, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.ComponentActivityExternalSyntheticLambda3, infoType.IsEnabledMessage());
        InfoType.Companion companion = InfoType.INSTANCE;
        FlutterError(InfoType.Companion.IsEnabledMessage(i2), context);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityExternalSyntheticLambda5);
        if (string != null) {
            setLabel(string);
            int i3 = IsEnabledMessageCompanion + 11;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityReportFullyDrawnExecutor);
        if (string2 != null) {
            int i6 = IsEnabledMessageCompanion + 39;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                setValue(string2);
                int i7 = 7 / 0;
            } else {
                setValue(string2);
            }
            int i8 = IsEnabledMessageCompanion + 49;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
        }
        setLabelColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentActivityExternalSyntheticLambda1, -1));
        setValueColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentActivityApi33Impl, -1));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setLabel(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            somaTextView = this.IsEnabledMessageCompanion;
            int i3 = 97 / 0;
            if (somaTextView == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            somaTextView = this.IsEnabledMessageCompanion;
            if (somaTextView == null) {
                return;
            }
        }
        somaTextView.setText(str);
        int i4 = IsEnabledMessageCompanion + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.value = str;
            str.length();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.value = str;
        String str2 = str;
        if (str2.length() <= 0) {
            SomaTextView somaTextView = this.ColorUtils;
            if (somaTextView != null) {
                int i3 = IsEnabledMessageCompanion + 59;
                FlutterError = i3 % 128;
                somaTextView.setVisibility(i3 % 2 == 0 ? 106 : 8);
                return;
            }
            return;
        }
        SomaTextView somaTextView2 = this.ColorUtils;
        if (somaTextView2 != null) {
            somaTextView2.setVisibility(0);
        }
        SomaTextView somaTextView3 = this.ColorUtils;
        if (somaTextView3 != null) {
            somaTextView3.setText(str2);
        }
    }

    public final void setLabelColor(int i) {
        int i2 = 2 % 2;
        this.labelColor = i;
        if (i != -1) {
            int i3 = FlutterError + 13;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            SomaTextView somaTextView = this.IsEnabledMessageCompanion;
            if (somaTextView != null) {
                somaTextView.setTextColor(i);
                int i5 = IsEnabledMessageCompanion + 89;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }
    }

    public final void setValueColor(int i) {
        int i2 = 2 % 2;
        this.valueColor = i;
        if (i != -1) {
            int i3 = IsEnabledMessageCompanion + 53;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            SomaTextView somaTextView = this.ColorUtils;
            if (somaTextView != null) {
                int i6 = i4 + 25;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                somaTextView.setTextColor(i);
            }
        }
        int i8 = IsEnabledMessageCompanion + 81;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 72 / 0;
        }
    }

    public final void setViewType(InfoType infoType) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(infoType, "");
            this.viewType = infoType;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            FlutterError(infoType, context);
            int i3 = 10 / 0;
        } else {
            Intrinsics.checkNotNullParameter(infoType, "");
            this.viewType = infoType;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            FlutterError(infoType, context2);
        }
        int i4 = FlutterError + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion;
        if (somaTextView != null) {
            br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessageCompanion((TextView) somaTextView);
            int i4 = FlutterError + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IsEnabledMessageCompanion + 71;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void FlutterError() {
        int i = 2 % 2;
        SomaTextView somaTextView = this.ColorUtils;
        Object obj = null;
        if (somaTextView != null) {
            int i2 = IsEnabledMessageCompanion + 27;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessageCompanion((TextView) somaTextView);
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
        }
        int i4 = IsEnabledMessageCompanion + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.InfoType r4, android.content.Context r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.FlutterError
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L21
            r3.removeAllViews()
            int[] r1 = br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r1[r4]
            r1 = 18
            int r1 = r1 / 0
            switch(r4) {
                case 1: goto L4e;
                case 2: goto L4b;
                case 3: goto L48;
                case 4: goto L45;
                case 5: goto L42;
                case 6: goto L3f;
                case 7: goto L3c;
                case 8: goto L30;
                default: goto L20;
            }
        L20:
            goto L51
        L21:
            r3.removeAllViews()
            int[] r1 = br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r1[r4]
            switch(r4) {
                case 1: goto L4e;
                case 2: goto L4b;
                case 3: goto L48;
                case 4: goto L45;
                case 5: goto L42;
                case 6: goto L3f;
                case 7: goto L3c;
                case 8: goto L30;
                default: goto L2f;
            }
        L2f:
            goto L51
        L30:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.R.layout.IPostMessageServiceDefault
            int r1 = br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.FlutterError
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            goto L53
        L3c:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.R.layout.IEngagementSignalsCallbackStub
            goto L53
        L3f:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.R.layout.ICustomTabsService_Parcel
            goto L53
        L42:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.R.layout.IEngagementSignalsCallbackStubProxy
            goto L53
        L45:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.R.layout.IPostMessageService
            goto L53
        L48:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.R.layout.IPostMessageService_Parcel
            goto L53
        L4b:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.R.layout.ITrustedWebActivityCallback
            goto L53
        L4e:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.R.layout.IEngagementSignalsCallback_Parcel
            goto L53
        L51:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.R.layout.IEngagementSignalsCallbackDefault
        L53:
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            r1 = r3
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            android.view.View r4 = r5.inflate(r4, r1)
            int r5 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityCallback_Parcel
            android.view.View r5 = r4.findViewById(r5)
            com.xpinc.soma.typography.SomaTextView r5 = (com.xpinc.soma.typography.SomaTextView) r5
            r3.IsEnabledMessageCompanion = r5
            int r5 = br.com.xpinc.mobile.soma.xpComponents.R.id.INotificationSideChannel
            android.view.View r4 = r4.findViewById(r5)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            r3.ColorUtils = r4
            int r4 = br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.FlutterError
            int r4 = r4 + 37
            int r5 = r4 % 128
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L7e
            return
        L7e:
            r4 = 0
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView.FlutterError(br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView$InfoType, android.content.Context):void");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\nj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "I", "IsEnabledMessage", "()I", "IsEnabledMessageCompanion", "Companion", "ColorUtils", "Messages_gKt", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ColorUtilsCompanion", "FlutterError", "WakelockPlusApi", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class InfoType extends Enum<InfoType> {
        private static int ArtificialStackFrames = 1;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static int CoroutineDebuggingKt = 1;
        private static int ICustomTabsCallbackDefault;
        private static final /* synthetic */ InfoType[] WakelockPlusApiCodec;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
        private static final /* synthetic */ EnumEntries WakelockPlusApiCompanioncodec2;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;
        public static final InfoType ColorUtils = new InfoType("INFO", 0, 0);
        public static final InfoType Messages_gKt = new InfoType("SUBTITLE", 1, 1);
        public static final InfoType WakelockPlusApiCompanion = new InfoType("VALUE_HIGHLIGHT", 2, 2);
        public static final InfoType ToggleMessageCompanion = new InfoType("SUMMARY", 3, 3);
        public static final InfoType IsEnabledMessageCompanion = new InfoType(Card.CARD_TYPE_CREDIT, 4, 4);
        public static final InfoType ColorUtilsCompanion = new InfoType("CREDIT_SUBTITLE", 5, 5);
        public static final InfoType FlutterError = new InfoType("CANCELED_DENIED", 6, 6);
        public static final InfoType WakelockPlusApi = new InfoType(Card.CARD_TYPE_CREDIT_DEBIT, 7, 7);
        public static final InfoType ToggleMessage = new InfoType("PARAGRAPH", 8, 8);
        public static final InfoType IsEnabledMessage = new InfoType("NONE", 9, -1);

        private InfoType(String str, int i, int i2) {
            super(str, i);
            this.IsEnabledMessageCompanion = i2;
        }

        static {
            InfoType[] infoTypeArrColorUtils = ColorUtils();
            WakelockPlusApiCodec = infoTypeArrColorUtils;
            WakelockPlusApiCompanioncodec2 = EnumEntriesKt.enumEntries(infoTypeArrColorUtils);
            INSTANCE = new Companion(null);
            int i = CoroutineDebuggingKt + 111;
            ICustomTabsCallbackDefault = i % 128;
            int i2 = i % 2;
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType;", "IsEnabledMessage", "(I)Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView$InfoType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            private Companion() {
            }

            public static InfoType IsEnabledMessage(int p0) {
                Object obj;
                InfoType infoType;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                InfoType[] infoTypeArrValues = InfoType.values();
                int length = infoTypeArrValues.length;
                int i4 = 0;
                while (true) {
                    obj = null;
                    if (i4 >= length) {
                        int i5 = ColorUtilsCompanion + 75;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        infoType = null;
                        break;
                    }
                    infoType = infoTypeArrValues[i4];
                    if (infoType.IsEnabledMessage() == p0) {
                        break;
                    }
                    i4++;
                }
                if (infoType != null) {
                    return infoType;
                }
                int i7 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return InfoType.IsEnabledMessage;
                }
                InfoType infoType2 = InfoType.IsEnabledMessage;
                obj.hashCode();
                throw null;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static InfoType valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            InfoType infoType = (InfoType) Enum.valueOf(InfoType.class, str);
            int i4 = ArtificialStackFrames + 109;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            return infoType;
        }

        public static InfoType[] values() {
            int i = 2 % 2;
            int i2 = ArtificialStackFrames + 105;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            if (i2 % 2 == 0) {
                return (InfoType[]) WakelockPlusApiCodec.clone();
            }
            throw null;
        }

        public final int IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = i2 + 11;
            ArtificialStackFrames = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = this.IsEnabledMessageCompanion;
            int i5 = i2 + 41;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 != 0) {
                return i4;
            }
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ InfoType[] ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = i2 + 11;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            InfoType[] infoTypeArr = {ColorUtils, Messages_gKt, WakelockPlusApiCompanion, ToggleMessageCompanion, IsEnabledMessageCompanion, ColorUtilsCompanion, FlutterError, WakelockPlusApi, ToggleMessage, IsEnabledMessage};
            int i5 = i2 + 61;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            return infoTypeArr;
        }
    }

    public final InfoType getViewType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        InfoType infoType = this.viewType;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return infoType;
    }

    public final int getValueColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.valueColor;
        int i6 = i3 + 25;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        return str;
    }

    public final int getLabelColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.labelColor;
        int i6 = i3 + 85;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpInfoSheetView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        static {
            int[] iArr = new int[InfoType.values().length];
            try {
                iArr[InfoType.Messages_gKt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InfoType.WakelockPlusApiCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InfoType.ToggleMessageCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InfoType.IsEnabledMessageCompanion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InfoType.ColorUtilsCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InfoType.FlutterError.ordinal()] = 6;
                int i = ColorUtils + 91;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[InfoType.WakelockPlusApi.ordinal()] = 7;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[InfoType.ToggleMessage.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = ColorUtilsCompanion + 43;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpInfoSheetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpInfoSheetView(Context context) {
        this(context, null, 0, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
