package br.com.xpinc.acquisition.components.titlevalue;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.databinding.AcquisitionTitlteValueLayoutBinding;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueStyleVO;
import br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionResourcesUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 .2\u00020\u0001:\u0002./B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J0\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0019\u0010\u0019\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\u0018\u0012\u0004\u0012\u00020\f0\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u0014\u0010 J\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0013R\u0016\u0010\u0012\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\"R.\u0010$\u001a\u0004\u0018\u00010\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u000eR.\u0010)\u001a\u0004\u0018\u00010\u00152\b\u0010#\u001a\u0004\u0018\u00010\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u001e"}, d2 = {"Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;)V", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;", "FlutterError", "(Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;)V", "ColorUtils", "()V", "IsEnabledMessageCompanion", "", "iconReference", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "block", "setRightIcon", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "newText", "setNewText", "(Ljava/lang/String;)V", "Landroid/content/res/TypedArray;", "(Landroid/content/res/TypedArray;)V", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionTitlteValueLayoutBinding;", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionTitlteValueLayoutBinding;", "value", "viewObject", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "getViewObject", "()Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "setViewObject", "textValue", "Ljava/lang/String;", "getTextValue", "()Ljava/lang/String;", "setTextValue", "Companion", "Listener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionTitleValueView extends ConstraintLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private AcquisitionTitlteValueLayoutBinding ColorUtils;
    private String textValue;
    private AcquisitionTitleValueVO viewObject;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView$Listener;", "", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Listener {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        void IsEnabledMessageCompanion(AcquisitionTitleValueVO p0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionTitleValueView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i6 = IsEnabledMessage + 121;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
        }
        if ((i3 & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            i2 = R.style.ICustomTabsCallbackDefault;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AcquisitionTitleValueView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionTitlteValueLayoutBinding acquisitionTitlteValueLayoutBindingColorUtilsCompanion = AcquisitionTitlteValueLayoutBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionTitlteValueLayoutBindingColorUtilsCompanion, "");
        this.ColorUtils = acquisitionTitlteValueLayoutBindingColorUtilsCompanion;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ICustomTabsServiceDefault, i, i2);
        Intrinsics.checkNotNull(typedArrayObtainStyledAttributes);
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setViewObject(AcquisitionTitleValueVO acquisitionTitleValueVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.viewObject = acquisitionTitleValueVO;
            int i4 = 62 / 0;
            if (acquisitionTitleValueVO == null) {
                return;
            }
        } else {
            this.viewObject = acquisitionTitleValueVO;
            if (acquisitionTitleValueVO == null) {
                return;
            }
        }
        int i5 = i2 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        IsEnabledMessage(acquisitionTitleValueVO);
        if (i6 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextValue(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.IsEnabledMessageCompanion
            int r2 = r1 + 123
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L17
            r4.textValue = r5
            r2 = 28
            int r2 = r2 / 0
            if (r5 == 0) goto L3c
            goto L1b
        L17:
            r4.textValue = r5
            if (r5 == 0) goto L3c
        L1b:
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L2e
            br.com.xpinc.acquisition.components.databinding.AcquisitionTitlteValueLayoutBinding r1 = r4.ColorUtils
            com.xpinc.soma.typography.SomaTextView r1 = r1.FlutterError
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r1.setText(r5)
            goto L3c
        L2e:
            br.com.xpinc.acquisition.components.databinding.AcquisitionTitlteValueLayoutBinding r0 = r4.ColorUtils
            com.xpinc.soma.typography.SomaTextView r0 = r0.FlutterError
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r0.setText(r5)
            r5 = 0
            r5.hashCode()
            throw r5
        L3c:
            int r5 = br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.IsEnabledMessage
            int r5 = r5 + 47
            int r1 = r5 % 128
            br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L4b
            r5 = 12
            int r5 = r5 / 0
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.setTextValue(java.lang.String):void");
    }

    private final void IsEnabledMessage(AcquisitionTitleValueVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtilsCompanion.setText(p0.getTitle());
        this.ColorUtils.FlutterError.setText(p0.getValue());
        FlutterError(p0.getStyles());
        IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
    }

    private final void FlutterError(AcquisitionTitleValueStyleVO p0) {
        int i = 2 % 2;
        if (WhenMappings.$EnumSwitchMapping$0[p0.ordinal()] == 1) {
            ColorUtils();
            int i2 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(constraintLayoutColorUtilsCompanion, new AcquisitionComponentSpacingVO(0, 0, R.dimen._CREATION, R.dimen._CREATION, 3, null));
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(constraintLayoutColorUtilsCompanion, new AcquisitionComponentSpacingVO(0, 0, R.dimen._BOUNDARY, R.dimen._BOUNDARY, 3, null));
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(Function1 function1, AcquisitionTitleValueView acquisitionTitleValueView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(acquisitionTitleValueView, "");
            function1.invoke(acquisitionTitleValueView.viewObject);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(acquisitionTitleValueView, "");
            function1.invoke(acquisitionTitleValueView.viewObject);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setRightIcon(String iconReference, final Function1<? super AcquisitionTitleValueVO, Unit> block) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(iconReference, "");
        Intrinsics.checkNotNullParameter(block, "");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Integer numValueOf = Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, iconReference));
        Object obj = null;
        if (numValueOf.intValue() == 0) {
            int i2 = IsEnabledMessageCompanion + 115;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            AppCompatImageView appCompatImageView = this.ColorUtils.ColorUtils;
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 23;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0) {
                        AcquisitionTitleValueView.IsEnabledMessage(block, this, view);
                        int i6 = 63 / 0;
                    } else {
                        AcquisitionTitleValueView.IsEnabledMessage(block, this, view);
                    }
                    int i7 = FlutterError + 125;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
            appCompatImageView.setImageResource(iIntValue);
            Intrinsics.checkNotNull(appCompatImageView);
            ViewExtentionKt.FlutterError(appCompatImageView);
        }
        int i4 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setNewText(String newText) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newText, "");
        this.ColorUtils.FlutterError.setText(newText);
        int i4 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(TypedArray p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtilsCompanion().setBackgroundColor(p0.getColor(R.styleable.ICustomTabsCallbackStub, ContextCompat.getColor(getContext(), R.color.Messages_gKt)));
        this.ColorUtils.ColorUtilsCompanion.setTextColor(p0.getColor(R.styleable.IEngagementSignalsCallback, ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanion)));
        this.ColorUtils.ColorUtilsCompanion.setTextSize(0, p0.getDimension(R.styleable.ICustomTabsService_Parcel, p0.getResources().getDimension(R.dimen.ColorUtils)));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Typeface typefaceColorUtilsCompanion = AcquisitionResourcesUiUtilsKt.ColorUtilsCompanion(p0, context, R.styleable.ICustomTabsServiceStubProxy, R.font.FlutterError);
        if (typefaceColorUtilsCompanion != null) {
            this.ColorUtils.ColorUtilsCompanion.setTypeface(typefaceColorUtilsCompanion);
        }
        this.ColorUtils.FlutterError.setTextSize(0, p0.getDimension(R.styleable.ICustomTabsServiceStub, p0.getResources().getDimension(R.dimen.ColorUtils)));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        this.ColorUtils.FlutterError.setTypeface(AcquisitionResourcesUiUtilsKt.ColorUtilsCompanion(p0, context2, R.styleable.ICustomTabsService, R.font.FlutterError));
        this.ColorUtils.FlutterError.setTextColor(p0.getColor(R.styleable.IEngagementSignalsCallbackDefault, ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanion)));
        IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        invalidate();
        requestLayout();
        int i4 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final AcquisitionTitleValueVO getViewObject() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionTitleValueVO acquisitionTitleValueVO = this.viewObject;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionTitleValueVO;
    }

    public final String getTextValue() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.textValue;
            int i4 = 73 / 0;
        } else {
            str = this.textValue;
        }
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static /* synthetic */ void ColorUtilsCompanion(Function1 function1, AcquisitionTitleValueView acquisitionTitleValueView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(function1, acquisitionTitleValueView);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[AcquisitionTitleValueStyleVO.values().length];
            try {
                iArr[AcquisitionTitleValueStyleVO.HEADER.ordinal()] = 1;
                int i = ColorUtilsCompanion + 17;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 97 / 0;
            }
        }
    }

    static {
        int i = ColorUtilsCompanion + 41;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, AcquisitionTitleValueView acquisitionTitleValueView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, acquisitionTitleValueView, view);
        if (i3 == 0) {
            throw null;
        }
    }
}
